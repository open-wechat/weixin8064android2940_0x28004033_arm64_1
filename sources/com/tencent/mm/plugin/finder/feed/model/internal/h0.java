package com.tencent.mm.plugin.finder.feed.model.internal;

import java.util.LinkedList;
import s65.q1;
import s65.q3;

/* loaded from: classes2.dex */
public final class h0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ j0 f102140d;

    /* renamed from: e */
    public final /* synthetic */ boolean f102141e;

    /* renamed from: f */
    public final /* synthetic */ q3 f102142f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(j0 j0Var, boolean z16, q3 q3Var) {
        super(0);
        this.f102140d = j0Var;
        this.f102141e = z16;
        this.f102142f = q3Var;
    }

    @Override // di5.a
    public Object invoke() {
        LinkedList<q1> linkedList = this.f102140d.f102147a;
        boolean z16 = this.f102141e;
        q3 q3Var = this.f102142f;
        synchronized (linkedList) {
            for (q1 q1Var : linkedList) {
                if (z16) {
                    q1Var.onPreFinishLoadMoreSmooth(q3Var);
                } else {
                    q1Var.onPreFinishLoadMore(q3Var);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
