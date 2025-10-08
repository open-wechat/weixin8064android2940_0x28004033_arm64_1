package com.tencent.mm.plugin.finder.profile.widget;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes3.dex */
public final class f3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b4 f117696d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n3 f117697e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v2 f117698f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ w2 f117699g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f3(b4 b4Var, n3 n3Var, v2 v2Var, w2 w2Var) {
        super(0);
        this.f117696d = b4Var;
        this.f117697e = n3Var;
        this.f117698f = v2Var;
        this.f117699g = w2Var;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.ui.widget.dialog.o3 o3Var = this.f117696d.f117638k;
        if (o3Var != null) {
            o3Var.z();
        }
        n3 n3Var = this.f117697e;
        Context context = n3Var.f117776f;
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ((com.tencent.mm.plugin.finder.member.preview.b0) zVar.a((AppCompatActivity) context).a(com.tencent.mm.plugin.finder.member.preview.b0.class)).L3(n3Var.f117774d, this.f117698f.f117910a, this.f117699g.f117925p);
        return oh5.f0.f319900a;
    }
}
