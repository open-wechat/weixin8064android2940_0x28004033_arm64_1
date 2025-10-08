package vz0;

import android.content.DialogInterface;
import com.tencent.mm.modelbase.s1;
import com.tencent.mm.sdk.platformtools.m2;
import rg0.j1;

/* loaded from: classes13.dex */
public class g implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f387239d;

    public g(j jVar) {
        this.f387239d = jVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        m2.s("MicroMsg.DoInit", "do init canceled", null);
        s1 s1VarD = j1.d();
        j jVar = this.f387239d;
        s1VarD.d(jVar.f387249g);
        ((dv0.m0) jVar.f387249g).getClass();
        j1.d().s(139, jVar);
    }
}
