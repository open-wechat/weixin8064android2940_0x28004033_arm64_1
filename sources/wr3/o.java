package wr3;

import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.ui.AsyncTextView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.p5;
import com.tencent.mm.plugin.sns.ui.vs;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import vr3.r;

/* loaded from: classes4.dex */
public final class o extends e {

    /* renamed from: b */
    public final vr3.n f416825b;

    /* renamed from: c */
    public final r f416826c;

    /* renamed from: d */
    public final vr3.p f416827d;

    public o(vr3.n mViewHolder, r mDataProvider, vr3.p mActionProvider) {
        kotlin.jvm.internal.o.g(mViewHolder, "mViewHolder");
        kotlin.jvm.internal.o.g(mDataProvider, "mDataProvider");
        kotlin.jvm.internal.o.g(mActionProvider, "mActionProvider");
        this.f416825b = mViewHolder;
        this.f416826c = mDataProvider;
        this.f416827d = mActionProvider;
    }

    @Override // wr3.e
    public String a() {
        SnsMethodCalculate.markStartTimeMs(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "com.tencent.mm.plugin.sns.ad.improve.base.elements.NickNameElement");
        SnsMethodCalculate.markEndTimeMs(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "com.tencent.mm.plugin.sns.ad.improve.base.elements.NickNameElement");
        return "NickNameElement";
    }

    @Override // wr3.e
    public void b() {
        SnsMethodCalculate.markStartTimeMs("setupListener", "com.tencent.mm.plugin.sns.ad.improve.base.elements.NickNameElement");
        vr3.n nVar = this.f416825b;
        nVar.getClass();
        SnsMethodCalculate.markStartTimeMs("getNickNameText", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
        AsyncTextView asyncTextView = nVar.f385665c;
        SnsMethodCalculate.markEndTimeMs("getNickNameText", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
        if (asyncTextView != null) {
            ((ur3.a) this.f416827d).getClass();
            SnsMethodCalculate.markStartTimeMs("getNickNameTouchListener", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.BaseActionProvider");
            p5 p5Var = new p5();
            SnsMethodCalculate.markEndTimeMs("getNickNameTouchListener", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.BaseActionProvider");
            asyncTextView.setOnTouchListener(p5Var);
        }
        SnsMethodCalculate.markEndTimeMs("setupListener", "com.tencent.mm.plugin.sns.ad.improve.base.elements.NickNameElement");
    }

    @Override // wr3.e
    public void e() {
        SnsMethodCalculate.markStartTimeMs("updateOnAdChanged", "com.tencent.mm.plugin.sns.ad.improve.base.elements.NickNameElement");
        ur3.b bVar = (ur3.b) this.f416826c;
        ADXml aDXmlB = bVar.b();
        String strL = bVar.l();
        bVar.getClass();
        SnsMethodCalculate.markStartTimeMs("getDisplayName", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.BaseDataProvider");
        vs vsVar = bVar.f375256b;
        String str = vsVar != null ? vsVar.f160871y : null;
        if (str == null) {
            str = "";
        }
        SnsMethodCalculate.markEndTimeMs("getDisplayName", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.BaseDataProvider");
        String strC = bVar.c();
        int iM = bVar.m();
        vr3.n nVar = this.f416825b;
        nVar.getClass();
        SnsMethodCalculate.markStartTimeMs("getNickNameText", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
        AsyncTextView asyncTextView = nVar.f385665c;
        SnsMethodCalculate.markEndTimeMs("getNickNameText", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
        if (asyncTextView != null) {
            bVar.getClass();
            SnsMethodCalculate.markStartTimeMs("getContact", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.BaseDataProvider");
            vs vsVar2 = bVar.f375256b;
            com.tencent.mm.contact.l lVar = vsVar2 != null ? vsVar2.f160852f : null;
            SnsMethodCalculate.markEndTimeMs("getContact", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.BaseDataProvider");
            asyncTextView.setContactInfo(lVar);
            SnsMethodCalculate.markStartTimeMs("checkDisplayNickChanged", "com.tencent.mm.plugin.sns.ui.AsyncTextView");
            asyncTextView.f156502s = !str.equals(asyncTextView.f156494h);
            SnsMethodCalculate.markEndTimeMs("checkDisplayNickChanged", "com.tencent.mm.plugin.sns.ui.AsyncTextView");
            if (aDXmlB != null && aDXmlB.usePreferedInfo) {
                asyncTextView.f(strL, str, new uz3.e(bVar.j(), strL), true, strC, iM, true);
            } else {
                asyncTextView.f(strL, str, new uz3.d(bVar.j()), true, strC, iM, true);
            }
        }
        SnsMethodCalculate.markEndTimeMs("updateOnAdChanged", "com.tencent.mm.plugin.sns.ad.improve.base.elements.NickNameElement");
    }
}
