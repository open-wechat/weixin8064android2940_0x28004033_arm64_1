package w34;

import android.content.DialogInterface;

/* loaded from: classes13.dex */
public class r implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f388860d;

    public r(s sVar) {
        this.f388860d = sVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        s sVar = this.f388860d;
        sVar.f388861d.f162566s = false;
        u34.l.ga().i();
        sVar.f388861d.finish();
    }
}
