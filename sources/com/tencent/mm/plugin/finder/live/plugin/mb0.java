package com.tencent.mm.plugin.finder.live.plugin;

import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class mb0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f107425d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mb0(ViewGroup viewGroup) {
        super(0);
        this.f107425d = viewGroup;
    }

    @Override // di5.a
    public Object invoke() {
        return (TextView) this.f107425d.findViewById(R.id.fns);
    }
}
