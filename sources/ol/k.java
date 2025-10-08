package ol;

import com.tencent.mm.blink.FirstScreenFrameLayout;

/* loaded from: classes9.dex */
public class k implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FirstScreenFrameLayout f320419d;

    public k(FirstScreenFrameLayout firstScreenFrameLayout) {
        this.f320419d = firstScreenFrameLayout;
    }

    @Override // java.lang.Runnable
    public void run() {
        FirstScreenFrameLayout firstScreenFrameLayout = this.f320419d;
        l lVar = firstScreenFrameLayout.f60324d;
        if (lVar != null) {
            lVar.a();
            firstScreenFrameLayout.f60324d = null;
        }
    }
}
