package go3;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class g0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f254909d;

    public g0(p pVar) {
        this.f254909d = pVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        wn3.h hVar = this.f254909d.f254999v;
        if (hVar != null) {
            hVar.a(1, null);
        }
    }
}
