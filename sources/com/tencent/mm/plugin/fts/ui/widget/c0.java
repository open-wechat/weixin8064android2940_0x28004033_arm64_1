package com.tencent.mm.plugin.fts.ui.widget;

import android.content.Context;
import android.widget.ProgressBar;
import android.widget.TextView;

/* loaded from: classes9.dex */
public final class c0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ Context f129901d;

    /* renamed from: e */
    public final /* synthetic */ e0 f129902e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(Context context, e0 e0Var) {
        super(0);
        this.f129901d = context;
        this.f129902e = e0Var;
    }

    @Override // di5.a
    public Object invoke() {
        e0 e0Var = this.f129902e;
        return new j0(this.f129901d, (FTSVoiceInputLayoutImpl) ((oh5.n) e0Var.f129908s).getValue(), (TextView) ((oh5.n) e0Var.f129909t).getValue(), (ProgressBar) ((oh5.n) e0Var.f129910u).getValue());
    }
}
