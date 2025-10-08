package b71;

import android.content.DialogInterface;

/* loaded from: classes8.dex */
public class c implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ d f12843d;

    public c(d dVar) {
        this.f12843d = dVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        e eVar = this.f12843d.f12845e;
        eVar.f12846a.a(eVar.f12847b, eVar.f12848c.o("fail user canceled updateApp"));
    }
}
