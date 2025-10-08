package po2;

import com.tencent.mm.plugin.finder.view.tabcomp.FinderTabLayout;
import g4.o1;
import g4.y0;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public class q implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ t f329226d;

    public q(t tVar) {
        this.f329226d = tVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        t tVar = this.f329226d;
        int childCount = tVar.getChildCount();
        if (childCount % 2 == 0) {
            return;
        }
        int i16 = childCount / 2;
        int paddingStart = tVar.getPaddingStart();
        int paddingEnd = tVar.getPaddingEnd();
        int width = 0;
        int width2 = 0;
        for (int i17 = 0; i17 < i16; i17++) {
            width2 += tVar.getChildAt(i17).getWidth() + paddingStart;
        }
        while (true) {
            i16++;
            if (i16 >= childCount) {
                break;
            } else {
                width += tVar.getChildAt(i16).getWidth() + paddingEnd;
            }
        }
        FinderTabLayout finderTabLayout = tVar.f329243p;
        if (width2 > width) {
            int i18 = (paddingEnd + width2) - width;
            int i19 = finderTabLayout.f125060h;
            int i26 = finderTabLayout.f125061i;
            int i27 = finderTabLayout.f125063n;
            WeakHashMap weakHashMap = o1.f235921a;
            y0.k(tVar, i19, i26, i18, i27);
            return;
        }
        int i28 = (paddingStart + width) - width2;
        int i29 = finderTabLayout.f125061i;
        int i36 = finderTabLayout.f125062m;
        int i37 = finderTabLayout.f125063n;
        WeakHashMap weakHashMap2 = o1.f235921a;
        y0.k(tVar, i28, i29, i36, i37);
    }
}
