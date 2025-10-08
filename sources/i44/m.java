package i44;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.c2;
import com.tencent.mm.R;
import com.tencent.mm.plugin.taskbar.ui.section.weapp.TaskBarSectionCommonUsedWeAppRecyclerView;
import com.tencent.mm.plugin.taskbar.ui.section.weapp.TaskBarSectionWeAppRecyclerView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public class m extends o {

    /* renamed from: w, reason: collision with root package name */
    public final ImageView f266819w;

    /* renamed from: x, reason: collision with root package name */
    public ObjectAnimator f266820x;

    /* renamed from: y, reason: collision with root package name */
    public int f266821y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(Context context, c44.b callback, int i16) {
        ViewGroup.LayoutParams layoutParams;
        super(context, callback, i16, null, 0);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(callback, "callback");
        getRecyclerView().setId(R.id.r8w);
        getMoreView().setAccessibilityTraversalBefore(getRecyclerView().getId());
        ((TextView) getRoot().findViewById(R.id.jrt)).setText(R.string.f46284rf);
        RelativeLayout moreView = getMoreView();
        if (moreView != null && (layoutParams = moreView.getLayoutParams()) != null) {
            layoutParams.width = is4.a.f(context, R.dimen.f36493cc);
            getMoreView().setLayoutParams(layoutParams);
        }
        this.f266819w = (ImageView) getRoot().findViewById(R.id.f42088im4);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0088  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final java.lang.String getGetCommonUsedWording() {
        /*
            r8 = this;
            java.lang.String r0 = com.tencent.mm.sdk.platformtools.k2.d()
            java.lang.Class<yr.a> r1 = yr.a.class
            bv4.m r1 = bv4.n0.c(r1)
            yr.a r1 = (yr.a) r1
            com.tencent.mm.feature.appbrand.support.a r1 = (com.tencent.mm.feature.appbrand.support.a) r1
            r1.getClass()
            com.tencent.mm.plugin.appbrand.config.AppBrandGlobalSystemConfig r1 = com.tencent.mm.plugin.appbrand.config.AppBrandGlobalSystemConfig.b()
            java.lang.String r1 = r1.f72794q1
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "wxaCommUseSetting: "
            r2.<init>(r3)
            r2.append(r1)
            java.lang.String r3 = "  curLang:"
            r2.append(r3)
            r2.append(r0)
            java.lang.String r2 = r2.toString()
            java.lang.String r3 = "MicroMsg.TaskBarSectionCommonUsedWeAppView"
            r4 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r3, r2, r4)
            boolean r2 = android.text.TextUtils.isEmpty(r1)
            if (r2 == 0) goto L3d
            java.lang.String r0 = ""
            return r0
        L3d:
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Exception -> L43
            r2.<init>(r1)     // Catch: java.lang.Exception -> L43
            goto L5b
        L43:
            r1 = move-exception
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r5 = "wxaCommUseSettingJson#get, fail since "
            r2.<init>(r5)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r3, r1, r4)
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
        L5b:
            java.lang.String r1 = "CommUseWording"
            org.json.JSONObject r1 = r2.optJSONObject(r1)
            if (r1 == 0) goto L88
            java.lang.String r2 = r1.optString(r0)
            if (r2 == 0) goto L88
            int r5 = r2.length()
            r6 = 1
            r7 = 0
            if (r5 != 0) goto L73
            r5 = r6
            goto L74
        L73:
            r5 = r7
        L74:
            if (r5 == 0) goto L7c
            java.lang.String r2 = "en"
            java.lang.String r2 = r1.optString(r2)
        L7c:
            if (r2 == 0) goto L88
            int r1 = r2.length()
            if (r1 != 0) goto L85
            goto L86
        L85:
            r6 = r7
        L86:
            if (r6 == 0) goto L89
        L88:
            r2 = r4
        L89:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r5 = "commUseWording#get, curLang: "
            r1.<init>(r5)
            r1.append(r0)
            java.lang.String r0 = ", "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = r1.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r3, r0, r4)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: i44.m.getGetCommonUsedWording():java.lang.String");
    }

    @Override // i44.n0, c44.h
    public void b() {
        super.b();
        getRecyclerView().l1();
    }

    @Override // i44.o, i44.n0, c44.h
    public String e() {
        String getCommonUsedWording = getGetCommonUsedWording();
        if (!TextUtils.isEmpty(getCommonUsedWording)) {
            kotlin.jvm.internal.o.d(getCommonUsedWording);
            return getCommonUsedWording;
        }
        String string = getContext().getString(R.string.m7c);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }

    public final ObjectAnimator getLoadObjAnimator() {
        return this.f266820x;
    }

    @Override // i44.o, i44.n0
    public TaskBarSectionWeAppRecyclerView h() {
        return new TaskBarSectionCommonUsedWeAppRecyclerView(getContext());
    }

    @Override // i44.o, i44.n0
    public void k() {
        m2.j("MicroMsg.TaskBarSectionCommonUsedWeAppView", "onClickMore", null);
        j0 weAppCallback = getWeAppCallback();
        if (weAppCallback != null) {
            weAppCallback.q(7);
        }
    }

    @Override // i44.n0
    public void m() {
        ImageView imageView;
        j0 weAppCallback = getWeAppCallback();
        Integer numValueOf = weAppCallback != null ? Integer.valueOf(weAppCallback.i()) : null;
        kotlin.jvm.internal.o.e(numValueOf, "null cannot be cast to non-null type kotlin.Int");
        getMoreView().setVisibility(numValueOf.intValue() > 0 ? 0 : 4);
        if (getMoreView().getVisibility() != 4 || (imageView = (ImageView) findViewById(R.id.jr6)) == null) {
            return;
        }
        imageView.setImageDrawable(null);
    }

    public boolean p() {
        if (getMoreView() == null || getTitle() == null) {
            return false;
        }
        TextView title = getTitle();
        kotlin.jvm.internal.o.d(title);
        RelativeLayout moreView = getMoreView();
        kotlin.jvm.internal.o.f(moreView, "<get-moreView>(...)");
        Rect rect = new Rect();
        title.getGlobalVisibleRect(rect);
        Rect rect2 = new Rect();
        moreView.getGlobalVisibleRect(rect2);
        return rect.intersect(rect2);
    }

    public final void q(int i16) {
        m2.j("MicroMsg.TaskBarSectionCommonUsedWeAppView", "notifyItemRangeChanged, itemCount:" + i16, null);
        this.f266821y = 0;
        if (getRecyclerView().D0()) {
            m2.j("MicroMsg.TaskBarSectionCommonUsedWeAppView", "isComputingLayout notifyItemRangeChanged", null);
            m2.j("MicroMsg.TaskBarSectionCommonUsedWeAppView", "notifyItemRangeChangedDelay", null);
            postDelayed(new l(this, i16), 300L);
        } else {
            c2 adapter = getRecyclerView().getAdapter();
            if (adapter != null) {
                adapter.notifyItemRangeChanged(0, i16);
            }
        }
    }

    public void r(boolean z16) {
        int iF;
        int iF2;
        ViewGroup.LayoutParams layoutParams;
        TextView textView = (TextView) getRoot().findViewById(R.id.jrt);
        if (textView == null) {
            return;
        }
        if (z16) {
            textView.setMaxLines(1);
            iF = is4.a.f(getContext(), R.dimen.f36482c2);
            iF2 = is4.a.f(getContext(), R.dimen.f36539dj);
        } else {
            textView.setMaxLines(2);
            iF = is4.a.f(getContext(), R.dimen.f36493cc);
            iF2 = is4.a.f(getContext(), R.dimen.f36539dj);
        }
        textView.setMaxWidth(iF - iF2);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        RelativeLayout moreView = getMoreView();
        if (moreView == null || (layoutParams = moreView.getLayoutParams()) == null) {
            return;
        }
        layoutParams.width = iF;
        getMoreView().setLayoutParams(layoutParams);
    }

    public void s() {
        ObjectAnimator objectAnimator = this.f266820x;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        ImageView imageView = this.f266819w;
        if (imageView == null) {
            return;
        }
        imageView.setVisibility(8);
    }

    public final void setLoadObjAnimator(ObjectAnimator objectAnimator) {
        this.f266820x = objectAnimator;
    }
}
