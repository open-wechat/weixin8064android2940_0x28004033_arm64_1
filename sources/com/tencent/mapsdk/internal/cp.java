package com.tencent.mapsdk.internal;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.tencent.map.tools.json.JsonUtils;
import com.tencent.map.tools.net.NetConfig;
import com.tencent.map.tools.net.NetManager;
import com.tencent.mapsdk.core.components.protocol.jce.conf.CSFileUpdateReq;
import com.tencent.mapsdk.core.components.protocol.jce.conf.FileUpdateReq;
import com.tencent.mapsdk.core.components.protocol.jce.conf.FileUpdateRsp;
import com.tencent.mapsdk.core.components.protocol.jce.conf.SCFileUpdateRsp;
import com.tencent.mapsdk.core.components.protocol.jce.rtt.RttRequest;
import com.tencent.mapsdk.core.components.protocol.jce.rtt.RttResponse;
import com.tencent.mapsdk.core.components.protocol.jce.sso.CmdResult;
import com.tencent.mapsdk.core.components.protocol.jce.sso.Header;
import com.tencent.mapsdk.core.components.protocol.jce.sso.Package;
import com.tencent.mapsdk.core.components.protocol.jce.sso.Tag;
import com.tencent.mapsdk.core.components.protocol.jce.trafficevent.Basic;
import com.tencent.mapsdk.core.components.protocol.jce.trafficevent.Detail;
import com.tencent.mapsdk.core.components.protocol.jce.trafficevent.Response;
import com.tencent.mapsdk.core.components.protocol.jce.user.user_login_t;
import com.tencent.mapsdk.internal.cm;
import com.tencent.tencentmap.mapsdk.maps.CustomLocationProvider;
import com.tencent.tencentmap.mapsdk.maps.TencentMapOptions;
import com.tencent.tencentmap.mapsdk.maps.TencentMapProtocol;
import com.tencent.tencentmap.mapsdk.maps.TencentMapServiceProtocol;
import com.tencent.tencentmap.mapsdk.maps.model.LocationRegion;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Stack;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public class cp extends bm implements cl, TencentMapProtocol {

    /* renamed from: b */
    private static final String f30586b = "cuid";

    /* renamed from: c */
    private static final String f30587c = "duid";

    /* renamed from: d */
    private static final String f30588d = "sessionid";

    /* renamed from: g */
    private static final Stack<ch> f30589g = new Stack<>();

    /* renamed from: e */
    private ch f30590e;

    /* renamed from: f */
    private final Map<String, String> f30591f = new HashMap();

    /* renamed from: h */
    private String f30592h;

    public static class a implements TencentMapServiceProtocol.IMapService {

        /* renamed from: a */
        cm.a f30593a;

        public a(cm.a aVar) {
            this.f30593a = aVar;
        }

        @Override // com.tencent.tencentmap.mapsdk.maps.TencentMapServiceProtocol.IMapService
        public final void setAllow(boolean z16) {
            this.f30593a.a(z16);
        }

        @Override // com.tencent.tencentmap.mapsdk.maps.TencentMapServiceProtocol.IMapService
        public final void setUseHttps(boolean z16) {
            this.f30593a.c(z16);
        }

        @Override // com.tencent.tencentmap.mapsdk.maps.TencentMapServiceProtocol.IMapService
        public final void setUseTest(boolean z16) {
            this.f30593a.b(z16);
        }
    }

    public cp() {
    }

    private void b(String str, String str2) {
        if (hr.a(str2)) {
            return;
        }
        this.f30591f.put(str, str2);
    }

    public static cr f() {
        Stack<ch> stack = f30589g;
        return stack.isEmpty() ? new cs() : stack.peek().f30570b;
    }

    private static HashMap<String, Map<String, String>> g() {
        HashMap<String, Map<String, String>> map = new HashMap<>();
        HashMap map2 = new HashMap();
        if (CustomLocationProvider.getInstance().hasLocationSource()) {
            map2.put("apikey.map.qq.com", "apikey-cn.map.qq.com");
            map2.put("s0.map.gtimg.com", "s0-cn.map.gtimg.com");
            map2.put("s1.map.gtimg.com", "s1-cn.map.gtimg.com");
            map2.put("s2.map.gtimg.com", "s2-cn.map.gtimg.com");
            map2.put("s3.map.gtimg.com", "s3-cn.map.gtimg.com");
            map2.put("overseactrl.map.qq.com", "overseactrl-cn.map.qq.com");
            map2.put("sdkgw.map.qq.com", "sdkgw-cn.map.qq.com");
            map2.put("pr.map.qq.com", "pr-cn.map.qq.com");
            map2.put("datalayer.map.qq.com", "datalayer-cn.map.qq.com");
            map2.put("vectorsdk.map.qq.com", "vectorsdk-cn.map.qq.com");
            map2.put("tafrtt.map.qq.com", "tafrtt-cn.map.qq.com");
            map2.put("p0.map.gtimg.com", "p0-cn.map.gtimg.com");
            map2.put("p1.map.gtimg.com", "p1-cn.map.gtimg.com");
            map2.put("p2.map.gtimg.com", "p2-cn.map.gtimg.com");
            map2.put("p3.map.gtimg.com", "p3-cn.map.gtimg.com");
        }
        map.put(LocationRegion.RegionName.INLAND_WITHOUT_SAR_OF_CHINA.name(), map2);
        return map;
    }

    private static HashMap<String, String> h() {
        HashMap<String, String> map = new HashMap<>();
        map.put("apikey.map.qq.com/mkey/index.php/mkey/check", "map_nf_auth");
        map.put("apikey-cn.map.qq.com/mkey/index.php/mkey/check", "map_nf_auth");
        map.put("vectorsdk.map.qq.com/mvd_map", "map_nf_mvd");
        map.put("vectorsdk-cn.map.qq.com/mvd_map", "map_nf_mvd");
        map.put("vectorsdk.map.qq.com/fileupdate", "map_nf_mapcfg");
        map.put("vectorsdk-cn.map.qq.com/fileupdate", "map_nf_mapcfg");
        map.put("p0.map.gtimg.com/fileupdate", "map_nf_mapcfg");
        map.put("p0-cn.map.gtimg.com/fileupdate", "map_nf_mapcfg");
        map.put("vectorsdk.map.qq.com/indoormap2", "map_nf_indoor");
        map.put("vectorsdk-cn.map.qq.com/indoormap2", "map_nf_indoor");
        map.put("vectorsdk.map.qq.com/indoormap2/index", "map_nf_indoor");
        map.put("vectorsdk-cn.map.qq.com/indoormap2/index", "map_nf_indoor");
        map.put("vectorsdk.map.qq.com/indoormapx", "map_nf_indoor");
        map.put("vectorsdk-cn.map.qq.com/indoormapx", "map_nf_indoor");
        map.put("vectorsdk.map.qq.com/indoormapx/index", "map_nf_indoor");
        map.put("vectorsdk-cn.map.qq.com/indoormapx/index", "map_nf_indoor");
        map.put("tafrtt.map.qq.com/rttserverex/", "map_nf_trfc");
        map.put("tafrtt-cn.map.qq.com/rttserverex/", "map_nf_trfc");
        map.put("p0.map.gtimg.com/sateTiles/", "map_nf_sat");
        map.put("p0-cn.map.gtimg.com/sateTiles/", "map_nf_sat");
        map.put("p1.map.gtimg.com/sateTiles/", "map_nf_sat");
        map.put("p1-cn.map.gtimg.com/sateTiles/", "map_nf_sat");
        map.put("p2.map.gtimg.com/sateTiles/", "map_nf_sat");
        map.put("p2-cn.map.gtimg.com/sateTiles/", "map_nf_sat");
        map.put("p3.map.gtimg.com/sateTiles/", "map_nf_sat");
        map.put("p3-cn.map.gtimg.com/sateTiles/", "map_nf_sat");
        map.put("apikey.map.qq.com/sdkapis/v1/cos_token", "map_nf_fileup");
        map.put("apikey-cn.map.qq.com/sdkapis/v1/cos_token", "map_nf_fileup");
        map.put("overseactrl.map.qq.com", "map_nf_wdVer");
        map.put("overseactrl-cn.map.qq.com", "map_nf_wdVer");
        map.put("s0.map.gtimg.com/oversea", "map_nf_wdTile");
        map.put("s0-cn.map.gtimg.com/oversea", "map_nf_wdTile");
        map.put("s1.map.gtimg.com/oversea", "map_nf_wdTile");
        map.put("s1-cn.map.gtimg.com/oversea", "map_nf_wdTile");
        map.put("s2.map.gtimg.com/oversea", "map_nf_wdTile");
        map.put("s2-cn.map.gtimg.com/oversea", "map_nf_wdTile");
        map.put("s3.map.gtimg.com/oversea", "map_nf_wdTile");
        map.put("s3-cn.map.gtimg.com/oversea", "map_nf_wdTile");
        map.put("confinfo.map.qq.com/confinfo", "map_nf_hdVer");
        map.put("confinfo-cn.map.qq.com/confinfo", "map_nf_hdVer");
        map.put("p0.map.gtimg.com/scenic/", "map_nf_hdTile");
        map.put("p0-cn.map.gtimg.com/scenic/", "map_nf_hdTile");
        map.put("p1.map.gtimg.com/scenic/", "map_nf_hdTile");
        map.put("p1-cn.map.gtimg.com/scenic/", "map_nf_hdTile");
        map.put("p2.map.gtimg.com/scenic/", "map_nf_hdTile");
        map.put("p2-cn.map.gtimg.com/scenic/", "map_nf_hdTile");
        map.put("p3.map.gtimg.com/scenic/", "map_nf_hdTile");
        map.put("p3-cn.map.gtimg.com/scenic/", "map_nf_hdTile");
        map.put("sdkgw.map.qq.com/map/traffic/event", "map_nf_pnt");
        map.put("sdkgw-cn.map.qq.com/map/traffic/event", "map_nf_pnt");
        map.put("sdkgw.map.qq.com/map/poi/detail", "map_nf_aoi");
        map.put("sdkgw-cn.map.qq.com/map/poi/detail", "map_nf_aoi");
        map.put("mapapi.qq.com/sdk/", "map_nf_res");
        map.put("wecar.myapp.com/myapp/mapwecar", "map_nf_res");
        map.put("map.myapp.com/soso_map/", "map_nf_off");
        map.put("pr.map.qq.com/ditusdk/monitor", "map_nf_pr");
        map.put("pr-cn.map.qq.com/ditusdk/monitor", "map_nf_pr");
        map.put("pr.map.qq.com/pingd", "map_nf_pr");
        map.put("pr-cn.map.qq.com/pingd", "map_nf_pr");
        map.put("sdkgw.map.qq.com/sdk/log", "map_nf_pr");
        map.put("sdkgw-cn.map.qq.com/sdk/log", "map_nf_pr");
        map.put("s0.map.gtimg.com/customlayer/tile", "map_nf_cusLyr");
        map.put("s0-cn.map.gtimg.com/customlayer/tile", "map_nf_cusLyr");
        map.put("s1.map.gtimg.com/customlayer/tile", "map_nf_cusLyr");
        map.put("s1-cn.map.gtimg.com/customlayer/tile", "map_nf_cusLyr");
        map.put("s2.map.gtimg.com/customlayer/tile", "map_nf_cusLyr");
        map.put("s2-cn.map.gtimg.com/customlayer/tile", "map_nf_cusLyr");
        map.put("s3.map.gtimg.com/customlayer/tile", "map_nf_cusLyr");
        map.put("s3-cn.map.gtimg.com/customlayer/tile", "map_nf_cusLyr");
        map.put("datalayer.map.qq.com/console/datalayer/data", "map_nf_visLyr");
        map.put("datalayer-cn.map.qq.com/console/datalayer/data", "map_nf_visLyr");
        return map;
    }

    @Override // com.tencent.mapsdk.internal.bm
    public final void a(bn bnVar, Bundle bundle) {
        super.a(bnVar, bundle);
        hn.a(f().a());
    }

    @Override // com.tencent.mapsdk.internal.cl
    public final Map<String, String> a_() {
        if (!TextUtils.isEmpty(this.f30592h)) {
            b(f30586b, this.f30592h);
        }
        b(f30587c, hn.e());
        b(f30588d, hs.a());
        return this.f30591f;
    }

    @Override // com.tencent.mapsdk.internal.bm
    public final void d(bn bnVar) {
        ch chVar;
        super.d(bnVar);
        Stack<ch> stack = f30589g;
        if (stack.isEmpty() || (chVar = this.f30590e) == null) {
            return;
        }
        stack.remove(chVar);
        this.f30590e = null;
    }

    public final ch e() {
        if (this.f30590e == null) {
            Stack<ch> stack = f30589g;
            if (stack.isEmpty()) {
                this.f30590e = new ci();
            } else {
                this.f30590e = stack.peek();
            }
        }
        return this.f30590e;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMapServiceProtocol
    public TencentMapServiceProtocol.IMapService getMapService(String str) {
        cn cnVarB;
        ch chVarE = e();
        this.f30590e = chVarE;
        if (chVarE == null || (cnVarB = chVarE.b(str)) == null) {
            return null;
        }
        return new a(cnVarB);
    }

    private cp(ch chVar) {
        this.f30590e = chVar;
    }

    @Override // com.tencent.mapsdk.internal.bm
    public final void a(bn bnVar) throws Throwable {
        ch chVarA;
        super.a(bnVar);
        if (bnVar == null) {
            return;
        }
        TencentMapOptions tencentMapOptions = bnVar.f30437b;
        if (tencentMapOptions != null) {
            this.f30592h = tencentMapOptions.getCustomUserId();
            Object protocolDataDesc = tencentMapOptions.getProtocolDataDesc();
            String str = bnVar.F().f30447a;
            if (this.f30590e == null) {
                this.f30590e = new ci();
            }
            if (protocolDataDesc != null) {
                int protocolFrom = tencentMapOptions.getProtocolFrom();
                if (protocolFrom == -1) {
                    chVarA = a(bnVar, str, (String) protocolDataDesc);
                } else if (protocolFrom != 1) {
                    chVarA = protocolFrom != 3 ? null : a(str, (String) protocolDataDesc);
                } else {
                    chVarA = a(str, bnVar.getContext().getResources().openRawResource(((Integer) protocolDataDesc).intValue()));
                }
                if (chVarA != null) {
                    this.f30590e = chVarA;
                }
            }
            ch chVar = this.f30590e;
            if (chVar != null) {
                chVar.f30569a = str;
            } else {
                this.f30590e = new ci();
            }
            f30589g.push(this.f30590e);
            Context contextC = c();
            NetConfig arguments = NetConfig.create().setAdapterType(tencentMapOptions.getNetAdapterType()).setLogEnable(tf.f33003d).setForceHttps(tencentMapOptions.isForceHttps()).setArguments(tencentMapOptions.getNetParams());
            HashMap<String, String> map = new HashMap<>();
            map.put("apikey.map.qq.com/mkey/index.php/mkey/check", "map_nf_auth");
            map.put("apikey-cn.map.qq.com/mkey/index.php/mkey/check", "map_nf_auth");
            map.put("vectorsdk.map.qq.com/mvd_map", "map_nf_mvd");
            map.put("vectorsdk-cn.map.qq.com/mvd_map", "map_nf_mvd");
            map.put("vectorsdk.map.qq.com/fileupdate", "map_nf_mapcfg");
            map.put("vectorsdk-cn.map.qq.com/fileupdate", "map_nf_mapcfg");
            map.put("p0.map.gtimg.com/fileupdate", "map_nf_mapcfg");
            map.put("p0-cn.map.gtimg.com/fileupdate", "map_nf_mapcfg");
            map.put("vectorsdk.map.qq.com/indoormap2", "map_nf_indoor");
            map.put("vectorsdk-cn.map.qq.com/indoormap2", "map_nf_indoor");
            map.put("vectorsdk.map.qq.com/indoormap2/index", "map_nf_indoor");
            map.put("vectorsdk-cn.map.qq.com/indoormap2/index", "map_nf_indoor");
            map.put("vectorsdk.map.qq.com/indoormapx", "map_nf_indoor");
            map.put("vectorsdk-cn.map.qq.com/indoormapx", "map_nf_indoor");
            map.put("vectorsdk.map.qq.com/indoormapx/index", "map_nf_indoor");
            map.put("vectorsdk-cn.map.qq.com/indoormapx/index", "map_nf_indoor");
            map.put("tafrtt.map.qq.com/rttserverex/", "map_nf_trfc");
            map.put("tafrtt-cn.map.qq.com/rttserverex/", "map_nf_trfc");
            map.put("p0.map.gtimg.com/sateTiles/", "map_nf_sat");
            map.put("p0-cn.map.gtimg.com/sateTiles/", "map_nf_sat");
            map.put("p1.map.gtimg.com/sateTiles/", "map_nf_sat");
            map.put("p1-cn.map.gtimg.com/sateTiles/", "map_nf_sat");
            map.put("p2.map.gtimg.com/sateTiles/", "map_nf_sat");
            map.put("p2-cn.map.gtimg.com/sateTiles/", "map_nf_sat");
            map.put("p3.map.gtimg.com/sateTiles/", "map_nf_sat");
            map.put("p3-cn.map.gtimg.com/sateTiles/", "map_nf_sat");
            map.put("apikey.map.qq.com/sdkapis/v1/cos_token", "map_nf_fileup");
            map.put("apikey-cn.map.qq.com/sdkapis/v1/cos_token", "map_nf_fileup");
            map.put("overseactrl.map.qq.com", "map_nf_wdVer");
            map.put("overseactrl-cn.map.qq.com", "map_nf_wdVer");
            map.put("s0.map.gtimg.com/oversea", "map_nf_wdTile");
            map.put("s0-cn.map.gtimg.com/oversea", "map_nf_wdTile");
            map.put("s1.map.gtimg.com/oversea", "map_nf_wdTile");
            map.put("s1-cn.map.gtimg.com/oversea", "map_nf_wdTile");
            map.put("s2.map.gtimg.com/oversea", "map_nf_wdTile");
            map.put("s2-cn.map.gtimg.com/oversea", "map_nf_wdTile");
            map.put("s3.map.gtimg.com/oversea", "map_nf_wdTile");
            map.put("s3-cn.map.gtimg.com/oversea", "map_nf_wdTile");
            map.put("confinfo.map.qq.com/confinfo", "map_nf_hdVer");
            map.put("confinfo-cn.map.qq.com/confinfo", "map_nf_hdVer");
            map.put("p0.map.gtimg.com/scenic/", "map_nf_hdTile");
            map.put("p0-cn.map.gtimg.com/scenic/", "map_nf_hdTile");
            map.put("p1.map.gtimg.com/scenic/", "map_nf_hdTile");
            map.put("p1-cn.map.gtimg.com/scenic/", "map_nf_hdTile");
            map.put("p2.map.gtimg.com/scenic/", "map_nf_hdTile");
            map.put("p2-cn.map.gtimg.com/scenic/", "map_nf_hdTile");
            map.put("p3.map.gtimg.com/scenic/", "map_nf_hdTile");
            map.put("p3-cn.map.gtimg.com/scenic/", "map_nf_hdTile");
            map.put("sdkgw.map.qq.com/map/traffic/event", "map_nf_pnt");
            map.put("sdkgw-cn.map.qq.com/map/traffic/event", "map_nf_pnt");
            map.put("sdkgw.map.qq.com/map/poi/detail", "map_nf_aoi");
            map.put("sdkgw-cn.map.qq.com/map/poi/detail", "map_nf_aoi");
            map.put("mapapi.qq.com/sdk/", "map_nf_res");
            map.put("wecar.myapp.com/myapp/mapwecar", "map_nf_res");
            map.put("map.myapp.com/soso_map/", "map_nf_off");
            map.put("pr.map.qq.com/ditusdk/monitor", "map_nf_pr");
            map.put("pr-cn.map.qq.com/ditusdk/monitor", "map_nf_pr");
            map.put("pr.map.qq.com/pingd", "map_nf_pr");
            map.put("pr-cn.map.qq.com/pingd", "map_nf_pr");
            map.put("sdkgw.map.qq.com/sdk/log", "map_nf_pr");
            map.put("sdkgw-cn.map.qq.com/sdk/log", "map_nf_pr");
            map.put("s0.map.gtimg.com/customlayer/tile", "map_nf_cusLyr");
            map.put("s0-cn.map.gtimg.com/customlayer/tile", "map_nf_cusLyr");
            map.put("s1.map.gtimg.com/customlayer/tile", "map_nf_cusLyr");
            map.put("s1-cn.map.gtimg.com/customlayer/tile", "map_nf_cusLyr");
            map.put("s2.map.gtimg.com/customlayer/tile", "map_nf_cusLyr");
            map.put("s2-cn.map.gtimg.com/customlayer/tile", "map_nf_cusLyr");
            map.put("s3.map.gtimg.com/customlayer/tile", "map_nf_cusLyr");
            map.put("s3-cn.map.gtimg.com/customlayer/tile", "map_nf_cusLyr");
            map.put("datalayer.map.qq.com/console/datalayer/data", "map_nf_visLyr");
            map.put("datalayer-cn.map.qq.com/console/datalayer/data", "map_nf_visLyr");
            NetConfig netFlowRuleList = arguments.setNetFlowRuleList(map);
            HashMap<String, Map<String, String>> map2 = new HashMap<>();
            HashMap map3 = new HashMap();
            if (CustomLocationProvider.getInstance().hasLocationSource()) {
                map3.put("apikey.map.qq.com", "apikey-cn.map.qq.com");
                map3.put("s0.map.gtimg.com", "s0-cn.map.gtimg.com");
                map3.put("s1.map.gtimg.com", "s1-cn.map.gtimg.com");
                map3.put("s2.map.gtimg.com", "s2-cn.map.gtimg.com");
                map3.put("s3.map.gtimg.com", "s3-cn.map.gtimg.com");
                map3.put("overseactrl.map.qq.com", "overseactrl-cn.map.qq.com");
                map3.put("sdkgw.map.qq.com", "sdkgw-cn.map.qq.com");
                map3.put("pr.map.qq.com", "pr-cn.map.qq.com");
                map3.put("datalayer.map.qq.com", "datalayer-cn.map.qq.com");
                map3.put("vectorsdk.map.qq.com", "vectorsdk-cn.map.qq.com");
                map3.put("tafrtt.map.qq.com", "tafrtt-cn.map.qq.com");
                map3.put("p0.map.gtimg.com", "p0-cn.map.gtimg.com");
                map3.put("p1.map.gtimg.com", "p1-cn.map.gtimg.com");
                map3.put("p2.map.gtimg.com", "p2-cn.map.gtimg.com");
                map3.put("p3.map.gtimg.com", "p3-cn.map.gtimg.com");
            }
            map2.put(LocationRegion.RegionName.INLAND_WITHOUT_SAR_OF_CHINA.name(), map3);
            NetManager.init(contextC, netFlowRuleList.setRegionHostList(map2).setProcessor(gp.class).setProxyRuleList(f().b()));
        }
        hn.a(f().a());
    }

    @Override // com.tencent.mapsdk.internal.cl
    public final List<Class<? extends p>> b() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(Basic.class);
        arrayList.add(Detail.class);
        arrayList.add(Response.class);
        arrayList.add(RttRequest.class);
        arrayList.add(RttResponse.class);
        arrayList.add(user_login_t.class);
        arrayList.add(CmdResult.class);
        arrayList.add(Header.class);
        arrayList.add(Package.class);
        arrayList.add(Tag.class);
        arrayList.add(CSFileUpdateReq.class);
        arrayList.add(FileUpdateReq.class);
        arrayList.add(FileUpdateRsp.class);
        arrayList.add(SCFileUpdateRsp.class);
        return arrayList;
    }

    private static void a(Context context, TencentMapOptions tencentMapOptions) {
        NetConfig arguments = NetConfig.create().setAdapterType(tencentMapOptions.getNetAdapterType()).setLogEnable(tf.f33003d).setForceHttps(tencentMapOptions.isForceHttps()).setArguments(tencentMapOptions.getNetParams());
        HashMap<String, String> map = new HashMap<>();
        map.put("apikey.map.qq.com/mkey/index.php/mkey/check", "map_nf_auth");
        map.put("apikey-cn.map.qq.com/mkey/index.php/mkey/check", "map_nf_auth");
        map.put("vectorsdk.map.qq.com/mvd_map", "map_nf_mvd");
        map.put("vectorsdk-cn.map.qq.com/mvd_map", "map_nf_mvd");
        map.put("vectorsdk.map.qq.com/fileupdate", "map_nf_mapcfg");
        map.put("vectorsdk-cn.map.qq.com/fileupdate", "map_nf_mapcfg");
        map.put("p0.map.gtimg.com/fileupdate", "map_nf_mapcfg");
        map.put("p0-cn.map.gtimg.com/fileupdate", "map_nf_mapcfg");
        map.put("vectorsdk.map.qq.com/indoormap2", "map_nf_indoor");
        map.put("vectorsdk-cn.map.qq.com/indoormap2", "map_nf_indoor");
        map.put("vectorsdk.map.qq.com/indoormap2/index", "map_nf_indoor");
        map.put("vectorsdk-cn.map.qq.com/indoormap2/index", "map_nf_indoor");
        map.put("vectorsdk.map.qq.com/indoormapx", "map_nf_indoor");
        map.put("vectorsdk-cn.map.qq.com/indoormapx", "map_nf_indoor");
        map.put("vectorsdk.map.qq.com/indoormapx/index", "map_nf_indoor");
        map.put("vectorsdk-cn.map.qq.com/indoormapx/index", "map_nf_indoor");
        map.put("tafrtt.map.qq.com/rttserverex/", "map_nf_trfc");
        map.put("tafrtt-cn.map.qq.com/rttserverex/", "map_nf_trfc");
        map.put("p0.map.gtimg.com/sateTiles/", "map_nf_sat");
        map.put("p0-cn.map.gtimg.com/sateTiles/", "map_nf_sat");
        map.put("p1.map.gtimg.com/sateTiles/", "map_nf_sat");
        map.put("p1-cn.map.gtimg.com/sateTiles/", "map_nf_sat");
        map.put("p2.map.gtimg.com/sateTiles/", "map_nf_sat");
        map.put("p2-cn.map.gtimg.com/sateTiles/", "map_nf_sat");
        map.put("p3.map.gtimg.com/sateTiles/", "map_nf_sat");
        map.put("p3-cn.map.gtimg.com/sateTiles/", "map_nf_sat");
        map.put("apikey.map.qq.com/sdkapis/v1/cos_token", "map_nf_fileup");
        map.put("apikey-cn.map.qq.com/sdkapis/v1/cos_token", "map_nf_fileup");
        map.put("overseactrl.map.qq.com", "map_nf_wdVer");
        map.put("overseactrl-cn.map.qq.com", "map_nf_wdVer");
        map.put("s0.map.gtimg.com/oversea", "map_nf_wdTile");
        map.put("s0-cn.map.gtimg.com/oversea", "map_nf_wdTile");
        map.put("s1.map.gtimg.com/oversea", "map_nf_wdTile");
        map.put("s1-cn.map.gtimg.com/oversea", "map_nf_wdTile");
        map.put("s2.map.gtimg.com/oversea", "map_nf_wdTile");
        map.put("s2-cn.map.gtimg.com/oversea", "map_nf_wdTile");
        map.put("s3.map.gtimg.com/oversea", "map_nf_wdTile");
        map.put("s3-cn.map.gtimg.com/oversea", "map_nf_wdTile");
        map.put("confinfo.map.qq.com/confinfo", "map_nf_hdVer");
        map.put("confinfo-cn.map.qq.com/confinfo", "map_nf_hdVer");
        map.put("p0.map.gtimg.com/scenic/", "map_nf_hdTile");
        map.put("p0-cn.map.gtimg.com/scenic/", "map_nf_hdTile");
        map.put("p1.map.gtimg.com/scenic/", "map_nf_hdTile");
        map.put("p1-cn.map.gtimg.com/scenic/", "map_nf_hdTile");
        map.put("p2.map.gtimg.com/scenic/", "map_nf_hdTile");
        map.put("p2-cn.map.gtimg.com/scenic/", "map_nf_hdTile");
        map.put("p3.map.gtimg.com/scenic/", "map_nf_hdTile");
        map.put("p3-cn.map.gtimg.com/scenic/", "map_nf_hdTile");
        map.put("sdkgw.map.qq.com/map/traffic/event", "map_nf_pnt");
        map.put("sdkgw-cn.map.qq.com/map/traffic/event", "map_nf_pnt");
        map.put("sdkgw.map.qq.com/map/poi/detail", "map_nf_aoi");
        map.put("sdkgw-cn.map.qq.com/map/poi/detail", "map_nf_aoi");
        map.put("mapapi.qq.com/sdk/", "map_nf_res");
        map.put("wecar.myapp.com/myapp/mapwecar", "map_nf_res");
        map.put("map.myapp.com/soso_map/", "map_nf_off");
        map.put("pr.map.qq.com/ditusdk/monitor", "map_nf_pr");
        map.put("pr-cn.map.qq.com/ditusdk/monitor", "map_nf_pr");
        map.put("pr.map.qq.com/pingd", "map_nf_pr");
        map.put("pr-cn.map.qq.com/pingd", "map_nf_pr");
        map.put("sdkgw.map.qq.com/sdk/log", "map_nf_pr");
        map.put("sdkgw-cn.map.qq.com/sdk/log", "map_nf_pr");
        map.put("s0.map.gtimg.com/customlayer/tile", "map_nf_cusLyr");
        map.put("s0-cn.map.gtimg.com/customlayer/tile", "map_nf_cusLyr");
        map.put("s1.map.gtimg.com/customlayer/tile", "map_nf_cusLyr");
        map.put("s1-cn.map.gtimg.com/customlayer/tile", "map_nf_cusLyr");
        map.put("s2.map.gtimg.com/customlayer/tile", "map_nf_cusLyr");
        map.put("s2-cn.map.gtimg.com/customlayer/tile", "map_nf_cusLyr");
        map.put("s3.map.gtimg.com/customlayer/tile", "map_nf_cusLyr");
        map.put("s3-cn.map.gtimg.com/customlayer/tile", "map_nf_cusLyr");
        map.put("datalayer.map.qq.com/console/datalayer/data", "map_nf_visLyr");
        map.put("datalayer-cn.map.qq.com/console/datalayer/data", "map_nf_visLyr");
        NetConfig netFlowRuleList = arguments.setNetFlowRuleList(map);
        HashMap<String, Map<String, String>> map2 = new HashMap<>();
        HashMap map3 = new HashMap();
        if (CustomLocationProvider.getInstance().hasLocationSource()) {
            map3.put("apikey.map.qq.com", "apikey-cn.map.qq.com");
            map3.put("s0.map.gtimg.com", "s0-cn.map.gtimg.com");
            map3.put("s1.map.gtimg.com", "s1-cn.map.gtimg.com");
            map3.put("s2.map.gtimg.com", "s2-cn.map.gtimg.com");
            map3.put("s3.map.gtimg.com", "s3-cn.map.gtimg.com");
            map3.put("overseactrl.map.qq.com", "overseactrl-cn.map.qq.com");
            map3.put("sdkgw.map.qq.com", "sdkgw-cn.map.qq.com");
            map3.put("pr.map.qq.com", "pr-cn.map.qq.com");
            map3.put("datalayer.map.qq.com", "datalayer-cn.map.qq.com");
            map3.put("vectorsdk.map.qq.com", "vectorsdk-cn.map.qq.com");
            map3.put("tafrtt.map.qq.com", "tafrtt-cn.map.qq.com");
            map3.put("p0.map.gtimg.com", "p0-cn.map.gtimg.com");
            map3.put("p1.map.gtimg.com", "p1-cn.map.gtimg.com");
            map3.put("p2.map.gtimg.com", "p2-cn.map.gtimg.com");
            map3.put("p3.map.gtimg.com", "p3-cn.map.gtimg.com");
        }
        map2.put(LocationRegion.RegionName.INLAND_WITHOUT_SAR_OF_CHINA.name(), map3);
        NetManager.init(context, netFlowRuleList.setRegionHostList(map2).setProcessor(gp.class).setProxyRuleList(f().b()));
    }

    private void a(bn bnVar, TencentMapOptions tencentMapOptions) throws Throwable {
        ch chVarA;
        Object protocolDataDesc = tencentMapOptions.getProtocolDataDesc();
        String str = bnVar.F().f30447a;
        if (this.f30590e == null) {
            this.f30590e = new ci();
        }
        if (protocolDataDesc != null) {
            int protocolFrom = tencentMapOptions.getProtocolFrom();
            if (protocolFrom == -1) {
                chVarA = a(bnVar, str, (String) protocolDataDesc);
            } else if (protocolFrom != 1) {
                chVarA = protocolFrom != 3 ? null : a(str, (String) protocolDataDesc);
            } else {
                chVarA = a(str, bnVar.getContext().getResources().openRawResource(((Integer) protocolDataDesc).intValue()));
            }
            if (chVarA != null) {
                this.f30590e = chVarA;
            }
        }
        ch chVar = this.f30590e;
        if (chVar != null) {
            chVar.f30569a = str;
        } else {
            this.f30590e = new ci();
        }
        f30589g.push(this.f30590e);
    }

    private ch a(bn bnVar, String str, String str2) throws Throwable {
        InputStream inputStreamOpen;
        InputStream inputStream = null;
        try {
            inputStreamOpen = bnVar.getContext().getResources().getAssets().open(str2);
            try {
                ch chVarA = a(str, inputStreamOpen);
                kt.a((Closeable) inputStreamOpen);
                return chVarA;
            } catch (IOException unused) {
                kt.a((Closeable) inputStreamOpen);
                return null;
            } catch (Throwable th6) {
                th = th6;
                inputStream = inputStreamOpen;
                kt.a((Closeable) inputStream);
                throw th;
            }
        } catch (IOException unused2) {
            inputStreamOpen = null;
        } catch (Throwable th7) {
            th = th7;
        }
    }

    private ch a(bn bnVar, String str, int i16) {
        return a(str, bnVar.getContext().getResources().openRawResource(i16));
    }

    private ch a(String str, InputStream inputStream) throws Throwable {
        if (inputStream != null) {
            ByteArrayOutputStream byteArrayOutputStream = null;
            try {
                byte[] bArr = new byte[1024];
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                while (true) {
                    try {
                        int i16 = inputStream.read(bArr);
                        if (-1 != i16) {
                            byteArrayOutputStream2.write(bArr, 0, i16);
                        } else {
                            ch chVarA = a(str, new String(byteArrayOutputStream2.toByteArray(), Charset.forName(rv.f32703b)));
                            kt.a(byteArrayOutputStream2);
                            kt.a((Closeable) inputStream);
                            return chVarA;
                        }
                    } catch (IOException unused) {
                        byteArrayOutputStream = byteArrayOutputStream2;
                        kt.a(byteArrayOutputStream);
                        kt.a((Closeable) inputStream);
                        return new ci();
                    } catch (Throwable th6) {
                        th = th6;
                        byteArrayOutputStream = byteArrayOutputStream2;
                        kt.a(byteArrayOutputStream);
                        kt.a((Closeable) inputStream);
                        throw th;
                    }
                }
            } catch (IOException unused2) {
            } catch (Throwable th7) {
                th = th7;
            }
        }
        return new ci();
    }

    private ch a(String str, String str2) throws IllegalAccessException, InstantiationException {
        try {
            JSONObject jSONObject = new JSONObject(str2);
            String strOptString = jSONObject.optString(cj.f30578c, "-1");
            String strOptString2 = jSONObject.optString(cj.f30579d, "_unknown");
            if (!"-1".equals(strOptString) && strOptString2.equals(str)) {
                co coVar = new co();
                coVar.f30569a = str;
                coVar.a(this);
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(cm.a_);
                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                    for (int i16 = 0; i16 < jSONArrayOptJSONArray.length(); i16++) {
                        coVar.a(jSONArrayOptJSONArray.getJSONObject(i16));
                    }
                }
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(ck.f30580e);
                if (jSONObjectOptJSONObject != null) {
                    cq cqVar = (cq) JsonUtils.parseToModel(jSONObjectOptJSONObject, cq.class, new Object[0]);
                    cs csVar = coVar.f30570b;
                    csVar.f30596a = cqVar.f30594a;
                    csVar.f30597b = cqVar.f30595b;
                }
                return coVar;
            }
        } catch (JSONException unused) {
        }
        return new ci();
    }

    public static <S extends cn> S a(Class<S> cls) {
        Stack<ch> stack = f30589g;
        if (stack.isEmpty()) {
            return (S) new ci().c(cls);
        }
        return (S) stack.peek().c(cls);
    }

    @Override // com.tencent.mapsdk.internal.cl
    public final Map<String, Class<? extends cm.a>> a() {
        HashMap map = new HashMap();
        map.put(TencentMapServiceProtocol.SERVICE_NAME_AUTHORIZATION, dk.class);
        map.put(TencentMapServiceProtocol.SERVICE_NAME_INDOOR_DATA, dm.class);
        map.put(TencentMapServiceProtocol.SERVICE_NAME_MAP_DATA, dp.class);
        map.put(TencentMapServiceProtocol.SERVICE_NAME_MAP_STYLE, dr.class);
        map.put(TencentMapServiceProtocol.SERVICE_NAME_RTT_DATA, du.class);
        map.put(TencentMapServiceProtocol.SERVICE_NAME_SATELLITE_DATA, dv.class);
        map.put(TencentMapServiceProtocol.SERVICE_NAME_SKETCH_DATA, dw.class);
        map.put(TencentMapServiceProtocol.SERVICE_NAME_OVERSEA_DATA, dt.class);
        map.put(TencentMapServiceProtocol.SERVICE_NAME_STATISTIC, dx.class);
        map.put(TencentMapServiceProtocol.SERVICE_NAME_TRAFFIC_EVENT, dy.class);
        map.put(TencentMapServiceProtocol.SERVICE_NAME_OFFLINE_MAP_DATA, ds.class);
        map.put(TencentMapServiceProtocol.SERVICE_NAME_MAP_POI_DATA, dq.class);
        map.put(TencentMapServiceProtocol.SERVICE_NAME_PROMOTE_IMAGE_DATA, cf.class);
        map.put(TencentMapServiceProtocol.SERVICE_NAME_MAP_BEHAVIOUR, Cdo.class);
        return map;
    }
}
