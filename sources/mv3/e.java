package mv3;

import android.animation.AnimatorSet;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.plugin.sns.ad.widget.animlabel.AnimLabelView;
import com.tencent.mm.plugin.sns.ad.widget.animlabel.LabelBackgroundView;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.storage.u;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;

/* loaded from: classes4.dex */
public final class e {

    /* renamed from: n, reason: collision with root package name */
    public static final a f307323n = new a(null);

    /* renamed from: a, reason: collision with root package name */
    public final String f307324a;

    /* renamed from: b, reason: collision with root package name */
    public final int f307325b;

    /* renamed from: c, reason: collision with root package name */
    public long f307326c;

    /* renamed from: d, reason: collision with root package name */
    public SnsInfo f307327d;

    /* renamed from: e, reason: collision with root package name */
    public u f307328e;

    /* renamed from: f, reason: collision with root package name */
    public final AnimLabelView f307329f;

    /* renamed from: g, reason: collision with root package name */
    public View f307330g;

    /* renamed from: h, reason: collision with root package name */
    public AnimatorSet f307331h;

    /* renamed from: i, reason: collision with root package name */
    public AnimatorSet f307332i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f307333j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f307334k;

    /* renamed from: l, reason: collision with root package name */
    public final c f307335l;

    /* renamed from: m, reason: collision with root package name */
    public final b f307336m;

    public e(AnimLabelView labelView) {
        o.g(labelView, "labelView");
        this.f307324a = "AnimLabelCtrl";
        this.f307325b = 1;
        this.f307329f = labelView;
        if (labelView.getVisibility() == 0) {
            labelView.setVisibility(4);
        }
        this.f307335l = new c(this, Looper.getMainLooper());
        this.f307336m = new b(this);
    }

    public final void a() {
        SnsMethodCalculate.markStartTimeMs("clear", "com.tencent.mm.plugin.sns.ad.widget.animlabel.AnimLabelCtrl");
        m2.j(this.f307324a, "clear", null);
        this.f307326c = 0L;
        this.f307327d = null;
        this.f307328e = null;
        d();
        this.f307333j = false;
        this.f307334k = false;
        this.f307335l.removeCallbacksAndMessages(null);
        SnsMethodCalculate.markEndTimeMs("clear", "com.tencent.mm.plugin.sns.ad.widget.animlabel.AnimLabelCtrl");
    }

    public final void b() {
        SnsMethodCalculate.markStartTimeMs("onVideoPlayEnd", "com.tencent.mm.plugin.sns.ad.widget.animlabel.AnimLabelCtrl");
        u uVar = this.f307328e;
        if (uVar == null) {
            SnsMethodCalculate.markEndTimeMs("onVideoPlayEnd", "com.tencent.mm.plugin.sns.ad.widget.animlabel.AnimLabelCtrl");
        } else {
            if (this.f307327d == null) {
                SnsMethodCalculate.markEndTimeMs("onVideoPlayEnd", "com.tencent.mm.plugin.sns.ad.widget.animlabel.AnimLabelCtrl");
                return;
            }
            if (uVar != null) {
                e(uVar.f156404c);
            }
            SnsMethodCalculate.markEndTimeMs("onVideoPlayEnd", "com.tencent.mm.plugin.sns.ad.widget.animlabel.AnimLabelCtrl");
        }
    }

    public final void c(long j16) {
        SnsMethodCalculate.markStartTimeMs("onVideoPlaying", "com.tencent.mm.plugin.sns.ad.widget.animlabel.AnimLabelCtrl");
        if (this.f307328e == null) {
            SnsMethodCalculate.markEndTimeMs("onVideoPlaying", "com.tencent.mm.plugin.sns.ad.widget.animlabel.AnimLabelCtrl");
        } else if (this.f307327d == null) {
            SnsMethodCalculate.markEndTimeMs("onVideoPlaying", "com.tencent.mm.plugin.sns.ad.widget.animlabel.AnimLabelCtrl");
        } else {
            e((int) j16);
            SnsMethodCalculate.markEndTimeMs("onVideoPlaying", "com.tencent.mm.plugin.sns.ad.widget.animlabel.AnimLabelCtrl");
        }
    }

