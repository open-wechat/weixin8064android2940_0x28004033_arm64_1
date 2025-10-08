package com.tencent.mm.plugin.scanner.view;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;
import org.json.JSONException;
import tw4.e1;

/* loaded from: classes13.dex */
public final class a0 implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t0 f150554d;

    public a0(t0 t0Var) {
        this.f150554d = t0Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public final boolean onTimerExpired() throws JSONException {
        String string;
        t0 t0Var = this.f150554d;
        t0Var.getClass();
        if ((((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_android_passport_scan_enable_multi_angles, 0) == 1) && t0Var.E && t0Var.C != null) {
            t0Var.x(19);
            t0Var.B = false;
            t0Var.F = true;
            t0Var.L = false;
            Map<String, String> scanDetailMsgMap = t0Var.getScanDetailMsgMap();
            string = scanDetailMsgMap != null ? scanDetailMsgMap.get("lean_forward") : null;
            if (x8.K0(string)) {
                string = t0Var.getContext().getString(R.string.lna);
            }
            TextView textView = t0Var.S;
            if (textView != null) {
                textView.setVisibility(0);
            }
            TextView textView2 = t0Var.S;
            if (textView2 != null) {
                textView2.setText(string);
            }
            t0Var.f150619p0 = true;
            t0.o(t0Var);
            t0.p(t0Var);
            e4 e4Var = t0Var.f150625v;
            if (e4Var != null) {
                e4Var.d();
            }
        } else {
            t0Var.f150626w = false;
            if (t0Var.t()) {
                t0Var.x(23);
                Map<String, String> scanDetailMsgMap2 = t0Var.getScanDetailMsgMap();
                string = scanDetailMsgMap2 != null ? scanDetailMsgMap2.get("horizontal_screen_timeout_tips") : null;
                if (x8.K0(string)) {
                    string = t0Var.getContext().getString(R.string.lfa);
                }
            } else {
                t0Var.x(6);
                Map<String, String> scanDetailMsgMap3 = t0Var.getScanDetailMsgMap();
                string = scanDetailMsgMap3 != null ? scanDetailMsgMap3.get("scan_timeout") : null;
                if (x8.K0(string)) {
                    string = t0Var.getContext().getString(R.string.n3c);
                }
            }
            com.tencent.mm.ui.widget.dialog.g0 g0VarZ = e1.z(t0Var.getContext(), string, "", t0Var.getContext().getString(R.string.f49386n33), t0Var.getContext().getString(R.string.n37), new y(t0Var), new z(t0Var));
            if (g0VarZ != null) {
                g0VarZ.setCanceledOnTouchOutside(false);
            }
        }
        return true;
    }
}
