package com.tencent.mm.plugin.scanner.view;

import android.content.DialogInterface;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;
import org.json.JSONException;

/* loaded from: classes13.dex */
public final class b0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t0 f150555d;

    public b0(t0 t0Var) {
        this.f150555d = t0Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) throws JSONException {
        int i17 = t0.f150615l1;
        t0 t0Var = this.f150555d;
        t0Var.x(7);
        t0Var.f150626w = true;
        t0Var.B = false;
        t0Var.F = true;
        t0Var.L = false;
        Map<String, String> scanDetailMsgMap = t0Var.getScanDetailMsgMap();
        String string = scanDetailMsgMap != null ? scanDetailMsgMap.get("lean_forward") : null;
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
        t0.p(t0Var);
        t0Var.f150619p0 = true;
        t0.o(t0Var);
    }
}
