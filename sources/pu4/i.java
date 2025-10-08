package pu4;

import ah0.v;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sticker.loader.StickerLoadInfo;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.x1;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import ph5.g0;
import ph5.h0;
import pj0.u;
import rg0.j1;
import wq4.dw3;
import wq4.fw3;

/* loaded from: classes10.dex */
public final class i {

    /* renamed from: a */
    public static final i f330806a = new i();

    /* renamed from: b */
    public static final String f330807b;

    /* renamed from: c */
    public static final String f330808c;

    /* renamed from: d */
    public static final String f330809d;

    /* renamed from: e */
    public static final String f330810e;

    /* renamed from: f */
    public static final int f330811f;

    /* renamed from: g */
    public static final pj0.o f330812g;

    /* renamed from: h */
    public static final HashMap f330813h;

    static {
        String str = a3.f181960a.getCacheDir().getAbsolutePath() + "/sticker/";
        f330807b = str;
        f330808c = str + "package/";
        f330809d = str + "temp/";
        f330810e = str + "thumb/";
        f330811f = 50;
        pj0.o oVar = new pj0.o(new qj0.g(new qj0.b(Integer.MAX_VALUE, Integer.MAX_VALUE), new qj0.h(1, 5), 1, "StickerTask"));
        f330812g = oVar;
        f330813h = new HashMap();
        f fVar = new f();
        w6.v(str);
        w6.u(str);
        oVar.g(fVar);
    }

    public static final void a(i iVar, String str, int i16) {
        iVar.getClass();
        LinkedList linkedList = new LinkedList();
        Iterable iterableT = w6.t(str, false);
        if (iterableT != null) {
            h0.u(linkedList, iterableT);
            int size = linkedList.size();
            m2.j("MicroMsg.StickerFileManager", "cleanFile: " + str + " count is " + size, null);
            if (size <= i16) {
                return;
            }
            if (linkedList.size() > 1) {
                g0.t(linkedList, new g());
            }
            List<x1> listSubList = linkedList.subList(i16, size);
            kotlin.jvm.internal.o.f(listSubList, "subList(...)");
            for (x1 x1Var : listSubList) {
                boolean z16 = x1Var.f199922f;
                String str2 = x1Var.f199918b;
                if (z16) {
                    w6.f(str + str2);
                } else {
                    w6.h(str + str2);
                }
            }
        }
    }

    public final String b(String lensId) {
        kotlin.jvm.internal.o.g(lensId, "lensId");
        return f330808c + lensId + '/';
    }

    public final u c(dw3 lensInfo) {
        kotlin.jvm.internal.o.g(lensInfo, "lensInfo");
        m2.j("MicroMsg.StickerFileManager", "loadByFileId: " + lensInfo.f397704d, null);
        if (x8.K0(lensInfo.f397704d)) {
            return u.f327775g;
        }
        String LensId = lensInfo.f397704d;
        kotlin.jvm.internal.o.f(LensId, "LensId");
        if (ou4.j.f322567l.a(b(LensId))) {
            return u.f327774f;
        }
        StickerLoadInfo stickerLoadInfo = new StickerLoadInfo(0);
        String str = lensInfo.f397704d;
        if (str == null) {
            str = "";
        }
        stickerLoadInfo.f183206e = str;
        fw3 fw3Var = lensInfo.f397708h;
        String str2 = fw3Var != null ? fw3Var.f399448d : null;
        if (str2 == null) {
            str2 = "";
        }
        stickerLoadInfo.f183207f = str2;
        String str3 = fw3Var != null ? fw3Var.f399449e : null;
        stickerLoadInfo.f183208g = str3 != null ? str3 : "";
        stickerLoadInfo.f183209h = fw3Var != null ? fw3Var.f399450f : 0;
        d(stickerLoadInfo);
        return u.f327777i;
    }

    public final void d(StickerLoadInfo info) {
        pj0.d qVar;
        kotlin.jvm.internal.o.g(info, "info");
        HashMap map = f330813h;
        if (map.containsKey(info.a())) {
            m2.j("MicroMsg.StickerFileManager", "loadByInfo: " + info.a() + " waiting in queue", null);
            return;
        }
        if (((vg0.c) j1.p().a()).a()) {
            qVar = info.f183205d == 1 ? new q(info) : new e(info);
        } else {
            n nVar = new n(info);
            map.put(info.a(), nVar);
            qVar = nVar;
        }
        f330812g.a(qVar);
    }

    public final void e(pj0.p callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        f330812g.g(callback);
    }

    public final void f(pj0.p callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        pj0.o oVar = f330812g;
        oVar.getClass();
        v.V(new pj0.n(oVar, callback));
    }
}