    public final void d() {
        SnsMethodCalculate.markStartTimeMs("resetViewState", "com.tencent.mm.plugin.sns.ad.widget.animlabel.AnimLabelCtrl");
        m2.j(this.f307324a, "resetViewState", null);
        AnimLabelView animLabelView = this.f307329f;
        if (animLabelView.getVisibility() == 0) {
            animLabelView.setVisibility(4);
        }
        SnsMethodCalculate.markStartTimeMs("clear", "com.tencent.mm.plugin.sns.ad.widget.animlabel.AnimLabelView");
        AnimatorSet animatorSet = animLabelView.f153732n;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = animLabelView.f153733o;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        AnimatorSet animatorSet3 = animLabelView.f153734p;
        if (animatorSet3 != null) {
            animatorSet3.cancel();
        }
        SnsMethodCalculate.markStartTimeMs("stopBackgroundAnim", "com.tencent.mm.plugin.sns.ad.widget.animlabel.AnimLabelView");
        LabelBackgroundView labelBackgroundView = animLabelView.f153731m;
        if (labelBackgroundView == null) {
            o.o("mBackgroundView");
            throw null;
        }
        SnsMethodCalculate.markStartTimeMs("stopTranslateAnim", "com.tencent.mm.plugin.sns.ad.widget.animlabel.LabelBackgroundView");
        labelBackgroundView.f153742m = true;
        labelBackgroundView.invalidate();
        SnsMethodCalculate.markEndTimeMs("stopTranslateAnim", "com.tencent.mm.plugin.sns.ad.widget.animlabel.LabelBackgroundView");
        SnsMethodCalculate.markEndTimeMs("stopBackgroundAnim", "com.tencent.mm.plugin.sns.ad.widget.animlabel.AnimLabelView");
        View view = animLabelView.f153726e;
        if (view == null) {
            o.o("mContentView");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ad/widget/animlabel/AnimLabelView", "clear", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/sns/ad/widget/animlabel/AnimLabelView", "clear", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        View view2 = animLabelView.f153726e;
        if (view2 == null) {
            o.o("mContentView");
            throw null;
        }
        view2.setTranslationX(0.0f);
        ImageView imageView = animLabelView.f153730i;
        if (imageView == null) {
            o.o("mArrowIcon");
            throw null;
        }
        imageView.setAlpha(0.0f);
        ImageView imageView2 = animLabelView.f153730i;
        if (imageView2 == null) {
            o.o("mArrowIcon");
            throw null;
        }
        imageView2.setTranslationX(0.0f);
        SnsMethodCalculate.markEndTimeMs("clear", "com.tencent.mm.plugin.sns.ad.widget.animlabel.AnimLabelView");
        AnimatorSet animatorSet4 = this.f307331h;
        if (animatorSet4 != null) {
            animatorSet4.cancel();
        }
        AnimatorSet animatorSet5 = this.f307332i;
        if (animatorSet5 != null) {
            animatorSet5.cancel();
        }
        View view3 = this.f307330g;
        if (view3 != null) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList2);
            ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ad/widget/animlabel/AnimLabelCtrl", "resetViewState", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view3.setAlpha(((Float) arrayList2.get(0)).floatValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/sns/ad/widget/animlabel/AnimLabelCtrl", "resetViewState", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
        View view4 = this.f307330g;
        if (view4 != null) {
            view4.setTranslationX(0.0f);
        }
        SnsMethodCalculate.markEndTimeMs("resetViewState", "com.tencent.mm.plugin.sns.ad.widget.animlabel.AnimLabelCtrl");
    }

    public final void e(int i16) {
        SnsMethodCalculate.markStartTimeMs("sendPlayMsg", "com.tencent.mm.plugin.sns.ad.widget.animlabel.AnimLabelCtrl");
        Message messageObtain = Message.obtain();
        int i17 = this.f307325b;
        messageObtain.what = i17;
        messageObtain.arg1 = i16;
        c cVar = this.f307335l;
        cVar.removeMessages(i17);
        cVar.sendMessageDelayed(messageObtain, 50L);
        SnsMethodCalculate.markEndTimeMs("sendPlayMsg", "com.tencent.mm.plugin.sns.ad.widget.animlabel.AnimLabelCtrl");
    }
}
