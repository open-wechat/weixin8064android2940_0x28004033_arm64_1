package ei4;

import android.content.DialogInterface;
import ji4.o0;
import org.json.JSONException;

/* loaded from: classes9.dex */
public final class g implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f221709d;

    public g(l lVar) {
        this.f221709d = lVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) throws JSONException {
        l lVar = this.f221709d;
        ki4.h hVar = (ki4.h) lVar.f221715b;
        hVar.f290384a.f229610b.c(hVar.e(hi4.d.f262007o, "\u4e0d\u518d\u5c55\u793a"));
        ((o0) lVar.f221714a).i(false);
    }
}
