package com.tencent.mm.plugin.finder.viewmodel.component;

import android.widget.LinearLayout;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class si extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ fl f127770d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public si(fl flVar) {
        super(0);
        this.f127770d = flVar;
    }

    @Override // di5.a
    public Object invoke() {
        return (LinearLayout) this.f127770d.findViewById(R.id.backBtn);
    }
}
