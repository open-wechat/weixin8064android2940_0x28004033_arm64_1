package com.tencent.mm.ui.chatting.component;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public abstract class s2 {

    /* renamed from: a, reason: collision with root package name */
    public static final List f188064a = ph5.c0.i(tb.class, n8.class, com.tencent.mm.ui.chatting.component.biz.a.class, jf.class, cj.class, l2.class, bj.class, ie.class, mi.class, t7.class, g2.class, sb.class, p0.class, s0.class, u0.class, a1.class, kh.class, m0.class, f5.class, ud.class, vk.class, e5.class, cd.class, s9.class, mk.class, tg.class, sd.class, wi.class, f.class, p2.class, ug.class, jd.class, h7.class, h0.class, d6.class, pe.class, ch.class, l7.class, lk.class, mg.class, ge.class, v2.class, k8.class, l0.class, k9.class, sh.class, uf.class, td.class, kf.class, pb.class, u9.class, l3.class, kk.class, m8.class, i2.class, t9.class, h5.class, eg.class, bg.class, w2.class, u3.class, r6.class, qf.class, ng.class, nf.class, l6.class, d7.class, e7.class, j8.class, he.class, j3.class, cf.class, ye.class, g0.class, i5.class, pz4.p0.class, a7.class, ji.class, o2.class, je.class, kx4.l.class, rh.class, g7.class, j6.class, u5.class, y6.class, j2.class, ix4.x.class, o.class, j.class, df.class, j0.class, ix4.c0.class, m7.class, hf.class, fh.class);

    /* renamed from: b, reason: collision with root package name */
    public static final oh5.g f188065b = oh5.h.a(r2.f188034d);

    public static final List a(List clazzList) {
        kotlin.jvm.internal.o.g(clazzList, "clazzList");
        ArrayList arrayList = new ArrayList(clazzList.size());
        Iterator it = clazzList.iterator();
        while (it.hasNext()) {
            Class cls = (Class) it.next();
            if (cls.isAnnotationPresent(ym.c.class)) {
                Annotation annotation = cls.getAnnotation(ym.c.class);
                kotlin.jvm.internal.o.e(annotation, "null cannot be cast to non-null type com.tencent.mm.chatting.component.base.ComponentAnnotation");
                ym.c cVar = (ym.c) annotation;
                if (kotlin.jvm.internal.o.b(kotlin.jvm.internal.i0.a(cVar.exportInterface()), ym.b.class)) {
                    arrayList.add(new q2(cls, cls));
                } else {
                    arrayList.add(new q2(cVar.exportInterface(), cls));
                }
            } else {
                arrayList.add(new q2(cls, cls));
            }
        }
        return arrayList;
    }
}
