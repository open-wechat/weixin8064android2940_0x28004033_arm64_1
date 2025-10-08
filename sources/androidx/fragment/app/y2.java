package androidx.fragment.app;

import android.view.View;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public class y2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f7195d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f7196e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ArrayList f7197f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ArrayList f7198g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ArrayList f7199h;

    public y2(b3 b3Var, int i16, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4) {
        this.f7195d = i16;
        this.f7196e = arrayList;
        this.f7197f = arrayList2;
        this.f7198g = arrayList3;
        this.f7199h = arrayList4;
    }

    @Override // java.lang.Runnable
    public void run() {
        for (int i16 = 0; i16 < this.f7195d; i16++) {
            View view = (View) this.f7196e.get(i16);
            String str = (String) this.f7197f.get(i16);
            WeakHashMap weakHashMap = g4.o1.f235921a;
            g4.d1.v(view, str);
            g4.d1.v((View) this.f7198g.get(i16), (String) this.f7199h.get(i16));
        }
    }
}
