package gq;

import android.view.View;

/* loaded from: classes10.dex */
public final class f implements jq.e0 {

    /* renamed from: a */
    public final /* synthetic */ g f255196a;

    /* renamed from: b */
    public final /* synthetic */ View f255197b;

    public f(g gVar, View view) {
        this.f255196a = gVar;
        this.f255197b = view;
    }

    @Override // jq.e0
    public void a(int i16) {
        g gVar = this.f255196a;
        if (g.i(gVar).e() && this.f255197b.isAttachedToWindow()) {
            g.i(gVar).c();
        }
    }
}
