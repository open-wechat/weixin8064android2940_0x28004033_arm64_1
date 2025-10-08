package com.tencent.mm.plugin.sns.ui.improve.item.header.view;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.ui.widget.progress.RoundProgressBtn;
import de5.c;
import di5.l;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import lq1.v;
import mz3.a;
import mz3.b;
import mz3.e;
import mz3.f;
import mz3.i;
import oh5.g;
import oh5.h;
import rd5.t0;
import rd5.u0;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001&B\u001d\b\u0016\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\b\u0010 \u001a\u0004\u0018\u00010\u001f\u00a2\u0006\u0004\b!\u0010\"B%\b\u0016\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\b\u0010 \u001a\u0004\u0018\u00010\u001f\u0012\u0006\u0010$\u001a\u00020#\u00a2\u0006\u0004\b!\u0010%R#\u0010\b\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00028BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R#\u0010\r\u001a\n \u0003*\u0004\u0018\u00010\t0\t8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\n\u0010\u0005\u001a\u0004\b\u000b\u0010\fR#\u0010\u0012\u001a\n \u0003*\u0004\u0018\u00010\u000e0\u000e8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000f\u0010\u0005\u001a\u0004\b\u0010\u0010\u0011R0\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b\u00a8\u0006'"}, d2 = {"Lcom/tencent/mm/plugin/sns/ui/improve/item/header/view/VideoExportStateView;", "Landroid/widget/LinearLayout;", "Lcom/tencent/mm/ui/widget/progress/RoundProgressBtn;", "kotlin.jvm.PlatformType", "d", "Loh5/g;", "getProgressView", "()Lcom/tencent/mm/ui/widget/progress/RoundProgressBtn;", "progressView", "Lcom/tencent/mm/ui/widget/imageview/WeImageView;", "e", "getSuccessView", "()Lcom/tencent/mm/ui/widget/imageview/WeImageView;", "successView", "Landroid/widget/TextView;", "f", "getWordingView", "()Landroid/widget/TextView;", "wordingView", "Lkotlin/Function1;", "", "Loh5/f0;", "h", "Ldi5/l;", "getPublishHideListener", "()Ldi5/l;", "setPublishHideListener", "(Ldi5/l;)V", "publishHideListener", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "mz3/a", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class VideoExportStateView extends LinearLayout {

    /* renamed from: i, reason: collision with root package name */
    public static final a f159192i = new a(null);

    /* renamed from: m, reason: collision with root package name */
    public static final HashMap f159193m = new HashMap();

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public final g progressView;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public final g successView;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public final g wordingView;

    /* renamed from: g, reason: collision with root package name */
    public c f159197g;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public l publishHideListener;

    public VideoExportStateView(Context context) {
        super(context);
        this.progressView = h.a(new b(this));
        this.successView = h.a(new f(this));
        this.wordingView = h.a(new i(this));
    }

    public static final /* synthetic */ RoundProgressBtn a(VideoExportStateView videoExportStateView) {
        SnsMethodCalculate.markStartTimeMs("access$getProgressView", "com.tencent.mm.plugin.sns.ui.improve.item.header.view.VideoExportStateView");
        RoundProgressBtn progressView = videoExportStateView.getProgressView();
        SnsMethodCalculate.markEndTimeMs("access$getProgressView", "com.tencent.mm.plugin.sns.ui.improve.item.header.view.VideoExportStateView");
        return progressView;
    }

    public static final /* synthetic */ WeImageView b(VideoExportStateView videoExportStateView) {
        SnsMethodCalculate.markStartTimeMs("access$getSuccessView", "com.tencent.mm.plugin.sns.ui.improve.item.header.view.VideoExportStateView");
        WeImageView successView = videoExportStateView.getSuccessView();
        SnsMethodCalculate.markEndTimeMs("access$getSuccessView", "com.tencent.mm.plugin.sns.ui.improve.item.header.view.VideoExportStateView");
        return successView;
    }

    public static final /* synthetic */ HashMap c() {
        SnsMethodCalculate.markStartTimeMs("access$getUploadSightMap$cp", "com.tencent.mm.plugin.sns.ui.improve.item.header.view.VideoExportStateView");
        HashMap map = f159193m;
        SnsMethodCalculate.markEndTimeMs("access$getUploadSightMap$cp", "com.tencent.mm.plugin.sns.ui.improve.item.header.view.VideoExportStateView");
        return map;
    }

    public static final /* synthetic */ TextView d(VideoExportStateView videoExportStateView) {
        SnsMethodCalculate.markStartTimeMs("access$getWordingView", "com.tencent.mm.plugin.sns.ui.improve.item.header.view.VideoExportStateView");
        TextView wordingView = videoExportStateView.getWordingView();
        SnsMethodCalculate.markEndTimeMs("access$getWordingView", "com.tencent.mm.plugin.sns.ui.improve.item.header.view.VideoExportStateView");
        return wordingView;
    }

    private final RoundProgressBtn getProgressView() {
        SnsMethodCalculate.markStartTimeMs("getProgressView", "com.tencent.mm.plugin.sns.ui.improve.item.header.view.VideoExportStateView");
        RoundProgressBtn roundProgressBtn = (RoundProgressBtn) this.progressView.getValue();
        SnsMethodCalculate.markEndTimeMs("getProgressView", "com.tencent.mm.plugin.sns.ui.improve.item.header.view.VideoExportStateView");
        return roundProgressBtn;
    }

    private final WeImageView getSuccessView() {
        SnsMethodCalculate.markStartTimeMs("getSuccessView", "com.tencent.mm.plugin.sns.ui.improve.item.header.view.VideoExportStateView");
        WeImageView weImageView = (WeImageView) this.successView.getValue();
        SnsMethodCalculate.markEndTimeMs("getSuccessView", "com.tencent.mm.plugin.sns.ui.improve.item.header.view.VideoExportStateView");
        return weImageView;
    }

    private final TextView getWordingView() {
        SnsMethodCalculate.markStartTimeMs("getWordingView", "com.tencent.mm.plugin.sns.ui.improve.item.header.view.VideoExportStateView");
        TextView textView = (TextView) this.wordingView.getValue();
        SnsMethodCalculate.markEndTimeMs("getWordingView", "com.tencent.mm.plugin.sns.ui.improve.item.header.view.VideoExportStateView");
        return textView;
    }

    public final void e() {
        SnsMethodCalculate.markStartTimeMs("loadLayout", "com.tencent.mm.plugin.sns.ui.improve.item.header.view.VideoExportStateView");
        if (getChildCount() == 0) {
            ad.b(getContext()).inflate(R.layout.ec6, this);
            kq1.a aVar = (kq1.a) ((v) n0.c(v.class));
            aVar.pe(this, "sns_video_publish_tips");
            aVar.ae(this, 160, 33050);
        }
        SnsMethodCalculate.markEndTimeMs("loadLayout", "com.tencent.mm.plugin.sns.ui.improve.item.header.view.VideoExportStateView");
    }

    public final void f(String localIdStr, String snsIdStr) {
        SnsMethodCalculate.markStartTimeMs("publishSuccess", "com.tencent.mm.plugin.sns.ui.improve.item.header.view.VideoExportStateView");
        o.g(localIdStr, "localIdStr");
        o.g(snsIdStr, "snsIdStr");
        e();
        a.a(f159192i, localIdStr, 100);
        c cVar = this.f159197g;
        if (cVar != null) {
            cVar.cancel(false);
        }
        setVisibility(0);
        getProgressView().setVisibility(8);
        getSuccessView().setVisibility(0);
        getWordingView().setText(is4.a.r(getContext(), R.string.o9_));
        lq1.a.a(this, new mz3.c(snsIdStr));
        u0 u0Var = t0.f344539d;
        e eVar = new e(localIdStr, this, snsIdStr);
        t0 t0Var = (t0) u0Var;
        t0Var.getClass();
        this.f159197g = t0Var.z(eVar, 3000L, false);
        SnsMethodCalculate.markEndTimeMs("publishSuccess", "com.tencent.mm.plugin.sns.ui.improve.item.header.view.VideoExportStateView");
    }

    public final void g(String str, int i16) {
        SnsMethodCalculate.markStartTimeMs("updateProgress", "com.tencent.mm.plugin.sns.ui.improve.item.header.view.VideoExportStateView");
        if (str == null) {
            SnsMethodCalculate.markEndTimeMs("updateProgress", "com.tencent.mm.plugin.sns.ui.improve.item.header.view.VideoExportStateView");
            return;
        }
        if (f159192i.b(str) > i16) {
            SnsMethodCalculate.markEndTimeMs("updateProgress", "com.tencent.mm.plugin.sns.ui.improve.item.header.view.VideoExportStateView");
            return;
        }
        ((t0) t0.f344539d).B(new mz3.h(this, str, i16));
        SnsMethodCalculate.markEndTimeMs("updateProgress", "com.tencent.mm.plugin.sns.ui.improve.item.header.view.VideoExportStateView");
    }

    public final l getPublishHideListener() {
        SnsMethodCalculate.markStartTimeMs("getPublishHideListener", "com.tencent.mm.plugin.sns.ui.improve.item.header.view.VideoExportStateView");
        l lVar = this.publishHideListener;
        SnsMethodCalculate.markEndTimeMs("getPublishHideListener", "com.tencent.mm.plugin.sns.ui.improve.item.header.view.VideoExportStateView");
        return lVar;
    }

    public final void setPublishHideListener(l lVar) {
        SnsMethodCalculate.markStartTimeMs("setPublishHideListener", "com.tencent.mm.plugin.sns.ui.improve.item.header.view.VideoExportStateView");
        this.publishHideListener = lVar;
        SnsMethodCalculate.markEndTimeMs("setPublishHideListener", "com.tencent.mm.plugin.sns.ui.improve.item.header.view.VideoExportStateView");
    }

    public VideoExportStateView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.progressView = h.a(new b(this));
        this.successView = h.a(new f(this));
        this.wordingView = h.a(new i(this));
    }

    public VideoExportStateView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.progressView = h.a(new b(this));
        this.successView = h.a(new f(this));
        this.wordingView = h.a(new i(this));
    }
}
