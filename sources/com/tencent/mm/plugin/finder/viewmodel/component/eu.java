package com.tencent.mm.plugin.finder.viewmodel.component;

/* loaded from: classes2.dex */
public final class eu extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gu f126261d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eu(gu guVar) {
        super(0);
        this.f126261d = guVar;
    }

    @Override // di5.a
    public Object invoke() {
        String stringExtra = this.f126261d.getActivity().getIntent().getStringExtra("finder_username");
        return stringExtra == null ? "" : stringExtra;
    }
}
