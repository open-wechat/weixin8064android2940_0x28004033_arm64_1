package y31;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class g1 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f428975d;

    public g1(h1 h1Var, di5.l lVar) {
        this.f428975d = lVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        this.f428975d.invoke(0);
    }
}
