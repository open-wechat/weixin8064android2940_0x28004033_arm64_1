package o3;

import java.util.ArrayList;

/* loaded from: classes15.dex */
public class s {

    /* renamed from: a, reason: collision with root package name */
    public int f316233a;

    /* renamed from: b, reason: collision with root package name */
    public int f316234b;

    /* renamed from: c, reason: collision with root package name */
    public int f316235c;

    /* renamed from: d, reason: collision with root package name */
    public int f316236d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f316237e = new ArrayList();

    public s(i iVar) {
        this.f316233a = iVar.I;
        this.f316234b = iVar.f316146J;
        this.f316235c = iVar.l();
        this.f316236d = iVar.h();
        ArrayList arrayListG = iVar.g();
        int size = arrayListG.size();
        for (int i16 = 0; i16 < size; i16++) {
            this.f316237e.add(new r((g) arrayListG.get(i16)));
        }
    }
}
