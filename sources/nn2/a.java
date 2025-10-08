package nn2;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.AlphaAnimation;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.video.FinderRecordPluginLayout;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;

/* loaded from: classes2.dex */
public final class a implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d */
    public final /* synthetic */ View f312833d;

    /* renamed from: e */
    public final /* synthetic */ int f312834e;

    /* renamed from: f */
    public final /* synthetic */ FinderRecordPluginLayout f312835f;

    /* renamed from: g */
    public final /* synthetic */ int f312836g;

    /* renamed from: h */
    public final /* synthetic */ RelativeLayout.LayoutParams f312837h;

    /* renamed from: i */
    public final /* synthetic */ RelativeLayout.LayoutParams f312838i;

    /* renamed from: m */
    public final /* synthetic */ RelativeLayout.LayoutParams f312839m;

    /* renamed from: n */
    public final /* synthetic */ View f312840n;

    /* renamed from: o */
    public final /* synthetic */ Rect f312841o;

    /* renamed from: p */
    public final /* synthetic */ View f312842p;

    /* renamed from: q */
    public final /* synthetic */ View f312843q;

    /* renamed from: r */
    public final /* synthetic */ View f312844r;

    public a(View view, int i16, FinderRecordPluginLayout finderRecordPluginLayout, int i17, RelativeLayout.LayoutParams layoutParams, RelativeLayout.LayoutParams layoutParams2, RelativeLayout.LayoutParams layoutParams3, View view2, Rect rect, View view3, View view4, View view5) {
        this.f312833d = view;
        this.f312834e = i16;
        this.f312835f = finderRecordPluginLayout;
        this.f312836g = i17;
        this.f312837h = layoutParams;
        this.f312838i = layoutParams2;
        this.f312839m = layoutParams3;
        this.f312840n = view2;
        this.f312841o = rect;
        this.f312842p = view3;
        this.f312843q = view4;
        this.f312844r = view5;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        View view = this.f312833d;
        view.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        int height = (this.f312834e - view.getHeight()) / 2;
        m2.j("MicroMsg.FinderRecordLayoutUtil", "blackHeight " + height, null);
        FinderRecordPluginLayout finderRecordPluginLayout = this.f312835f;
        int iH = is4.a.h(finderRecordPluginLayout.getContext(), R.dimen.cz);
        View view2 = this.f312842p;
        View view3 = this.f312840n;
        RelativeLayout.LayoutParams layoutParams = this.f312839m;
        RelativeLayout.LayoutParams layoutParams2 = this.f312838i;
        RelativeLayout.LayoutParams layoutParams3 = this.f312837h;
        if (height < iH) {
            m2.j("MicroMsg.FinderRecordLayoutUtil", "blackHeight <3A", null);
        } else {
            int iH2 = is4.a.h(finderRecordPluginLayout.getContext(), R.dimen.df);
            int i16 = this.f312836g;
            if (height < iH2) {
                m2.j("MicroMsg.FinderRecordLayoutUtil", "blackHeight 3A - 6A", null);
                layoutParams3.bottomMargin = is4.a.h(finderRecordPluginLayout.getContext(), R.dimen.cn);
                layoutParams2.bottomMargin = (height - i16) + is4.a.h(finderRecordPluginLayout.getContext(), R.dimen.bl);
                layoutParams.topMargin = height;
            } else {
                m2.j("MicroMsg.FinderRecordLayoutUtil", "blackHeight  >6A", null);
                int iH3 = (height - is4.a.h(finderRecordPluginLayout.getContext(), R.dimen.c9)) - view3.getHeight();
                if (iH3 - this.f312841o.top > 0) {
                    layoutParams.topMargin = iH3;
                } else {
                    layoutParams.topMargin = is4.a.h(finderRecordPluginLayout.getContext(), R.dimen.c9) + height;
                }
                if (height - i16 >= is4.a.h(finderRecordPluginLayout.getContext(), R.dimen.df)) {
                    layoutParams3.bottomMargin = is4.a.h(finderRecordPluginLayout.getContext(), R.dimen.db);
                    layoutParams2.bottomMargin = (height - view2.getHeight()) - i16;
                } else {
                    layoutParams3.bottomMargin = is4.a.h(finderRecordPluginLayout.getContext(), R.dimen.cn);
                    layoutParams2.bottomMargin = (height - i16) + is4.a.h(finderRecordPluginLayout.getContext(), R.dimen.bl);
                }
            }
        }
        view3.setLayoutParams(layoutParams);
        this.f312843q.setLayoutParams(layoutParams3);
        view2.setLayoutParams(layoutParams2);
        View view4 = this.f312844r;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view4, arrayList.toArray(), "com/tencent/mm/plugin/finder/video/util/FinderRecordLayoutUtilKt$reLayoutPluginOnce$1", "onGlobalLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view4, "com/tencent/mm/plugin/finder/video/util/FinderRecordLayoutUtilKt$reLayoutPluginOnce$1", "onGlobalLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation.setDuration(300L);
        alphaAnimation.setFillAfter(true);
        this.f312844r.startAnimation(alphaAnimation);
    }
}
