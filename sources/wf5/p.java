package wf5;

import android.content.DialogInterface;

/* loaded from: classes6.dex */
public class p implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ r f391807d;

    public p(r rVar) {
        this.f391807d = rVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        hg5.t tVar;
        r rVar = this.f391807d;
        if (rVar.f391809a || (tVar = rVar.f391814f.f261535c) == null) {
            return;
        }
        tVar.o(4, -1);
    }
}
