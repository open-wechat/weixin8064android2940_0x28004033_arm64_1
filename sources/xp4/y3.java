package xp4;

import android.content.DialogInterface;

/* loaded from: classes13.dex */
public class y3 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d4 f426178d;

    public y3(d4 d4Var) {
        this.f426178d = d4Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        d4 d4Var = this.f426178d;
        d4Var.e();
        gr.h hVar = d4Var.f425924f;
        if (hVar != null) {
            hVar.a(false);
        }
    }
}
