package q2;

/* loaded from: classes12.dex */
public final class l1 {

    /* renamed from: a, reason: collision with root package name */
    public final k1.i f332418a = new k1.i(new w[16], 0);

    public final void a(w wVar) {
        k1.i iVar;
        int i16;
        int i17 = 0;
        if (wVar.f332490o == c0.Idle && !wVar.Y && !wVar.X && wVar.A && (iVar = wVar.U) != null && (i16 = iVar.f285542f) > 0) {
            Object[] objArr = iVar.f285540d;
            int i18 = 0;
            do {
                oh5.l lVar = (oh5.l) objArr[i18];
                ((o2.d1) lVar.f319908e).j((o2.z) lVar.f319907d);
                i18++;
            } while (i18 < i16);
        }
        wVar.V = false;
        k1.i iVarR = wVar.r();
        int i19 = iVarR.f285542f;
        if (i19 > 0) {
            Object[] objArr2 = iVarR.f285540d;
            do {
                a((w) objArr2[i17]);
                i17++;
            } while (i17 < i19);
        }
    }
}
