package fh2;

import android.content.Intent;
import kotlin.jvm.internal.q;

/* loaded from: classes9.dex */
public final class e extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f229332d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(j jVar) {
        super(0);
        this.f229332d = jVar;
    }

    @Override // di5.a
    public Object invoke() {
        String stringExtra;
        Intent intent = this.f229332d.f229339e.getIntent();
        return (intent == null || (stringExtra = intent.getStringExtra("NEARBY_LIVE_TARGET_FROM_COMMENT_SCENE_KEY")) == null) ? "" : stringExtra;
    }
}
