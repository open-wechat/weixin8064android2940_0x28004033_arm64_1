package qs0;

import android.content.Intent;
import kotlin.jvm.internal.q;

/* loaded from: classes4.dex */
public final class d extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Intent f339456d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Intent intent) {
        super(0);
        this.f339456d = intent;
    }

    @Override // di5.a
    public Object invoke() {
        String stringExtra = this.f339456d.getStringExtra("key_jump_id");
        return stringExtra == null ? "" : stringExtra;
    }
}
