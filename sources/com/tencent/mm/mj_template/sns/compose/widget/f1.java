package com.tencent.mm.mj_template.sns.compose.widget;

/* loaded from: classes12.dex */
public final class f1 implements j1.z1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.lifecycle.y f65844a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.lifecycle.v f65845b;

    public f1(androidx.lifecycle.y yVar, androidx.lifecycle.v vVar) {
        this.f65844a = yVar;
        this.f65845b = vVar;
    }

    @Override // j1.z1
    public void dispose() {
        this.f65844a.getLifecycle().c(this.f65845b);
    }
}
