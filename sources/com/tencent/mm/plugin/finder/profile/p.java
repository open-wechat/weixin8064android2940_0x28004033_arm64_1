package com.tencent.mm.plugin.finder.profile;

import android.view.View;
import android.widget.LinearLayout;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class p extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f116481d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(View view) {
        super(0);
        this.f116481d = view;
    }

    @Override // di5.a
    public Object invoke() {
        return (LinearLayout) this.f116481d.findViewById(R.id.fzt);
    }
}
