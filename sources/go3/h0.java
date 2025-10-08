package go3;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class h0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f254914d;

    public h0(p pVar) {
        this.f254914d = pVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        wn3.h hVar = this.f254914d.f254999v;
        if (hVar != null) {
            hVar.a(1, null);
        }
    }
}
