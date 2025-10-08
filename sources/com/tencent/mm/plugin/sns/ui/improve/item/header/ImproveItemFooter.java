package com.tencent.mm.plugin.sns.ui.improve.item.header;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import c75.s0;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.SnsPostSuccessEvent;
import com.tencent.mm.autogen.events.SnsRepostEvent;
import com.tencent.mm.autogen.events.SnsSightUploadProgressEvent;
import com.tencent.mm.plugin.sns.storage.r2;
import com.tencent.mm.plugin.sns.ui.improve.item.header.view.VideoExportStateView;
import com.tencent.mm.plugin.sns.ui.m9;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.ad;
import dl.uw;
import h04.d;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import lz3.b;
import lz3.c;
import lz3.e;
import lz3.t;
import lz3.u;
import lz3.v;
import lz3.w;
import nz3.p;
import oh5.g;
import oh5.h;
import pz3.a;
import rd5.t0;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001d\b\u0016\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u00a2\u0006\u0004\b\u001f\u0010 B%\b\u0016\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\u0006\u0010\"\u001a\u00020!\u00a2\u0006\u0004\b\u001f\u0010#R\u001b\u0010\u0006\u001a\u00020\u00018BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0004\u0010\u0005R\u001b\u0010\t\u001a\u00020\u00018BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0007\u0010\u0003\u001a\u0004\b\b\u0010\u0005R\u001b\u0010\f\u001a\u00020\u00018BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\n\u0010\u0003\u001a\u0004\b\u000b\u0010\u0005R\u001b\u0010\u000f\u001a\u00020\u00018BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\r\u0010\u0003\u001a\u0004\b\u000e\u0010\u0005R\u001b\u0010\u0012\u001a\u00020\u00018BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0010\u0010\u0003\u001a\u0004\b\u0011\u0010\u0005R\u001b\u0010\u0017\u001a\u00020\u00138BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0014\u0010\u0003\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u001a\u001a\u00020\u00018BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0018\u0010\u0003\u001a\u0004\b\u0019\u0010\u0005\u00a8\u0006$"}, d2 = {"Lcom/tencent/mm/plugin/sns/ui/improve/item/header/ImproveItemFooter;", "Landroid/widget/LinearLayout;", "h", "Loh5/g;", "getFinderPostLayout", "()Landroid/widget/LinearLayout;", "finderPostLayout", "i", "getBizPostLayout", "bizPostLayout", "m", "getErrorTipLayout", "errorTipLayout", "n", "getOutsiderPostLayout", "outsiderPostLayout", "o", "getPostSecurityPassLayout", "postSecurityPassLayout", "Lcom/tencent/mm/plugin/sns/ui/improve/item/header/view/VideoExportStateView;", "p", "getExportVideoIndicatorLayout", "()Lcom/tencent/mm/plugin/sns/ui/improve/item/header/view/VideoExportStateView;", "exportVideoIndicatorLayout", "q", "getWsFoldJumpLayout", "wsFoldJumpLayout", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class ImproveItemFooter extends LinearLayout {

    /* renamed from: v, reason: collision with root package name */
    public static final /* synthetic */ int f159172v = 0;

    /* renamed from: d, reason: collision with root package name */
    public s0 f159173d;

    /* renamed from: e, reason: collision with root package name */
    public a f159174e;

    /* renamed from: f, reason: collision with root package name */
    public int f159175f;

    /* renamed from: g, reason: collision with root package name */
    public int f159176g;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public final g finderPostLayout;

    /* renamed from: i, reason: collision with root package name and from kotlin metadata */
    public final g bizPostLayout;

    /* renamed from: m, reason: collision with root package name and from kotlin metadata */
    public final g errorTipLayout;

    /* renamed from: n, reason: collision with root package name and from kotlin metadata */
    public final g outsiderPostLayout;

    /* renamed from: o, reason: collision with root package name and from kotlin metadata */
    public final g postSecurityPassLayout;

    /* renamed from: p, reason: collision with root package name and from kotlin metadata */
    public final g exportVideoIndicatorLayout;

    /* renamed from: q, reason: collision with root package name and from kotlin metadata */
    public final g wsFoldJumpLayout;

    /* renamed from: r, reason: collision with root package name */
    public final ImproveItemFooter$sightUploadListener$1 f159184r;

    /* renamed from: s, reason: collision with root package name */
    public final ImproveItemFooter$sightPostSuccessListener$1 f159185s;

    /* renamed from: t, reason: collision with root package name */
    public final d f159186t;

    /* renamed from: u, reason: collision with root package name */
    public final m9 f159187u;

    /* JADX WARN: Type inference failed for: r0v0, types: [com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter$sightUploadListener$1] */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter$sightPostSuccessListener$1] */
    public ImproveItemFooter(Context context) {
        super(context);
        setOrientation(1);
        setClipChildren(false);
        setClipToPadding(false);
        this.f159176g = -1;
        this.finderPostLayout = h.a(new e(this));
        this.bizPostLayout = h.a(new b(this));
        this.errorTipLayout = h.a(new c(this));
        this.outsiderPostLayout = h.a(new t(this));
        this.postSecurityPassLayout = h.a(new u(this));
        this.exportVideoIndicatorLayout = h.a(new lz3.d(this));
        this.wsFoldJumpLayout = h.a(new w(this));
        final b0 b0Var = b0.f50648d;
        this.f159184r = new IListener<SnsSightUploadProgressEvent>(b0Var) { // from class: com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter$sightUploadListener$1
            {
                this.__eventId = 55063671;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                p pVarK;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter$sightUploadListener$1");
                SnsSightUploadProgressEvent event = (SnsSightUploadProgressEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter$sightUploadListener$1");
                o.g(event, "event");
                ImproveItemFooter improveItemFooter = this.f159189d;
                a aVarB = ImproveItemFooter.b(improveItemFooter);
                if (aVarB == null || (pVarK = aVarB.k()) == null) {
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter$sightUploadListener$1");
                } else {
                    String strC1 = pVarK.c1();
                    if (VideoExportStateView.f159192i.c(strC1)) {
                        uw uwVar = event.f52180g;
                        if (o.b(uwVar.f214299a, strC1)) {
                            int i16 = ((uwVar.f214300b * 18) / 100) + 80;
                            String str = "local id:" + uwVar.f214299a + " progress:" + i16;
                            SnsMethodCalculate.markStartTimeMs("access$logI", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter");
                            improveItemFooter.g("MicroMsg.Improve.ItemFooter", str);
                            SnsMethodCalculate.markEndTimeMs("access$logI", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter");
                            ImproveItemFooter.c(improveItemFooter).g(uwVar.f214299a, i16);
                        }
                    }
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter$sightUploadListener$1");
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter$sightUploadListener$1");
                return false;
            }
        };
        this.f159185s = new IListener<SnsPostSuccessEvent>(b0Var) { // from class: com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter$sightPostSuccessListener$1
            {
                this.__eventId = -1557307777;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                p pVarK;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter$sightPostSuccessListener$1");
                SnsPostSuccessEvent event = (SnsPostSuccessEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter$sightPostSuccessListener$1");
                o.g(event, "event");
                String strJ = r2.j("sns_table_", event.f52170g.f213450a);
                a aVarB = ImproveItemFooter.b(this.f159188d);
                if (aVarB == null || (pVarK = aVarB.k()) == null) {
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter$sightPostSuccessListener$1");
                } else {
                    String strC1 = pVarK.c1();
                    if (VideoExportStateView.f159192i.c(strC1) && o.b(strJ, strC1)) {
                        SnsMethodCalculate.markStartTimeMs("access$logI", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter");
                        this.f159188d.g("MicroMsg.Improve.ItemFooter", "local id:" + strJ + " publishSuccess");
                        SnsMethodCalculate.markEndTimeMs("access$logI", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter");
                        dead();
                        ((t0) t0.f344539d).B(new v(this.f159188d, strJ));
                    }
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter$sightPostSuccessListener$1");
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter$sightPostSuccessListener$1");
                return false;
            }
        };
        this.f159186t = new d();
        this.f159187u = new m9();
        getExportVideoIndicatorLayout().setPublishHideListener(new lz3.a(this));
    }

    public static final /* synthetic */ LinearLayout a(ImproveItemFooter improveItemFooter) {
        SnsMethodCalculate.markStartTimeMs("access$getBizPostLayout", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter");
        LinearLayout bizPostLayout = improveItemFooter.getBizPostLayout();
        SnsMethodCalculate.markEndTimeMs("access$getBizPostLayout", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter");
        return bizPostLayout;
    }

    public static final /* synthetic */ a b(ImproveItemFooter improveItemFooter) {
        SnsMethodCalculate.markStartTimeMs("access$getData$p", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter");
        a aVar = improveItemFooter.f159174e;
        SnsMethodCalculate.markEndTimeMs("access$getData$p", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter");
        return aVar;
    }

    public static final /* synthetic */ VideoExportStateView c(ImproveItemFooter improveItemFooter) {
        SnsMethodCalculate.markStartTimeMs("access$getExportVideoIndicatorLayout", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter");
        VideoExportStateView exportVideoIndicatorLayout = improveItemFooter.getExportVideoIndicatorLayout();
        SnsMethodCalculate.markEndTimeMs("access$getExportVideoIndicatorLayout", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter");
        return exportVideoIndicatorLayout;
    }

    public static final /* synthetic */ LinearLayout d(ImproveItemFooter improveItemFooter) {
        SnsMethodCalculate.markStartTimeMs("access$getFinderPostLayout", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter");
        LinearLayout finderPostLayout = improveItemFooter.getFinderPostLayout();
        SnsMethodCalculate.markEndTimeMs("access$getFinderPostLayout", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter");
        return finderPostLayout;
    }

    public static final void e(ImproveItemFooter improveItemFooter) {
        p pVarK;
        SnsMethodCalculate.markStartTimeMs("access$tryRepostEvent", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter");
        improveItemFooter.getClass();
        SnsMethodCalculate.markStartTimeMs("tryRepostEvent", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter");
        a aVar = improveItemFooter.f159174e;
        if (aVar == null || (pVarK = aVar.k()) == null) {
            SnsMethodCalculate.markEndTimeMs("tryRepostEvent", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter");
        } else {
            SnsRepostEvent snsRepostEvent = new SnsRepostEvent();
            snsRepostEvent.f52176g.f213957a = pVarK.c1();
            snsRepostEvent.e();
            improveItemFooter.getErrorTipLayout().setVisibility(8);
            SnsMethodCalculate.markEndTimeMs("tryRepostEvent", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter");
        }
        SnsMethodCalculate.markEndTimeMs("access$tryRepostEvent", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter");
    }

    private final LinearLayout getBizPostLayout() {
        SnsMethodCalculate.markStartTimeMs("getBizPostLayout", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter");
        LinearLayout linearLayout = (LinearLayout) this.bizPostLayout.getValue();
        SnsMethodCalculate.markEndTimeMs("getBizPostLayout", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter");
        return linearLayout;
    }

    private final LinearLayout getErrorTipLayout() {
        SnsMethodCalculate.markStartTimeMs("getErrorTipLayout", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter");
        LinearLayout linearLayout = (LinearLayout) this.errorTipLayout.getValue();
        SnsMethodCalculate.markEndTimeMs("getErrorTipLayout", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter");
        return linearLayout;
    }

    private final VideoExportStateView getExportVideoIndicatorLayout() {
        SnsMethodCalculate.markStartTimeMs("getExportVideoIndicatorLayout", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter");
        VideoExportStateView videoExportStateView = (VideoExportStateView) this.exportVideoIndicatorLayout.getValue();
        SnsMethodCalculate.markEndTimeMs("getExportVideoIndicatorLayout", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter");
        return videoExportStateView;
    }

    private final LinearLayout getFinderPostLayout() {
        SnsMethodCalculate.markStartTimeMs("getFinderPostLayout", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter");
        LinearLayout linearLayout = (LinearLayout) this.finderPostLayout.getValue();
        SnsMethodCalculate.markEndTimeMs("getFinderPostLayout", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter");
        return linearLayout;
    }

    private final LinearLayout getOutsiderPostLayout() {
        SnsMethodCalculate.markStartTimeMs("getOutsiderPostLayout", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter");
        LinearLayout linearLayout = (LinearLayout) this.outsiderPostLayout.getValue();
        SnsMethodCalculate.markEndTimeMs("getOutsiderPostLayout", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter");
        return linearLayout;
    }

    private final LinearLayout getPostSecurityPassLayout() {
        SnsMethodCalculate.markStartTimeMs("getPostSecurityPassLayout", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter");
        LinearLayout linearLayout = (LinearLayout) this.postSecurityPassLayout.getValue();
        SnsMethodCalculate.markEndTimeMs("getPostSecurityPassLayout", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter");
        return linearLayout;
    }

    private final LinearLayout getWsFoldJumpLayout() {
        SnsMethodCalculate.markStartTimeMs("getWsFoldJumpLayout", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter");
        LinearLayout linearLayout = (LinearLayout) this.wsFoldJumpLayout.getValue();
        SnsMethodCalculate.markEndTimeMs("getWsFoldJumpLayout", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter");
        return linearLayout;
    }

    public final void f(LinearLayout linearLayout, int i16) {
        SnsMethodCalculate.markStartTimeMs("inflateLayout", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter");
        if (linearLayout.getChildCount() == 0) {
            ad.b(linearLayout.getContext()).inflate(i16, (ViewGroup) linearLayout, true);
        }
        SnsMethodCalculate.markEndTimeMs("inflateLayout", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter");
    }

    public final void g(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("logI", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter");
        m2.j(str, "[" + yz3.t.f440715a.a(this.f159174e) + '-' + hashCode() + ']' + str2, null);
        SnsMethodCalculate.markEndTimeMs("logI", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x040c  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x041b  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x04f6  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x04fc  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x05bf  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x05d6  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0688  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x07ae  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x07b1  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x07b9  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x07bb  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x07be  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x07c5  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x07c8  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x07cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void h(c75.s0 r27, pz3.a r28, int r29, int r30) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 2009
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter.h(c75.s0, pz3.a, int, int):void");
    }

    public final void i(a aVar) {
        SnsMethodCalculate.markStartTimeMs("onViewRecycled", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter");
        g("MicroMsg.Improve.ItemFooter", "[" + hashCode() + "]onViewRecycled");
        dead();
        dead();
        this.f159186t.d();
        this.f159187u.d();
        SnsMethodCalculate.markEndTimeMs("onViewRecycled", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter");
    }

    public final void j() {
        SnsMethodCalculate.markStartTimeMs("removeFinderFooter", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter");
        removeView(getFinderPostLayout());
        removeView(getOutsiderPostLayout());
        SnsMethodCalculate.markEndTimeMs("removeFinderFooter", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter");
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter$sightUploadListener$1] */
    /* JADX WARN: Type inference failed for: r2v2, types: [com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter$sightPostSuccessListener$1] */
    public ImproveItemFooter(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setOrientation(1);
        setClipChildren(false);
        setClipToPadding(false);
        this.f159176g = -1;
        this.finderPostLayout = h.a(new e(this));
        this.bizPostLayout = h.a(new b(this));
        this.errorTipLayout = h.a(new c(this));
        this.outsiderPostLayout = h.a(new t(this));
        this.postSecurityPassLayout = h.a(new u(this));
        this.exportVideoIndicatorLayout = h.a(new lz3.d(this));
        this.wsFoldJumpLayout = h.a(new w(this));
        final b0 b0Var = b0.f50648d;
        this.f159184r = new IListener<SnsSightUploadProgressEvent>(b0Var) { // from class: com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter$sightUploadListener$1
            {
                this.__eventId = 55063671;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                p pVarK;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter$sightUploadListener$1");
                SnsSightUploadProgressEvent event = (SnsSightUploadProgressEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter$sightUploadListener$1");
                o.g(event, "event");
                ImproveItemFooter improveItemFooter = this.f159189d;
                a aVarB = ImproveItemFooter.b(improveItemFooter);
                if (aVarB == null || (pVarK = aVarB.k()) == null) {
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter$sightUploadListener$1");
                } else {
                    String strC1 = pVarK.c1();
                    if (VideoExportStateView.f159192i.c(strC1)) {
                        uw uwVar = event.f52180g;
                        if (o.b(uwVar.f214299a, strC1)) {
                            int i16 = ((uwVar.f214300b * 18) / 100) + 80;
                            String str = "local id:" + uwVar.f214299a + " progress:" + i16;
                            SnsMethodCalculate.markStartTimeMs("access$logI", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter");
                            improveItemFooter.g("MicroMsg.Improve.ItemFooter", str);
                            SnsMethodCalculate.markEndTimeMs("access$logI", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter");
                            ImproveItemFooter.c(improveItemFooter).g(uwVar.f214299a, i16);
                        }
                    }
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter$sightUploadListener$1");
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter$sightUploadListener$1");
                return false;
            }
        };
        this.f159185s = new IListener<SnsPostSuccessEvent>(b0Var) { // from class: com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter$sightPostSuccessListener$1
            {
                this.__eventId = -1557307777;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                p pVarK;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter$sightPostSuccessListener$1");
                SnsPostSuccessEvent event = (SnsPostSuccessEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter$sightPostSuccessListener$1");
                o.g(event, "event");
                String strJ = r2.j("sns_table_", event.f52170g.f213450a);
                a aVarB = ImproveItemFooter.b(this.f159188d);
                if (aVarB == null || (pVarK = aVarB.k()) == null) {
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter$sightPostSuccessListener$1");
                } else {
                    String strC1 = pVarK.c1();
                    if (VideoExportStateView.f159192i.c(strC1) && o.b(strJ, strC1)) {
                        SnsMethodCalculate.markStartTimeMs("access$logI", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter");
                        this.f159188d.g("MicroMsg.Improve.ItemFooter", "local id:" + strJ + " publishSuccess");
                        SnsMethodCalculate.markEndTimeMs("access$logI", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter");
                        dead();
                        ((t0) t0.f344539d).B(new v(this.f159188d, strJ));
                    }
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter$sightPostSuccessListener$1");
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter$sightPostSuccessListener$1");
                return false;
            }
        };
        this.f159186t = new d();
        this.f159187u = new m9();
        getExportVideoIndicatorLayout().setPublishHideListener(new lz3.a(this));
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter$sightUploadListener$1] */
    /* JADX WARN: Type inference failed for: r2v2, types: [com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter$sightPostSuccessListener$1] */
    public ImproveItemFooter(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        setOrientation(1);
        setClipChildren(false);
        setClipToPadding(false);
        this.f159176g = -1;
        this.finderPostLayout = h.a(new e(this));
        this.bizPostLayout = h.a(new b(this));
        this.errorTipLayout = h.a(new c(this));
        this.outsiderPostLayout = h.a(new t(this));
        this.postSecurityPassLayout = h.a(new u(this));
        this.exportVideoIndicatorLayout = h.a(new lz3.d(this));
        this.wsFoldJumpLayout = h.a(new w(this));
        final b0 b0Var = b0.f50648d;
        this.f159184r = new IListener<SnsSightUploadProgressEvent>(b0Var) { // from class: com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter$sightUploadListener$1
            {
                this.__eventId = 55063671;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                p pVarK;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter$sightUploadListener$1");
                SnsSightUploadProgressEvent event = (SnsSightUploadProgressEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter$sightUploadListener$1");
                o.g(event, "event");
                ImproveItemFooter improveItemFooter = this.f159189d;
                a aVarB = ImproveItemFooter.b(improveItemFooter);
                if (aVarB == null || (pVarK = aVarB.k()) == null) {
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter$sightUploadListener$1");
                } else {
                    String strC1 = pVarK.c1();
                    if (VideoExportStateView.f159192i.c(strC1)) {
                        uw uwVar = event.f52180g;
                        if (o.b(uwVar.f214299a, strC1)) {
                            int i162 = ((uwVar.f214300b * 18) / 100) + 80;
                            String str = "local id:" + uwVar.f214299a + " progress:" + i162;
                            SnsMethodCalculate.markStartTimeMs("access$logI", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter");
                            improveItemFooter.g("MicroMsg.Improve.ItemFooter", str);
                            SnsMethodCalculate.markEndTimeMs("access$logI", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter");
                            ImproveItemFooter.c(improveItemFooter).g(uwVar.f214299a, i162);
                        }
                    }
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter$sightUploadListener$1");
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter$sightUploadListener$1");
                return false;
            }
        };
        this.f159185s = new IListener<SnsPostSuccessEvent>(b0Var) { // from class: com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter$sightPostSuccessListener$1
            {
                this.__eventId = -1557307777;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                p pVarK;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter$sightPostSuccessListener$1");
                SnsPostSuccessEvent event = (SnsPostSuccessEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter$sightPostSuccessListener$1");
                o.g(event, "event");
                String strJ = r2.j("sns_table_", event.f52170g.f213450a);
                a aVarB = ImproveItemFooter.b(this.f159188d);
                if (aVarB == null || (pVarK = aVarB.k()) == null) {
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter$sightPostSuccessListener$1");
                } else {
                    String strC1 = pVarK.c1();
                    if (VideoExportStateView.f159192i.c(strC1) && o.b(strJ, strC1)) {
                        SnsMethodCalculate.markStartTimeMs("access$logI", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter");
                        this.f159188d.g("MicroMsg.Improve.ItemFooter", "local id:" + strJ + " publishSuccess");
                        SnsMethodCalculate.markEndTimeMs("access$logI", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter");
                        dead();
                        ((t0) t0.f344539d).B(new v(this.f159188d, strJ));
                    }
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter$sightPostSuccessListener$1");
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter$sightPostSuccessListener$1");
                return false;
            }
        };
        this.f159186t = new d();
        this.f159187u = new m9();
        getExportVideoIndicatorLayout().setPublishHideListener(new lz3.a(this));
    }
}
