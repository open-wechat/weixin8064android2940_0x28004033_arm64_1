package com.tencent.mm.plugin.textstatus.ui;

import android.widget.ImageView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class se extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ TextStatusPreviewFinderActivity f164322d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public se(TextStatusPreviewFinderActivity textStatusPreviewFinderActivity) {
        super(0);
        this.f164322d = textStatusPreviewFinderActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return (ImageView) this.f164322d.findViewById(R.id.hkb);
    }
}
