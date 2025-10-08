package com.tencent.mm.plugin.sns.ad.widget.interactionlabel;

import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.f;
import androidx.lifecycle.y;
import bv3.y0;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.SnsAdTagInteractionEvent;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.MMPAGView;
import dl.gv;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import org.json.JSONObject;
import pw3.p;
import rv3.m0;
import rv3.u1;
import rv3.v1;
import rv3.w1;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010>\u001a\u00020\u0006\u0012\b\u0010@\u001a\u0004\u0018\u00010?\u00a2\u0006\u0004\bA\u0010BB#\b\u0016\u0012\u0006\u0010>\u001a\u00020\u0006\u0012\b\u0010@\u001a\u0004\u0018\u00010?\u0012\u0006\u0010D\u001a\u00020C\u00a2\u0006\u0004\bA\u0010EJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002R$\u0010\r\u001a\u0004\u0018\u00010\u00068\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR$\u0010\u0015\u001a\u0004\u0018\u00010\u000e8\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R$\u0010\u0019\u001a\u0004\u0018\u00010\u000e8\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\b\u0016\u0010\u0010\u001a\u0004\b\u0017\u0010\u0012\"\u0004\b\u0018\u0010\u0014R$\u0010!\u001a\u0004\u0018\u00010\u001a8\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R$\u0010%\u001a\u0004\u0018\u00010\u000e8\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\b\"\u0010\u0010\u001a\u0004\b#\u0010\u0012\"\u0004\b$\u0010\u0014R$\u0010)\u001a\u0004\u0018\u00010\u001a8\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\b&\u0010\u001c\u001a\u0004\b'\u0010\u001e\"\u0004\b(\u0010 R$\u00101\u001a\u0004\u0018\u00010*8\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R$\u00105\u001a\u0004\u0018\u00010*8\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\b2\u0010,\u001a\u0004\b3\u0010.\"\u0004\b4\u00100R$\u0010=\u001a\u0004\u0018\u0001068\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<\u00a8\u0006F"}, d2 = {"Lcom/tencent/mm/plugin/sns/ad/widget/interactionlabel/SnsAdInteractionTagView;", "Landroid/widget/FrameLayout;", "", "enabled", "Loh5/f0;", "setEventListenerEnabled", "Landroid/content/Context;", "d", "Landroid/content/Context;", "getMContext", "()Landroid/content/Context;", "setMContext", "(Landroid/content/Context;)V", "mContext", "Landroid/view/ViewGroup;", "e", "Landroid/view/ViewGroup;", "getMMaterialContainer", "()Landroid/view/ViewGroup;", "setMMaterialContainer", "(Landroid/view/ViewGroup;)V", "mMaterialContainer", "f", "getMInitContainer", "setMInitContainer", "mInitContainer", "Landroid/widget/ImageView;", "g", "Landroid/widget/ImageView;", "getMInitThumb", "()Landroid/widget/ImageView;", "setMInitThumb", "(Landroid/widget/ImageView;)V", "mInitThumb", "h", "getMPagContainer", "setMPagContainer", "mPagContainer", "i", "getMPAGThumb", "setMPAGThumb", "mPAGThumb", "Landroid/widget/TextView;", "m", "Landroid/widget/TextView;", "getMTitle", "()Landroid/widget/TextView;", "setMTitle", "(Landroid/widget/TextView;)V", "mTitle", "n", "getMDesc", "setMDesc", "mDesc", "Lcom/tencent/mm/view/MMPAGView;", "o", "Lcom/tencent/mm/view/MMPAGView;", "getMPAGView", "()Lcom/tencent/mm/view/MMPAGView;", "setMPAGView", "(Lcom/tencent/mm/view/MMPAGView;)V", "mPAGView", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public class SnsAdInteractionTagView extends FrameLayout {
    public static final /* synthetic */ int A = 0;

    /* renamed from: d, reason: from kotlin metadata */
    public Context mContext;

    /* renamed from: e, reason: from kotlin metadata */
    public ViewGroup mMaterialContainer;

    /* renamed from: f, reason: from kotlin metadata */
    public ViewGroup mInitContainer;

    /* renamed from: g, reason: from kotlin metadata */
    public ImageView mInitThumb;

    /* renamed from: h, reason: from kotlin metadata */
    public ViewGroup mPagContainer;

    /* renamed from: i, reason: from kotlin metadata */
    public ImageView mPAGThumb;

    /* renamed from: m, reason: from kotlin metadata */
    public TextView mTitle;

    /* renamed from: n, reason: from kotlin metadata */
    public TextView mDesc;

    /* renamed from: o, reason: from kotlin metadata */
    public MMPAGView mPAGView;

    /* renamed from: p */
    public int f153824p;

    /* renamed from: q */
    public boolean f153825q;

    /* renamed from: r */
    public SnsInfo f153826r;

    /* renamed from: s */
    public m0 f153827s;

    /* renamed from: t */
    public int f153828t;

    /* renamed from: u */
    public int f153829u;

    /* renamed from: v */
    public boolean f153830v;

    /* renamed from: w */
    public boolean f153831w;

    /* renamed from: x */
    public final v1 f153832x;

    /* renamed from: y */
    public final w1 f153833y;

    /* renamed from: z */
    public final SnsAdInteractionTagView$mSnsAdTagEventListener$1 f153834z;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SnsAdInteractionTagView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    public static final void a(SnsAdInteractionTagView snsAdInteractionTagView) {
        SnsMethodCalculate.markStartTimeMs("access$doReset", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionTagView");
        snsAdInteractionTagView.getClass();
        SnsMethodCalculate.markStartTimeMs("doReset", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionTagView");
        if (snsAdInteractionTagView.f153830v) {
            snsAdInteractionTagView.f153830v = false;
            snsAdInteractionTagView.setEventListenerEnabled(false);
        }
        snsAdInteractionTagView.f153831w = false;
        snsAdInteractionTagView.f153826r = null;
        MMPAGView mMPAGView = snsAdInteractionTagView.mPAGView;
        if (mMPAGView != null) {
            y0.h(mMPAGView);
            MMPAGView mMPAGView2 = snsAdInteractionTagView.mPAGView;
            snsAdInteractionTagView.mPAGView = null;
            if (mMPAGView2 != null) {
                mMPAGView2.j(snsAdInteractionTagView.f153832x);
            }
            if (mMPAGView2 != null) {
                mMPAGView2.i(snsAdInteractionTagView.f153833y);
            }
            if (mMPAGView2 != null) {
                mMPAGView2.post(new u1(mMPAGView2));
            }
        }
        SnsMethodCalculate.markEndTimeMs("doReset", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionTagView");
        SnsMethodCalculate.markEndTimeMs("access$doReset", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionTagView");
    }

    public static final void b(int i16, int i17, SnsInfo snsInfo) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("buildSnsAdTagInteractionEvent", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionTagView");
        SnsMethodCalculate.markStartTimeMs("buildSnsAdTagInteractionEvent", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionTagView$Companion");
        o.g(snsInfo, "snsInfo");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("actionType", i17);
        } catch (JSONException e16) {
            m2.e("SnsAdInteractionTagView", "buildSnsAdTagInteractionEvent, exp is " + e16, null);
        }
        SnsAdTagInteractionEvent snsAdTagInteractionEvent = new SnsAdTagInteractionEvent();
        gv gvVar = snsAdTagInteractionEvent.f52140g;
        gvVar.getClass();
        gvVar.f212963a = snsInfo.field_snsId;
        gvVar.f212964b = jSONObject.toString();
        snsAdTagInteractionEvent.e();
        SnsMethodCalculate.markEndTimeMs("buildSnsAdTagInteractionEvent", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionTagView$Companion");
        SnsMethodCalculate.markEndTimeMs("buildSnsAdTagInteractionEvent", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionTagView");
    }

    private final void setEventListenerEnabled(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setEventListenerEnabled", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionTagView");
        m2.j("SnsAdInteractionTagView", "setEventListenerEnabled is " + z16, null);
        SnsAdInteractionTagView$mSnsAdTagEventListener$1 snsAdInteractionTagView$mSnsAdTagEventListener$1 = this.f153834z;
        if (z16) {
            snsAdInteractionTagView$mSnsAdTagEventListener$1.alive();
        } else {
            snsAdInteractionTagView$mSnsAdTagEventListener$1.dead();
        }
        SnsMethodCalculate.markEndTimeMs("setEventListenerEnabled", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionTagView");
    }

    /* JADX WARN: Removed duplicated region for block: B:170:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x016c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(int r18, com.tencent.mm.plugin.sns.storage.SnsInfo r19, boolean r20) {
        /*
            Method dump skipped, instructions count: 555
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionTagView.c(int, com.tencent.mm.plugin.sns.storage.SnsInfo, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0122  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d() {
        /*
            Method dump skipped, instructions count: 302
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionTagView.d():void");
    }

    public final Context getMContext() {
        SnsMethodCalculate.markStartTimeMs("getMContext", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionTagView");
        Context context = this.mContext;
        SnsMethodCalculate.markEndTimeMs("getMContext", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionTagView");
        return context;
    }

    public final TextView getMDesc() {
        SnsMethodCalculate.markStartTimeMs("getMDesc", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionTagView");
        TextView textView = this.mDesc;
        SnsMethodCalculate.markEndTimeMs("getMDesc", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionTagView");
        return textView;
    }

    public final ViewGroup getMInitContainer() {
        SnsMethodCalculate.markStartTimeMs("getMInitContainer", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionTagView");
        ViewGroup viewGroup = this.mInitContainer;
        SnsMethodCalculate.markEndTimeMs("getMInitContainer", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionTagView");
        return viewGroup;
    }

    public final ImageView getMInitThumb() {
        SnsMethodCalculate.markStartTimeMs("getMInitThumb", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionTagView");
        ImageView imageView = this.mInitThumb;
        SnsMethodCalculate.markEndTimeMs("getMInitThumb", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionTagView");
        return imageView;
    }

    public final ViewGroup getMMaterialContainer() {
        SnsMethodCalculate.markStartTimeMs("getMMaterialContainer", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionTagView");
        ViewGroup viewGroup = this.mMaterialContainer;
        SnsMethodCalculate.markEndTimeMs("getMMaterialContainer", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionTagView");
        return viewGroup;
    }

    public final ImageView getMPAGThumb() {
        SnsMethodCalculate.markStartTimeMs("getMPAGThumb", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionTagView");
        ImageView imageView = this.mPAGThumb;
        SnsMethodCalculate.markEndTimeMs("getMPAGThumb", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionTagView");
        return imageView;
    }

    public final MMPAGView getMPAGView() {
        SnsMethodCalculate.markStartTimeMs("getMPAGView", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionTagView");
        MMPAGView mMPAGView = this.mPAGView;
        SnsMethodCalculate.markEndTimeMs("getMPAGView", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionTagView");
        return mMPAGView;
    }

    public final ViewGroup getMPagContainer() {
        SnsMethodCalculate.markStartTimeMs("getMPagContainer", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionTagView");
        ViewGroup viewGroup = this.mPagContainer;
        SnsMethodCalculate.markEndTimeMs("getMPagContainer", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionTagView");
        return viewGroup;
    }

    public final TextView getMTitle() {
        SnsMethodCalculate.markStartTimeMs("getMTitle", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionTagView");
        TextView textView = this.mTitle;
        SnsMethodCalculate.markEndTimeMs("getMTitle", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionTagView");
        return textView;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        SnsMethodCalculate.markStartTimeMs("onAttachedToWindow", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionTagView");
        super.onAttachedToWindow();
        m2.j("SnsAdInteractionTagView", "onAttachedToWindow", null);
        SnsMethodCalculate.markEndTimeMs("onAttachedToWindow", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionTagView");
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        SnsMethodCalculate.markStartTimeMs("onConfigurationChanged", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionTagView");
        super.onConfigurationChanged(configuration);
        m2.j("SnsAdInteractionTagView", "notifyConfigurationChanged, refreshUI", null);
        d();
        SnsMethodCalculate.markEndTimeMs("onConfigurationChanged", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionTagView");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        SnsMethodCalculate.markStartTimeMs("onDetachedFromWindow", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionTagView");
        super.onDetachedFromWindow();
        m2.j("SnsAdInteractionTagView", "onDetachedFromWindow", null);
        SnsMethodCalculate.markEndTimeMs("onDetachedFromWindow", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionTagView");
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        SnsMethodCalculate.markStartTimeMs("onStartTemporaryDetach", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionTagView");
        SnsMethodCalculate.markEndTimeMs("onStartTemporaryDetach", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionTagView");
    }

    public final void setMContext(Context context) {
        SnsMethodCalculate.markStartTimeMs("setMContext", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionTagView");
        this.mContext = context;
        SnsMethodCalculate.markEndTimeMs("setMContext", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionTagView");
    }

    public final void setMDesc(TextView textView) {
        SnsMethodCalculate.markStartTimeMs("setMDesc", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionTagView");
        this.mDesc = textView;
        SnsMethodCalculate.markEndTimeMs("setMDesc", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionTagView");
    }

    public final void setMInitContainer(ViewGroup viewGroup) {
        SnsMethodCalculate.markStartTimeMs("setMInitContainer", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionTagView");
        this.mInitContainer = viewGroup;
        SnsMethodCalculate.markEndTimeMs("setMInitContainer", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionTagView");
    }

    public final void setMInitThumb(ImageView imageView) {
        SnsMethodCalculate.markStartTimeMs("setMInitThumb", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionTagView");
        this.mInitThumb = imageView;
        SnsMethodCalculate.markEndTimeMs("setMInitThumb", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionTagView");
    }

    public final void setMMaterialContainer(ViewGroup viewGroup) {
        SnsMethodCalculate.markStartTimeMs("setMMaterialContainer", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionTagView");
        this.mMaterialContainer = viewGroup;
        SnsMethodCalculate.markEndTimeMs("setMMaterialContainer", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionTagView");
    }

    public final void setMPAGThumb(ImageView imageView) {
        SnsMethodCalculate.markStartTimeMs("setMPAGThumb", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionTagView");
        this.mPAGThumb = imageView;
        SnsMethodCalculate.markEndTimeMs("setMPAGThumb", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionTagView");
    }

    public final void setMPAGView(MMPAGView mMPAGView) {
        SnsMethodCalculate.markStartTimeMs("setMPAGView", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionTagView");
        this.mPAGView = mMPAGView;
        SnsMethodCalculate.markEndTimeMs("setMPAGView", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionTagView");
    }

    public final void setMPagContainer(ViewGroup viewGroup) {
        SnsMethodCalculate.markStartTimeMs("setMPagContainer", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionTagView");
        this.mPagContainer = viewGroup;
        SnsMethodCalculate.markEndTimeMs("setMPagContainer", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionTagView");
    }

    public final void setMTitle(TextView textView) {
        SnsMethodCalculate.markStartTimeMs("setMTitle", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionTagView");
        this.mTitle = textView;
        SnsMethodCalculate.markEndTimeMs("setMTitle", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionTagView");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r5v1, types: [com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionTagView$mSnsAdTagEventListener$1] */
    public SnsAdInteractionTagView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f153832x = new v1(this);
        this.f153833y = new w1(this);
        final b0 b0Var = b0.f50648d;
        this.f153834z = new IListener<SnsAdTagInteractionEvent>(b0Var) { // from class: com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionTagView$mSnsAdTagEventListener$1
            {
                this.__eventId = -1934797353;
            }

            /* JADX WARN: Removed duplicated region for block: B:12:0x0049  */
            /* JADX WARN: Removed duplicated region for block: B:83:0x0180  */
            @Override // com.tencent.mm.sdk.event.IListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public boolean callback(com.tencent.mm.sdk.event.IEvent r19) {
                /*
                    Method dump skipped, instructions count: 681
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionTagView$mSnsAdTagEventListener$1.callback(com.tencent.mm.sdk.event.IEvent):boolean");
            }
        };
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionTagView");
        this.mContext = context;
        View.inflate(context, R.layout.dww, this);
        this.mMaterialContainer = (ViewGroup) findViewById(R.id.qlw);
        this.mInitContainer = (ViewGroup) findViewById(R.id.rrq);
        this.mInitThumb = (ImageView) findViewById(R.id.rrr);
        this.mPagContainer = (ViewGroup) findViewById(R.id.raf);
        this.mPAGThumb = (ImageView) findViewById(R.id.rag);
        this.mTitle = (TextView) findViewById(R.id.obc);
        this.mDesc = (TextView) findViewById(R.id.cu2);
        Object obj = this.mContext;
        SnsMethodCalculate.markStartTimeMs("listenDestroy", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionTagView");
        try {
            if (obj instanceof y) {
                ((y) obj).getLifecycle().a(new f() { // from class: com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionTagView$listenDestroy$1$1
                    @Override // androidx.lifecycle.f, androidx.lifecycle.h
                    public void onDestroy(y owner) {
                        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionTagView$listenDestroy$1$1");
                        o.g(owner, "owner");
                        m2.j("SnsAdInteractionTagView", "onDestroy, doReset", null);
                        SnsAdInteractionTagView.a(this.f153835d);
                        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionTagView$listenDestroy$1$1");
                    }
                });
            }
        } catch (Throwable th6) {
            p.c("SnsAdInteractionTagView_listenDestroy", th6);
        }
        SnsMethodCalculate.markEndTimeMs("listenDestroy", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionTagView");
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionTagView");
    }
}
