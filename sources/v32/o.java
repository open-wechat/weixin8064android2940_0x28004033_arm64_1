package v32;

import android.content.Intent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.Scroller;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.FinderLiveBubbleLayoutCompatSlideEnter;
import com.tencent.mm.plugin.finder.view.ub;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashSet;
import org.json.JSONException;
import x52.nl;

/* loaded from: classes3.dex */
public final class o extends u42.c implements v42.g {

    /* renamed from: f */
    public static final HashSet f378024f = new HashSet();

    /* renamed from: e */
    public final String f378025e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(u42.g store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f378025e = "Finder.LiveMediaClickController";
    }

    @Override // u42.c
    public void F3(View view, Intent intent) throws JSONException {
        FinderLiveBubbleLayoutCompatSlideEnter finderLiveBubbleLayoutCompatSlideEnter;
        kotlin.jvm.internal.o.g(view, "view");
        m2.j(this.f378025e, "onMediaClick", null);
        nl nlVar = nl.f420402a;
        if (((Number) ((o32.g) ((oh5.n) nl.J6).getValue()).p()).intValue() != 1) {
            if (intent == null) {
                intent = new Intent();
            }
            M3(view, intent);
            return;
        }
        s0 s0Var = this.f369882d.f369890i;
        if (s0Var == null || (finderLiveBubbleLayoutCompatSlideEnter = (FinderLiveBubbleLayoutCompatSlideEnter) s0Var.n(R.id.szd)) == null) {
            return;
        }
        m2.j("FinderLiveBubbleLayoutCompatSlideEnter", "onSingleTap", null);
        m2.j("FinderLiveBubbleLayoutCompatSlideEnter", "scrollToSecondPage position=" + finderLiveBubbleLayoutCompatSlideEnter.I, null);
        Scroller scroller = finderLiveBubbleLayoutCompatSlideEnter.C;
        if (scroller != null) {
            FrameLayout frameLayout = finderLiveBubbleLayoutCompatSlideEnter.D;
            scroller.startScroll(frameLayout != null ? (int) frameLayout.getX() : 0, 0, -finderLiveBubbleLayoutCompatSlideEnter.getWidth(), 0, 500);
        }
        finderLiveBubbleLayoutCompatSlideEnter.invalidate();
        finderLiveBubbleLayoutCompatSlideEnter.I = 1;
        finderLiveBubbleLayoutCompatSlideEnter.e(1);
        finderLiveBubbleLayoutCompatSlideEnter.postDelayed(new ub(finderLiveBubbleLayoutCompatSlideEnter), 300L);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:401:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:416:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:417:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:420:0x037e  */
    /* JADX WARN: Removed duplicated region for block: B:421:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:424:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:427:0x0399  */
    /* JADX WARN: Removed duplicated region for block: B:428:0x03a4  */
    /* JADX WARN: Removed duplicated region for block: B:432:0x03b0  */
    /* JADX WARN: Removed duplicated region for block: B:476:0x04cb  */
    /* JADX WARN: Removed duplicated region for block: B:533:0x0716  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void M3(android.view.View r40, android.content.Intent r41) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1940
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: v32.o.M3(android.view.View, android.content.Intent):void");
    }
}
