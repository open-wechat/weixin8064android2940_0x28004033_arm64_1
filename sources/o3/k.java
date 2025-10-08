package o3;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* loaded from: classes15.dex */
public class k {

    /* renamed from: a, reason: collision with root package name */
    public final List f316198a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f316199b;

    /* renamed from: c, reason: collision with root package name */
    public final int[] f316200c;

    /* renamed from: d, reason: collision with root package name */
    public final List f316201d;

    /* renamed from: e, reason: collision with root package name */
    public final List f316202e;

    /* renamed from: f, reason: collision with root package name */
    public final HashSet f316203f;

    /* renamed from: g, reason: collision with root package name */
    public final HashSet f316204g;

    /* renamed from: h, reason: collision with root package name */
    public final List f316205h;

    /* renamed from: i, reason: collision with root package name */
    public final List f316206i;

    public k(List list) {
        this.f316199b = false;
        this.f316200c = new int[]{-1, -1};
        this.f316201d = new ArrayList();
        this.f316202e = new ArrayList();
        this.f316203f = new HashSet();
        this.f316204g = new HashSet();
        this.f316205h = new ArrayList();
        this.f316206i = new ArrayList();
        this.f316198a = list;
    }

    public void a(i iVar, int i16) {
        if (i16 == 0) {
            this.f316203f.add(iVar);
        } else if (i16 == 1) {
            this.f316204g.add(iVar);
        }
    }

    public final void b(ArrayList arrayList, i iVar) {
        if (iVar.f316152c0) {
            return;
        }
        arrayList.add(iVar);
        iVar.f316152c0 = true;
        if (iVar.o()) {
            return;
        }
        if (iVar instanceof m) {
            m mVar = (m) iVar;
            int i16 = mVar.f316213j0;
            for (int i17 = 0; i17 < i16; i17++) {
                b(arrayList, mVar.f316212i0[i17]);
            }
        }
        for (g gVar : iVar.A) {
            g gVar2 = gVar.f316135d;
            if (gVar2 != null) {
                i iVar2 = iVar.D;
                i iVar3 = gVar2.f316133b;
                if (iVar3 != iVar2) {
                    b(arrayList, iVar3);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(o3.i r9) {
        /*
            Method dump skipped, instructions count: 221
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: o3.k.c(o3.i):void");
    }

    public k(List list, boolean z16) {
        this.f316199b = false;
        this.f316200c = new int[]{-1, -1};
        this.f316201d = new ArrayList();
        this.f316202e = new ArrayList();
        this.f316203f = new HashSet();
        this.f316204g = new HashSet();
        this.f316205h = new ArrayList();
        this.f316206i = new ArrayList();
        this.f316198a = list;
        this.f316199b = z16;
    }
}
