package com.tencent.mm.plugin.finder.feed.ui;

import java.util.LinkedList;
import wq4.h92;

/* loaded from: classes2.dex */
public final class h6 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j6 f104353a;

    public h6(j6 j6Var) {
        this.f104353a = j6Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        j6 j6Var = this.f104353a;
        int i16 = fVar.f66521b;
        int i17 = fVar.f66520a;
        LinkedList list = ((h92) fVar.f66523d).getList(1);
        kotlin.jvm.internal.o.f(list, "getObject_list(...)");
        j6.c(j6Var, i16, i17, list, ((h92) fVar.f66523d).getInteger(3), ((h92) fVar.f66523d).getByteString(2));
        return oh5.f0.f319900a;
    }
}
