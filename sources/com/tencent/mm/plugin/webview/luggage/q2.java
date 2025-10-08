package com.tencent.mm.plugin.webview.luggage;

import android.view.MenuItem;
import android.widget.ImageView;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z9;
import tw4.h4;
import tw4.j4;

/* loaded from: classes6.dex */
public class q2 implements j4 {
    public q2(v2 v2Var) {
    }

    @Override // tw4.j4
    public void a(ImageView imageView, ImageView imageView2, MenuItem menuItem) {
        h4 h4Var = (h4) menuItem;
        if (x8.K0(h4Var.f367670z)) {
            return;
        }
        com.tencent.mm.ipcinvoker.d0.d(z9.f182649a, new IPCString(h4Var.f367670z), u2.class, new p2(this, imageView, imageView2));
    }
}
