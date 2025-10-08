package com.tencent.mm.plugin.finder.feed.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import b32.g1;
import bv4.n0;
import com.google.android.flexbox.FlexboxLayout;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.assist.b3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import k52.e;
import k52.f;
import k52.i;
import k52.j;
import k52.k;
import k52.l;
import k52.m;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import pp2.f5;
import pp2.la;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010%\u001a\u00020$\u0012\b\u0010'\u001a\u0004\u0018\u00010&\u00a2\u0006\u0004\b(\u0010)B#\b\u0016\u0012\u0006\u0010%\u001a\u00020$\u0012\b\u0010'\u001a\u0004\u0018\u00010&\u0012\u0006\u0010+\u001a\u00020*\u00a2\u0006\u0004\b(\u0010,R$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001b\u0010\u000f\u001a\u00020\n8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001b\u0010\u0012\u001a\u00020\n8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0010\u0010\f\u001a\u0004\b\u0011\u0010\u000eR\u001b\u0010\u0017\u001a\u00020\u00138BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0014\u0010\f\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u001c\u001a\u00020\u00188BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0019\u0010\f\u001a\u0004\b\u001a\u0010\u001bR\u001b\u0010\u001f\u001a\u00020\u00138BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001d\u0010\f\u001a\u0004\b\u001e\u0010\u0016R\u001b\u0010#\u001a\u00020\u00018BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b \u0010\f\u001a\u0004\b!\u0010\"\u00a8\u0006-"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/widget/FinderLiveMentionTitleView;", "Landroid/widget/LinearLayout;", "Lk52/m;", "d", "Lk52/m;", "getListener", "()Lk52/m;", "setListener", "(Lk52/m;)V", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/google/android/flexbox/FlexboxLayout;", "f", "Loh5/g;", "getFirstLineContainer", "()Lcom/google/android/flexbox/FlexboxLayout;", "firstLineContainer", "g", "getSecondLineContainer", "secondLineContainer", "Landroid/widget/TextView;", "h", "getNicknameTV", "()Landroid/widget/TextView;", "nicknameTV", "Landroid/widget/ImageView;", "i", "getAuthIcon", "()Landroid/widget/ImageView;", "authIcon", "m", "getTimeTV", "timeTV", "n", "getFollowBtn", "()Landroid/widget/LinearLayout;", "followBtn", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FinderLiveMentionTitleView extends LinearLayout {

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public m listener;

    /* renamed from: e, reason: collision with root package name */
    public e f105134e;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public final g firstLineContainer;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public final g secondLineContainer;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public final g nicknameTV;

    /* renamed from: i, reason: collision with root package name and from kotlin metadata */
    public final g authIcon;

    /* renamed from: m, reason: collision with root package name and from kotlin metadata */
    public final g timeTV;

    /* renamed from: n, reason: collision with root package name and from kotlin metadata */
    public final g followBtn;

    /* renamed from: o, reason: collision with root package name */
    public final int f105141o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveMentionTitleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.firstLineContainer = h.a(new k52.g(this));
        this.secondLineContainer = h.a(new j(this));
        this.nicknameTV = h.a(new i(this));
        this.authIcon = h.a(new f(this));
        this.timeTV = h.a(new k(this));
        this.followBtn = h.a(new k52.h(this));
        LayoutInflater.from(getContext()).inflate(R.layout.e4u, (ViewGroup) this, true);
        int iIndexOfChild = getFirstLineContainer().indexOfChild(getTimeTV());
        if (iIndexOfChild > 0) {
            this.f105141o = iIndexOfChild;
        }
    }

    private final ImageView getAuthIcon() {
        Object value = this.authIcon.getValue();
        o.f(value, "getValue(...)");
        return (ImageView) value;
    }

    private final FlexboxLayout getFirstLineContainer() {
        Object value = this.firstLineContainer.getValue();
        o.f(value, "getValue(...)");
        return (FlexboxLayout) value;
    }

    private final LinearLayout getFollowBtn() {
        Object value = this.followBtn.getValue();
        o.f(value, "getValue(...)");
        return (LinearLayout) value;
    }

    private final TextView getNicknameTV() {
        Object value = this.nicknameTV.getValue();
        o.f(value, "getValue(...)");
        return (TextView) value;
    }

    private final FlexboxLayout getSecondLineContainer() {
        Object value = this.secondLineContainer.getValue();
        o.f(value, "getValue(...)");
        return (FlexboxLayout) value;
    }

    private final TextView getTimeTV() {
        Object value = this.timeTV.getValue();
        o.f(value, "getValue(...)");
        return (TextView) value;
    }

    public final void a(e newData) {
        o.g(newData, "newData");
        newData.toString();
        e eVar = this.f105134e;
        if (eVar != null && o.b(eVar, newData)) {
            m2.j("FinderLiveMentionTitleView", "skip update data", null);
            return;
        }
        this.f105134e = newData;
        getFirstLineContainer().setVisibility(0);
        getSecondLineContainer().setVisibility(0);
        getNicknameTV().setText(newData.f286322a);
        ((f5) n0.c(f5.class)).getClass();
        la.a(g1.f11555a, getAuthIcon(), newData.f286324c, 0, 4, null);
        getTimeTV().setText(newData.f286323b);
        LinearLayout followBtn = getFollowBtn();
        int i16 = newData.f286326e ? 0 : 8;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        a.d(followBtn, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/widget/FinderLiveMentionTitleView", "updateData", "(Lcom/tencent/mm/plugin/finder/feed/widget/FinderLiveMentionTitleData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        followBtn.setVisibility(((Integer) arrayList.get(0)).intValue());
        a.f(followBtn, "com/tencent/mm/plugin/finder/feed/widget/FinderLiveMentionTitleView", "updateData", "(Lcom/tencent/mm/plugin/finder/feed/widget/FinderLiveMentionTitleData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (getFollowBtn().getVisibility() == 0) {
            getFollowBtn().setOnClickListener(new l(this));
        }
        requestLayout();
    }

    public final m getListener() {
        return this.listener;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        if (!o.b(getTimeTV().getParent(), getFirstLineContainer())) {
            if (o.b(getTimeTV().getParent(), getSecondLineContainer())) {
                getSecondLineContainer().removeView(getTimeTV());
            }
            getFirstLineContainer().addView(getTimeTV(), this.f105141o);
        }
        super.onMeasure(i16, i17);
        int iMeasureText = (int) getNicknameTV().getPaint().measureText(b3.f96532a.j(getNicknameTV().getText().toString(), 4));
        boolean z16 = (getMeasuredWidthAndState() & TPMediaCodecProfileLevel.HEVCMainTierLevel62) != 0;
        getMeasuredWidth();
        getNicknameTV().getMeasuredWidth();
        if (z16 || getNicknameTV().getMeasuredWidth() < iMeasureText) {
            if (o.b(getTimeTV().getParent(), getFirstLineContainer())) {
                getFirstLineContainer().removeView(getTimeTV());
            }
            getSecondLineContainer().addView(getTimeTV());
            getSecondLineContainer().setVisibility(0);
            super.onMeasure(i16, i17);
        }
    }

    public final void setListener(m mVar) {
        this.listener = mVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveMentionTitleView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.firstLineContainer = h.a(new k52.g(this));
        this.secondLineContainer = h.a(new j(this));
        this.nicknameTV = h.a(new i(this));
        this.authIcon = h.a(new f(this));
        this.timeTV = h.a(new k(this));
        this.followBtn = h.a(new k52.h(this));
        LayoutInflater.from(getContext()).inflate(R.layout.e4u, (ViewGroup) this, true);
        int iIndexOfChild = getFirstLineContainer().indexOfChild(getTimeTV());
        if (iIndexOfChild > 0) {
            this.f105141o = iIndexOfChild;
        }
    }
}
