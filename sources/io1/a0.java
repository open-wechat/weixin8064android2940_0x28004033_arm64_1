package io1;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.service.h4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.FastList;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.b2;
import com.tencent.mm.vfs.b3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.l2;
import com.tencent.mm.vfs.q2;
import com.tencent.mm.vfs.r5;
import com.tencent.mm.vfs.z7;
import com.tencent.wcdb.support.CancellationSignal;
import gg5.t3;
import gg5.w3;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import js0.q7;
import ls0.g5;
import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes10.dex */
public final class a0 {
    public a0(kotlin.jvm.internal.i iVar) {
    }

    public static b0 a(a0 a0Var, byte[] tagSet, w wVar, CancellationSignal cancellationSignal, Set set, Set set2, Set set3, Set set4, Set set5, Set set6, Runnable runnable, long[] jArr, int i16, Object obj) {
        CancellationSignal cancellationSignal2 = (i16 & 4) != 0 ? null : cancellationSignal;
        int i17 = i16 & 8;
        ph5.r0 r0Var = ph5.r0.f327433d;
        Set forceCleanFs = i17 != 0 ? r0Var : set;
        Set forceKeepFs = (i16 & 16) != 0 ? r0Var : set2;
        Set forceCleanSelfAccountFs = (i16 & 32) != 0 ? r0Var : set3;
        Set forceKeepSelfAccountFs = (i16 & 64) != 0 ? r0Var : set4;
        Set forceCleanOtherAccountFs = (i16 & 128) != 0 ? r0Var : set5;
        Set forceKeepOtherAccountFs = (i16 & 256) != 0 ? r0Var : set6;
        Runnable runnable2 = (i16 & 512) == 0 ? runnable : null;
        long[] taggedDeletedSize = (i16 & 1024) != 0 ? new long[21] : jArr;
        a0Var.getClass();
        kotlin.jvm.internal.o.g(tagSet, "tagSet");
        kotlin.jvm.internal.o.g(forceCleanFs, "forceCleanFs");
        kotlin.jvm.internal.o.g(forceKeepFs, "forceKeepFs");
        kotlin.jvm.internal.o.g(forceCleanSelfAccountFs, "forceCleanSelfAccountFs");
        kotlin.jvm.internal.o.g(forceKeepSelfAccountFs, "forceKeepSelfAccountFs");
        kotlin.jvm.internal.o.g(forceCleanOtherAccountFs, "forceCleanOtherAccountFs");
        kotlin.jvm.internal.o.g(forceKeepOtherAccountFs, "forceKeepOtherAccountFs");
        kotlin.jvm.internal.o.g(taggedDeletedSize, "taggedDeletedSize");
        z zVar = new z(forceKeepFs, forceKeepSelfAccountFs, forceKeepOtherAccountFs, forceCleanFs, forceCleanSelfAccountFs, forceCleanOtherAccountFs, tagSet, 120000 + System.currentTimeMillis(), taggedDeletedSize, wVar);
        return new b0(zVar, true, zVar, cancellationSignal2, runnable2);
    }

