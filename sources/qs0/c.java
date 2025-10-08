package qs0;

import android.content.Intent;
import kotlin.jvm.internal.q;

/* loaded from: classes2.dex */
public final class c extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Intent f339455d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Intent intent) {
        super(0);
        this.f339455d = intent;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(this.f339455d.getIntExtra("key_from_comment_scene", 0));
    }
}
