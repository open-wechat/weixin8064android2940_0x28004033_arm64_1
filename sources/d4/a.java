package d4;

import android.graphics.Typeface;

/* loaded from: classes11.dex */
public class a implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ o f208019d;

    /* renamed from: e */
    public final /* synthetic */ Typeface f208020e;

    public a(c cVar, o oVar, Typeface typeface) {
        this.f208019d = oVar;
        this.f208020e = typeface;
    }

    @Override // java.lang.Runnable
    public void run() {
        w3.p pVar = ((x3.g) this.f208019d).f419674a;
        if (pVar != null) {
            pVar.d(this.f208020e);
        }
    }
}
