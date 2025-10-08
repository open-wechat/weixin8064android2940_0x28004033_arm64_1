package ge3;

import com.tencent.mm.R;
import com.tencent.mm.plugin.patmsg.ui.PatPopupWindow;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.lk;

/* loaded from: classes7.dex */
public class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f237796d;

    public k(l lVar) {
        this.f237796d = lVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        l lVar = this.f237796d;
        if (lVar.f237798e.isShowing()) {
            lVar.f237797d.getLocationInWindow(lVar.f237798e.f144103j);
            PatPopupWindow patPopupWindow = lVar.f237798e;
            int[] iArr = patPopupWindow.f144103j;
            patPopupWindow.f144099f = iArr[0];
            patPopupWindow.f144100g = (iArr[1] - patPopupWindow.f144094a.getMeasuredHeight()) + lk.e(a3.f181960a, R.dimen.f36550dv);
            PatPopupWindow patPopupWindow2 = lVar.f237798e;
            int i16 = patPopupWindow2.f144100g - patPopupWindow2.f144101h;
            if (Math.abs(i16) > 100) {
                m2.j("MicroMsg.PatPopupWindow", "update location  yDiff:%s", Integer.valueOf(i16));
                PatPopupWindow patPopupWindow3 = lVar.f237798e;
                int i17 = patPopupWindow3.f144099f;
                patPopupWindow3.update(i17 >= 100 ? i17 : 0, patPopupWindow3.f144100g, -1, -1);
            }
            PatPopupWindow patPopupWindow4 = lVar.f237798e;
            patPopupWindow4.f144101h = patPopupWindow4.f144100g;
        }
    }
}
