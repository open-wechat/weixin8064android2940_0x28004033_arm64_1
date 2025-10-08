package com.tencent.mm.roomsdk.model.factory;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;

/* loaded from: classes7.dex */
public class i implements u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f181786d;

    public i(j jVar) {
        this.f181786d = jVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        boolean z16 = n1Var instanceof ls4.a;
        j jVar = this.f181786d;
        if (z16) {
            jVar.getClass();
            ((ls4.a) n1Var).n(null);
        }
        jVar.getClass();
        if (i16 == 0 && i17 == 0) {
            ns4.b bVar = jVar.f181788b;
            if (bVar != null) {
                bVar.a(i16, i17, str, bVar);
                return;
            }
            return;
        }
        ns4.b bVar2 = jVar.f181789c;
        if (bVar2 != null) {
            bVar2.a(i16, i17, str, bVar2);
        }
    }
}
