package com.tencent.mm.plugin.finder.ui;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;

/* loaded from: classes2.dex */
public final class q6 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderHomeUI f121997d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q6(FinderHomeUI finderHomeUI) {
        super(1);
        this.f121997d = finderHomeUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        FinderJumpInfo it = (FinderJumpInfo) obj;
        kotlin.jvm.internal.o.g(it, "it");
        y42.t2 t2Var = y42.t2.f429717a;
        AppCompatActivity context = this.f121997d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        y42.t2.g(t2Var, context, new y42.l0(it), 0, null, 12, null);
        return oh5.f0.f319900a;
    }
}
