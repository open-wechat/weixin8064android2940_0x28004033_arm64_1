package df4;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public final class g0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f210970d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ af4.o f210971e;

    public g0(a aVar, af4.o oVar) {
        this.f210970d = aVar;
        this.f210971e = oVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        af4.o oVar;
        a aVar = this.f210970d;
        if (aVar == null || (oVar = this.f210971e) == null) {
            return;
        }
        String str = aVar.f210940c;
        if (str == null) {
            str = "";
        }
        oVar.a(aVar.f210938a, aVar.f210939b, str);
    }
}
