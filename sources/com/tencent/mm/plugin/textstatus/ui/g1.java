package com.tencent.mm.plugin.textstatus.ui;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.textstatus.ui.card.TextStatusCardFeedUIC;

/* loaded from: classes.dex */
public final class g1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f163989d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(Context context) {
        super(0);
        this.f163989d = context;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = this.f163989d;
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (context instanceof AppCompatActivity) {
            return (TextStatusCardFeedUIC) zVar.a((AppCompatActivity) context).a(TextStatusCardFeedUIC.class);
        }
        throw new IllegalStateException("Check failed.".toString());
    }
}
