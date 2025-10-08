package com.tencent.mm.plugin.textstatus.ui;

import android.widget.FrameLayout;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class b9 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextStatusEditActivity f163807d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b9(TextStatusEditActivity textStatusEditActivity) {
        super(0);
        this.f163807d = textStatusEditActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return (FrameLayout) this.f163807d.findViewById(R.id.hyc);
    }
}
