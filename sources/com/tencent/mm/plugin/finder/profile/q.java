package com.tencent.mm.plugin.finder.profile;

import android.view.View;
import android.widget.RelativeLayout;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class q extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f116482d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(View view) {
        super(0);
        this.f116482d = view;
    }

    @Override // di5.a
    public Object invoke() {
        return (RelativeLayout) this.f116482d.findViewById(R.id.fzv);
    }
}
