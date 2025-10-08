package com.tencent.mm.plugin.finder.viewmodel.component;

/* loaded from: classes2.dex */
public final class fu extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gu f126398d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fu(gu guVar) {
        super(0);
        this.f126398d = guVar;
    }

    @Override // di5.a
    public Object invoke() {
        String stringExtra = this.f126398d.getIntent().getStringExtra("key_udf_kv");
        if (stringExtra == null) {
            stringExtra = "";
        }
        return stringExtra.length() > 0 ? new lf0.g(stringExtra) : new lf0.g();
    }
}
