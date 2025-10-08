package com.tencent.mm.plugin.sns.ui.improve.view;

import android.content.Context;
import android.text.Layout;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.model.r6;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.ad;
import di5.l;
import di5.p;
import fz3.d;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import qz3.y;
import rz3.a;
import rz3.b;
import rz3.c;
import wk5.n0;
import wq4.mv5;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0013\b\u0016\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u00a2\u0006\u0004\b\u0013\u0010\u0014B\u001d\b\u0016\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u00a2\u0006\u0004\b\u0013\u0010\u0017B%\b\u0016\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u00a2\u0006\u0004\b\u0013\u0010\u001aJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004R\u001b\u0010\r\u001a\u00020\b8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\u0010\u001a\u00020\b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\n\u001a\u0004\b\u000f\u0010\f\u00a8\u0006\u001b"}, d2 = {"Lcom/tencent/mm/plugin/sns/ui/improve/view/ImproveCommentView;", "Lcom/tencent/mm/plugin/sns/ui/improve/view/ImproveTranslateLayout;", "Landroid/view/View;", "getContentView", "", "content", "Loh5/f0;", "setCustomText", "Lcom/tencent/mm/plugin/sns/ui/improve/view/ImproveTextView;", "m", "Loh5/g;", "getContentTv", "()Lcom/tencent/mm/plugin/sns/ui/improve/view/ImproveTextView;", "contentTv", "n", "getCollapseTv", "collapseTv", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class ImproveCommentView extends ImproveTranslateLayout {

    /* renamed from: v, reason: collision with root package name */
    public static int f159205v = -1;

    /* renamed from: m, reason: collision with root package name and from kotlin metadata */
    public final g contentTv;

    /* renamed from: n, reason: collision with root package name and from kotlin metadata */
    public final g collapseTv;

    /* renamed from: o, reason: collision with root package name */
    public mv5 f159208o;

    /* renamed from: p, reason: collision with root package name */
    public CharSequence f159209p;

    /* renamed from: q, reason: collision with root package name */
    public String f159210q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f159211r;

    /* renamed from: s, reason: collision with root package name */
    public final int f159212s;

    /* renamed from: t, reason: collision with root package name */
    public l f159213t;

    /* renamed from: u, reason: collision with root package name */
    public p f159214u;

    public ImproveCommentView(Context context) {
        super(context);
        this.contentTv = h.a(new b(this));
        this.collapseTv = h.a(new a(this));
        this.f159212s = d.f234378a.m();
    }

    private final ImproveTextView getCollapseTv() {
        SnsMethodCalculate.markStartTimeMs("getCollapseTv", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveCommentView");
        Object value = this.collapseTv.getValue();
        o.f(value, "getValue(...)");
        ImproveTextView improveTextView = (ImproveTextView) value;
        SnsMethodCalculate.markEndTimeMs("getCollapseTv", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveCommentView");
        return improveTextView;
    }

    @Override // com.tencent.mm.plugin.sns.ui.improve.view.ImproveTranslateLayout
    public void e(r6 r6Var, int i16, String str, String str2, boolean z16) {
        String str3;
        SnsMethodCalculate.markStartTimeMs("finishTranslate", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveCommentView");
        CharSequence charSequence = this.f159209p;
        if (charSequence == null || (str3 = (String) n0.b0(charSequence, new String[]{":"}, false, 0, 6, null).get(0)) == null) {
            str3 = "";
        }
        super.e(r6Var, i16, str3 + ": " + str, str2, z16);
        SnsMethodCalculate.markEndTimeMs("finishTranslate", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveCommentView");
    }

    public final ImproveTextView getContentTv() {
        SnsMethodCalculate.markStartTimeMs("getContentTv", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveCommentView");
        Object value = this.contentTv.getValue();
        o.f(value, "getValue(...)");
        ImproveTextView improveTextView = (ImproveTextView) value;
        SnsMethodCalculate.markEndTimeMs("getContentTv", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveCommentView");
        return improveTextView;
    }

    @Override // com.tencent.mm.plugin.sns.ui.improve.view.ImproveTranslateLayout
    public View getContentView() {
        SnsMethodCalculate.markStartTimeMs("getContentView", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveCommentView");
        View viewInflate = ad.b(getContext()).inflate(R.layout.bkp, (ViewGroup) this, false);
        o.f(viewInflate, "inflate(...)");
        SnsMethodCalculate.markEndTimeMs("getContentView", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveCommentView");
        return viewInflate;
    }

    public final boolean l() {
        SnsMethodCalculate.markStartTimeMs("isContentFold", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveCommentView");
        boolean z16 = getCollapseTv().getVisibility() == 0;
        SnsMethodCalculate.markEndTimeMs("isContentFold", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveCommentView");
        return z16;
    }

    public final void m() {
        int i16;
        String str;
        String str2;
        oh5.l lVar;
        SnsMethodCalculate.markStartTimeMs("loadContent", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveCommentView");
        if (this.f159208o == null) {
            SnsMethodCalculate.markEndTimeMs("loadContent", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveCommentView");
            return;
        }
        int i17 = f159205v;
        this.f159211r = i17 <= 0;
        if (i17 > 0 && (i16 = this.f159212s) > 0) {
            p pVar = this.f159214u;
            Layout layout = pVar != null ? (Layout) pVar.invoke(getContentTv(), Integer.valueOf(f159205v)) : null;
            int lineCount = layout != null ? layout.getLineCount() : 0;
            y yVar = y.f341259a;
            String str3 = this.f159210q;
            mv5 mv5Var = this.f159208o;
            m2.j("MicroMsg.Improve.CommentView", "loadContent " + lineCount + " cacheKey " + yVar.a(str3, mv5Var != null ? Integer.valueOf(mv5Var.f405210m) : null) + " lineThreshold " + i16 + " contentTvHashCode: " + getContentTv().hashCode(), null);
            if (lineCount > i16) {
                getCollapseTv().setVisibility(0);
                getCollapseTv().setOnClickListener(new c(this));
                getContentTv().setMaxLines(i16);
                int i18 = this.f159212s;
                SnsMethodCalculate.markStartTimeMs("loadFoldContent", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveCommentView");
                getCollapseTv().measure(-2, -2);
                int measuredWidth = getCollapseTv().getMeasuredWidth();
                int iH = is4.a.h(getContext(), R.dimen.a2s) + measuredWidth + (measuredWidth / 2) + getContentTv().getCompoundPaddingLeft() + getContentTv().getCompoundPaddingRight();
                String str4 = this.f159210q;
                mv5 mv5Var2 = this.f159208o;
                String cacheKeyString = yVar.a(str4, mv5Var2 != null ? Integer.valueOf(mv5Var2.f405210m) : null);
                m2.j("MicroMsg.Improve.CommentView", "loadFoldContent >> line: " + i18 + " cacheKey: " + cacheKeyString + " contentTvHashCode: " + getContentTv().hashCode() + " width: " + measuredWidth + ", loadWidth:" + f159205v + ", ellipseOffsetWidth: " + iH, null);
                CharSequence charSequence = this.f159209p;
                o.d(charSequence);
                ImproveTextView tv5 = getContentTv();
                int i19 = f159205v;
                SnsMethodCalculate.markStartTimeMs("getFoldCommentStringWithCache", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveTextUtil");
                o.g(cacheKeyString, "cacheKeyString");
                o.g(tv5, "tv");
                if (x8.K0(cacheKeyString)) {
                    lVar = yVar.d(charSequence, tv5, i19, iH, i18, layout);
                    if (!((Boolean) lVar.f319908e).booleanValue()) {
                        lVar = new oh5.l(charSequence, Boolean.FALSE);
                    }
                    SnsMethodCalculate.markEndTimeMs("getFoldCommentStringWithCache", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveTextUtil");
                    str = "loadContent";
                } else {
                    CharSequence charSequence2 = (CharSequence) yVar.c().get(cacheKeyString);
                    if (x8.J0(charSequence2)) {
                        str = "loadContent";
                        str2 = "getFoldCommentStringWithCache";
                        lVar = yVar.d(charSequence, tv5, i19, iH, i18, layout);
                        if (((Boolean) lVar.f319908e).booleanValue()) {
                            yVar.c().put(cacheKeyString, lVar.f319907d);
                        } else {
                            lVar = new oh5.l(charSequence, Boolean.FALSE);
                        }
                    } else {
                        str = "loadContent";
                        str2 = "getFoldCommentStringWithCache";
                        o.d(charSequence2);
                        lVar = new oh5.l(charSequence2, Boolean.TRUE);
                    }
                    SnsMethodCalculate.markEndTimeMs(str2, "com.tencent.mm.plugin.sns.ui.improve.util.ImproveTextUtil");
                }
                setCustomText((CharSequence) lVar.f319907d);
                StringBuilder sb6 = new StringBuilder("loadFoldContent getResult >> ");
                sb6.append(cacheKeyString);
                sb6.append(", ");
                Boolean bool = (Boolean) lVar.f319908e;
                sb6.append(bool.booleanValue());
                m2.j("MicroMsg.Improve.CommentView", sb6.toString(), null);
                if (bool.booleanValue()) {
                    getContentTv().append("...");
                }
                lVar.toString();
                SnsMethodCalculate.markEndTimeMs("loadFoldContent", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveCommentView");
                getCollapseTv().getWidth();
                getCollapseTv().getHeight();
                getCollapseTv().getMeasuredWidth();
                getCollapseTv().getMeasuredHeight();
                getContentTv().getMeasuredHeight();
                getContentTv().getHeight();
                post(new rz3.d(this));
                SnsMethodCalculate.markEndTimeMs(str, "com.tencent.mm.plugin.sns.ui.improve.view.ImproveCommentView");
                return;
            }
        }
        getCollapseTv().setVisibility(8);
        getContentTv().setMaxLines(Integer.MAX_VALUE);
        SnsMethodCalculate.markStartTimeMs("loadNormalContent", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveCommentView");
        setCustomText(this.f159209p);
        Objects.toString(this.f159209p);
        SnsMethodCalculate.markEndTimeMs("loadNormalContent", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveCommentView");
        SnsMethodCalculate.markEndTimeMs("loadContent", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveCommentView");
    }

    public final void n(int i16) {
        SnsMethodCalculate.markStartTimeMs("updateCollapseTextColor", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveCommentView");
        getCollapseTv().setTextColor(i16);
        SnsMethodCalculate.markEndTimeMs("updateCollapseTextColor", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveCommentView");
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        SnsMethodCalculate.markStartTimeMs("onLayout", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveCommentView");
        super.onLayout(z16, i16, i17, i18, i19);
        if (z16 && (this.f159211r || f159205v != getContentTv().getWidth())) {
            f159205v = getContentTv().getWidth();
            m();
        }
        SnsMethodCalculate.markEndTimeMs("onLayout", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveCommentView");
    }

    public final void setCustomText(CharSequence charSequence) {
        SnsMethodCalculate.markStartTimeMs("setCustomText", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveCommentView");
        getContentTv().a(charSequence, this.f159213t);
        SnsMethodCalculate.markEndTimeMs("setCustomText", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveCommentView");
    }

    public ImproveCommentView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.contentTv = h.a(new b(this));
        this.collapseTv = h.a(new a(this));
        this.f159212s = d.f234378a.m();
    }

    public ImproveCommentView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.contentTv = h.a(new b(this));
        this.collapseTv = h.a(new a(this));
        this.f159212s = d.f234378a.m();
    }
}
