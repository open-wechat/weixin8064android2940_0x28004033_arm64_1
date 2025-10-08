package com.tencent.mm.plugin.sns.ui;

import android.text.Editable;
import android.text.TextWatcher;
import android.text.style.ForegroundColorSpan;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.regex.Matcher;

/* loaded from: classes4.dex */
public class gg implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public final List f158625d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SnsCommentUI f158626e;

    public gg(SnsCommentUI snsCommentUI) {
        this.f158626e = snsCommentUI;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        SnsMethodCalculate.markStartTimeMs("afterTextChanged", "com.tencent.mm.plugin.sns.ui.SnsCommentUI$6");
        SnsCommentUI snsCommentUI = this.f158626e;
        Editable text = SnsCommentUI.K6(snsCommentUI).getText();
        List list = this.f158625d;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            text.removeSpan((ForegroundColorSpan) it.next());
        }
        ((LinkedList) list).clear();
        String string = SnsCommentUI.K6(snsCommentUI).getText().toString();
        ((mh4.t0) bv4.n0.c(mh4.t0.class)).getClass();
        Matcher matcher = com.tencent.mm.pluginsdk.ui.span.z.f180870u.matcher(string);
        while (matcher.find()) {
            int iStart = matcher.start();
            int iEnd = matcher.end();
            ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(snsCommentUI.getResources().getColor(R.color.Link_100));
            ((LinkedList) list).add(foregroundColorSpan);
            text.setSpan(foregroundColorSpan, iStart, iEnd, 33);
        }
        SnsMethodCalculate.markEndTimeMs("afterTextChanged", "com.tencent.mm.plugin.sns.ui.SnsCommentUI$6");
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        SnsMethodCalculate.markStartTimeMs("beforeTextChanged", "com.tencent.mm.plugin.sns.ui.SnsCommentUI$6");
        SnsMethodCalculate.markEndTimeMs("beforeTextChanged", "com.tencent.mm.plugin.sns.ui.SnsCommentUI$6");
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        SnsMethodCalculate.markStartTimeMs("onTextChanged", "com.tencent.mm.plugin.sns.ui.SnsCommentUI$6");
        SnsMethodCalculate.markEndTimeMs("onTextChanged", "com.tencent.mm.plugin.sns.ui.SnsCommentUI$6");
    }
}
