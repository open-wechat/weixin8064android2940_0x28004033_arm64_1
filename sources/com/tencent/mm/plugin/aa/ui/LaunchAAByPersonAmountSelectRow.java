package com.tencent.mm.plugin.aa.ui;

import android.content.Context;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.ad;
import com.tencent.mm.wallet_core.ui.formview.WalletFormView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class LaunchAAByPersonAmountSelectRow extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public WalletFormView f68298d;

    /* renamed from: e, reason: collision with root package name */
    public View f68299e;

    public LaunchAAByPersonAmountSelectRow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }

    public final void a(Context context) {
        ad.b(context).inflate(R.layout.bnh, (ViewGroup) this, true);
        this.f68298d = (WalletFormView) findViewById(R.id.f42343jq1);
        this.f68299e = findViewById(R.id.d0v);
    }

    public double getAmount() {
        String string = this.f68298d.getText().toString();
        if (x8.K0(string) || "".equals(string)) {
            return 0.0d;
        }
        return x8.F(string, 0.0d);
    }

    public WalletFormView getMoneyEdit() {
        return this.f68298d;
    }

    public String getUsername() {
        return null;
    }

    public void setDividerVisible(boolean z16) {
        View view = this.f68299e;
        int i16 = z16 ? 0 : 8;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/aa/ui/LaunchAAByPersonAmountSelectRow", "setDividerVisible", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/aa/ui/LaunchAAByPersonAmountSelectRow", "setDividerVisible", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public void setTextWatcher(TextWatcher textWatcher) {
        this.f68298d.b(textWatcher);
    }

    public LaunchAAByPersonAmountSelectRow(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        a(context);
    }
}
