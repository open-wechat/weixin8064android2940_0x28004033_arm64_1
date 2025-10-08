package go3;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class e0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f254870d;

    public e0(p pVar) {
        this.f254870d = pVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        wn3.h hVar = this.f254870d.f254999v;
        if (hVar != null) {
            hVar.a(1, null);
        }
    }
}
