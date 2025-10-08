package androidx.fragment.app;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public class m2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Object f7067d;

    /* renamed from: e */
    public final /* synthetic */ b3 f7068e;

    /* renamed from: f */
    public final /* synthetic */ View f7069f;

    /* renamed from: g */
    public final /* synthetic */ Fragment f7070g;

    /* renamed from: h */
    public final /* synthetic */ ArrayList f7071h;

    /* renamed from: i */
    public final /* synthetic */ ArrayList f7072i;

    /* renamed from: m */
    public final /* synthetic */ ArrayList f7073m;

    /* renamed from: n */
    public final /* synthetic */ Object f7074n;

    public m2(Object obj, b3 b3Var, View view, Fragment fragment, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, Object obj2) {
        this.f7067d = obj;
        this.f7068e = b3Var;
        this.f7069f = view;
        this.f7070g = fragment;
        this.f7071h = arrayList;
        this.f7072i = arrayList2;
        this.f7073m = arrayList3;
        this.f7074n = obj2;
    }

    @Override // java.lang.Runnable
    public void run() {
        b3 b3Var = this.f7068e;
        View view = this.f7069f;
        Object obj = this.f7067d;
        if (obj != null) {
            b3Var.n(obj, view);
            this.f7072i.addAll(r2.g(b3Var, obj, this.f7070g, this.f7071h, view));
        }
        ArrayList arrayList = this.f7073m;
        if (arrayList != null) {
            Object obj2 = this.f7074n;
            if (obj2 != null) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(view);
                b3Var.o(obj2, arrayList, arrayList2);
            }
            arrayList.clear();
            arrayList.add(view);
        }
    }
}
