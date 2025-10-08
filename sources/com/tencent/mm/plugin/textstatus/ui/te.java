package com.tencent.mm.plugin.textstatus.ui;

import android.widget.ImageView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class te extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ TextStatusPreviewFinderActivity f164363d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public te(TextStatusPreviewFinderActivity textStatusPreviewFinderActivity) {
        super(0);
        this.f164363d = textStatusPreviewFinderActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return (ImageView) this.f164363d.findViewById(R.id.hkd);
    }
}
