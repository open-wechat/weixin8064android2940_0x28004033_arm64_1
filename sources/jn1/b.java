package jn1;

import com.tencent.mm.plugin.cast.ui.CastUIC;

/* loaded from: classes6.dex */
public final class b extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ CastUIC f281389d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(CastUIC castUIC) {
        super(0);
        this.f281389d = castUIC;
    }

    @Override // di5.a
    public Object invoke() {
        String stringExtra = this.f281389d.getIntent().getStringExtra("params_activity_callback_id");
        return stringExtra == null ? "" : stringExtra;
    }
}
