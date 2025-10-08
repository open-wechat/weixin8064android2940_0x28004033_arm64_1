package com.tencent.mm.plugin.sns.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.view.x2c.X2CTextView;

/* loaded from: classes4.dex */
public class AsyncTextView extends X2CTextView implements Runnable {

    /* renamed from: u */
    public static final /* synthetic */ int f156492u = 0;

    /* renamed from: g */
    public Context f156493g;

    /* renamed from: h */
    public String f156494h;

    /* renamed from: i */
    public String f156495i;

    /* renamed from: m */
    public boolean f156496m;

    /* renamed from: n */
    public String f156497n;

    /* renamed from: o */
    public com.tencent.mm.pluginsdk.ui.span.a1 f156498o;

    /* renamed from: p */
    public int f156499p;

    /* renamed from: q */
    public com.tencent.mm.contact.l f156500q;

    /* renamed from: r */
    public int f156501r;

    /* renamed from: s */
    public boolean f156502s;

    /* renamed from: t */
    public final u0 f156503t;

    public AsyncTextView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f156500q = null;
        this.f156501r = 0;
        this.f156502s = false;
        this.f156503t = new u0();
        a(context);
    }

    public final void a(Context context) {
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.AsyncTextView");
        this.f156493g = context;
        this.f156501r = com.tencent.mm.ui.lk.a(context, 14);
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.AsyncTextView");
    }

    public void f(String str, String str2, com.tencent.mm.pluginsdk.ui.span.a1 a1Var, boolean z16, String str3, int i16, boolean z17) {
        SnsMethodCalculate.markStartTimeMs("setContent", "com.tencent.mm.plugin.sns.ui.AsyncTextView");
        this.f156495i = str;
        this.f156494h = str2;
        this.f156499p = i16;
        this.f156496m = z16;
        this.f156497n = str3;
        this.f156498o = a1Var;
        run();
        SnsMethodCalculate.markEndTimeMs("setContent", "com.tencent.mm.plugin.sns.ui.AsyncTextView");
    }

    @Override // android.widget.TextView, android.view.View
    public int getBaseline() {
        SnsMethodCalculate.markStartTimeMs("getBaseline", "com.tencent.mm.plugin.sns.ui.AsyncTextView");
        try {
            int baseline = super.getBaseline();
            SnsMethodCalculate.markEndTimeMs("getBaseline", "com.tencent.mm.plugin.sns.ui.AsyncTextView");
            return baseline;
        } catch (Throwable unused) {
            SnsMethodCalculate.markEndTimeMs("getBaseline", "com.tencent.mm.plugin.sns.ui.AsyncTextView");
            return -1;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        SnsMethodCalculate.markStartTimeMs("onDraw", "com.tencent.mm.plugin.sns.ui.AsyncTextView");
        try {
            super.onDraw(canvas);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AsyncTextView", th6, "", new Object[0]);
        }
        SnsMethodCalculate.markEndTimeMs("onDraw", "com.tencent.mm.plugin.sns.ui.AsyncTextView");
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onMeasure(int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("onMeasure", "com.tencent.mm.plugin.sns.ui.AsyncTextView");
        try {
            super.onMeasure(i16, i17);
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("onMeasure", "com.tencent.mm.plugin.sns.ui.AsyncTextView");
    }

    @Override // android.widget.TextView, android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        SnsMethodCalculate.markStartTimeMs("onPreDraw", "com.tencent.mm.plugin.sns.ui.AsyncTextView");
        try {
            boolean zOnPreDraw = super.onPreDraw();
            SnsMethodCalculate.markEndTimeMs("onPreDraw", "com.tencent.mm.plugin.sns.ui.AsyncTextView");
            return zOnPreDraw;
        } catch (Throwable unused) {
            SnsMethodCalculate.markEndTimeMs("onPreDraw", "com.tencent.mm.plugin.sns.ui.AsyncTextView");
            return true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01a0  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() {
        /*
            Method dump skipped, instructions count: 447
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.AsyncTextView.run():void");
    }

    public void setContactInfo(com.tencent.mm.contact.l lVar) {
        SnsMethodCalculate.markStartTimeMs("setContactInfo", "com.tencent.mm.plugin.sns.ui.AsyncTextView");
        this.f156500q = lVar;
        SnsMethodCalculate.markEndTimeMs("setContactInfo", "com.tencent.mm.plugin.sns.ui.AsyncTextView");
    }

    public AsyncTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f156500q = null;
        this.f156501r = 0;
        this.f156502s = false;
        this.f156503t = new u0();
        a(context);
    }

    public AsyncTextView(Context context) {
        super(context);
        this.f156500q = null;
        this.f156501r = 0;
        this.f156502s = false;
        this.f156503t = new u0();
        a(context);
    }
}
