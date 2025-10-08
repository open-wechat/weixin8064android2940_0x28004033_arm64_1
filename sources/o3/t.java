package o3;

import java.util.ArrayList;

/* loaded from: classes15.dex */
public abstract class t extends i {

    /* renamed from: i0, reason: collision with root package name */
    public ArrayList f316238i0 = new ArrayList();

    public abstract void A();

    @Override // o3.i
    public void p() {
        this.f316238i0.clear();
        super.p();
    }

    @Override // o3.i
    public void r(n3.c cVar) {
        super.r(cVar);
        int size = this.f316238i0.size();
        for (int i16 = 0; i16 < size; i16++) {
            ((i) this.f316238i0.get(i16)).r(cVar);
        }
    }

    @Override // o3.i
    public void v(int i16, int i17) {
        this.O = i16;
        this.P = i17;
        int size = this.f316238i0.size();
        for (int i18 = 0; i18 < size; i18++) {
            ((i) this.f316238i0.get(i18)).v(this.I + this.O, this.f316146J + this.P);
        }
    }

    @Override // o3.i
    public void y() {
        super.y();
        ArrayList arrayList = this.f316238i0;
        if (arrayList == null) {
            return;
        }
        int size = arrayList.size();
        for (int i16 = 0; i16 < size; i16++) {
            i iVar = (i) this.f316238i0.get(i16);
            iVar.v(this.M + this.O, this.N + this.P);
            if (!(iVar instanceof j)) {
                iVar.y();
            }
        }
    }
}
