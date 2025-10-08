package wd3;

import java.util.ArrayList;
import tw4.c1;

/* loaded from: classes10.dex */
public class p implements c1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f391241a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q f391242b;

    public p(q qVar, int i16) {
        this.f391242b = qVar;
        this.f391241a = i16;
    }

    @Override // tw4.c1
    public void l(int i16) {
        if (i16 != 0) {
            return;
        }
        q qVar = this.f391242b;
        ud3.o oVar = (ud3.o) ((ArrayList) qVar.f391243d.f144053h).get(this.f391241a);
        if (oVar != null) {
            qVar.f391243d.M6(oVar.f372438d, oVar.A, 1);
        }
    }
}
