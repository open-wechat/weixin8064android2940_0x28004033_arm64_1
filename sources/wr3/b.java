package wr3;

import android.content.Context;
import android.view.View;
import com.tencent.mm.kiss.widget.textview.PLSysTextView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import vr3.r;

/* loaded from: classes4.dex */
public final class b extends e {

    /* renamed from: b */
    public final Context f416792b;

    /* renamed from: c */
    public final vr3.n f416793c;

    /* renamed from: d */
    public final r f416794d;

    /* renamed from: e */
    public final vr3.p f416795e;

    public b(Context mContext, vr3.n mViewHolder, r mDataProvider, vr3.p mActionProvider) {
        kotlin.jvm.internal.o.g(mContext, "mContext");
        kotlin.jvm.internal.o.g(mViewHolder, "mViewHolder");
        kotlin.jvm.internal.o.g(mDataProvider, "mDataProvider");
        kotlin.jvm.internal.o.g(mActionProvider, "mActionProvider");
        this.f416792b = mContext;
        this.f416793c = mViewHolder;
        this.f416794d = mDataProvider;
        this.f416795e = mActionProvider;
    }

    @Override // wr3.e
    public String a() {
        SnsMethodCalculate.markStartTimeMs(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "com.tencent.mm.plugin.sns.ad.improve.base.elements.AddressElement");
        SnsMethodCalculate.markEndTimeMs(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "com.tencent.mm.plugin.sns.ad.improve.base.elements.AddressElement");
        return "AddressElement";
    }

    @Override // wr3.e
    public void b() {
        SnsMethodCalculate.markStartTimeMs("setupListener", "com.tencent.mm.plugin.sns.ad.improve.base.elements.AddressElement");
        PLSysTextView pLSysTextViewB = this.f416793c.b();
        if (pLSysTextViewB != null) {
            ur3.a aVar = (ur3.a) this.f416795e;
            aVar.getClass();
            SnsMethodCalculate.markStartTimeMs("getAddressClickListener", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.BaseActionProvider");
            com.tencent.mm.plugin.sns.ui.listener.i iVar = aVar.f375254a.f160248f;
            View.OnClickListener onClickListener = iVar != null ? iVar.H : null;
            SnsMethodCalculate.markEndTimeMs("getAddressClickListener", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.BaseActionProvider");
            pLSysTextViewB.setOnClickListener(onClickListener);
        }
        SnsMethodCalculate.markEndTimeMs("setupListener", "com.tencent.mm.plugin.sns.ad.improve.base.elements.AddressElement");
    }

    /* JADX WARN: Removed duplicated region for block: B:150:0x014e  */
    @Override // wr3.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void e() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 513
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wr3.b.e():void");
    }
}
