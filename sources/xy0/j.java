package xy0;

import java.text.ParseException;

/* loaded from: classes14.dex */
public class j implements ry0.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f428327a;

    public j(n nVar) {
        this.f428327a = nVar;
    }

    @Override // ry0.b
    public void onItemSelected(int i16) throws ParseException {
        int i17 = i16 + 1;
        n nVar = this.f428327a;
        int i18 = nVar.f428342k;
        int i19 = nVar.f428343l;
        n nVar2 = this.f428327a;
        if (i18 == i19) {
            int i26 = nVar.f428344m;
            int i27 = (i17 + i26) - 1;
            int i28 = nVar.f428345n;
            if (i26 == i28) {
                n.a(nVar, nVar.f428352u, i27, nVar.f428346o, nVar.f428347p, nVar.f428356y, nVar.f428357z);
            } else if (i26 == i27) {
                n.a(nVar, nVar.f428352u, i27, nVar.f428346o, 31, nVar.f428356y, nVar.f428357z);
            } else if (i28 == i27) {
                n.a(nVar, nVar.f428352u, i27, 1, nVar.f428347p, nVar.f428356y, nVar.f428357z);
            } else {
                n.a(nVar, nVar.f428352u, i27, 1, 31, nVar.f428356y, nVar.f428357z);
            }
        } else {
            int i29 = nVar.f428352u;
            if (i29 == i18) {
                int i36 = nVar.f428344m;
                int i37 = (i17 + i36) - 1;
                if (i37 == i36) {
                    n.a(nVar, i29, i37, nVar.f428346o, 31, nVar.f428356y, nVar.f428357z);
                } else {
                    n.a(nVar, i29, i37, 1, 31, nVar.f428356y, nVar.f428357z);
                }
            } else if (i29 != i19) {
                n.a(nVar, i29, i17, 1, 31, nVar.f428356y, nVar.f428357z);
            } else if (i17 == nVar.f428345n) {
                n.a(nVar, i29, nVar.f428334c.getCurrentItem() + 1, 1, nVar2.f428347p, nVar2.f428356y, nVar2.f428357z);
            } else {
                n.a(nVar, i29, nVar.f428334c.getCurrentItem() + 1, 1, 31, nVar2.f428356y, nVar2.f428357z);
            }
        }
        wy0.a aVar = nVar2.f428355x;
        if (aVar != null) {
            ((f) aVar).a();
        }
    }
}
