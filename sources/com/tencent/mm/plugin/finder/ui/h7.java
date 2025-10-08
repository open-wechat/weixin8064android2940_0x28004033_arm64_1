package com.tencent.mm.plugin.finder.ui;

import android.graphics.Bitmap;
import android.view.MenuItem;
import com.tencent.mm.plugin.finder.storage.f40;
import java.io.IOException;

/* loaded from: classes3.dex */
public final class h7 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderImagePreviewUI f121632d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f121633e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Bitmap f121634f;

    public h7(FinderImagePreviewUI finderImagePreviewUI, String str, Bitmap bitmap) {
        this.f121632d = finderImagePreviewUI;
        this.f121633e = str;
        this.f121634f = bitmap;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) throws IOException {
        int itemId = menuItem.getItemId();
        FinderImagePreviewUI finderImagePreviewUI = this.f121632d;
        if (itemId == finderImagePreviewUI.f120907q) {
            String path = new oe2.z3(this.f121633e, f40.V).getPath();
            com.tencent.mm.sdk.platformtools.x.z0(this.f121634f, 100, Bitmap.CompressFormat.JPEG, path, true);
            ((m70.g) ((n70.b0) bv4.n0.c(n70.b0.class))).aa(finderImagePreviewUI, path, new g7(finderImagePreviewUI));
        }
    }
}
