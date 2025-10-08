package com.tencent.mm.plugin.finder.profile.widget;

import androidx.appcompat.app.AppCompatActivity;
import wq4.rv1;

/* loaded from: classes2.dex */
public final class a1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s1 f117610d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f117611e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ rv1 f117612f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(s1 s1Var, String str, rv1 rv1Var) {
        super(0);
        this.f117610d = s1Var;
        this.f117611e = str;
        this.f117612f = rv1Var;
    }

    @Override // di5.a
    public Object invoke() {
        s1 s1Var = this.f117610d;
        AppCompatActivity activity = s1Var.f117849b;
        kotlin.jvm.internal.o.g(activity, "activity");
        ((com.tencent.mm.plugin.finder.member.preview.b0) d05.z.f207384a.a(activity).a(com.tencent.mm.plugin.finder.member.preview.b0.class)).L3(this.f117611e, this.f117612f, s1Var.f117859l);
        return oh5.f0.f319900a;
    }
}
