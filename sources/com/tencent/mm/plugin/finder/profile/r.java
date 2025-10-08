package com.tencent.mm.plugin.finder.profile;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class r extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f116483d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(View view) {
        super(0);
        this.f116483d = view;
    }

    @Override // di5.a
    public Object invoke() {
        return (TextView) this.f116483d.findViewById(R.id.fzw);
    }
}
