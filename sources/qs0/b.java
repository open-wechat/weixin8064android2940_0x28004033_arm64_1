package qs0;

import android.content.Intent;
import kotlin.jvm.internal.q;

/* loaded from: classes7.dex */
public final class b extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Intent f339454d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Intent intent) {
        super(0);
        this.f339454d = intent;
    }

    @Override // di5.a
    public Object invoke() {
        Intent intent = this.f339454d;
        String stringExtra = intent.getStringExtra("key_finder_context_id");
        if (stringExtra != null) {
            return stringExtra;
        }
        String stringExtra2 = intent.getStringExtra("key_context_id");
        return stringExtra2 == null ? "" : stringExtra2;
    }
}
