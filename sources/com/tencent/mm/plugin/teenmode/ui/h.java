package com.tencent.mm.plugin.teenmode.ui;

import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class h extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ AuthorizationDetailUI f163113d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(AuthorizationDetailUI authorizationDetailUI) {
        super(0);
        this.f163113d = authorizationDetailUI;
    }

    @Override // di5.a
    public Object invoke() {
        return (TextView) this.f163113d.findViewById(R.id.a8t);
    }
}
