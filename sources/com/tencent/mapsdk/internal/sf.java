package com.tencent.mapsdk.internal;

import android.text.TextUtils;
import com.tencent.map.sdk.utilities.visualization.BaseOverlayProvider;
import com.tencent.map.sdk.utilities.visualization.glmodel.GLModelOverlayProvider;
import com.tencent.map.tools.json.JsonUtils;
import com.tencent.map.tools.net.NetManager;
import com.tencent.map.tools.net.NetResponse;
import com.tencent.mapsdk.core.utils.log.LogUtil;
import com.tencent.mapsdk.internal.el;
import com.tencent.mapsdk.internal.em;
import com.tencent.tencentmap.mapsdk.maps.model.LatLng;
import java.io.File;
import java.io.FileInputStream;
import java.util.List;

/* loaded from: classes11.dex */
public final class sf implements se {
    @Override // com.tencent.mapsdk.internal.se
    public final el a(byte[] bArr) {
        return (el) JsonUtils.parseToModel(new String(bArr), em.class, new Object[0]);
    }

    @Override // com.tencent.mapsdk.internal.se
    public final el a(el elVar, String str) throws Throwable {
        boolean z16 = elVar instanceof em;
        el elVar2 = elVar;
        if (z16) {
            em emVar = (em) elVar;
            el.a.C0029a.c cVar = (el.a.C0029a.c) emVar.f30766a.f30732c.f30734b.get(0);
            String str2 = str + "/model/";
            LogUtil.b(kx.f31662y, "# 2\u6b21\u5904\u7406\u6570\u636e\u7f13\u5b58\u6839\u76ee\u5f55: [" + str2 + "]");
            String str3 = str2 + cVar.f30745i;
            File file = new File(str3, cVar.f30744h);
            LogUtil.b(kx.f31662y, "# 2\u6b21\u5904\u7406\u6570\u636e\u7f13\u5b58\u76ee\u6807\u6587\u4ef6: [" + file.getAbsolutePath() + "]");
            if (file.exists()) {
                LogUtil.b(kx.f31662y, "2\u6b21\u5904\u7406\u6570\u636e\u5df2\u5b58\u5728\u7f13\u5b58\u4e2d");
                ((el.a.C0029a.c) emVar.f30766a.f30732c.f30734b.get(0)).f30736b = file.getAbsolutePath();
                elVar2 = emVar;
            } else {
                if (!TextUtils.isEmpty(cVar.f30740d) && !cVar.f30740d.equals("null")) {
                    cVar.f30739c = cVar.f30740d;
                }
                if (!TextUtils.isEmpty(cVar.f30741e) && !cVar.f30741e.equals("null")) {
                    cVar.f30739c = cVar.f30741e;
                }
                LogUtil.b(kx.f31662y, "2\u6b21\u5904\u7406\u6570\u636e\u8bf7\u6c42url: [" + cVar.f30739c + "]");
                NetResponse netResponseDoGet = NetManager.getInstance().builder().url(cVar.f30739c).doGet();
                if (netResponseDoGet.available()) {
                    ks.f(new File(str2));
                    byte[] bArr = netResponseDoGet.data;
                    File file2 = new File(str2, cVar.f30743g + ".tmp");
                    ks.a(file2, bArr);
                    try {
                        kv.a(new FileInputStream(file2), new File(str3));
                    } catch (Exception unused) {
                    }
                    ks.b(file2);
                    StringBuilder sb6 = new StringBuilder("# 2\u6b21\u4e0b\u8f7d\u5904\u7406\u6570\u636e\u5927\u5c0f: {");
                    sb6.append(cVar.f30743g);
                    sb6.append("} [");
                    byte[] bArr2 = netResponseDoGet.data;
                    sb6.append(bArr2 != null ? bArr2.length : 0);
                    sb6.append("]");
                    LogUtil.b(kx.f31662y, sb6.toString());
                    ((el.a.C0029a.c) emVar.f30766a.f30732c.f30734b.get(0)).f30736b = file.getAbsolutePath();
                    elVar2 = emVar;
                } else {
                    LogUtil.b(kx.f31662y, "2\u6b21\u5904\u7406\u6570\u636e\u8bf7\u6c42\u5931\u8d25");
                    ((el.a.C0029a.c) emVar.f30766a.f30732c.f30734b.get(0)).f30736b = "";
                    elVar2 = emVar;
                }
            }
        }
        return elVar2;
    }

    @Override // com.tencent.mapsdk.internal.se
    public final BaseOverlayProvider a(el elVar) {
        if (!(elVar instanceof em) || !elVar.c()) {
            return null;
        }
        em emVar = (em) elVar;
        el.a.C0029a.c cVar = (el.a.C0029a.c) emVar.f30766a.f30732c.f30734b.get(0);
        if (TextUtils.isEmpty(cVar.f30736b)) {
            return null;
        }
        LatLng latLng = emVar.f30766a.f30767a.f30768a.f30770a.f30779a.f30771a;
        GLModelOverlayProvider gLModelOverlayProvider = new GLModelOverlayProvider(cVar.f30736b, new LatLng(latLng.latitude, latLng.longitude, latLng.altitude));
        List<Double> list = emVar.f30766a.f30767a.f30768a.f30770a.f30779a.f30772b;
        if (list != null && list.size() == 3) {
            gLModelOverlayProvider.rotationX(list.get(0).floatValue() + 90.0f).rotationY(list.get(1).floatValue()).rotationZ(list.get(2).floatValue());
        }
        gLModelOverlayProvider.latLngBounds(emVar.f30766a.f30767a.f30768a.f30770a.f30779a.f30776f);
        if (emVar.f30766a.f30767a.f30768a.f30770a.f30779a.f30774d) {
            gLModelOverlayProvider.coordType(GLModelOverlayProvider.CoordType.GeoGraphicType);
            gLModelOverlayProvider.scale(emVar.f30766a.f30767a.f30768a.f30770a.f30779a.f30773c);
        } else {
            gLModelOverlayProvider.coordType(GLModelOverlayProvider.CoordType.PixelType);
            List<Integer> list2 = emVar.f30766a.f30767a.f30768a.f30770a.f30779a.f30775e;
            if (list2 != null && list2.size() == 2) {
                gLModelOverlayProvider.pixelBounds(list2.get(0).intValue(), list2.get(1).intValue());
            }
        }
        int i16 = emVar.f30766a.f30767a.f30768a.f30770a.f30779a.f30777g.f30765a;
        if (i16 == 0) {
            gLModelOverlayProvider.animateType(GLModelOverlayProvider.AnimationType.None);
        } else if (i16 == 1) {
            gLModelOverlayProvider.animateType(GLModelOverlayProvider.AnimationType.FlattenRise);
        }
        gLModelOverlayProvider.setExposure((float) emVar.f30766a.f30767a.f30768a.f30770a.f30779a.f30778h);
        em.a.C0032a.C0033a c0033a = emVar.f30766a.f30767a.f30769b;
        gLModelOverlayProvider.zoomRange(c0033a.f30758k, c0033a.f30757j);
        gLModelOverlayProvider.zIndex(emVar.f30766a.f30767a.f30769b.f30754g);
        gLModelOverlayProvider.displayLevel(emVar.f30766a.f30767a.f30769b.f30753f);
        gLModelOverlayProvider.opacity((float) emVar.f30766a.f30767a.f30769b.f30756i);
        gLModelOverlayProvider.visibility(!emVar.f30766a.f30767a.f30769b.f30755h);
        return gLModelOverlayProvider;
    }
}
