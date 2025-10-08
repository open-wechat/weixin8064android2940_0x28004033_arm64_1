package fm1;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class r implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f231736d;

    public r(p pVar) {
        this.f231736d = pVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        p pVar = this.f231736d;
        pVar.f231722n = true;
        pVar.a(pVar.f231717f, new byte[0], -85.0f, -1000.0f, 0, false, true);
    }
}
