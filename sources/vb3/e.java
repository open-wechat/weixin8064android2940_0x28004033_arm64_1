package vb3;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import java.util.Collections;
import rg0.j1;
import wq4.n83;

/* loaded from: classes3.dex */
public class e implements u0 {

    /* renamed from: d */
    public final /* synthetic */ boolean f380838d;

    /* renamed from: e */
    public final /* synthetic */ yo4.e f380839e;

    public e(f fVar, boolean z16, yo4.e eVar) {
        this.f380838d = z16;
        this.f380839e = eVar;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (n1Var instanceof k) {
            j1.d().s(603, this);
            yo4.e eVar = this.f380839e;
            if (i16 == 0 && i17 == 0) {
                eVar.T1(this.f380838d ? ((n83) ((k) n1Var).f380863e.f66621b.f66604a).f405499s : ((n83) ((k) n1Var).f380863e.f66621b.f66604a).f405496p, ((n83) ((k) n1Var).f380863e.f66621b.f66604a).f405491h);
            } else {
                eVar.T1("", Collections.EMPTY_LIST);
            }
        }
    }
}
