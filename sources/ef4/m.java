package ef4;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public final class m implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ df4.a f221032d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s f221033e;

    public m(df4.a aVar, s sVar) {
        this.f221032d = aVar;
        this.f221033e = sVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        af4.n nVar;
        af4.o oVar;
        df4.a aVar = this.f221032d;
        if (aVar == null || (nVar = this.f221033e.f221079b) == null || (oVar = nVar.f2919d) == null) {
            return;
        }
        String str = aVar.f210940c;
        if (str == null) {
            str = "";
        }
        oVar.a(aVar.f210938a, aVar.f210939b, str);
    }
}
