package fr;

import android.content.DialogInterface;
import androidx.appcompat.app.AppCompatActivity;
import d05.z;
import kotlin.jvm.internal.h0;
import kotlin.jvm.internal.o;
import wq4.a83;

/* loaded from: classes3.dex */
public final class k implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.f f232877d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n f232878e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f232879f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h0 f232880g;

    public k(com.tencent.mm.modelbase.f fVar, n nVar, String str, h0 h0Var) {
        this.f232877d = fVar;
        this.f232878e = nVar;
        this.f232879f = str;
        this.f232880g = h0Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        int i17 = this.f232877d.f66521b;
        String reportSessionId = this.f232879f;
        n nVar = this.f232878e;
        if (i17 == -3402) {
            AppCompatActivity activity = nVar.getActivity();
            o.g(activity, "activity");
            i iVar = (i) z.f207384a.a(activity).a(i.class);
            iVar.getClass();
            o.g(reportSessionId, "reportSessionId");
            AppCompatActivity activity2 = iVar.getActivity();
            o.g(activity2, "activity");
            iVar.f232875d = ((j) z.f207384a.a(activity2).a(j.class)).I3();
            new a83().b().j().K(new h(iVar, reportSessionId));
        }
        n.B3(nVar, reportSessionId, (String) this.f232880g.f292782d, nVar.f232888e);
    }
}
