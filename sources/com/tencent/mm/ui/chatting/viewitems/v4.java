package com.tencent.mm.ui.chatting.viewitems;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class v4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yu0.b f192843d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f192844e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ w4 f192845f;

    public v4(w4 w4Var, yu0.b bVar, String str) {
        this.f192845f = w4Var;
        this.f192843d = bVar;
        this.f192844e = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f192843d.f439715d == null || !this.f192844e.equals(this.f192845f.f192935c.f193016h.getTag(R.id.nvv))) {
            return;
        }
        Resources resources = com.tencent.mm.sdk.platformtools.a3.f181964e;
        w4 w4Var = this.f192845f;
        x4 x4Var = w4Var.f192935c;
        String str = x4Var.f193012d;
        Bitmap bitmap = this.f192843d.f439715d;
        int i16 = w4Var.f192933a;
        this.f192845f.f192935c.f193016h.setBackground(new BitmapDrawable(resources, com.tencent.mm.sdk.platformtools.x.n(com.tencent.mm.sdk.platformtools.x.f0(bitmap, w4Var.f192934b, i16, false), x4Var.f193015g ^ true ? R.drawable.bgs : R.drawable.bzy)));
    }
}
