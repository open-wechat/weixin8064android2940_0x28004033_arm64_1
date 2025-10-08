package com.tencent.mm.plugin.textstatus.ui;

import androidx.core.widget.NestedScrollView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class y6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextStatusDoWhatActivityV2 f164459d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y6(TextStatusDoWhatActivityV2 textStatusDoWhatActivityV2) {
        super(0);
        this.f164459d = textStatusDoWhatActivityV2;
    }

    @Override // di5.a
    public Object invoke() {
        return (NestedScrollView) this.f164459d.findViewById(R.id.mcm);
    }
}
