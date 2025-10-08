package com.tencent.mm.plugin.setting.ui.setting;

import android.app.Activity;
import android.content.DialogInterface;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;

/* loaded from: classes6.dex */
public final class u8 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x8 f152061d;

    public u8(x8 x8Var) {
        this.f152061d = x8Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        x8 x8Var = this.f152061d;
        Activity context = x8Var.getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        rb rbVar = (rb) zVar.a((AppCompatActivity) context).a(rb.class);
        String str = x8Var.f152184d;
        rbVar.getClass();
        rg0.j1.d().g(new rz0.e1(4));
        rbVar.f151969d = tw4.e1.P(rbVar.getContext(), rbVar.getString(R.string.f46545yv), rbVar.getString(R.string.j0h), true, true, pb.f151903d);
    }
}
