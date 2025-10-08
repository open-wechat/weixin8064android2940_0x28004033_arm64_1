package com.tencent.mm.plugin.address.ui;

import android.view.MenuItem;
import android.widget.TextView;
import com.tencent.mm.R;
import tw4.t4;

/* loaded from: classes6.dex */
public class f0 implements t4 {

    /* renamed from: d */
    public final /* synthetic */ TextView f70170d;

    public f0(h0 h0Var, TextView textView) {
        this.f70170d = textView;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (i16 == 0) {
            TextView textView = this.f70170d;
            com.tencent.mm.sdk.platformtools.b0.e(textView.getText().toString());
            tw4.e1.V(textView.getContext(), textView.getContext().getString(R.string.st));
        }
    }
}
