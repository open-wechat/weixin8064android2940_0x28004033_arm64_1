package nb3;

import android.widget.ScrollView;

/* loaded from: classes12.dex */
public final class a implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f309635d;

    /* renamed from: e */
    public final /* synthetic */ d f309636e;

    public a(int i16, d dVar) {
        this.f309635d = i16;
        this.f309636e = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ScrollView scrollViewJ3;
        d dVar = this.f309636e;
        int scrollY = this.f309635d - dVar.J3().getScrollY();
        if (scrollY <= 0 || (scrollViewJ3 = dVar.J3()) == null) {
            return;
        }
        scrollViewJ3.smoothScrollBy(0, scrollY);
    }
}
