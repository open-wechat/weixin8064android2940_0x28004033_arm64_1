package com.tencent.mm.plugin.textstatus.ui;

import android.widget.FrameLayout;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class c9 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextStatusEditActivity f163828d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c9(TextStatusEditActivity textStatusEditActivity) {
        super(0);
        this.f163828d = textStatusEditActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return (FrameLayout) this.f163828d.findViewById(R.id.hyd);
    }
}
