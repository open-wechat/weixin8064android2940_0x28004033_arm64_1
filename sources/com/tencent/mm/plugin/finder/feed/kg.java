package com.tencent.mm.plugin.finder.feed;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.ui.MMActivity;
import wq4.h40;
import wq4.k21;

/* loaded from: classes.dex */
public final class kg extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMActivity f101324d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h40 f101325e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k21 f101326f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kg(MMActivity mMActivity, h40 h40Var, k21 k21Var) {
        super(0);
        this.f101324d = mMActivity;
        this.f101325e = h40Var;
        this.f101326f = k21Var;
    }

    @Override // di5.a
    public Object invoke() {
        bv4.m mVarC = bv4.n0.c(s00.x0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        s00.x0 x0Var = (s00.x0) mVarC;
        AppCompatActivity context = this.f101324d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        h40 h40Var = this.f101325e;
        FinderContact finderContact = (FinderContact) this.f101326f.getCustom(3);
        s00.x0.Ib(x0Var, context, h40Var, null, finderContact != null ? finderContact.getUsername() : null, null, 20, null);
        return oh5.f0.f319900a;
    }
}
