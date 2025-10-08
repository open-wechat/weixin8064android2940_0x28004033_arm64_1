package wr3;

import android.content.Context;
import com.tencent.mm.plugin.sns.ui.AsyncNormalTextView;
import com.tencent.mm.plugin.sns.ui.listener.h1;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.pp;
import com.tencent.mm.plugin.sns.ui.widget.SnsPostDescPreloadTextView;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import vr3.r;

/* loaded from: classes4.dex */
public final class k extends e {

    /* renamed from: b */
    public final Context f416809b;

    /* renamed from: c */
    public final vr3.n f416810c;

    /* renamed from: d */
    public final r f416811d;

    /* renamed from: e */
    public final vr3.p f416812e;

    /* renamed from: f */
    public final String f416813f;

    /* renamed from: g */
    public final oh5.g f416814g;

    public k(Context mContext, vr3.n mViewHolder, r mDataProvider, vr3.p mActionProvider) {
        kotlin.jvm.internal.o.g(mContext, "mContext");
        kotlin.jvm.internal.o.g(mViewHolder, "mViewHolder");
        kotlin.jvm.internal.o.g(mDataProvider, "mDataProvider");
        kotlin.jvm.internal.o.g(mActionProvider, "mActionProvider");
        this.f416809b = mContext;
        this.f416810c = mViewHolder;
        this.f416811d = mDataProvider;
        this.f416812e = mActionProvider;
        this.f416813f = "AdItemElement.ContentTextElement";
        this.f416814g = oh5.h.a(j.f416808d);
    }

    @Override // wr3.e
    public String a() {
        SnsMethodCalculate.markStartTimeMs(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "com.tencent.mm.plugin.sns.ad.improve.base.elements.ContentTextElement");
        SnsMethodCalculate.markEndTimeMs(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "com.tencent.mm.plugin.sns.ad.improve.base.elements.ContentTextElement");
        return "ContentTextElement";
    }

    @Override // wr3.e
    public void b() {
        SnsPostDescPreloadTextView snsPostDescPreloadTextView;
        pp ppVarJ;
        SnsMethodCalculate.markStartTimeMs("setupListener", "com.tencent.mm.plugin.sns.ad.improve.base.elements.ContentTextElement");
        System.currentTimeMillis();
        AsyncNormalTextView asyncNormalTextViewF = this.f416810c.f();
        if (asyncNormalTextViewF != null && (snsPostDescPreloadTextView = asyncNormalTextViewF.f156524f) != null) {
            vr3.p pVar = this.f416812e;
            ur3.a aVar = (ur3.a) pVar;
            aVar.getClass();
            SnsMethodCalculate.markStartTimeMs("getContentTextMenuListener", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.BaseActionProvider");
            com.tencent.mm.plugin.sns.ui.listener.i iVar = aVar.f375254a.f160248f;
            h1 h1Var = iVar != null ? iVar.f159806n : null;
            SnsMethodCalculate.markEndTimeMs("getContentTextMenuListener", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.BaseActionProvider");
            ur3.a aVar2 = (ur3.a) pVar;
            aVar2.getClass();
            SnsMethodCalculate.markStartTimeMs("getContentOnMenuItemSelectedListener", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.BaseActionProvider");
            com.tencent.mm.plugin.sns.ui.listener.i iVar2 = aVar2.f375254a.f160248f;
            com.tencent.mm.plugin.sns.ui.listener.c cVar = iVar2 != null ? iVar2.f159803k : null;
            SnsMethodCalculate.markEndTimeMs("getContentOnMenuItemSelectedListener", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.BaseActionProvider");
            if (h1Var != null && cVar != null && (ppVarJ = ((ur3.b) this.f416811d).j()) != null) {
                ppVarJ.k().j(snsPostDescPreloadTextView, h1Var, cVar);
            }
        }
        System.currentTimeMillis();
        SnsMethodCalculate.markEndTimeMs("setupListener", "com.tencent.mm.plugin.sns.ad.improve.base.elements.ContentTextElement");
    }

    /* JADX WARN: Removed duplicated region for block: B:132:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0146  */
    @Override // wr3.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void d() {
        /*
            Method dump skipped, instructions count: 517
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wr3.k.d():void");
    }

    @Override // wr3.e
    public void e() {
        SnsMethodCalculate.markStartTimeMs("updateOnAdChanged", "com.tencent.mm.plugin.sns.ad.improve.base.elements.ContentTextElement");
        SnsMethodCalculate.markEndTimeMs("updateOnAdChanged", "com.tencent.mm.plugin.sns.ad.improve.base.elements.ContentTextElement");
    }
}
