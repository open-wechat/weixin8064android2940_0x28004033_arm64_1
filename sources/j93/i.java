package j93;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.multitask.ui.base.MultiTaskSnapViewWrapper;
import com.tencent.mm.plugin.multitask.ui.base.MultiTaskViewPager;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.lk;
import kotlin.jvm.internal.o;
import u3.j;
import wq4.r30;
import wq4.yf4;

/* loaded from: classes9.dex */
public class i implements s83.d {

    /* renamed from: a, reason: collision with root package name */
    public final Activity f278684a;

    /* renamed from: b, reason: collision with root package name */
    public MultiTaskViewPager f278685b;

    /* renamed from: c, reason: collision with root package name */
    public b93.e f278686c;

    /* renamed from: d, reason: collision with root package name */
    public FrameLayout f278687d;

    /* renamed from: e, reason: collision with root package name */
    public int f278688e;

    public i(Activity activity) {
        this.f278684a = activity;
    }

    public void a(s83.c cVar, b93.e eVar) {
        yf4 yf4Var;
        MultiTaskSnapViewWrapper multiTaskSnapViewWrapper = null;
        View contentView = cVar != null ? cVar.getContentView() : null;
        if (contentView == null || contentView.getParent() == null) {
            m2.j("MicroMsg.MultiTaskWrapper", "addMultiTaskWrapper, contentView is null", null);
            return;
        }
        Bitmap bitmapB = eVar != null ? eVar.b() : null;
        if (bitmapB == null || bitmapB.isRecycled()) {
            m2.j("MicroMsg.MultiTaskWrapper", "addMultiTaskWrapper, bitmap is null or recycle", null);
            return;
        }
        if (contentView.getParent() == null) {
            m2.j("MicroMsg.MultiTaskWrapper", "addMultiTaskWrapper, contentView parent is null", null);
            return;
        }
        this.f278686c = eVar;
        ViewParent parent = contentView.getParent();
        o.e(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) parent;
        int iIndexOfChild = viewGroup.indexOfChild(contentView);
        viewGroup.removeView(contentView);
        ViewGroup.LayoutParams layoutParams = contentView.getLayoutParams();
        View view = new View(contentView.getContext());
        Activity activity = this.f278684a;
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(lk.a(activity, 15), -1);
        layoutParams2.gravity = 5;
        view.setLayoutParams(layoutParams2);
        g gVar = new g(this, view, contentView.getContext());
        this.f278687d = gVar;
        gVar.addView(contentView);
        gVar.addView(view);
        MultiTaskViewPager multiTaskViewPager = new MultiTaskViewPager(activity);
        multiTaskViewPager.setCanSlide(true);
        r30 r30Var = ((b93.b) eVar).f13398b;
        int integer = (r30Var == null || (yf4Var = (yf4) r30Var.getCustom(0)) == null) ? 0 : yf4Var.getInteger(9);
        boolean z16 = integer != 0 ? integer == 1 : !(((b93.b) eVar) instanceof com.tencent.mm.plugin.wenote.multitask.e);
        if (activity != null) {
            multiTaskSnapViewWrapper = new MultiTaskSnapViewWrapper(activity);
            multiTaskSnapViewWrapper.setFullScreen(z16);
        }
        if (multiTaskSnapViewWrapper != null) {
            Context context = multiTaskViewPager.getContext();
            Object obj = j.f369215a;
            multiTaskSnapViewWrapper.setBackgroundColor(u3.f.a(context, R.color.f35331b));
        }
        o.e(multiTaskSnapViewWrapper, "null cannot be cast to non-null type com.tencent.mm.plugin.multitask.ui.base.IMultiTaskView");
        multiTaskSnapViewWrapper.setBitmap(bitmapB);
        multiTaskViewPager.setAdapter(new f(this, gVar, multiTaskSnapViewWrapper.getView()));
        multiTaskViewPager.addView(this.f278687d);
        s93.b bVar = s93.b.f354099a;
        multiTaskViewPager.setPageMargin(s93.b.f354100b);
        multiTaskViewPager.setPageMarginDrawable(R.color.f36279zh);
        multiTaskViewPager.setCurrentItem(0, false);
        this.f278685b = multiTaskViewPager;
        Boolean boolI = eVar.i();
        boolean zBooleanValue = boolI != null ? boolI.booleanValue() : false;
        MultiTaskViewPager multiTaskViewPager2 = this.f278685b;
        if (multiTaskViewPager2 != null) {
            multiTaskViewPager2.setCanOnlySlideBySide(!zBooleanValue);
        }
        viewGroup.addView(this.f278685b, iIndexOfChild, layoutParams);
        MultiTaskViewPager multiTaskViewPager3 = this.f278685b;
        if (multiTaskViewPager3 != null) {
            multiTaskViewPager3.setOnPageChangeListener(new h(this));
        }
    }
}
