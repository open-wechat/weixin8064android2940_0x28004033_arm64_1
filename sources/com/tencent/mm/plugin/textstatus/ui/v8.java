package com.tencent.mm.plugin.textstatus.ui;

import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class v8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextStatusEditActivity f164396d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v8(TextStatusEditActivity textStatusEditActivity) {
        super(0);
        this.f164396d = textStatusEditActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return (TextView) this.f164396d.findViewById(R.id.hkn);
    }
}
