package com.tencent.mm.plugin.finder.live.view;

import java.util.LinkedList;
import wq4.rv1;

/* loaded from: classes.dex */
public final class i8 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ m8 f110023d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i8(m8 m8Var) {
        super(1);
        this.f110023d = m8Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        rv1 noticeInfo = (rv1) obj;
        kotlin.jvm.internal.o.g(noticeInfo, "noticeInfo");
        m8 m8Var = this.f110023d;
        di5.l lVar = m8Var.P;
        if (lVar != null) {
            lVar.invoke(noticeInfo);
        }
        m8Var.g(true);
        od2.p6 p6Var = m8Var.Q;
        if (p6Var != null) {
            LinkedList linkedList = p6Var.f318465f;
            if (linkedList != null) {
                linkedList.clear();
            }
            p6Var.notifyDataSetChanged();
        }
        return oh5.f0.f319900a;
    }
}
