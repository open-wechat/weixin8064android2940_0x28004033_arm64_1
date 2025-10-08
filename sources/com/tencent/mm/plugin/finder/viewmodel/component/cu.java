package com.tencent.mm.plugin.finder.viewmodel.component;

/* loaded from: classes2.dex */
public final class cu extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gu f126029d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cu(gu guVar) {
        super(0);
        this.f126029d = guVar;
    }

    @Override // di5.a
    public Object invoke() {
        String stringExtra = this.f126029d.getActivity().getIntent().getStringExtra("KEY_RINGTONE_REPORT_JSON");
        return stringExtra == null ? "" : stringExtra;
    }
}
