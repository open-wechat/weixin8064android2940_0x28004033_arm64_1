package com.tencent.mm.plugin.textstatus.ui;

import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class xe extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ TextStatusPreviewFinderActivity f164447d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xe(TextStatusPreviewFinderActivity textStatusPreviewFinderActivity) {
        super(0);
        this.f164447d = textStatusPreviewFinderActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return (TextView) this.f164447d.findViewById(R.id.ol2);
    }
}
