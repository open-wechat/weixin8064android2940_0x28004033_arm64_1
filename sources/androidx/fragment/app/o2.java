package androidx.fragment.app;

import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public class o2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ b3 f7111d;

    /* renamed from: e */
    public final /* synthetic */ t0.b f7112e;

    /* renamed from: f */
    public final /* synthetic */ Object f7113f;

    /* renamed from: g */
    public final /* synthetic */ q2 f7114g;

    /* renamed from: h */
    public final /* synthetic */ ArrayList f7115h;

    /* renamed from: i */
    public final /* synthetic */ View f7116i;

    /* renamed from: m */
    public final /* synthetic */ Fragment f7117m;

    /* renamed from: n */
    public final /* synthetic */ Fragment f7118n;

    /* renamed from: o */
    public final /* synthetic */ boolean f7119o;

    /* renamed from: p */
    public final /* synthetic */ ArrayList f7120p;

    /* renamed from: q */
    public final /* synthetic */ Object f7121q;

    /* renamed from: r */
    public final /* synthetic */ Rect f7122r;

    public o2(b3 b3Var, t0.b bVar, Object obj, q2 q2Var, ArrayList arrayList, View view, Fragment fragment, Fragment fragment2, boolean z16, ArrayList arrayList2, Object obj2, Rect rect) {
        this.f7111d = b3Var;
        this.f7112e = bVar;
        this.f7113f = obj;
        this.f7114g = q2Var;
        this.f7115h = arrayList;
        this.f7116i = view;
        this.f7117m = fragment;
        this.f7118n = fragment2;
        this.f7119o = z16;
        this.f7120p = arrayList2;
        this.f7121q = obj2;
        this.f7122r = rect;
    }

    @Override // java.lang.Runnable
    public void run() {
        b3 b3Var = this.f7111d;
        t0.b bVar = this.f7112e;
        Object obj = this.f7113f;
        q2 q2Var = this.f7114g;
        t0.b bVarD = r2.d(b3Var, bVar, obj, q2Var);
        ArrayList arrayList = this.f7115h;
        if (bVarD != null) {
            arrayList.addAll(bVarD.values());
            arrayList.add(this.f7116i);
        }
        Fragment fragment = this.f7118n;
        Fragment fragment2 = this.f7117m;
        boolean z16 = this.f7119o;
        r2.c(fragment2, fragment, z16, bVarD, false);
        if (obj != null) {
            b3Var.w(obj, this.f7120p, arrayList);
            View viewH = r2.h(bVarD, q2Var, this.f7121q, z16);
            if (viewH != null) {
                b3Var.i(viewH, this.f7122r);
            }
        }
    }
}
