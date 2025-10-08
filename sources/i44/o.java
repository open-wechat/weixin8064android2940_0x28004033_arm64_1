package i44;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Vibrator;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.taskbar.ui.section.weapp.TaskBarSectionMyWeAppRecyclerView;
import com.tencent.mm.plugin.taskbar.ui.section.weapp.TaskBarSectionWeAppRecyclerView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.oj;

/* loaded from: classes9.dex */
public class o extends n0 {

    /* renamed from: p, reason: collision with root package name */
    public final FrameLayout f266827p;

    /* renamed from: q, reason: collision with root package name */
    public final RelativeLayout f266828q;

    /* renamed from: r, reason: collision with root package name */
    public final TextView f266829r;

    /* renamed from: s, reason: collision with root package name */
    public final LinearLayout f266830s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f266831t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f266832u;

    /* renamed from: v, reason: collision with root package name */
    public final Vibrator f266833v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(Context context, c44.b callback, int i16, AttributeSet attributeSet, int i17) throws Resources.NotFoundException {
        super(context, callback, i16, attributeSet, i17);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f266827p = (FrameLayout) getRoot().findViewById(R.id.ng6);
        RelativeLayout relativeLayout = (RelativeLayout) getRoot().findViewById(R.id.ng7);
        this.f266828q = relativeLayout;
        this.f266829r = (TextView) getRoot().findViewById(R.id.nga);
        this.f266830s = (LinearLayout) getRoot().findViewById(R.id.ng8);
        this.f266833v = (Vibrator) context.getSystemService("vibrator");
        relativeLayout.setBackgroundResource(oj.C() ? R.color.f35512du : R.color.f35511dt);
        getRecyclerView().setId(R.id.f43423nz0);
        getMoreView().setAccessibilityTraversalBefore(getRecyclerView().getId());
        i();
    }

    @Override // i44.n0, c44.h
    public void c() {
        TextView title = getTitle();
        ViewGroup.LayoutParams layoutParams = title != null ? title.getLayoutParams() : null;
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.topMargin = is4.a.f(getContext(), R.dimen.f36530db);
            getTitle().setLayoutParams(marginLayoutParams);
        }
    }

    @Override // i44.n0, c44.h
    public String e() {
        String string = getContext().getString(R.string.f46284rf);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }

    @Override // i44.n0
    public TaskBarSectionWeAppRecyclerView h() {
        return new TaskBarSectionMyWeAppRecyclerView(getContext());
    }

    @Override // i44.n0
    public void k() {
        j0 weAppCallback = getWeAppCallback();
        if (weAppCallback != null) {
            weAppCallback.q(2);
        }
    }

    @Override // i44.n0
    public void l(float f16) {
        FrameLayout frameLayout = this.f266827p;
        ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        int i16 = (int) f16;
        ((FrameLayout.LayoutParams) layoutParams).leftMargin = i16;
        ViewGroup.LayoutParams layoutParams2 = frameLayout.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams2, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        ((FrameLayout.LayoutParams) layoutParams2).rightMargin = i16;
    }

    public final void n(boolean z16) {
        FrameLayout frameLayout = this.f266827p;
        if (frameLayout.getVisibility() != 4 || !z16) {
            if (frameLayout.getVisibility() != 0 || z16) {
                return;
            }
            frameLayout.clearAnimation();
            frameLayout.animate().alpha(0.0f).setDuration(250L).setListener(new n(this)).start();
            return;
        }
        o(-1.0f, -1.0f);
        frameLayout.setVisibility(0);
        if (!this.f266832u) {
            int iF = is4.a.f(getContext(), R.dimen.f36852ma) + is4.a.f(getContext(), R.dimen.m_);
            Rect rect = new Rect();
            LinearLayout linearLayout = this.f266830s;
            linearLayout.getGlobalVisibleRect(rect);
            ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            if (rect.bottom + is4.a.f(getContext(), R.dimen.f36550dv) > is4.a.k(getContext()) - iF) {
                this.f266832u = true;
                m2.j("MicroMsg.AppBrandDesktopSectionMyWeAppView", "need adjust mask view height", null);
                layoutParams2.removeRule(13);
                layoutParams2.addRule(14);
                layoutParams2.topMargin = is4.a.f(getContext(), R.dimen.f36550dv);
            } else {
                layoutParams2.addRule(13);
                layoutParams2.removeRule(14);
                layoutParams2.topMargin = 0;
            }
            linearLayout.setLayoutParams(layoutParams2);
        }
        frameLayout.setAlpha(0.0f);
        frameLayout.clearAnimation();
        frameLayout.animate().alpha(1.0f).setDuration(250L).setListener(null).start();
    }

    public final boolean o(float f16, float f17) {
        Rect rect = new Rect();
        this.f266827p.getGlobalVisibleRect(rect);
        boolean zContains = rect.contains((int) f16, (int) f17);
        if (!this.f266831t && zContains) {
            announceForAccessibility(getContext().getString(R.string.f46073kv));
            Vibrator vibrator = this.f266833v;
            if (vibrator != null) {
                vibrator.vibrate(10L);
            }
        }
        this.f266831t = zContains;
        this.f266829r.setText(zContains ? R.string.f46280rb : R.string.f46279ra);
        this.f266828q.setBackgroundResource(zContains ? oj.C() ? R.color.f35510ds : R.color.f35509dr : oj.C() ? R.color.f35512du : R.color.f35511dt);
        return zContains;
    }
}
