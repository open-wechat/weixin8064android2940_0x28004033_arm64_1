package aa4;

import com.tencent.mm.R;
import com.tencent.mm.plugin.topstory.ui.widget.TopStoryTipsPopupWindow;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.lk;

/* loaded from: classes9.dex */
public class b0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f2074d;

    public b0(c0 c0Var) {
        this.f2074d = c0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        c0 c0Var = this.f2074d;
        if (c0Var.f2078e.isShowing()) {
            c0Var.f2077d.getLocationInWindow(c0Var.f2078e.f165302j);
            TopStoryTipsPopupWindow topStoryTipsPopupWindow = c0Var.f2078e;
            int[] iArr = topStoryTipsPopupWindow.f165302j;
            topStoryTipsPopupWindow.f165298f = iArr[0];
            topStoryTipsPopupWindow.f165299g = (iArr[1] - topStoryTipsPopupWindow.f165293a.getMeasuredHeight()) + lk.e(a3.f181960a, R.dimen.f36550dv);
            TopStoryTipsPopupWindow topStoryTipsPopupWindow2 = c0Var.f2078e;
            int i16 = topStoryTipsPopupWindow2.f165299g - topStoryTipsPopupWindow2.f165300h;
            if (Math.abs(i16) > 100) {
                m2.j("MicroMsg.PatPopupWindow", "update location  yDiff:%s", Integer.valueOf(i16));
                TopStoryTipsPopupWindow topStoryTipsPopupWindow3 = c0Var.f2078e;
                int i17 = topStoryTipsPopupWindow3.f165298f;
                topStoryTipsPopupWindow3.update(i17 >= 100 ? i17 : 0, topStoryTipsPopupWindow3.f165299g, -1, -1);
            }
            TopStoryTipsPopupWindow topStoryTipsPopupWindow4 = c0Var.f2078e;
            topStoryTipsPopupWindow4.f165300h = topStoryTipsPopupWindow4.f165299g;
        }
    }
}
