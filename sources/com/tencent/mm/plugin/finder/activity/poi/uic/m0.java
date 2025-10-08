package com.tencent.mm.plugin.finder.activity.poi.uic;

import android.view.MenuItem;
import android.widget.TextView;
import com.tencent.mm.R;
import tw4.t4;

/* loaded from: classes.dex */
public final class m0 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u0 f96258d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TextView f96259e;

    public m0(u0 u0Var, TextView textView) {
        this.f96258d = u0Var;
        this.f96259e = textView;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (i16 == 0) {
            StringBuilder sb6 = new StringBuilder();
            u0 u0Var = this.f96258d;
            sb6.append(u0Var.f96290r);
            sb6.append(' ');
            TextView textView = this.f96259e;
            CharSequence text = textView != null ? textView.getText() : null;
            if (text == null) {
                text = "";
            }
            sb6.append((Object) text);
            com.tencent.mm.sdk.platformtools.b0.e(sb6.toString());
            co.a.makeText(u0Var.getContext(), R.string.f46332st, 0).show();
        }
    }
}
