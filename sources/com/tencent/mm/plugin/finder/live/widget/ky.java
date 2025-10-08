package com.tencent.mm.plugin.finder.live.widget;

import java.util.LinkedList;

/* loaded from: classes.dex */
public final class ky extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ qy f112379d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ky(qy qyVar) {
        super(1);
        this.f112379d = qyVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        oh5.f0 f0Var;
        qy qyVar = this.f112379d;
        LinkedList linkedList = qyVar.S;
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        if (linkedList != null) {
            qyVar.S(linkedList, false);
            f0Var = f0Var2;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            d0.h(qyVar, false, 1, null);
        }
        return f0Var2;
    }
}
