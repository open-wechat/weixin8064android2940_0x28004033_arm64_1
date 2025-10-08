package br4;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes.dex */
public final class m implements u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f17541d;

    public m(p pVar) {
        this.f17541d = pVar;
    }

    @Override // com.tencent.mm.modelbase.u0
    public final void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        n1Var.getType();
        x3.h(new l(this.f17541d, n1Var, i17, i16));
    }
}
