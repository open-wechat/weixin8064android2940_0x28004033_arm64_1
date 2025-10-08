package com.tencent.mm.plugin.sns.ui.improve.view;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import hz3.e;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import lf0.g;
import oh5.l;
import rz3.p;
import s65.a1;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001d\b\u0016\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u00a2\u0006\u0004\b\n\u0010\u000bB%\b\u0016\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\f\u001a\u00020\u0002\u00a2\u0006\u0004\b\n\u0010\rJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0002\u00a8\u0006\u000e"}, d2 = {"Lcom/tencent/mm/plugin/sns/ui/improve/view/ImproveFinderTierView;", "Landroid/widget/LinearLayout;", "", "getReqType", "", "getPublishId", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class ImproveFinderTierView extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public final boolean f159228d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f159229e;

    public ImproveFinderTierView(Context context) {
        super(context);
        this.f159228d = l4.cb().c();
        a1.h(this, new p(this));
    }

    public static final /* synthetic */ String a(ImproveFinderTierView improveFinderTierView) {
        SnsMethodCalculate.markStartTimeMs("access$getPublishId", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveFinderTierView");
        String publishId = improveFinderTierView.getPublishId();
        SnsMethodCalculate.markEndTimeMs("access$getPublishId", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveFinderTierView");
        return publishId;
    }

    public static final /* synthetic */ int b(ImproveFinderTierView improveFinderTierView) {
        SnsMethodCalculate.markStartTimeMs("access$getReqType", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveFinderTierView");
        int reqType = improveFinderTierView.getReqType();
        SnsMethodCalculate.markEndTimeMs("access$getReqType", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveFinderTierView");
        return reqType;
    }

    public static final l c(ImproveFinderTierView improveFinderTierView, g gVar, String str) {
        SnsMethodCalculate.markStartTimeMs("access$jsonToIntPair", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveFinderTierView");
        improveFinderTierView.getClass();
        SnsMethodCalculate.markStartTimeMs("jsonToIntPair", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveFinderTierView");
        l lVar = new l(str, Integer.valueOf(gVar.optInt(str, -1)));
        SnsMethodCalculate.markEndTimeMs("jsonToIntPair", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveFinderTierView");
        SnsMethodCalculate.markEndTimeMs("access$jsonToIntPair", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveFinderTierView");
        return lVar;
    }

    public static final l d(ImproveFinderTierView improveFinderTierView, g gVar, String str) {
        SnsMethodCalculate.markStartTimeMs("access$jsonToStrPair", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveFinderTierView");
        improveFinderTierView.getClass();
        SnsMethodCalculate.markStartTimeMs("jsonToStrPair", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveFinderTierView");
        String strOptString = gVar.optString(str, "null");
        m2.j("MicroMsg.ImproveFinderTierView", "report key:" + str + " value:" + strOptString, null);
        l lVar = new l(str, strOptString);
        SnsMethodCalculate.markEndTimeMs("jsonToStrPair", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveFinderTierView");
        SnsMethodCalculate.markEndTimeMs("access$jsonToStrPair", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveFinderTierView");
        return lVar;
    }

    private final String getPublishId() {
        SnsMethodCalculate.markStartTimeMs("getPublishId", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveFinderTierView");
        Context context = getContext();
        o.e(context, "null cannot be cast to non-null type android.app.Activity");
        String stringExtra = ((Activity) context).getIntent().getStringExtra("new_feed_id");
        m2.j("MicroMsg.ImproveFinderTierView", "getPublishId value:" + stringExtra, null);
        if (stringExtra == null) {
            stringExtra = "";
        }
        SnsMethodCalculate.markEndTimeMs("getPublishId", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveFinderTierView");
        return stringExtra;
    }

    private final int getReqType() {
        SnsMethodCalculate.markStartTimeMs("getReqType", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveFinderTierView");
        e eVar = e.f265863a;
        SnsMethodCalculate.markStartTimeMs("getUserRefresh", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager");
        boolean z16 = e.f265873k;
        SnsMethodCalculate.markEndTimeMs("getUserRefresh", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager");
        if (z16) {
            SnsMethodCalculate.markEndTimeMs("getReqType", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveFinderTierView");
            return 3;
        }
        Context context = getContext();
        o.e(context, "null cannot be cast to non-null type android.app.Activity");
        if (((Activity) context).getIntent().getBooleanExtra("enter_by_red", false)) {
            SnsMethodCalculate.markEndTimeMs("getReqType", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveFinderTierView");
            return 2;
        }
        SnsMethodCalculate.markEndTimeMs("getReqType", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveFinderTierView");
        return 1;
    }

    public ImproveFinderTierView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f159228d = l4.cb().c();
        a1.h(this, new p(this));
    }

    public ImproveFinderTierView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f159228d = l4.cb().c();
        a1.h(this, new p(this));
    }
}
