package com.tencent.mm.plugin.finder.live.plugin;

import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.widget.FinderLiveFansClubTagWidget;

/* loaded from: classes2.dex */
public final class ca0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f106209d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ca0(ViewGroup viewGroup) {
        super(0);
        this.f106209d = viewGroup;
    }

    @Override // di5.a
    public Object invoke() {
        return (FinderLiveFansClubTagWidget) this.f106209d.findViewById(R.id.dqx);
    }
}
