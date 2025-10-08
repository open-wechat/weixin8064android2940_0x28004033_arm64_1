package com.tencent.mm.plugin.textstatus.ui;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class e7 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextStatusDoWhatActivityV2 f163956d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e7(TextStatusDoWhatActivityV2 textStatusDoWhatActivityV2) {
        super(0);
        this.f163956d = textStatusDoWhatActivityV2;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        Drawable drawable = this.f163956d.getResources().getDrawable(R.drawable.b6f);
        kotlin.jvm.internal.o.e(drawable, "null cannot be cast to non-null type android.graphics.drawable.TransitionDrawable");
        return (TransitionDrawable) drawable;
    }
}
