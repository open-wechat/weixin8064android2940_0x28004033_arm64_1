package com.tencent.mm.plugin.textstatus.ui;

import androidx.core.widget.NestedScrollView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class u9 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextStatusEditActivity f164381d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u9(TextStatusEditActivity textStatusEditActivity) {
        super(0);
        this.f164381d = textStatusEditActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return (NestedScrollView) this.f164381d.findViewById(R.id.mcq);
    }
}
