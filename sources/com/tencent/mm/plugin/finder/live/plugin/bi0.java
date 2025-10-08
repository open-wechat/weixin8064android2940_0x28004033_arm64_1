package com.tencent.mm.plugin.finder.live.plugin;

import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class bi0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f106109d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bi0(ViewGroup viewGroup) {
        super(0);
        this.f106109d = viewGroup;
    }

    @Override // di5.a
    public Object invoke() {
        return (TextView) this.f106109d.findViewById(R.id.s5s);
    }
}
