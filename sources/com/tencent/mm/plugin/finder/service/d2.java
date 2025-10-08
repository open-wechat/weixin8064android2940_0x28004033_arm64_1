package com.tencent.mm.plugin.finder.service;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import wq4.wz0;

/* loaded from: classes2.dex */
public final class d2 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ m2 f118583a;

    /* renamed from: b */
    public final /* synthetic */ String f118584b;

    /* renamed from: c */
    public final /* synthetic */ di5.p f118585c;

    public d2(m2 m2Var, String str, di5.p pVar) {
        this.f118583a = m2Var;
        this.f118584b = str;
        this.f118585c = pVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        FinderObject finderObject = (FinderObject) ((wz0) fVar.f66523d).getCustom(2);
        long id6 = finderObject != null ? finderObject.getId() : 0L;
        int i16 = fVar.f66521b;
        String str = this.f118584b;
        if (i16 == 0 && fVar.f66520a == 0 && id6 != 0) {
            FinderObject finderObject2 = (FinderObject) ((wz0) fVar.f66523d).getCustom(2);
            kotlin.jvm.internal.o.d(finderObject2);
            this.f118583a.f118695d.d(str, finderObject2);
            cl2.k.f24702a.n(FinderItem.Companion.a(finderObject2, 0), cl2.j.f24700l);
        }
        this.f118585c.invoke(str, (FinderObject) ((wz0) fVar.f66523d).getCustom(2));
        return oh5.f0.f319900a;
    }
}
