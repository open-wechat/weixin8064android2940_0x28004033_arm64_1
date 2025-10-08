package com.tencent.mapsdk.internal;

import android.content.Context;
import android.net.Uri;
import com.tencent.kinda.framework.widget.tools.ResourcesUtils;
import com.tencent.map.tools.net.NetManager;
import com.tencent.map.tools.net.NetResponse;
import com.tencent.map.tools.net.NetUtil;
import com.tencent.map.tools.net.exception.NetErrorException;
import com.tencent.map.tools.net.exception.NetUnavailableException;
import com.tencent.mapsdk.core.utils.log.LogUtil;
import com.tencent.mapsdk.vector.VectorMap;

/* loaded from: classes11.dex */
public final class tt extends lu {

    /* renamed from: a, reason: collision with root package name */
    private Context f33657a;

    /* renamed from: c, reason: collision with root package name */
    private String f33659c;

    /* renamed from: e, reason: collision with root package name */
    private String f33661e;

    /* renamed from: f, reason: collision with root package name */
    private String f33662f;

    /* renamed from: g, reason: collision with root package name */
    private VectorMap f33663g;

    /* renamed from: h, reason: collision with root package name */
    private hg f33664h;

    /* renamed from: b, reason: collision with root package name */
    private lz f33658b = new lz();

    /* renamed from: d, reason: collision with root package name */
    private String f33660d = "";

    public tt(tz tzVar) {
        this.f33659c = "UNKNOW";
        Context contextI = tzVar.I();
        this.f33657a = contextI;
        this.f33659c = contextI.getClass().getSimpleName();
        this.f33657a = this.f33657a.getApplicationContext();
        this.f33663g = (VectorMap) tzVar.e_;
        this.f33664h = tzVar.f33689as.f30440e;
    }

    private String a(String str) {
        ne neVar;
        dp dpVar = (dp) cp.a(dp.class);
        dm dmVar = (dm) cp.a(dm.class);
        String indoorMapUrl = ((da) dpVar.i()).getIndoorMapUrl();
        String indoorMapUrl2 = ((cy) dmVar.i()).getIndoorMapUrl();
        Uri uri = Uri.parse(str);
        Uri uri2 = Uri.parse(indoorMapUrl);
        Uri uri3 = Uri.parse(indoorMapUrl2);
        String strC = hr.c(uri.getAuthority());
        String strC2 = hr.c(uri.getPath());
        String strC3 = hr.c(uri2.getPath());
        String strC4 = hr.c(uri3.getPath());
        if (strC.equals(uri2.getAuthority()) && (strC2.startsWith(strC3) || strC2.startsWith(strC4))) {
            str = uri3.buildUpon().scheme(dmVar.f30640b ? "https" : uri.getScheme()).encodedPath(strC2.replace(strC3, strC4)).encodedQuery(uri.getQuery()).appendQueryParameter("type", "1").toString();
        }
        dw dwVar = (dw) cp.a(dw.class);
        if (dwVar == null || str.endsWith(ResourcesUtils.JPG) || str.startsWith(dwVar.j())) {
            return str;
        }
        VectorMap vectorMap = this.f33663g;
        if (vectorMap != null && (neVar = vectorMap.f33928o) != null) {
            neVar.F();
            this.f33661e = this.f33663g.f33928o.F().f30449c;
            this.f33662f = this.f33663g.f33928o.F().f30450d;
        }
        return str + this.f33660d + hn.a(this.f33659c, this.f33661e, this.f33662f);
    }

    @Override // com.tencent.mapsdk.internal.lu
    public final byte[] f(String str) {
        ne neVar;
        LogUtil.b(kx.B, "download url : ".concat(String.valueOf(str)));
        if (this.f33657a == null || hr.a(str) || !this.f33658b.a(str)) {
            return null;
        }
        if (this.f33663g != null && hr.a(this.f33660d) && !hr.a(this.f33663g.z())) {
            this.f33660d = "&eng_ver=" + this.f33663g.z();
        }
        dp dpVar = (dp) cp.a(dp.class);
        dm dmVar = (dm) cp.a(dm.class);
        String indoorMapUrl = ((da) dpVar.i()).getIndoorMapUrl();
        String indoorMapUrl2 = ((cy) dmVar.i()).getIndoorMapUrl();
        Uri uri = Uri.parse(str);
        Uri uri2 = Uri.parse(indoorMapUrl);
        Uri uri3 = Uri.parse(indoorMapUrl2);
        String strC = hr.c(uri.getAuthority());
        String strC2 = hr.c(uri.getPath());
        String strC3 = hr.c(uri2.getPath());
        String strC4 = hr.c(uri3.getPath());
        if (strC.equals(uri2.getAuthority()) && (strC2.startsWith(strC3) || strC2.startsWith(strC4))) {
            str = uri3.buildUpon().scheme(dmVar.f30640b ? "https" : uri.getScheme()).encodedPath(strC2.replace(strC3, strC4)).encodedQuery(uri.getQuery()).appendQueryParameter("type", "1").toString();
        }
        dw dwVar = (dw) cp.a(dw.class);
        if (dwVar != null && !str.endsWith(ResourcesUtils.JPG) && !str.startsWith(dwVar.j())) {
            VectorMap vectorMap = this.f33663g;
            if (vectorMap != null && (neVar = vectorMap.f33928o) != null) {
                neVar.F();
                this.f33661e = this.f33663g.f33928o.F().f30449c;
                this.f33662f = this.f33663g.f33928o.F().f30450d;
            }
            str = str + this.f33660d + hn.a(this.f33659c, this.f33661e, this.f33662f);
        }
        LogUtil.b(kx.B, "rectify url : ".concat(String.valueOf(str)));
        try {
            NetResponse netResponseDoGet = NetManager.getInstance().builder().url(str).userAgent(NetUtil.STR_UserAgent).doGet();
            if (netResponseDoGet == null) {
                return null;
            }
            if (!str.contains("qt=rtt")) {
                this.f33658b.b(str);
            }
            return netResponseDoGet.data;
        } catch (Exception e16) {
            if (str.contains("/mvd_map")) {
                this.f33664h.a().a(System.currentTimeMillis(), str.substring(str.indexOf(63) + 1), e16 instanceof NetUnavailableException ? ((NetUnavailableException) e16).errorCode : e16 instanceof NetErrorException ? ((NetErrorException) e16).statusCode : -1);
            }
            return null;
        }
    }
}
