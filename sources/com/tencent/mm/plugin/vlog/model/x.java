package com.tencent.mm.plugin.vlog.model;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Pair;
import android.util.Size;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.xeffect.effect.EffectManager;
import com.tencent.mm.xeffect.effect.VLogEffectJNI;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import wq4.c40;
import wq4.d40;
import wq4.e40;
import wq4.f16;
import wq4.fd;
import wq4.gr4;
import wq4.h84;
import wq4.im6;
import wq4.l74;
import wq4.lc6;
import wq4.ne0;
import wq4.t95;
import wq4.wa6;
import wq4.we0;
import wq4.xe0;
import wq4.y60;

/* loaded from: classes13.dex */
public abstract class x {

    /* renamed from: a */
    public static final List f165708a = new ArrayList();

    public static final c40 a(h1 composition, d40 outputConfig) {
        kotlin.jvm.internal.o.g(composition, "composition");
        kotlin.jvm.internal.o.g(outputConfig, "outputConfig");
        c40 c40Var = new c40();
        long j16 = 1000;
        c40Var.f396127e = composition.i().getStartUs() / j16;
        c40Var.f396128f = composition.i().getEndUs() / j16;
        LinkedList linkedList = c40Var.f396126d;
        ArrayList arrayList = composition.f165526c;
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            i1 track = (i1) it.next();
            wa6 wa6Var = new wa6();
            kotlin.jvm.internal.o.g(track, "track");
            wa6Var.f413244d = track.f165545a;
            wa6Var.f413245e = track.f165546b;
            l65.j jVar = track.f165556l;
            wa6Var.f413246f = jVar.f296189d;
            wa6Var.f413247g = jVar.f296190e;
            wa6Var.f413248h = jVar.f296191f;
            wa6Var.f413249i = jVar.f296192g;
            wa6Var.f413250m = jVar.f296195j;
            wa6Var.f413251n = track.f165550f;
            wa6Var.f413252o = track.f165551g;
            wa6Var.f413253p = track.f165552h;
            wa6Var.f413254q = jVar.f296194i;
            y60 y60Var = new y60();
            wa6Var.f413255r = y60Var;
            y60Var.f414945d = new h84();
            y60Var.f414948g = new t95();
            y60Var.f414946e = new t95();
            y60Var.f414947f = new t95();
            y60Var.f414949h = new t95();
            y yVar = track.f165553i;
            Matrix matrix = yVar.f165712a;
            h84 matrix2 = y60Var.f414945d;
            kotlin.jvm.internal.o.f(matrix2, "matrix");
            kotlin.jvm.internal.o.g(matrix, "matrix");
            float[] fArr = new float[9];
            matrix.getValues(fArr);
            LinkedList linkedList2 = matrix2.f400612d;
            linkedList2.clear();
            for (int i16 = 0; i16 < 9; i16++) {
                linkedList2.add(Float.valueOf(fArr[i16]));
            }
            t95 contentRect = y60Var.f414948g;
            kotlin.jvm.internal.o.f(contentRect, "contentRect");
            g(yVar.f165715d, contentRect);
            t95 cropRect = y60Var.f414946e;
            kotlin.jvm.internal.o.f(cropRect, "cropRect");
            g(yVar.f165713b, cropRect);
            t95 viewRect = y60Var.f414947f;
            kotlin.jvm.internal.o.f(viewRect, "viewRect");
            g(yVar.f165714c, viewRect);
            Rect rect = jVar.f296200o;
            t95 trackCropRect = y60Var.f414949h;
            kotlin.jvm.internal.o.f(trackCropRect, "trackCropRect");
            g(rect, trackCropRect);
            lc6 lc6Var = new lc6();
            wa6Var.f413257t = lc6Var;
            l65.o transition = jVar.f296202q;
            kotlin.jvm.internal.o.g(transition, "transition");
            lc6Var.f403966d = transition.f296216a;
            lc6Var.f403968f = transition.f296218c;
            wa6Var.f413256s = track.f165547c;
            arrayList2.add(wa6Var);
        }
        linkedList.addAll(arrayList2);
        c40Var.f396129g = composition.f165529f;
        c40Var.f396132m = true;
        c40Var.f396131i = outputConfig;
        c40Var.f396130h = composition.f165531h;
        c40Var.f396136q = composition.f165532i;
        c40Var.f396137r = new LinkedList();
        for (Map.Entry entry : kb4.g.f288279h.entrySet()) {
            e40 e40Var = new e40();
            e40Var.f397894d = (String) entry.getKey();
            Object first = ((Pair) entry.getValue()).first;
            kotlin.jvm.internal.o.f(first, "first");
            e40Var.f397895e = ((Number) first).intValue();
            Object second = ((Pair) entry.getValue()).second;
            kotlin.jvm.internal.o.f(second, "second");
            e40Var.f397896f = ((Number) second).longValue();
            c40Var.f396137r.add(e40Var);
        }
        return c40Var;
    }

    public static final String b(String str) {
        kotlin.jvm.internal.o.g(str, "<this>");
        int i16 = -1;
        int length = str.length() - 1;
        if (length >= 0) {
            while (true) {
                int i17 = length - 1;
                if (str.charAt(length) == '/') {
                    i16 = length;
                    break;
                }
                if (i17 < 0) {
                    break;
                }
                length = i17;
            }
        }
        String strSubstring = str.substring(i16 + 1);
        kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static final i1 c(h1 h1Var, long j16) {
        Object next;
        kotlin.jvm.internal.o.g(h1Var, "<this>");
        Iterator it = h1Var.f165526c.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            l65.j jVar = ((i1) next).f165556l;
            if (jVar.f296189d <= j16 && jVar.f296190e > j16) {
                break;
            }
        }
        return (i1) next;
    }

    public static final h1 d(c40 proto, EffectManager effectMgr) {
        int iWidth;
        int iHeight;
        String str;
        ra5.y yVarI;
        ra5.y yVarI2;
        String str2;
        ra5.y yVarI3;
        ra5.y yVarJ;
        int i16;
        ra5.y yVarI4;
        kotlin.jvm.internal.o.g(proto, "proto");
        kotlin.jvm.internal.o.g(effectMgr, "effectMgr");
        LinkedList linkedList = new LinkedList();
        LinkedList tracks = proto.f396126d;
        kotlin.jvm.internal.o.f(tracks, "tracks");
        ArrayList arrayList = new ArrayList(ph5.d0.q(tracks, 10));
        Iterator it = tracks.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            wa6 wa6Var = (wa6) it.next();
            String path = wa6Var.f413244d;
            kotlin.jvm.internal.o.f(path, "path");
            i1 i1Var = new i1(path, wa6Var.f413245e, 0);
            i1Var.f165556l.c(wa6Var.f413246f);
            i1Var.a(wa6Var.f413247g);
            i1Var.d(wa6Var.f413248h);
            i1Var.c(wa6Var.f413249i);
            i1Var.f165550f = wa6Var.f413251n;
            i1Var.f165551g = wa6Var.f413252o;
            i1Var.f165552h = wa6Var.f413253p;
            i1Var.f165556l.f(wa6Var.f413254q);
            t95 t95Var = wa6Var.f413255r.f414946e;
            l65.j jVar = i1Var.f165556l;
            f(t95Var, jVar.f296199n);
            f(wa6Var.f413255r.f414949h, jVar.f296200o);
            lc6 lc6Var = wa6Var.f413257t;
            if (lc6Var != null) {
                l65.o transition = jVar.f296202q;
                kotlin.jvm.internal.o.g(transition, "transition");
                String path2 = lc6Var.f403966d;
                kotlin.jvm.internal.o.f(path2, "path");
                transition.f296216a = path2;
                transition.f296218c = lc6Var.f403968f;
            }
            arrayList.add(i1Var);
        }
        linkedList.addAll(arrayList);
        h1 h1Var = new h1(linkedList);
        d40 d40Var = proto.f396131i;
        if (d40Var.f397072y != null) {
            Rect rect = new Rect();
            f(proto.f396131i.f397072y, rect);
            iWidth = rect.width();
            iHeight = rect.height();
        } else {
            iWidth = d40Var.f397055e;
            iHeight = d40Var.f397056f;
        }
        h1Var.e().m(iWidth, iHeight);
        h1Var.s(proto.f396127e, proto.f396128f);
        boolean z16 = true;
        String str3 = "musicPath";
        if (!x8.K0(proto.f396130h)) {
            String musicPath = proto.f396130h;
            kotlin.jvm.internal.o.f(musicPath, "musicPath");
            h1Var.a(musicPath, true);
        }
        h1Var.d(proto.f396129g);
        if (proto.f396131i.f397057g != null) {
            Rect rect2 = new Rect();
            f(proto.f396131i.f397057g, rect2);
            h1Var.t(rect2);
        } else {
            Rect rect3 = new Rect();
            d40 d40Var2 = proto.f396131i;
            gr4 gr4Var = d40Var2.f397073z;
            if (gr4Var != null) {
                f(gr4Var.f400228d, rect3);
            } else {
                f(d40Var2.A.f400228d, rect3);
            }
            h1Var.t(rect3);
        }
        Iterator it5 = h1Var.f165526c.iterator();
        while (true) {
            str = "getAssets(...)";
            if (!it5.hasNext()) {
                break;
            }
            i1 i1Var2 = (i1) it5.next();
            if (i1Var2.f165556l.f296202q.a()) {
                boolean zX = wk5.i0.x(i1Var2.f165556l.f296202q.f296216a, "assets://", false, 2, null);
                ra5.k kVar = ra5.k.PAGTransitionEffect;
                if (zX) {
                    AssetManager assets = a3.f181960a.getAssets();
                    kotlin.jvm.internal.o.f(assets, "getAssets(...)");
                    yVarI4 = effectMgr.h(kVar, assets, i1Var2.f165556l.f296202q.f296216a);
                } else {
                    yVarI4 = effectMgr.i(kVar, i1Var2.f165556l.f296202q.f296216a);
                }
                i1Var2.f165556l.f296202q.f296217b = yVarI4;
                effectMgr.c(yVarI4);
            }
        }
        h1Var.q(effectMgr);
        LinkedList stickerEffectList = proto.f396140u;
        kotlin.jvm.internal.o.f(stickerEffectList, "stickerEffectList");
        Iterator it6 = ((ArrayList) ph5.n0.r0(stickerEffectList, f165708a)).iterator();
        while (it6.hasNext()) {
            f16 f16Var = (f16) it6.next();
            String str4 = f16Var.f398698e;
            boolean z17 = (str4 == null || str4.length() == 0) ? z16 : false;
            ra5.k kVar2 = ra5.k.StickerEffect;
            if (z17) {
                com.tencent.mm.protobuf.g gVar = f16Var.f398699f;
                if (gVar != null) {
                    byte[] bArr = gVar.f181696a;
                    kotlin.jvm.internal.o.f(bArr, "getBytes(...)");
                    yVarJ = effectMgr.j(kVar2, bArr);
                } else {
                    yVarJ = null;
                }
            } else {
                String path3 = f16Var.f398698e;
                kotlin.jvm.internal.o.f(path3, "path");
                yVarJ = effectMgr.i(kVar2, path3);
            }
            ra5.w wVar = yVarJ instanceof ra5.w ? (ra5.w) yVarJ : null;
            if (wVar != null) {
                xe0 xe0Var = f16Var.f398702i;
                we0 we0Var = f16Var.f398703m;
                String str5 = str3;
                String str6 = str;
                wVar.b(xe0Var.f414237d, xe0Var.f414238e);
                ra5.f fVar = new ra5.f(we0Var.f413303d, we0Var.f413304e, we0Var.f413305f, we0Var.f413306g);
                ra5.q qVar = wVar.f343882d;
                qVar.getClass();
                VLogEffectJNI vLogEffectJNI = VLogEffectJNI.INSTANCE;
                vLogEffectJNI.setEffectLayout$renderlib_release(qVar.f343878a.f343886c, fVar);
                int i17 = f16Var.f398700g;
                if (i17 != 0 && (i16 = f16Var.f398701h) != 0) {
                    vLogEffectJNI.setStickerSize$renderlib_release(wVar.f343886c, i17, i16);
                }
                effectMgr.c(wVar);
                str3 = str5;
                str = str6;
                z16 = true;
            }
        }
        String str7 = str3;
        String str8 = str;
        LinkedList baseItemData = proto.f396133n.f395297e;
        kotlin.jvm.internal.o.f(baseItemData, "baseItemData");
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : baseItemData) {
            int i18 = ((fd) obj).f398978d;
            kj3.e eVar = kj3.e.f290623e;
            if (i18 == 8) {
                arrayList2.add(obj);
            }
        }
        Iterator it7 = arrayList2.iterator();
        while (it7.hasNext()) {
            fd fdVar = (fd) it7.next();
            kotlin.jvm.internal.o.d(fdVar);
            kj3.y yVar = new kj3.y(fdVar);
            String str9 = yVar.f290692g;
            boolean zX2 = wk5.i0.x(str9, "assets://", false, 2, null);
            ra5.k kVar3 = ra5.k.PAGTextEffect;
            if (zX2) {
                AssetManager assets2 = a3.f181960a.getAssets();
                str2 = str8;
                kotlin.jvm.internal.o.f(assets2, str2);
                yVarI3 = effectMgr.h(kVar3, assets2, str9);
            } else {
                str2 = str8;
                yVarI3 = effectMgr.i(kVar3, str9);
            }
            effectMgr.c(yVarI3);
            Size size = new Size(0, 0);
            yVar.f290695j = size.getWidth();
            yVar.f290696k = size.getHeight();
            Rect rect4 = new Rect();
            f(proto.f396133n.f395296d, rect4);
            yVar.f290700o.set(rect4);
            yVar.q(yVar.f290590f);
            yVar.f290693h = yVarI3 != null ? yVarI3.f343884a : 0L;
            str8 = str2;
        }
        String str10 = str8;
        LinkedList<l74> magicInfoList = proto.f396134o;
        kotlin.jvm.internal.o.f(magicInfoList, "magicInfoList");
        for (l74 l74Var : magicInfoList) {
            String path4 = l74Var.f403817d;
            kotlin.jvm.internal.o.f(path4, "path");
            boolean zW = wk5.i0.w(path4, "assets://", false);
            ra5.k kVar4 = ra5.k.PAGGlobalAnimateEffect;
            if (zW) {
                AssetManager assets3 = a3.f181960a.getAssets();
                kotlin.jvm.internal.o.f(assets3, str10);
                String path5 = l74Var.f403817d;
                kotlin.jvm.internal.o.f(path5, "path");
                yVarI2 = effectMgr.h(kVar4, assets3, path5);
            } else {
                String path6 = l74Var.f403817d;
                kotlin.jvm.internal.o.f(path6, "path");
                yVarI2 = effectMgr.i(kVar4, path6);
            }
            if (yVarI2 != null) {
                yVarI2.b(l74Var.f403818e, l74Var.f403819f);
            }
            effectMgr.c(yVarI2);
        }
        im6 im6Var = proto.f396135p;
        if (im6Var != null) {
            String templatePath = im6Var.f401724d;
            kotlin.jvm.internal.o.f(templatePath, "templatePath");
            boolean zW2 = wk5.i0.w(templatePath, "assets://", false);
            ra5.k kVar5 = ra5.k.PAGVideoTemplateEffect;
            if (zW2) {
                AssetManager assets4 = a3.f181960a.getAssets();
                kotlin.jvm.internal.o.f(assets4, str10);
                String templatePath2 = proto.f396135p.f401724d;
                kotlin.jvm.internal.o.f(templatePath2, "templatePath");
                yVarI = effectMgr.h(kVar5, assets4, templatePath2);
            } else {
                String templatePath3 = proto.f396135p.f401724d;
                kotlin.jvm.internal.o.f(templatePath3, "templatePath");
                yVarI = effectMgr.i(kVar5, templatePath3);
            }
            effectMgr.c(yVarI);
            new Size(0, 0);
            kotlin.jvm.internal.o.f(proto.f396135p.f401724d, "templatePath");
            kotlin.jvm.internal.o.f(proto.f396135p.f401725e, str7);
            long j16 = proto.f396135p.f401726f;
            new ArrayList();
            effectMgr.f();
            if (yVarI != null) {
                yVarI.b(0L, j16);
            }
            String str11 = proto.f396135p.f401725e;
            kotlin.jvm.internal.o.f(str11, str7);
            h1Var.a(str11, false);
            Iterator it8 = h1Var.f165526c.iterator();
            while (it8.hasNext()) {
                ((i1) it8.next()).f165556l.f296201p = false;
            }
        }
        h1Var.f165532i = proto.f396136q;
        if (h1Var.f165532i) {
            HashMap map = new HashMap();
            LinkedList<e40> trackLabelInfoList = proto.f396137r;
            kotlin.jvm.internal.o.f(trackLabelInfoList, "trackLabelInfoList");
            for (e40 e40Var : trackLabelInfoList) {
                String path7 = e40Var.f397894d;
                kotlin.jvm.internal.o.f(path7, "path");
                map.put(path7, Integer.valueOf(e40Var.f397895e));
            }
            ra5.y yVarG = effectMgr.g(ra5.k.ImageEnhanceEffect);
            ra5.p pVar = yVarG instanceof ra5.p ? (ra5.p) yVarG : null;
            if (pVar != null) {
                pVar.b(h1Var.j(), h1Var.h());
            }
            effectMgr.c(pVar);
            boolean z18 = r4.H("FINDER_CONFIG_USER_KEY").getInt("USERINFO_FINDER_SHOW_IMAGE_ENHANCEMENT_FACE_LANDMARKS_INT_SYNC", 0) == 1;
            if (z18 && pVar != null) {
                VLogEffectJNI.INSTANCE.setShowLandmarks$renderlib_release(pVar.f343886c, z18);
            }
            String strN = w6.N(vb4.b.f380872b);
            kotlin.jvm.internal.o.d(strN);
            if ((strN.length() > 0) && pVar != null) {
                VLogEffectJNI.INSTANCE.setConfigJson$renderlib_release(pVar.f343886c, strN);
            }
            h1Var.f165524a.a(new n1(h1Var, map, pVar));
        }
        return h1Var;
    }

    public static final gk3.c e(c40 proto) {
        float[] fArrN0;
        int iWidth;
        int iHeight;
        kotlin.jvm.internal.o.g(proto, "proto");
        xh3.n nVar = xh3.n.f423880a;
        LinkedList<fd> baseItemData = proto.f396133n.f395297e;
        kotlin.jvm.internal.o.f(baseItemData, "baseItemData");
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        ArrayList arrayList = new ArrayList();
        m2.j("MicroMsg.mix_background.VideoEditStorageUtil", "get the editor data which is waiting for run mixing", null);
        for (fd fdVar : baseItemData) {
            int i16 = fdVar.f398978d;
            kj3.e eVar = kj3.e.f290623e;
            if (i16 == 1) {
                arrayList.add(new kj3.b0(context).d(new kj3.a0(fdVar)));
            } else if (i16 == 2) {
                kj3.j jVar = new kj3.j(fdVar);
                IEmojiInfo iEmojiInfo = jVar.f290637g;
                kotlin.jvm.internal.o.d(iEmojiInfo);
                lj3.e eVar2 = new lj3.e(iEmojiInfo, jVar.f290590f);
                ne0 ne0Var = new ne0();
                mj3.d dVar = jVar.f290587c;
                ne0Var.f405607d = dVar.c();
                ne0Var.f405608e = dVar.b();
                eVar2.f298359c = ne0Var;
                arrayList.add(eVar2);
            } else if (i16 == 3) {
                kj3.z zVar = new kj3.z(context);
                kj3.s sVar = new kj3.s(fdVar);
                arrayList.add(new lj3.c(zVar.c(sVar), sVar.f290590f));
            } else if (i16 == 4) {
                kj3.c0 c0Var = new kj3.c0(context);
                kj3.a0 a0Var = new kj3.a0(fdVar);
                arrayList.add(new lj3.c(c0Var.c(a0Var), a0Var.f290590f));
            } else if (i16 == 5) {
                arrayList.add(new kj3.m(context).r(new kj3.t(fdVar)));
            } else {
                kj3.e eVar3 = kj3.e.f290628m;
                if (i16 == 6) {
                    byte[] bArr = fdVar.f398979e.f405660f.f181696a;
                    kotlin.jvm.internal.o.f(bArr, "getBytes(...)");
                    arrayList.add(new lj3.d(new kj3.d(eVar3, bArr)));
                } else {
                    kj3.e eVar4 = kj3.e.f290629n;
                    if (i16 == 7) {
                        byte[] bArr2 = fdVar.f398979e.f405660f.f181696a;
                        kotlin.jvm.internal.o.f(bArr2, "getBytes(...)");
                        arrayList.add(new lj3.d(new kj3.d(eVar4, bArr2)));
                    }
                }
            }
        }
        LinkedList values = proto.f396133n.f395296d.f410597d;
        kotlin.jvm.internal.o.f(values, "values");
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(values, 10));
        Iterator it = values.iterator();
        while (it.hasNext()) {
            arrayList2.add(Float.valueOf(((Integer) it.next()).intValue()));
        }
        float[] fArrN02 = ph5.n0.N0(arrayList2);
        t95 t95Var = proto.f396133n.f395299g;
        if (t95Var != null) {
            LinkedList values2 = t95Var.f410597d;
            kotlin.jvm.internal.o.f(values2, "values");
            ArrayList arrayList3 = new ArrayList(ph5.d0.q(values2, 10));
            Iterator it5 = values2.iterator();
            while (it5.hasNext()) {
                arrayList3.add(Float.valueOf(((Integer) it5.next()).intValue()));
            }
            fArrN0 = ph5.n0.N0(arrayList3);
        } else {
            fArrN0 = null;
        }
        d40 d40Var = proto.f396131i;
        if (d40Var.f397072y == null) {
            iWidth = d40Var.f397055e;
            iHeight = d40Var.f397056f;
        } else {
            Rect rect = new Rect();
            f(proto.f396131i.f397072y, rect);
            iWidth = rect.width();
            iHeight = rect.height();
        }
        return new gk3.f(fArrN02, fArrN0, arrayList, iWidth, iHeight);
    }

    public static final void f(t95 t95Var, Rect rect) {
        kotlin.jvm.internal.o.g(rect, "rect");
        if (t95Var != null && t95Var.f410597d.size() == 4) {
            Object obj = t95Var.f410597d.get(0);
            kotlin.jvm.internal.o.f(obj, "get(...)");
            int iIntValue = ((Number) obj).intValue();
            Object obj2 = t95Var.f410597d.get(1);
            kotlin.jvm.internal.o.f(obj2, "get(...)");
            int iIntValue2 = ((Number) obj2).intValue();
            Object obj3 = t95Var.f410597d.get(2);
            kotlin.jvm.internal.o.f(obj3, "get(...)");
            int iIntValue3 = ((Number) obj3).intValue();
            Object obj4 = t95Var.f410597d.get(3);
            kotlin.jvm.internal.o.f(obj4, "get(...)");
            rect.set(iIntValue, iIntValue2, iIntValue3, ((Number) obj4).intValue());
        }
    }

    public static final void g(Rect rect, t95 proto) {
        kotlin.jvm.internal.o.g(rect, "rect");
        kotlin.jvm.internal.o.g(proto, "proto");
        proto.f410597d.clear();
        proto.f410597d.add(Integer.valueOf(rect.left));
        proto.f410597d.add(Integer.valueOf(rect.top));
        proto.f410597d.add(Integer.valueOf(rect.right));
        proto.f410597d.add(Integer.valueOf(rect.bottom));
    }
}
