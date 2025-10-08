package m05;

import android.animation.Animator;
import android.util.SparseArray;

/* loaded from: classes7.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public final SparseArray f301890a = new SparseArray();

    /* renamed from: b, reason: collision with root package name */
    public final int f301891b = 250;

    /* renamed from: f, reason: collision with root package name */
    public boolean f301895f = true;

    /* renamed from: c, reason: collision with root package name */
    public long f301892c = -1;

    /* renamed from: d, reason: collision with root package name */
    public int f301893d = -1;

    /* renamed from: e, reason: collision with root package name */
    public int f301894e = -1;

    public b(c cVar) {
    }

    public void a() {
        int i16 = 0;
        while (true) {
            SparseArray sparseArray = this.f301890a;
            if (i16 >= sparseArray.size()) {
                sparseArray.clear();
                this.f301893d = -1;
                this.f301894e = -1;
                this.f301892c = -1L;
                this.f301895f = true;
                return;
            }
            ((Animator) sparseArray.get(sparseArray.keyAt(i16))).cancel();
            i16++;
        }
    }
}
