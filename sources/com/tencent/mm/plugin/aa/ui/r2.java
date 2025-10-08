package com.tencent.mm.plugin.aa.ui;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class r2 extends com.tencent.mm.wallet_core.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u2 f68570a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ v2 f68571b;

    public r2(v2 v2Var, u2 u2Var) {
        this.f68571b = v2Var;
        this.f68570a = u2Var;
    }

    @Override // com.tencent.mm.wallet_core.e, android.view.View.AccessibilityDelegate
    public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(EditText.class.getName());
        String string = this.f68570a.f68612i.getContentEt().getText().toString();
        if (string.length() == 0) {
            string = "0";
        }
        accessibilityNodeInfo.setContentDescription(string + this.f68571b.f68631e.getString(R.string.g_p));
    }
}
