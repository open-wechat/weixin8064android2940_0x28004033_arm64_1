package com.tencent.mm.plugin.textstatus.ui;

import android.widget.ImageView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class ha extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextStatusEditActivity f164044d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ha(TextStatusEditActivity textStatusEditActivity) {
        super(0);
        this.f164044d = textStatusEditActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return (ImageView) this.f164044d.findViewById(R.id.ovn);
    }
}