    public final void b() {
        String strZ;
        String strO;
        String strO2;
        String strO3;
        List arrayList;
        String strZ2;
        String strZ3;
        String strZ4;
        List<String> listIb = ((h4) bv4.n0.c(h4.class)).ib();
        kotlin.jvm.internal.o.f(listIb, "getNotHandleWithPrefixListWhenCleanup(...)");
        b2 b2Var = b2.f199493a;
        l2.f199744q = listIb;
        q2 q2VarB = ((r5) a3.f199467a.a()).b("WxaCodePkgsCacheGlobal");
        if (q2VarB == null || (strZ = q2VarB.z("", false)) == null) {
            strZ = vj0.b.e() + "appbrand";
        }
        kotlin.jvm.internal.o.d(strZ);
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(listIb, 10));
        for (String str : listIb) {
            List listA0 = wk5.n0.a0(str, new char[]{'/'}, false, 2, 2, null);
            FastList.Tagger tagger = new FastList.Tagger();
            if (listA0.size() > 1) {
                tagger.path = strZ + "/pkg/" + ((String) listA0.get(0));
                FastList.TaggerPattern taggerPattern = new FastList.TaggerPattern();
                taggerPattern.pattern = ((String) listA0.get(1)) + "*.wxapkg";
                tagger.patterns = new FastList.TaggerPattern[]{taggerPattern};
            } else {
                tagger.path = strZ.concat("/pkg");
                FastList.TaggerPattern taggerPattern2 = new FastList.TaggerPattern();
                taggerPattern2.pattern = str.concat("*.wxapkg");
                tagger.patterns = new FastList.TaggerPattern[]{taggerPattern2};
            }
            tagger.andTag = -1;
            tagger.orTag = 0;
            arrayList2.add(tagger);
        }
        l2.f199745r = arrayList2;
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        b2 b2Var2 = b2.f199493a;
        String[] strArr = new String[3];
        if (context == null) {
            w3.c("XWebFileUtil", "getCurrentVersionDir with context, context is null");
            strO = "";
        } else {
            XWalkEnvironment.c(context);
            int iD = XWalkEnvironment.d();
            w3.f("XWebFileUtil", "getCurrentVersionDir, version:" + iD);
            strO = t3.o(context, iD);
        }
        strArr[0] = strO;
        if (context == null) {
            w3.c("XWebFileUtil", "getPredownloadVersionDir with context, context is null");
            strO2 = "";
        } else {
            XWalkEnvironment.c(context);
            int i16 = XWalkEnvironment.i();
            w3.f("XWebFileUtil", "getPredownloadVersionDir, version:" + i16);
            strO2 = t3.o(context, i16);
        }
        strArr[1] = strO2;
        if (context == null) {
            w3.c("XWebFileUtil", "getNewestVersionDir with context, context is null");
            strO3 = "";
        } else {
            XWalkEnvironment.c(context);
            int iH = XWalkEnvironment.h();
            w3.f("XWebFileUtil", "getNewestVersionDir, version:" + iH);
            strO3 = t3.o(context, iH);
        }
        strArr[2] = strO3;
        Set<String> setY0 = ph5.z.y0(strArr);
        ArrayList arrayList3 = new ArrayList(ph5.d0.q(setY0, 10));
        for (String str2 : setY0) {
            FastList.Tagger tagger2 = new FastList.Tagger();
            tagger2.path = b2.f199493a.a(str2);
            tagger2.orTag = 2;
            arrayList3.add(tagger2);
        }
        l2.f199743p = arrayList3;
        ArrayList arrayList4 = new ArrayList(ph5.d0.q(setY0, 10));
        Iterator it = setY0.iterator();
        while (it.hasNext()) {
            z7 z7VarA = z7.a((String) it.next());
            String str3 = z7VarA.f199965f;
            if (str3 != null) {
                String strK = e8.k(str3, false, false);
                if (!z7VarA.f199965f.equals(strK)) {
                    z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            String strSubstring = z7VarA.f199965f;
            int iLastIndexOf = strSubstring.lastIndexOf("/");
            if (iLastIndexOf >= 0) {
                strSubstring = strSubstring.substring(iLastIndexOf + 1);
            }
            arrayList4.add(strSubstring);
        }
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        Iterator it5 = arrayList4.iterator();
        while (it5.hasNext()) {
            Object next = it5.next();
            String str4 = (String) next;
            kotlin.jvm.internal.o.d(str4);
            if (wk5.i0.w(str4, "app_xwalk", false)) {
                arrayList5.add(next);
            } else {
                arrayList6.add(next);
            }
        }
        l2.f199741n = arrayList5;
        l2.f199742o = arrayList6;
        oy1.e eVar = (oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class));
        boolean zB = kotlin.jvm.internal.o.b("1", eVar.Ia("clicfg_clean_include_snsdb", "1"));
        b2 b2Var3 = b2.f199493a;
        List listC = ph5.p0.f327427d;
        if (zB) {
            Map mapC = a3.f199467a.c();
            arrayList = new ArrayList();
            FastList.Tagger tagger3 = new FastList.Tagger();
            tagger3.orTag = 0;
            tagger3.depth = 1;
            FastList.TaggerPattern taggerPattern3 = new FastList.TaggerPattern();
            taggerPattern3.pattern = "SnsMicroMsg.db*";
            taggerPattern3.orTag = 6;
            tagger3.patterns = new FastList.TaggerPattern[]{taggerPattern3};
            oh5.l lVar = new oh5.l("${data}/MicroMsg/${account}", tagger3);
            FastList.Tagger tagger4 = new FastList.Tagger();
            tagger4.orTag = 0;
            tagger4.depth = 1;
            FastList.TaggerPattern taggerPattern4 = new FastList.TaggerPattern();
            taggerPattern4.pattern = "SnsMicroMsg.db*";
            taggerPattern4.orTag = 6;
            tagger4.patterns = new FastList.TaggerPattern[]{taggerPattern4};
            List listI = ph5.c0.i(lVar, new oh5.l("${data}/MicroMsg/${accountAllOther}", tagger4));
            kotlin.jvm.internal.o.d(mapC);
            b2Var3.d(arrayList, listI, mapC);
        } else {
            arrayList = listC;
        }
        l2.f199748u = arrayList;
        if (zB) {
            l2.f199733f.add("SnsMicroMsg");
        } else {
            l2.f199733f.remove("SnsMicroMsg");
        }
        m2.j("MicroMsg.CleanWxTask", "Clean SnsDB: " + zB, null);
        boolean zB2 = kotlin.jvm.internal.o.b("1", eVar.Ia("clicfg_clean_include_image", "0"));
        if (!zB2) {
            q2 q2VarB2 = ((r5) a3.f199467a.a()).b("image");
            if (q2VarB2 == null || (strZ4 = q2VarB2.z("", false)) == null) {
                strZ4 = rg0.j1.u().e() + "image";
            }
            kotlin.jvm.internal.o.d(strZ4);
            FastList.Tagger tagger5 = new FastList.Tagger();
            tagger5.path = strZ4;
            tagger5.orTag = 0;
            listC = ph5.b0.c(tagger5);
        }
        l2.f199749v = listC;
        if (zB2) {
            l2.f199728a.remove("image");
        } else {
            l2.f199728a.put("image", 65536);
        }
        m2.j("MicroMsg.CleanWxTask", "Clean Image: " + zB2, null);
        b3 b3Var = a3.f199467a;
        q2 q2VarB3 = ((r5) b3Var.a()).b("c2c_origin_image");
        if (q2VarB3 == null || (strZ2 = q2VarB3.z("", false)) == null) {
            strZ2 = rg0.j1.u().h() + "c2c_temp/origin/image";
        }
        kotlin.jvm.internal.o.d(strZ2);
        q2 q2VarB4 = ((r5) b3Var.a()).b("c2c_origin_video");
        if (q2VarB4 == null || (strZ3 = q2VarB4.z("", false)) == null) {
            strZ3 = rg0.j1.u().h() + "c2c_temp/origin/video";
        }
        kotlin.jvm.internal.o.d(strZ3);
        FastList.Tagger tagger6 = new FastList.Tagger();
        tagger6.path = strZ2;
        tagger6.orTag = 26;
        FastList.Tagger tagger7 = new FastList.Tagger();
        tagger7.path = strZ3;
        tagger7.orTag = 26;
        ph5.c0.i(tagger6, tagger7);
        HashMap map = l2.f199728a;
        map.remove("c2c_origin_image");
        map.remove("c2c_origin_video");
        ((q7) ((zj0.n0) bv4.n0.c(zj0.n0.class))).getClass();
        l2.f199750w = g5.f299614a.t();
    }
}
