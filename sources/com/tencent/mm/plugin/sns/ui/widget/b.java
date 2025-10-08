package com.tencent.mm.plugin.sns.ui.widget;

import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes4.dex */
public class b implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ AbsSnsUploadSayFooter f161229d;

    public b(AbsSnsUploadSayFooter absSnsUploadSayFooter) {
        this.f161229d = absSnsUploadSayFooter;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.AbsSnsUploadSayFooter$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.AbsSnsUploadSayFooter$2");
        int i16 = AbsSnsUploadSayFooter.f160915t;
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.widget.AbsSnsUploadSayFooter");
        final AbsSnsUploadSayFooter absSnsUploadSayFooter = this.f161229d;
        absSnsUploadSayFooter.getClass();
        SnsMethodCalculate.markStartTimeMs("toggleSmileyPanel", "com.tencent.mm.plugin.sns.ui.widget.AbsSnsUploadSayFooter");
        int visibility = absSnsUploadSayFooter.f160917g.getVisibility();
        MMActivity mMActivity = absSnsUploadSayFooter.f160916f;
        if (visibility == 8) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUpload.AbsSayFooter", "toggleSmileyPanel: showSmileyPanel", null);
            absSnsUploadSayFooter.h();
            mMActivity.hideVKB();
            absSnsUploadSayFooter.f160918h.j();
            absSnsUploadSayFooter.f160919i.setImageResource(absSnsUploadSayFooter.f160926s);
            absSnsUploadSayFooter.f160919i.setContentDescription(mMActivity.getString(R.string.jb0));
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUpload.AbsSayFooter", "toggleSmileyPanel: hideSmileyPanel", null);
            absSnsUploadSayFooter.f160918h.j();
            mMActivity.showVKB();
            SnsMethodCalculate.markStartTimeMs("hideSmileyPanel", "com.tencent.mm.plugin.sns.ui.widget.AbsSnsUploadSayFooter");
            absSnsUploadSayFooter.f160923p = false;
            absSnsUploadSayFooter.f160917g.h();
            absSnsUploadSayFooter.getInputPanelHelper().f429950m = new y45.u() { // from class: com.tencent.mm.plugin.sns.ui.widget.AbsSnsUploadSayFooter$$a
                @Override // y45.u
                public final void a(boolean z16) {
                    int i17 = AbsSnsUploadSayFooter.f160915t;
                    AbsSnsUploadSayFooter absSnsUploadSayFooter2 = absSnsUploadSayFooter;
                    absSnsUploadSayFooter2.getClass();
                    SnsMethodCalculate.markStartTimeMs("lambda$hideSmileyPanel$0", "com.tencent.mm.plugin.sns.ui.widget.AbsSnsUploadSayFooter");
                    if (z16) {
                        absSnsUploadSayFooter2.f160917g.setVisibility(8);
                    }
                    absSnsUploadSayFooter2.getInputPanelHelper().f429950m = null;
                    SnsMethodCalculate.markEndTimeMs("lambda$hideSmileyPanel$0", "com.tencent.mm.plugin.sns.ui.widget.AbsSnsUploadSayFooter");
                }
            };
            SnsMethodCalculate.markEndTimeMs("hideSmileyPanel", "com.tencent.mm.plugin.sns.ui.widget.AbsSnsUploadSayFooter");
            absSnsUploadSayFooter.f160919i.setImageResource(absSnsUploadSayFooter.f160925r);
            absSnsUploadSayFooter.f160919i.setContentDescription(mMActivity.getString(R.string.j_i));
        }
        SnsMethodCalculate.markEndTimeMs("toggleSmileyPanel", "com.tencent.mm.plugin.sns.ui.widget.AbsSnsUploadSayFooter");
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.widget.AbsSnsUploadSayFooter");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.AbsSnsUploadSayFooter$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.AbsSnsUploadSayFooter$2");
        return null;
    }
}
