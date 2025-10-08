package xp4;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class g implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f425963d;

    public g(a aVar) {
        this.f425963d = aVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        a aVar = this.f425963d;
        aVar.f(false, false, aVar.f425873r, aVar.f425880y);
        aVar.e();
    }
}
