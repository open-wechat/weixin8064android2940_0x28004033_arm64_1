package com.tencent.mm.pluginsdk.ui.tools;

import android.graphics.Bitmap;
import android.widget.ImageView;

/* loaded from: classes13.dex */
public class h4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public ImageView f181218d;

    /* renamed from: e, reason: collision with root package name */
    public Bitmap f181219e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i4 f181220f;

    public h4(i4 i4Var, x3 x3Var) {
        this.f181220f = i4Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f181218d != null) {
            Bitmap bitmap = this.f181219e;
            if (bitmap == null || !bitmap.isRecycled()) {
                g4.a(this.f181218d, this.f181219e);
            } else {
                g4.a(this.f181218d, null);
            }
        }
        this.f181218d = null;
        this.f181219e = null;
        com.tencent.mm.sdk.platformtools.q3 q3Var = this.f181220f.f181259i.f181147c;
        q3Var.sendMessage(q3Var.obtainMessage(1, this));
    }
}
