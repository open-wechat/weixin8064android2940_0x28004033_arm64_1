package we4;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class j implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ k f391525d;

    public j(k kVar) {
        this.f391525d = kVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        k kVar = this.f391525d;
        kVar.f391526c.f200444c.putInt("RESET_PWD_USER_ACTION", 2);
        m mVar = kVar.f391526c;
        mVar.o(kVar.f390010a, 0, mVar.f200444c);
    }
}
