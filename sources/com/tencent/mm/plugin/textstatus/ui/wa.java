package com.tencent.mm.plugin.textstatus.ui;

import android.widget.RelativeLayout;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public final class wa extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextStatusEditVideoPluginLayout f164424d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wa(TextStatusEditVideoPluginLayout textStatusEditVideoPluginLayout) {
        super(0);
        this.f164424d = textStatusEditVideoPluginLayout;
    }

    @Override // di5.a
    public Object invoke() {
        return (RelativeLayout) this.f164424d.findViewById(R.id.mwf);
    }
}
