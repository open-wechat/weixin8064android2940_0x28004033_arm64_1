package hb1;

import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.plugin.appbrand.appcache.AbsReader;
import com.tencent.mm.plugin.appbrand.appcache.AssetReader;
import com.tencent.mm.plugin.appbrand.appcache.WxaCommLibRuntimeReader$PkgReader;
import com.tencent.mm.plugin.appbrand.appcache.WxaPkgWrappingInfo;
import com.tencent.mm.plugin.appbrand.appcache.h7;
import com.tencent.mm.plugin.appbrand.appcache.t7;
import com.tencent.mm.plugin.appbrand.appcache.w8;
import com.tencent.mm.plugin.appbrand.appcache.y6;
import com.tencent.mm.plugin.appbrand.appcache.z9;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import ht4.i0;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.internal.h0;

/* loaded from: classes8.dex */
public final class g {

    /* renamed from: a */
    public static final g f260427a = new g();

    public static final void a(String str, int i16) {
        c cVar;
        if ((str == null || str.length() == 0) || (cVar = (c) h9.Ma(c.class)) == null) {
            return;
        }
        try {
            h0 h0Var = new h0();
            h0Var.f292782d = "  appId=? ";
            if (i16 == 1) {
                h0Var.f292782d = ((String) h0Var.f292782d) + " and appVersionId = TEST";
            } else if (i16 == 2) {
                h0Var.f292782d = ((String) h0Var.f292782d) + " and appVersionId = DEMO";
            }
            LinkedList linkedList = new LinkedList();
            i0 i0Var = cVar.f260421e;
            d dVar = new d(h0Var, str, linkedList);
            long jB = i0Var.b(Thread.currentThread().getId());
            dVar.invoke(i0Var);
            i0Var.h(jB);
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                w6.h((String) it.next());
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.AppBrand.WebRenderingCacheCleanupLogic", "clearCache with appId[" + str + "] versionType[" + i16 + "], e=" + e16, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:291:0x01ec  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void b() throws java.lang.IllegalAccessException, java.io.IOException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 675
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: hb1.g.b():void");
    }

    public final String c(boolean z16) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        h7 h7Var = h7.f71173a;
        boolean z17 = h7.f71175c;
        g gVar = f260427a;
        if (z17) {
            w8 w8VarC = y6.f71673a.c(z16);
            if (w8VarC != null) {
                return ((AbsReader) gVar.d(t7.c(w8VarC))).c1();
            }
        } else {
            z9 z9VarGa = h9.ga();
            if (z9VarGa != null) {
                w8 w8VarB = t7.b(z9VarGa, z16 ? 0 : 999);
                if (w8VarB != null) {
                    return ((AbsReader) gVar.d(t7.c(w8VarB))).c1();
                }
            }
        }
        if (z16) {
            return AssetReader.f71010m.c1();
        }
        return null;
    }

    public final ICommLibReader d(WxaPkgWrappingInfo wxaPkgWrappingInfo) {
        if (!wxaPkgWrappingInfo.f71038f) {
            String str = wxaPkgWrappingInfo.pkgPath;
            if (!(str == null || str.length() == 0)) {
                return new WxaCommLibRuntimeReader$PkgReader(wxaPkgWrappingInfo);
            }
        }
        AssetReader assetReader = AssetReader.f71010m;
        kotlin.jvm.internal.o.d(assetReader);
        return assetReader;
    }
}
