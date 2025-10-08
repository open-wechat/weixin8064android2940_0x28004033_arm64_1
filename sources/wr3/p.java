package wr3;

import android.content.Context;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import vr3.r;

/* loaded from: classes4.dex */
public final class p extends e {

    /* renamed from: b */
    public final Context f416828b;

    /* renamed from: c */
    public final vr3.n f416829c;

    /* renamed from: d */
    public final r f416830d;

    /* renamed from: e */
    public final vr3.p f416831e;

    /* renamed from: f */
    public final int f416832f;

    /* renamed from: g */
    public final String f416833g;

    public p(Context mContext, vr3.n mViewHolder, r mDataProvider, vr3.p mActionProvider) {
        kotlin.jvm.internal.o.g(mContext, "mContext");
        kotlin.jvm.internal.o.g(mViewHolder, "mViewHolder");
        kotlin.jvm.internal.o.g(mDataProvider, "mDataProvider");
        kotlin.jvm.internal.o.g(mActionProvider, "mActionProvider");
        this.f416828b = mContext;
        this.f416829c = mViewHolder;
        this.f416830d = mDataProvider;
        this.f416831e = mActionProvider;
        this.f416832f = 210;
        this.f416833g = "AdItemElement.SocialChainElement";
    }

    @Override // wr3.e
    public String a() {
        SnsMethodCalculate.markStartTimeMs(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "com.tencent.mm.plugin.sns.ad.improve.base.elements.SocialChainElement");
        SnsMethodCalculate.markEndTimeMs(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "com.tencent.mm.plugin.sns.ad.improve.base.elements.SocialChainElement");
        return "SocialChainElement";
    }

    /* JADX WARN: Removed duplicated region for block: B:270:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x02d5  */
    @Override // wr3.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void d() {
        /*
            Method dump skipped, instructions count: 777
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wr3.p.d():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x0069  */
    @Override // wr3.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void e() {
        /*
            r9 = this;
            java.lang.String r0 = "updateOnAdChanged"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ad.improve.base.elements.SocialChainElement"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            java.lang.String r2 = "updateAppNameInfo"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r1)
            vr3.r r3 = r9.f416830d
            ur3.b r3 = (ur3.b) r3
            r3.getClass()
            java.lang.String r4 = "getAppName"
            java.lang.String r5 = "com.tencent.mm.plugin.sns.ad.improve.adapter.list.BaseDataProvider"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r4, r5)
            com.tencent.mm.plugin.sns.ui.vs r6 = r3.f375256b
            java.lang.String r7 = ""
            if (r6 == 0) goto L2c
            java.lang.CharSequence r6 = r6.I
            if (r6 == 0) goto L2c
            java.lang.String r6 = r6.toString()
            if (r6 != 0) goto L2d
        L2c:
            r6 = r7
        L2d:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r4, r5)
            r3.getClass()
            java.lang.String r4 = "isShowAppName"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r4, r5)
            com.tencent.mm.plugin.sns.ui.vs r3 = r3.f375256b
            r8 = 0
            if (r3 == 0) goto L41
            boolean r3 = r3.G
            goto L42
        L41:
            r3 = r8
        L42:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r4, r5)
            vr3.n r4 = r9.f416829c
            if (r3 == 0) goto L69
            int r3 = r6.length()
            if (r3 != 0) goto L51
            r3 = 1
            goto L52
        L51:
            r3 = r8
        L52:
            if (r3 != 0) goto L69
            com.tencent.mm.kiss.widget.textview.PLSysTextView r3 = r4.c()
            if (r3 != 0) goto L5b
            goto L5e
        L5b:
            r3.setVisibility(r8)
        L5e:
            com.tencent.mm.kiss.widget.textview.PLSysTextView r3 = r4.c()
            if (r3 != 0) goto L65
            goto L7f
        L65:
            r3.setText(r6)
            goto L7f
        L69:
            com.tencent.mm.kiss.widget.textview.PLSysTextView r3 = r4.c()
            if (r3 != 0) goto L70
            goto L73
        L70:
            r3.setText(r7)
        L73:
            com.tencent.mm.kiss.widget.textview.PLSysTextView r3 = r4.c()
            if (r3 != 0) goto L7a
            goto L7f
        L7a:
            r4 = 8
            r3.setVisibility(r4)
        L7f:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r1)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: wr3.p.e():void");
    }
}
