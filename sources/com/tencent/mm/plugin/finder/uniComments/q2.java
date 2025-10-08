package com.tencent.mm.plugin.finder.uniComments;

import android.app.Dialog;
import android.content.Context;
import com.tencent.mm.R;
import tw4.u7;

/* loaded from: classes2.dex */
public final class q2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q3 f122589d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f122590e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q2(q3 q3Var, Context context) {
        super(0);
        this.f122589d = q3Var;
        this.f122590e = context;
    }

    @Override // di5.a
    public Object invoke() {
        Dialog dialog = this.f122589d.D;
        if (dialog != null) {
            dialog.dismiss();
        }
        u7.makeText(this.f122590e, R.string.eyf, 0).show();
        return oh5.f0.f319900a;
    }
}
