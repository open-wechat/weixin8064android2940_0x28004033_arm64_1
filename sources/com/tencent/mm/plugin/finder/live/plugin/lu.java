package com.tencent.mm.plugin.finder.live.plugin;

import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class lu extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f107369d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lu(ViewGroup viewGroup) {
        super(0);
        this.f107369d = viewGroup;
    }

    @Override // di5.a
    public Object invoke() {
        return (RelativeLayout) this.f107369d.findViewById(R.id.iah);
    }
}
