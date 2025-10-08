package com.tencent.mm.plugin.textstatus.ui;

import android.widget.FrameLayout;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class aa extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextStatusEditActivity f163776d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aa(TextStatusEditActivity textStatusEditActivity) {
        super(0);
        this.f163776d = textStatusEditActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return (FrameLayout) this.f163776d.findViewById(R.id.nhs);
    }
}
