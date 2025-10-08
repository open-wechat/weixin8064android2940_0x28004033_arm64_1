package br4;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes9.dex */
public final class d implements u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f17527d;

    public d(p pVar) {
        this.f17527d = pVar;
    }

    @Override // com.tencent.mm.modelbase.u0
    public final void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        x3.h(new c(this.f17527d));
    }
}
