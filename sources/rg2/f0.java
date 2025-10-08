package rg2;

import android.content.Intent;

/* loaded from: classes9.dex */
public final class f0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z1 f345696d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(z1 z1Var) {
        super(0);
        this.f345696d = z1Var;
    }

    @Override // di5.a
    public Object invoke() {
        String stringExtra;
        Intent intent = this.f345696d.f345863a.getIntent();
        return (intent == null || (stringExtra = intent.getStringExtra("NEARBY_LIVE_TARGET_FROM_COMMENT_SCENE_KEY")) == null) ? "" : stringExtra;
    }
}
