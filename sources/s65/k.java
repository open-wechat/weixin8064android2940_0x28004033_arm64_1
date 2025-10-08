package s65;

import android.graphics.Rect;
import com.tencent.mm.R;

/* loaded from: classes6.dex */
public class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f352540d;

    public k(h hVar) {
        this.f352540d = hVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        int bottom;
        Rect rect = new Rect();
        h hVar = this.f352540d;
        hVar.getWindowVisibleDisplayFrame(rect);
        boolean z16 = hVar.getBottom() - rect.bottom >= 300;
        hVar.getResources().getDisplayMetrics();
        if (z16) {
            bottom = (hVar.getBottom() - com.tencent.mm.sdk.platformtools.r4.H(com.tencent.mm.sdk.platformtools.a3.e()).getInt("com.tencent.mm.compatible.util.keybord.height", 0)) - ((int) hVar.getResources().getDimension(R.dimen.f37068sk));
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BaseDrawingView", "[onKeyboardChanged] height:%s", Integer.valueOf(bottom));
        } else {
            bottom = hVar.getBottom() - ((int) hVar.getResources().getDimension(R.dimen.f37068sk));
        }
        if (hVar.f352472t.getHeight() != bottom) {
            hVar.f352472t.setHeight(bottom);
        }
        hVar.getViewTreeObserver().removeOnGlobalLayoutListener(hVar);
        hVar.getViewTreeObserver().addOnGlobalLayoutListener(hVar);
    }
}
