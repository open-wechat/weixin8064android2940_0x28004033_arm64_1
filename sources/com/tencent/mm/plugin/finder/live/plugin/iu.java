package com.tencent.mm.plugin.finder.live.plugin;

import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class iu extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f107026d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iu(ViewGroup viewGroup) {
        super(0);
        this.f107026d = viewGroup;
    }

    @Override // di5.a
    public Object invoke() {
        return (FrameLayout) this.f107026d.findViewById(R.id.iae);
    }
}
