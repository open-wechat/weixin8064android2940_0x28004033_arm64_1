package com.tencent.mm.plugin.finder.member.preview;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.c1;
import wq4.rv1;

/* loaded from: classes.dex */
public final class v extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ko2.e0 f114366d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b0 f114367e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f114368f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ rv1 f114369g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(ko2.e0 e0Var, b0 b0Var, String str, rv1 rv1Var) {
        super(0);
        this.f114366d = e0Var;
        this.f114367e = b0Var;
        this.f114368f = str;
        this.f114369g = rv1Var;
    }

    @Override // di5.a
    public Object invoke() {
        this.f114366d.a();
        b0 b0Var = this.f114367e;
        AppCompatActivity activity = b0Var.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        c1 c1VarA = d05.z.f207384a.a(activity).a(e0.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        e0.J3((e0) c1VarA, null, new u(this.f114368f, this.f114369g, b0Var), 1, null);
        return oh5.f0.f319900a;
    }
}
