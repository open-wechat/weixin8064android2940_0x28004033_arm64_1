package qs0;

import android.content.Intent;
import kotlin.jvm.internal.q;

/* loaded from: classes6.dex */
public final class a extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Intent f339453d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Intent intent) {
        super(0);
        this.f339453d = intent;
    }

    @Override // di5.a
    public Object invoke() {
        String stringExtra = this.f339453d.getStringExtra("key_click_tab_context_id");
        return stringExtra == null ? "" : stringExtra;
    }
}
