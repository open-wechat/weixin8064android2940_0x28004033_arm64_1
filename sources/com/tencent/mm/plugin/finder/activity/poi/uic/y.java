package com.tencent.mm.plugin.finder.activity.poi.uic;

import android.view.MenuItem;
import android.widget.TextView;
import com.tencent.mm.R;
import tw4.t4;

/* loaded from: classes.dex */
public final class y implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView f96306d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TextView f96307e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u0 f96308f;

    public y(TextView textView, TextView textView2, u0 u0Var) {
        this.f96306d = textView;
        this.f96307e = textView2;
        this.f96308f = u0Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (i16 == 0) {
            StringBuilder sb6 = new StringBuilder();
            CharSequence text = this.f96306d.getText();
            if (text == null) {
                text = "";
            }
            sb6.append((Object) text);
            sb6.append(' ');
            CharSequence text2 = this.f96307e.getText();
            sb6.append((Object) (text2 != null ? text2 : ""));
            com.tencent.mm.sdk.platformtools.b0.e(sb6.toString());
            co.a.makeText(this.f96308f.getContext(), R.string.f46332st, 0).show();
        }
    }
}
