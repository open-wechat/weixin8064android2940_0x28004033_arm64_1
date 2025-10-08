package com.tencent.mm.plugin.finder.live.widget;

import java.util.Iterator;
import java.util.List;

/* loaded from: classes9.dex */
public final class q8 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ r8 f112899d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q8(r8 r8Var) {
        super(2);
        this.f112899d = r8Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        vi0.h hVarA;
        Object next;
        vi0.i key = (vi0.i) obj;
        int iIntValue = ((Number) obj2).intValue();
        kotlin.jvm.internal.o.g(key, "key");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveCameraOptBeautyPowerfulWidget", "#detailsView.onWriteSeek key=" + key + " seek=" + iIntValue, null);
        vi0.k kVar = vi0.d0.f381967c;
        r8 r8Var = this.f112899d;
        String str = key.f382003a;
        if (kVar != null && (hVarA = kVar.a(r8Var.f113015c.getSuit())) != null) {
            Iterator it = hVarA.f381997h.iterator();
            while (it.hasNext()) {
                List<String> list = ((vi0.m) it.next()).f382060b;
                if (list.contains(str)) {
                    for (String str2 : list) {
                        if (!kotlin.jvm.internal.o.b(str2, str)) {
                            Iterator it5 = hVarA.f381996g.iterator();
                            while (true) {
                                if (!it5.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it5.next();
                                if (kotlin.jvm.internal.o.b(((vi0.i) next).f382003a, str2)) {
                                    break;
                                }
                            }
                            vi0.i iVar = (vi0.i) next;
                            if (iVar != null) {
                                qb2.d.f334249a.f(r8Var.f113015c.getSuit(), iVar.f382003a, 0);
                                r8.b(r8Var, iVar, 0);
                            }
                        }
                    }
                }
            }
        }
        qb2.d.f334249a.f(r8Var.f113015c.getSuit(), str, iIntValue);
        r8.b(r8Var, key, iIntValue);
        r8Var.d(3);
        return oh5.f0.f319900a;
    }
}
