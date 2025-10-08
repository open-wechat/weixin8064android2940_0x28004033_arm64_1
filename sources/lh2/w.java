package lh2;

import android.content.DialogInterface;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.s1;
import com.tencent.mm.plugin.finder.nearby.person.NearbyPersonV1UIC;
import rg0.j1;

/* loaded from: classes9.dex */
public final class w implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NearbyPersonV1UIC f298169d;

    public w(NearbyPersonV1UIC nearbyPersonV1UIC) {
        this.f298169d = nearbyPersonV1UIC;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        s1 s1VarD = j1.d();
        Object obj = this.f298169d.f298126e;
        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.modelbase.NetSceneBase");
        s1VarD.d((n1) obj);
    }
}
