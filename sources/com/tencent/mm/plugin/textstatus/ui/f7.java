package com.tencent.mm.plugin.textstatus.ui;

import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class f7 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextStatusDoWhatActivityV2 f163979d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f7(TextStatusDoWhatActivityV2 textStatusDoWhatActivityV2) {
        super(0);
        this.f163979d = textStatusDoWhatActivityV2;
    }

    @Override // di5.a
    public Object invoke() {
        return (TextView) this.f163979d.findViewById(R.id.oqh);
    }
}
