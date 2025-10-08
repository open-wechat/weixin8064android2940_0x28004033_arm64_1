package com.tencent.mm.plugin.finder.live.plugin;

import android.view.ViewGroup;
import android.widget.ScrollView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class bb0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f106074d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bb0(ViewGroup viewGroup) {
        super(0);
        this.f106074d = viewGroup;
    }

    @Override // di5.a
    public Object invoke() {
        return (ScrollView) this.f106074d.findViewById(R.id.fnr);
    }
}
