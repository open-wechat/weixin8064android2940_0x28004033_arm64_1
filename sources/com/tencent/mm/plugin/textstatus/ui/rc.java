package com.tencent.mm.plugin.textstatus.ui;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.lang.ref.WeakReference;

/* loaded from: classes4.dex */
public final class rc extends p04.m {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rc(WeakReference uiWeakRef) {
        super(uiWeakRef);
        kotlin.jvm.internal.o.g(uiWeakRef, "uiWeakRef");
    }

    public final void a(Context context, String str, boolean z16) {
        int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
        com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(context);
        b4Var.b(z16 ? R.raw.check_mark_regular : R.raw.icons_filled_info);
        b4Var.f198353c = str;
        b4Var.f198356f = true;
        b4Var.f198355e = false;
        b4Var.f198359i = new pw3.n(context, qc.f164272d);
        b4Var.c();
    }

    @Override // p04.m, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        super.onSceneEnd(i16, i17, str, n1Var);
        Object obj = this.f323577d.get();
        TextStatusNewLabelUI textStatusNewLabelUI = obj instanceof TextStatusNewLabelUI ? (TextStatusNewLabelUI) obj : null;
        if (textStatusNewLabelUI == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BaseSelectVisibleRangeUI", "[onSceneEnd] activity null", null);
            return;
        }
        if (n1Var != null && n1Var.getType() == 5293) {
            int i18 = TextStatusNewLabelUI.K;
            if (((Boolean) ((oh5.n) textStatusNewLabelUI.G).getValue()).booleanValue()) {
                textStatusNewLabelUI.b7();
                String stringExtra = textStatusNewLabelUI.getIntent().getStringExtra("KEY_EDIT_VISIBILITY_FEED_ID");
                if (stringExtra == null) {
                    stringExtra = "";
                }
                long longExtra = textStatusNewLabelUI.getIntent().getLongExtra("KEY_EDIT_VISIBILITY_FROM_SCENE", 0L);
                if (i16 == 0 && i17 == 0) {
                    String string = textStatusNewLabelUI.getString(R.string.z7);
                    kotlin.jvm.internal.o.f(string, "getString(...)");
                    a(textStatusNewLabelUI, string, true);
                    ((ia0.s1) ((s44.a1) bv4.n0.c(s44.a1.class))).aa(stringExtra, 1, longExtra);
                } else {
                    String string2 = textStatusNewLabelUI.getString(R.string.j_d);
                    kotlin.jvm.internal.o.f(string2, "getString(...)");
                    a(textStatusNewLabelUI, string2, false);
                    ((ia0.s1) ((s44.a1) bv4.n0.c(s44.a1.class))).aa(stringExtra, 0, longExtra);
                }
            }
            SnsMethodCalculate.markStartTimeMs("updateInTransform", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
            textStatusNewLabelUI.f160822v = false;
            SnsMethodCalculate.markEndTimeMs("updateInTransform", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
        }
    }
}
