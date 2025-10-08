package com.tencent.mm.plugin.finder.uniComments;

import android.app.Dialog;
import android.content.Context;
import com.tencent.mm.R;
import tw4.u7;

/* loaded from: classes2.dex */
public final class n extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o0 f122535d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f122536e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(o0 o0Var, Context context) {
        super(0);
        this.f122535d = o0Var;
        this.f122536e = context;
    }

    @Override // di5.a
    public Object invoke() {
        Dialog dialog = this.f122535d.F;
        if (dialog != null) {
            dialog.dismiss();
        }
        u7.makeText(this.f122536e, R.string.eyf, 0).show();
        return oh5.f0.f319900a;
    }
}
