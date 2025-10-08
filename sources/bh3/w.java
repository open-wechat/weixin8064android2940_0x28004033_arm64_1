package bh3;

import android.content.DialogInterface;

/* loaded from: classes6.dex */
public class w implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ y f16138d;

    public w(y yVar) {
        this.f16138d = yVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        y yVar = this.f16138d;
        yVar.f16153d.f145641z.a();
        yVar.f16153d.f145641z.f16112n = null;
    }
}
