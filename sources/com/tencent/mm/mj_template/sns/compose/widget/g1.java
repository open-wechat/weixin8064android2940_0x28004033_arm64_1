package com.tencent.mm.mj_template.sns.compose.widget;

/* loaded from: classes12.dex */
public final class g1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.lifecycle.y f65858d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.p f65859e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(androidx.lifecycle.y yVar, di5.p pVar) {
        super(1);
        this.f65858d = yVar;
        this.f65859e = pVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        j1.a2 DisposableEffect = (j1.a2) obj;
        kotlin.jvm.internal.o.g(DisposableEffect, "$this$DisposableEffect");
        final di5.p pVar = this.f65859e;
        androidx.lifecycle.v vVar = new androidx.lifecycle.v() { // from class: com.tencent.mm.mj_template.sns.compose.widget.MusicSearchPanelKt$ComposableLifecycle$1$observer$1
            @Override // androidx.lifecycle.v
            public final void onStateChanged(androidx.lifecycle.y source, androidx.lifecycle.m event) {
                kotlin.jvm.internal.o.g(source, "source");
                kotlin.jvm.internal.o.g(event, "event");
                pVar.invoke(source, event);
            }
        };
        androidx.lifecycle.y yVar = this.f65858d;
        yVar.getLifecycle().a(vVar);
        return new f1(yVar, vVar);
    }
}
