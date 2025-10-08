package wr3;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.storage.ADInfo;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.vs;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import vr3.r;

/* loaded from: classes4.dex */
public final class a extends e {

    /* renamed from: b */
    public final vr3.n f416789b;

    /* renamed from: c */
    public final r f416790c;

    /* renamed from: d */
    public final vr3.p f416791d;

    public a(vr3.n mViewHolder, r mDataProvider, vr3.p mActionProvider) {
        kotlin.jvm.internal.o.g(mViewHolder, "mViewHolder");
        kotlin.jvm.internal.o.g(mDataProvider, "mDataProvider");
        kotlin.jvm.internal.o.g(mActionProvider, "mActionProvider");
        this.f416789b = mViewHolder;
        this.f416790c = mDataProvider;
        this.f416791d = mActionProvider;
    }

    @Override // wr3.e
    public String a() {
        SnsMethodCalculate.markStartTimeMs(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "com.tencent.mm.plugin.sns.ad.improve.base.elements.AdTagElement");
        SnsMethodCalculate.markEndTimeMs(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "com.tencent.mm.plugin.sns.ad.improve.base.elements.AdTagElement");
        return "AdTagElement";
    }

    @Override // wr3.e
    public void b() {
        SnsMethodCalculate.markStartTimeMs("setupListener", "com.tencent.mm.plugin.sns.ad.improve.base.elements.AdTagElement");
        View viewA = this.f416789b.a();
        if (viewA != null) {
            ur3.a aVar = (ur3.a) this.f416791d;
            aVar.getClass();
            SnsMethodCalculate.markStartTimeMs("getAdTagClickListener", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.BaseActionProvider");
            com.tencent.mm.plugin.sns.ui.listener.i iVar = aVar.f375254a.f160248f;
            View.OnClickListener onClickListener = iVar != null ? iVar.K : null;
            SnsMethodCalculate.markEndTimeMs("getAdTagClickListener", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.BaseActionProvider");
            viewA.setOnClickListener(onClickListener);
        }
        SnsMethodCalculate.markEndTimeMs("setupListener", "com.tencent.mm.plugin.sns.ad.improve.base.elements.AdTagElement");
    }

    @Override // wr3.e
    public void d() {
        SnsMethodCalculate.markStartTimeMs("updateAlways", "com.tencent.mm.plugin.sns.ad.improve.base.elements.AdTagElement");
        vr3.n nVar = this.f416789b;
        View viewA = nVar.a();
        if (viewA != null) {
            viewA.setTag(null);
        }
        r rVar = this.f416790c;
        ADXml aDXmlB = ((ur3.b) rVar).b();
        if (aDXmlB == null) {
            SnsMethodCalculate.markEndTimeMs("updateAlways", "com.tencent.mm.plugin.sns.ad.improve.base.elements.AdTagElement");
            return;
        }
        ADInfo aDInfoA = ((ur3.b) rVar).a();
        if (aDInfoA == null) {
            SnsMethodCalculate.markEndTimeMs("updateAlways", "com.tencent.mm.plugin.sns.ad.improve.base.elements.AdTagElement");
            return;
        }
        pw3.h hVar = new pw3.h();
        hVar.f331472a = aDXmlB;
        hVar.f331473b = aDInfoA;
        hVar.f331474c = nVar.a();
        nVar.getClass();
        SnsMethodCalculate.markStartTimeMs("getAdTagArrowIcon", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
        WeImageView weImageView = nVar.f385671i;
        SnsMethodCalculate.markEndTimeMs("getAdTagArrowIcon", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
        hVar.f331475d = weImageView;
        View viewA2 = nVar.a();
        if (viewA2 != null) {
            int iE = ((ur3.b) rVar).e();
            String strC = ((ur3.b) rVar).c();
            long jD = ((ur3.b) rVar).d();
            ur3.b bVar = (ur3.b) rVar;
            bVar.getClass();
            SnsMethodCalculate.markStartTimeMs("getViewId", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.BaseDataProvider");
            vs vsVar = bVar.f375256b;
            String str = vsVar != null ? vsVar.f160861o : null;
            String str2 = str == null ? "" : str;
            SnsMethodCalculate.markEndTimeMs("getViewId", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.BaseDataProvider");
            viewA2.setTag(new pw3.i(hVar, iE, strC, jD, str2));
        }
        SnsMethodCalculate.markEndTimeMs("updateAlways", "com.tencent.mm.plugin.sns.ad.improve.base.elements.AdTagElement");
    }

    @Override // wr3.e
    public void e() {
        SnsMethodCalculate.markStartTimeMs("updateOnAdChanged", "com.tencent.mm.plugin.sns.ad.improve.base.elements.AdTagElement");
        ur3.b bVar = (ur3.b) this.f416790c;
        ADXml aDXmlB = bVar.b();
        if (aDXmlB == null) {
            SnsMethodCalculate.markEndTimeMs("updateOnAdChanged", "com.tencent.mm.plugin.sns.ad.improve.base.elements.AdTagElement");
            return;
        }
        ADInfo aDInfoA = bVar.a();
        if (aDInfoA == null) {
            SnsMethodCalculate.markEndTimeMs("updateOnAdChanged", "com.tencent.mm.plugin.sns.ad.improve.base.elements.AdTagElement");
            return;
        }
        String str = aDInfoA.adActionPOIName;
        boolean z16 = true;
        boolean z17 = str == null || str.length() == 0;
        vr3.n nVar = this.f416789b;
        if (z17) {
            nVar.getClass();
            SnsMethodCalculate.markStartTimeMs("getAdTagLbsIcon", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
            WeImageView weImageView = nVar.f385669g;
            SnsMethodCalculate.markEndTimeMs("getAdTagLbsIcon", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
            if (weImageView != null) {
                weImageView.setVisibility(8);
            }
        } else {
            nVar.getClass();
            SnsMethodCalculate.markStartTimeMs("getAdTagLbsIcon", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
            WeImageView weImageView2 = nVar.f385669g;
            SnsMethodCalculate.markEndTimeMs("getAdTagLbsIcon", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
            if (weImageView2 != null) {
                weImageView2.setVisibility(0);
            }
        }
        String strF = k2.f(a3.f181960a);
        String string = kotlin.jvm.internal.o.b("zh_CN", strF) ? aDXmlB.expandOutsideTitle_cn : (kotlin.jvm.internal.o.b("zh_TW", strF) || kotlin.jvm.internal.o.b("zh_HK", strF)) ? aDXmlB.expandOutsideTitle_tw : aDXmlB.expandOutsideTitle_en;
        if (string != null && string.length() != 0) {
            z16 = false;
        }
        if (z16) {
            StringBuilder sb6 = new StringBuilder(" ");
            String string2 = a3.f181960a.getString(R.string.j8o);
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            sb6.append(string2);
            sb6.append(' ');
            string = sb6.toString();
        }
        nVar.getClass();
        SnsMethodCalculate.markStartTimeMs("getAdTagText", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
        TextView textView = nVar.f385670h;
        SnsMethodCalculate.markEndTimeMs("getAdTagText", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
        if (textView != null) {
            textView.setText(string);
        }
        SnsMethodCalculate.markEndTimeMs("updateOnAdChanged", "com.tencent.mm.plugin.sns.ad.improve.base.elements.AdTagElement");
    }
}
