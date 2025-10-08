package com.tencent.mm.plugin.sns.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.model.j4;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class SnsCommentCollapseLayout extends RelativeLayout implements s44.j0 {

    /* renamed from: n */
    public static final /* synthetic */ int f161011n = 0;

    /* renamed from: d */
    public SnsComment2LinePreloadTextView f161012d;

    /* renamed from: e */
    public SnsCommentPreloadTextView f161013e;

    /* renamed from: f */
    public TextView f161014f;

    /* renamed from: g */
    public CharSequence f161015g;

    /* renamed from: h */
    public CharSequence f161016h;

    /* renamed from: i */
    public int f161017i;

    /* renamed from: m */
    public final int f161018m;

    public SnsCommentCollapseLayout(Context context) {
        super(context);
        this.f161012d = null;
        this.f161013e = null;
        this.f161014f = null;
        this.f161015g = null;
        this.f161016h = null;
        this.f161017i = 0;
        this.f161018m = fz3.d.f234378a.m();
        c();
    }

    public static /* synthetic */ SnsComment2LinePreloadTextView b(SnsCommentCollapseLayout snsCommentCollapseLayout) {
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentCollapseLayout");
        SnsComment2LinePreloadTextView snsComment2LinePreloadTextView = snsCommentCollapseLayout.f161012d;
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentCollapseLayout");
        return snsComment2LinePreloadTextView;
    }

    @Override // s44.j0
    public void a() {
        SnsMethodCalculate.markStartTimeMs("refreshContent", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentCollapseLayout");
        this.f161012d.invalidate();
        this.f161013e.invalidate();
        SnsMethodCalculate.markEndTimeMs("refreshContent", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentCollapseLayout");
    }

    public final void c() {
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.widget.SnsCommentCollapseLayout");
        LayoutInflater.from(getContext()).inflate(R.layout.cqz, (ViewGroup) this, true);
        this.f161012d = (SnsComment2LinePreloadTextView) findViewById(R.id.n77);
        this.f161013e = (SnsCommentPreloadTextView) findViewById(R.id.n79);
        this.f161012d.setGravity(16);
        this.f161013e.setGravity(16);
        this.f161014f = (TextView) findViewById(R.id.n78);
        this.f161017i = is4.a.b(getContext(), 22);
        setOnTouchListener(new i1(this));
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.widget.SnsCommentCollapseLayout");
    }

    public void d(final CharSequence charSequence, final CharSequence charSequence2, final int i16, int i17, final int i18) {
        SnsMethodCalculate.markStartTimeMs("setText", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentCollapseLayout");
        SnsMethodCalculate.markStartTimeMs("syncSetText", "com.tencent.mm.plugin.sns.model.SnsConfig");
        j4.g();
        boolean z16 = j4.f154563e;
        SnsMethodCalculate.markEndTimeMs("syncSetText", "com.tencent.mm.plugin.sns.model.SnsConfig");
        if (z16) {
            this.f161015g = charSequence == null ? "" : charSequence;
            this.f161016h = charSequence2 != null ? charSequence2 : "";
            if (i18 != 0) {
                this.f161013e.setIsNeedLayoutCache(false);
                this.f161012d.setIsNeedLayoutCache(false);
            } else {
                this.f161013e.setIsNeedLayoutCache(true);
                this.f161012d.setIsNeedLayoutCache(true);
            }
            f();
            post(new Runnable(charSequence, i16, charSequence2) { // from class: com.tencent.mm.plugin.sns.ui.widget.SnsCommentCollapseLayout$$b

                /* renamed from: e, reason: collision with root package name */
                public final /* synthetic */ CharSequence f161021e;

                /* renamed from: f, reason: collision with root package name */
                public final /* synthetic */ CharSequence f161022f;

                {
                    this.f161022f = charSequence2;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.CharSequence] */
                @Override // java.lang.Runnable
                public final void run() {
                    int i19 = SnsCommentCollapseLayout.f161011n;
                    SnsCommentCollapseLayout snsCommentCollapseLayout = this.f161020d;
                    snsCommentCollapseLayout.getClass();
                    SnsMethodCalculate.markStartTimeMs("lambda$setText$1", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentCollapseLayout");
                    snsCommentCollapseLayout.f161013e.getLineCount();
                    snsCommentCollapseLayout.getMeasuredWidth();
                    CharSequence charSequence3 = this.f161021e;
                    if (charSequence3 == null) {
                        charSequence3 = "";
                    }
                    snsCommentCollapseLayout.f161015g = charSequence3;
                    ?? r36 = this.f161022f;
                    snsCommentCollapseLayout.f161016h = r36 != 0 ? r36 : "";
                    snsCommentCollapseLayout.f();
                    SnsMethodCalculate.markEndTimeMs("lambda$setText$1", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentCollapseLayout");
                }
            });
        } else {
            post(new Runnable(charSequence, i16, charSequence2, i18) { // from class: com.tencent.mm.plugin.sns.ui.widget.SnsCommentCollapseLayout$$c

                /* renamed from: e, reason: collision with root package name */
                public final /* synthetic */ CharSequence f161024e;

                /* renamed from: f, reason: collision with root package name */
                public final /* synthetic */ CharSequence f161025f;

                /* renamed from: g, reason: collision with root package name */
                public final /* synthetic */ int f161026g;

                {
                    this.f161025f = charSequence2;
                    this.f161026g = i18;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.CharSequence] */
                @Override // java.lang.Runnable
                public final void run() {
                    int i19 = SnsCommentCollapseLayout.f161011n;
                    SnsCommentCollapseLayout snsCommentCollapseLayout = this.f161023d;
                    snsCommentCollapseLayout.getClass();
                    SnsMethodCalculate.markStartTimeMs("lambda$setText$2", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentCollapseLayout");
                    CharSequence charSequence3 = this.f161024e;
                    if (charSequence3 == null) {
                        charSequence3 = "";
                    }
                    snsCommentCollapseLayout.f161015g = charSequence3;
                    ?? r36 = this.f161025f;
                    snsCommentCollapseLayout.f161016h = r36 != 0 ? r36 : "";
                    if (this.f161026g != 0) {
                        snsCommentCollapseLayout.f161013e.setIsNeedLayoutCache(false);
                        snsCommentCollapseLayout.f161012d.setIsNeedLayoutCache(false);
                    } else {
                        snsCommentCollapseLayout.f161013e.setIsNeedLayoutCache(true);
                        snsCommentCollapseLayout.f161012d.setIsNeedLayoutCache(true);
                    }
                    snsCommentCollapseLayout.f();
                    SnsMethodCalculate.markEndTimeMs("lambda$setText$2", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentCollapseLayout");
                }
            });
        }
        SnsMethodCalculate.markEndTimeMs("setText", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentCollapseLayout");
    }

    public void e(int i16, float f16) {
        SnsMethodCalculate.markStartTimeMs("setTextSize", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentCollapseLayout");
        this.f161012d.f64482d.k(i16, f16);
        this.f161013e.f64482d.k(i16, f16);
        this.f161014f.setTextSize(i16, f16);
        SnsMethodCalculate.markEndTimeMs("setTextSize", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentCollapseLayout");
    }

    public final void f() {
        SnsMethodCalculate.markStartTimeMs("switchToNormalMode", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentCollapseLayout");
        this.f161014f.setVisibility(4);
        this.f161013e.setText(this.f161015g);
        int lineCount = this.f161013e.getLineCount();
        int i16 = this.f161018m;
        if (i16 <= 0 || lineCount <= i16) {
            this.f161013e.setVisibility(0);
            this.f161012d.setVisibility(8);
            invalidate();
        } else {
            this.f161013e.setText("");
            SnsMethodCalculate.markStartTimeMs("switchToShrinkMode", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentCollapseLayout");
            this.f161014f.setVisibility(4);
            post(new j1(this));
            SnsMethodCalculate.markEndTimeMs("switchToShrinkMode", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentCollapseLayout");
        }
        SnsMethodCalculate.markEndTimeMs("switchToNormalMode", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentCollapseLayout");
    }

    public SnsComment2LinePreloadTextView get2LineCommentTv() {
        SnsMethodCalculate.markStartTimeMs("get2LineCommentTv", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentCollapseLayout");
        SnsComment2LinePreloadTextView snsComment2LinePreloadTextView = this.f161012d;
        SnsMethodCalculate.markEndTimeMs("get2LineCommentTv", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentCollapseLayout");
        return snsComment2LinePreloadTextView;
    }

    public CharSequence getContent() {
        SnsMethodCalculate.markStartTimeMs("getContent", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentCollapseLayout");
        CharSequence charSequence = this.f161015g;
        SnsMethodCalculate.markEndTimeMs("getContent", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentCollapseLayout");
        return charSequence;
    }

    public SnsCommentPreloadTextView getNormalCommentTv() {
        SnsMethodCalculate.markStartTimeMs("getNormalCommentTv", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentCollapseLayout");
        SnsCommentPreloadTextView snsCommentPreloadTextView = this.f161013e;
        SnsMethodCalculate.markEndTimeMs("getNormalCommentTv", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentCollapseLayout");
        return snsCommentPreloadTextView;
    }

    @Override // s44.j0
    public View getView() {
        SnsMethodCalculate.markStartTimeMs("getView", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentCollapseLayout");
        SnsMethodCalculate.markEndTimeMs("getView", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentCollapseLayout");
        return this;
    }

    @Override // android.widget.RelativeLayout
    public void setGravity(int i16) {
        SnsMethodCalculate.markStartTimeMs("setGravity", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentCollapseLayout");
        this.f161012d.setGravity(i16);
        this.f161013e.setGravity(i16);
        SnsMethodCalculate.markEndTimeMs("setGravity", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentCollapseLayout");
    }

    public void setOpClickListener(View.OnClickListener onClickListener) {
        SnsMethodCalculate.markStartTimeMs("setOpClickListener", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentCollapseLayout");
        this.f161014f.setOnClickListener(onClickListener);
        SnsMethodCalculate.markEndTimeMs("setOpClickListener", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentCollapseLayout");
    }

    public void setPressTouchListener(com.tencent.mm.pluginsdk.ui.span.w0 w0Var) {
        SnsMethodCalculate.markStartTimeMs("setPressTouchListener", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentCollapseLayout");
        this.f161012d.setOnTouchListener(w0Var);
        this.f161013e.setOnTouchListener(w0Var);
        w0Var.f180838q = new View.OnLongClickListener() { // from class: com.tencent.mm.plugin.sns.ui.widget.SnsCommentCollapseLayout$$a
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                int i16 = SnsCommentCollapseLayout.f161011n;
                SnsCommentCollapseLayout snsCommentCollapseLayout = this.f161019d;
                snsCommentCollapseLayout.getClass();
                ArrayList arrayList = new ArrayList();
                arrayList.add(view);
                Object[] array = arrayList.toArray();
                arrayList.clear();
                ie0.a.b("com/tencent/mm/plugin/sns/ui/widget/SnsCommentCollapseLayout", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", snsCommentCollapseLayout, array);
                SnsMethodCalculate.markStartTimeMs("lambda$setPressTouchListener$0", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentCollapseLayout");
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(view);
                Object[] array2 = arrayList2.toArray();
                arrayList2.clear();
                ie0.a.b("com/tencent/mm/plugin/sns/ui/widget/SnsCommentCollapseLayout", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", snsCommentCollapseLayout, array2);
                if (view.getTag(R.id.ohu) != null) {
                    snsCommentCollapseLayout.setTag(R.id.ohu, view.getTag(R.id.ohu));
                }
                boolean zPerformLongClick = snsCommentCollapseLayout.performLongClick();
                ie0.a.i(zPerformLongClick, snsCommentCollapseLayout, "com/tencent/mm/plugin/sns/ui/widget/SnsCommentCollapseLayout", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
                SnsMethodCalculate.markEndTimeMs("lambda$setPressTouchListener$0", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentCollapseLayout");
                ie0.a.i(zPerformLongClick, snsCommentCollapseLayout, "com/tencent/mm/plugin/sns/ui/widget/SnsCommentCollapseLayout", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
                return zPerformLongClick;
            }
        };
        SnsMethodCalculate.markEndTimeMs("setPressTouchListener", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentCollapseLayout");
    }

    @Override // android.view.View
    public void setTag(Object obj) {
        SnsMethodCalculate.markStartTimeMs("setTag", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentCollapseLayout");
        super.setTag(obj);
        SnsComment2LinePreloadTextView snsComment2LinePreloadTextView = this.f161012d;
        if (snsComment2LinePreloadTextView != null) {
            snsComment2LinePreloadTextView.setTag(obj);
        }
        SnsCommentPreloadTextView snsCommentPreloadTextView = this.f161013e;
        if (snsCommentPreloadTextView != null) {
            snsCommentPreloadTextView.setTag(obj);
        }
        SnsMethodCalculate.markEndTimeMs("setTag", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentCollapseLayout");
    }

    public void setTextColor(int i16) {
        SnsMethodCalculate.markStartTimeMs("setTextColor", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentCollapseLayout");
        this.f161012d.setTextColor(i16);
        this.f161013e.setTextColor(i16);
        SnsMethodCalculate.markEndTimeMs("setTextColor", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentCollapseLayout");
    }

    public void setTextSize(float f16) {
        SnsMethodCalculate.markStartTimeMs("setTextSize", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentCollapseLayout");
        this.f161012d.setTextSize(f16);
        this.f161013e.setTextSize(f16);
        SnsMethodCalculate.markEndTimeMs("setTextSize", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentCollapseLayout");
    }

    public SnsCommentCollapseLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f161012d = null;
        this.f161013e = null;
        this.f161014f = null;
        this.f161015g = null;
        this.f161016h = null;
        this.f161017i = 0;
        this.f161018m = fz3.d.f234378a.m();
        c();
    }

    public SnsCommentCollapseLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f161012d = null;
        this.f161013e = null;
        this.f161014f = null;
        this.f161015g = null;
        this.f161016h = null;
        this.f161017i = 0;
        this.f161018m = fz3.d.f234378a.m();
        c();
    }
}
