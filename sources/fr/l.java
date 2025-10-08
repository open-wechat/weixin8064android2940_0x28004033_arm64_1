package fr;

import android.content.DialogInterface;
import kotlin.jvm.internal.h0;

/* loaded from: classes3.dex */
public final class l implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f232881d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f232882e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h0 f232883f;

    public l(n nVar, String str, h0 h0Var) {
        this.f232881d = nVar;
        this.f232882e = str;
        this.f232883f = h0Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        String str = (String) this.f232883f.f292782d;
        n nVar = this.f232881d;
        n.B3(nVar, this.f232882e, str, nVar.f232889f);
    }
}
