package com.tencent.mm.plugin.finder.feed;

import android.app.Dialog;
import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class n3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b7 f102691d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n3(b7 b7Var) {
        super(0);
        this.f102691d = b7Var;
    }

    @Override // di5.a
    public Object invoke() {
        b7 b7Var = this.f102691d;
        Dialog dialog = b7Var.f100505y1;
        if (dialog != null) {
            dialog.dismiss();
        }
        int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
        Context context = b7Var.f100473d;
        com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(context);
        b4Var.b(R.raw.icons_filled_info);
        b4Var.f198353c = context.getString(R.string.eyf);
        return b4Var.c();
    }
}
