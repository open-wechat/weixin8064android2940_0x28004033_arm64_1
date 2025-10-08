package bh3;

import android.content.DialogInterface;

/* loaded from: classes6.dex */
public class u implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ v f16125d;

    public u(v vVar) {
        this.f16125d = vVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        v vVar = this.f16125d;
        vVar.f16131d.setResult(0);
        vVar.f16131d.finish();
    }
}
