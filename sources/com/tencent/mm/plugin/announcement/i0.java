package com.tencent.mm.plugin.announcement;

import android.view.MenuItem;
import android.widget.TextView;
import com.tencent.mm.sdk.platformtools.a3;
import tw4.t4;

/* loaded from: classes6.dex */
public class i0 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView f70357d;

    public i0(RoomCardUI roomCardUI, TextView textView) {
        this.f70357d = textView;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (i16 == 0) {
            com.tencent.mm.sdk.platformtools.b0.d(a3.f181960a, null, this.f70357d.getText().toString(), null);
        }
    }
}
