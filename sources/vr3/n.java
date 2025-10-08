package vr3;

import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.kiss.widget.textview.PLSysTextView;
import com.tencent.mm.plugin.sns.ui.AsyncNormalTextView;
import com.tencent.mm.plugin.sns.ui.AsyncTextView;
import com.tencent.mm.plugin.sns.ui.SnsTextView;
import com.tencent.mm.plugin.sns.ui.item.improve.recycle.TimelineCommentView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.widget.SnsAvatarImageView;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes4.dex */
public abstract class n implements q {

    /* renamed from: a, reason: collision with root package name */
    public FrameLayout f385663a;

    /* renamed from: b, reason: collision with root package name */
    public SnsAvatarImageView f385664b;

    /* renamed from: c, reason: collision with root package name */
    public AsyncTextView f385665c;

    /* renamed from: d, reason: collision with root package name */
    public ViewStub f385666d;

    /* renamed from: e, reason: collision with root package name */
    public AsyncNormalTextView f385667e;

    /* renamed from: f, reason: collision with root package name */
    public View f385668f;

    /* renamed from: g, reason: collision with root package name */
    public WeImageView f385669g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f385670h;

    /* renamed from: i, reason: collision with root package name */
    public WeImageView f385671i;

    /* renamed from: j, reason: collision with root package name */
    public FrameLayout f385672j;

    /* renamed from: k, reason: collision with root package name */
    public LinearLayout f385673k;

    /* renamed from: l, reason: collision with root package name */
    public PLSysTextView f385674l;

    /* renamed from: m, reason: collision with root package name */
    public PLSysTextView f385675m;

    /* renamed from: n, reason: collision with root package name */
    public PLSysTextView f385676n;

    /* renamed from: o, reason: collision with root package name */
    public ViewStub f385677o;

    /* renamed from: p, reason: collision with root package name */
    public View f385678p;

    /* renamed from: q, reason: collision with root package name */
    public ImageView f385679q;

    /* renamed from: r, reason: collision with root package name */
    public SnsTextView f385680r;

    /* renamed from: s, reason: collision with root package name */
    public ImageView f385681s;

    /* renamed from: t, reason: collision with root package name */
    public ViewStub f385682t;

    /* renamed from: u, reason: collision with root package name */
    public PLSysTextView f385683u;

    /* renamed from: v, reason: collision with root package name */
    public View f385684v;

    /* renamed from: w, reason: collision with root package name */
    public LinearLayout f385685w;

    /* renamed from: x, reason: collision with root package name */
    public TimelineCommentView f385686x;

    public final View a() {
        SnsMethodCalculate.markStartTimeMs("getAdTagLayout", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
        View view = this.f385668f;
        SnsMethodCalculate.markEndTimeMs("getAdTagLayout", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
        return view;
    }

    public final PLSysTextView b() {
        SnsMethodCalculate.markStartTimeMs("getAddressView", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
        PLSysTextView pLSysTextView = this.f385683u;
        SnsMethodCalculate.markEndTimeMs("getAddressView", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
        return pLSysTextView;
    }

    public final PLSysTextView c() {
        SnsMethodCalculate.markStartTimeMs("getAppNameText", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
        PLSysTextView pLSysTextView = this.f385676n;
        SnsMethodCalculate.markEndTimeMs("getAppNameText", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
        return pLSysTextView;
    }

    public final LinearLayout d() {
        SnsMethodCalculate.markStartTimeMs("getCommentContainer", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
        LinearLayout linearLayout = this.f385685w;
        SnsMethodCalculate.markEndTimeMs("getCommentContainer", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
        return linearLayout;
    }

    public final TimelineCommentView e() {
        SnsMethodCalculate.markStartTimeMs("getCommentView", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
        TimelineCommentView timelineCommentView = this.f385686x;
        SnsMethodCalculate.markEndTimeMs("getCommentView", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
        return timelineCommentView;
    }

    public final AsyncNormalTextView f() {
        SnsMethodCalculate.markStartTimeMs("getContentText", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
        AsyncNormalTextView asyncNormalTextView = this.f385667e;
        SnsMethodCalculate.markEndTimeMs("getContentText", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
        return asyncNormalTextView;
    }

    public final View g() {
        SnsMethodCalculate.markStartTimeMs("getLinkViewLayout", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
        View view = this.f385678p;
        SnsMethodCalculate.markEndTimeMs("getLinkViewLayout", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
        return view;
    }
}
