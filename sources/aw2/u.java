package aw2;

import android.graphics.Bitmap;
import android.widget.ImageView;
import bv4.n0;
import cs.q0;
import ds.i0;
import ht4.o0;
import ht4.u0;
import java.lang.ref.WeakReference;

/* loaded from: classes9.dex */
public class u implements o0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f10138d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f10139e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ WeakReference f10140f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ y f10141g;

    public u(y yVar, String str, float f16, WeakReference weakReference) {
        this.f10141g = yVar;
        this.f10138d = str;
        this.f10139e = f16;
        this.f10140f = weakReference;
    }

    @Override // ht4.o0
    public void onNotifyChange(String str, u0 u0Var) {
        String str2 = this.f10138d;
        if (str2.equals(str)) {
            Bitmap bitmapGa = ((cs.c) ((i0) n0.c(i0.class))).ga(str2, 1, this.f10139e);
            if (bitmapGa != null) {
                WeakReference weakReference = this.f10140f;
                if (weakReference != null && weakReference.get() != null) {
                    ((ImageView) weakReference.get()).setImageBitmap(bitmapGa);
                }
                ((mn0.h) this.f10141g.f10160c).put(str2, bitmapGa);
                ((q0) ((ds.q0) n0.c(ds.q0.class))).getClass();
                qd3.p.sa().remove(this);
            }
        }
    }
}
