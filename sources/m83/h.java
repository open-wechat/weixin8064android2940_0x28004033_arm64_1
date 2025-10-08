package m83;

import android.graphics.Rect;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public final class h implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d */
    public final /* synthetic */ i f303436d;

    public h(i iVar) {
        this.f303436d = iVar;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        FrameLayout frameLayout;
        fn0.b bVar = new fn0.b(null, null, false, 0, 0, null, null, 0, 0, null, null, null, false, null, null, 0, 65535, null);
        i iVar = this.f303436d;
        if (iVar.getMCurrentPageWidth() == 0) {
            FrameLayout mEditLayout = iVar.getMEditLayout();
            if ((mEditLayout != null && iVar.getMCurrentPageWidth() == mEditLayout.getMeasuredWidth()) && iVar.getMCurrentPageHeight() == 0) {
                FrameLayout mEditLayout2 = iVar.getMEditLayout();
                if (mEditLayout2 != null && iVar.getMCurrentPageHeight() == mEditLayout2.getMeasuredHeight()) {
                    return;
                }
            }
        }
        ViewTreeObserver viewTreeObserver = iVar.getViewTreeObserver();
        if (viewTreeObserver != null) {
            viewTreeObserver.removeOnGlobalLayoutListener(this);
        }
        FrameLayout mEditLayout3 = iVar.getMEditLayout();
        iVar.setMCurrentPageWidth(mEditLayout3 != null ? mEditLayout3.getMeasuredWidth() : 0);
        FrameLayout mEditLayout4 = iVar.getMEditLayout();
        iVar.setMCurrentPageHeight(mEditLayout4 != null ? mEditLayout4.getMeasuredHeight() : 0);
        FrameLayout mEditLayout5 = iVar.getMEditLayout();
        int measuredWidth = mEditLayout5 != null ? mEditLayout5.getMeasuredWidth() : 0;
        FrameLayout mEditLayout6 = iVar.getMEditLayout();
        bVar.f231937o = new Rect(0, 0, measuredWidth, mEditLayout6 != null ? mEditLayout6.getMeasuredHeight() : 0);
        bVar.f231938p = iVar.getResources().getColor(R.color.a0);
        c multiTalkStrokeContext = iVar.getMultiTalkStrokeContext();
        if (multiTalkStrokeContext != null) {
            multiTalkStrokeContext.b(bVar, null);
        }
        c multiTalkStrokeContext2 = iVar.getMultiTalkStrokeContext();
        if (multiTalkStrokeContext2 != null && (frameLayout = multiTalkStrokeContext2.f303397b) != null) {
            frameLayout.setVisibility(0);
        }
        c multiTalkStrokeContext3 = iVar.getMultiTalkStrokeContext();
        if (multiTalkStrokeContext3 != null) {
            multiTalkStrokeContext3.f303399d = iVar.getMCurrentPageHeight();
        }
        c multiTalkStrokeContext4 = iVar.getMultiTalkStrokeContext();
        if (multiTalkStrokeContext4 != null) {
            multiTalkStrokeContext4.f303398c = iVar.getMCurrentPageWidth();
        }
        c multiTalkStrokeContext5 = iVar.getMultiTalkStrokeContext();
        if (multiTalkStrokeContext5 != null) {
            multiTalkStrokeContext5.c(1.0f, 0, 0, false, false);
        }
        iVar.s(true);
    }
}
