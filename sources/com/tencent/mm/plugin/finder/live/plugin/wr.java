package com.tencent.mm.plugin.finder.live.plugin;

import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class wr extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ks f108919d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wr(ks ksVar) {
        super(0);
        this.f108919d = ksVar;
    }

    @Override // di5.a
    public Object invoke() {
        return com.tencent.mm.ui.ad.b(this.f108919d.f107218d.f3734d.getContext()).inflate(R.layout.dh9, (ViewGroup) null, false);
    }
}
