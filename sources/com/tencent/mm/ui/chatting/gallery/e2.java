package com.tencent.mm.ui.chatting.gallery;

import com.tencent.mm.modelmulti.SourceImgInfo;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class e2 {

    /* renamed from: a, reason: collision with root package name */
    public static final e2 f188878a = new e2();

    public final boolean a(SourceImgInfo sourceImgInfo) {
        g0 g0Var;
        Object obj = null;
        if (sourceImgInfo == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImageGalleryImgSourceHelper", "resolveImgSource, failed: sourceImgInfo is null", null);
            return false;
        }
        Iterable iterableAll = ((zq.c) zq.g.f(g0.class)).all();
        kotlin.jvm.internal.o.f(iterableAll, "all(...)");
        Iterator it = iterableAll.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            g0 g0Var2 = (g0) ((zq.q) next).get();
            if (g0Var2 != null ? ((xx4.e) g0Var2).o(sourceImgInfo) : false) {
                obj = next;
                break;
            }
        }
        zq.q qVar = (zq.q) obj;
        if (qVar == null || (g0Var = (g0) qVar.get()) == null) {
            return false;
        }
        ((xx4.e) g0Var).n(sourceImgInfo);
        return true;
    }
}
