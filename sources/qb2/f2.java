package qb2;

import android.content.DialogInterface;

/* loaded from: classes.dex */
public final class f2 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e4 f334346d;

    public f2(e4 e4Var) {
        this.f334346d = e4Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        com.tencent.mm.sdk.platformtools.m2.j(this.f334346d.f334293d, "goQQMusic cancel", null);
    }
}
