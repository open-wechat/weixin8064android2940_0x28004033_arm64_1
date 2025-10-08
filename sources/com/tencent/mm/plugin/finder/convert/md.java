package com.tencent.mm.plugin.finder.convert;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes2.dex */
public final class md extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ od f98329d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public md(od odVar) {
        super(0);
        this.f98329d = odVar;
    }

    @Override // di5.a
    public Object invoke() {
        Intent intent;
        AppCompatActivity context = this.f98329d.f98484f.getF115726d().getContext();
        return Integer.valueOf((context == null || (intent = context.getIntent()) == null) ? 0 : intent.getIntExtra("key_topic_type", 1));
    }
}
