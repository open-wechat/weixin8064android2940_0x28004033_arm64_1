package s74;

import android.view.View;

/* loaded from: classes9.dex */
public final class h0 implements qa0.x {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.l f353598a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f353599b;

    public h0(di5.l lVar, View view) {
        this.f353598a = lVar;
        this.f353599b = view;
    }

    @Override // qa0.x
    public void a(qa0.z zVar) {
        ah0.v.V(new g0(zVar, this.f353599b));
        di5.l lVar = this.f353598a;
        if (lVar != null) {
            lVar.invoke(Boolean.valueOf(zVar != null));
        }
    }
}
