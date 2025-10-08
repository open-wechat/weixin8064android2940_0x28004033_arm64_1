package com.tencent.mm.plugin.sns.ui;

import android.content.res.Resources;
import android.text.Editable;
import android.text.TextWatcher;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.widget.SnsEditTipsWidget;
import java.util.List;

/* loaded from: classes4.dex */
public class sf implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public int f160566d = 0;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f160567e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ SnsCommentFooter f160568f;

    public sf(SnsCommentFooter snsCommentFooter, List list) {
        this.f160568f = snsCommentFooter;
        this.f160567e = list;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("afterTextChanged", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter$5");
        SnsCommentFooter snsCommentFooter = this.f160568f;
        if (SnsCommentFooter.h(snsCommentFooter).getText() == null) {
            SnsMethodCalculate.markEndTimeMs("afterTextChanged", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter$5");
            return;
        }
        SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        int i16 = snsCommentFooter.f157360v;
        SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        if (com.tencent.mm.plugin.sns.ui.widget.q2.g(i16, 8) && !com.tencent.mm.sdk.platformtools.x8.K0(SnsCommentFooter.i(snsCommentFooter)) && !com.tencent.mm.sdk.platformtools.x8.K0(SnsCommentFooter.h(snsCommentFooter).getText().toString()) && !SnsCommentFooter.h(snsCommentFooter).getText().toString().startsWith(SnsCommentFooter.i(snsCommentFooter))) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentFooter", "commentAtPrefix [%s], curTxt [%s]", SnsCommentFooter.i(snsCommentFooter), SnsCommentFooter.h(snsCommentFooter).getText());
            SnsMethodCalculate.markStartTimeMs("access$602", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
            snsCommentFooter.C = "";
            SnsMethodCalculate.markEndTimeMs("access$602", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
            SnsMethodCalculate.markStartTimeMs("access$702", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
            snsCommentFooter.f157358u = null;
            SnsMethodCalculate.markEndTimeMs("access$702", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
            snsCommentFooter.R(8);
            SnsMethodCalculate.markStartTimeMs("access$802", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
            snsCommentFooter.f157362w = 0;
            SnsMethodCalculate.markEndTimeMs("access$802", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        }
        SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        SnsEditTipsWidget snsEditTipsWidget = snsCommentFooter.f157354s;
        SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        snsEditTipsWidget.b(SnsCommentFooter.h(snsCommentFooter).getText().toString());
        SnsMethodCalculate.markStartTimeMs("access$1100", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        snsCommentFooter.S();
        SnsMethodCalculate.markEndTimeMs("access$1100", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        List list = this.f160567e;
        if (list.size() > 5) {
            list.remove(0);
        }
        SnsCommentFooter.h(snsCommentFooter).j();
        boolean zJ = SnsCommentFooter.j(snsCommentFooter);
        if (zJ && snsCommentFooter.f157361v1) {
            SnsCommentFooter.d(snsCommentFooter, zJ);
            snsCommentFooter.f157361v1 = false;
        }
        if (!zJ) {
            SnsCommentFooter.d(snsCommentFooter, zJ);
            snsCommentFooter.f157361v1 = true;
        }
        SnsMethodCalculate.markEndTimeMs("afterTextChanged", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter$5");
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        SnsMethodCalculate.markStartTimeMs("beforeTextChanged", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter$5");
        this.f160566d = charSequence == null ? 0 : charSequence.length();
        SnsMethodCalculate.markEndTimeMs("beforeTextChanged", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter$5");
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        SnsMethodCalculate.markStartTimeMs("onTextChanged", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter$5");
        SnsCommentFooter snsCommentFooter = this.f160568f;
        if (charSequence == null || charSequence.length() < dw3.a.f216871a) {
            snsCommentFooter.R(16);
        } else if (charSequence.length() - this.f160566d > dw3.a.f216871a) {
            snsCommentFooter.setCommentFlag(16);
        }
        SnsMethodCalculate.markEndTimeMs("onTextChanged", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter$5");
    }
}
