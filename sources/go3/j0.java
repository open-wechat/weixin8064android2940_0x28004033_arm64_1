package go3;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class j0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f254925d;

    public j0(p pVar) {
        this.f254925d = pVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        wn3.h hVar = this.f254925d.f254999v;
        if (hVar != null) {
            hVar.a(1, null);
        }
    }
}
