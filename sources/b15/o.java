package b15;

import androidx.lifecycle.k0;

/* loaded from: classes9.dex */
public final class o implements k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f11131d;

    public o(q qVar) {
        this.f11131d = qVar;
    }

    @Override // androidx.lifecycle.k0
    public final void onChanged(Object obj) {
        if (obj instanceof com.tencent.mm.plugin.finder.extension.reddot.a) {
            this.f11131d.a((com.tencent.mm.plugin.finder.extension.reddot.a) obj, false);
        }
    }
}
