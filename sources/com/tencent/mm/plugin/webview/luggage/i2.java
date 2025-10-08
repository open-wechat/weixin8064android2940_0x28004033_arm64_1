package com.tencent.mm.plugin.webview.luggage;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes6.dex */
public class i2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f172190d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f172191e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f172192f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f172193g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f172194h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ y1 f172195i;

    public i2(y1 y1Var, boolean z16, Bitmap bitmap, String str, int i16, boolean z17) {
        this.f172195i = y1Var;
        this.f172190d = z16;
        this.f172191e = bitmap;
        this.f172192f = str;
        this.f172193g = i16;
        this.f172194h = z17;
    }

    @Override // java.lang.Runnable
    public void run() {
        y1 y1Var = this.f172195i;
        if (y1Var == null || y1Var.f172661e == null) {
            return;
        }
        if (this.f172190d) {
            y1Var.a(true);
            return;
        }
        y1Var.a(false);
        if (y1Var.f172669p == null || y1Var.f172670q == null) {
            return;
        }
        y1Var.f172675v = false;
        Bitmap bitmap = this.f172191e;
        if (bitmap == null || bitmap.isRecycled()) {
            String str = this.f172192f;
            if (!x8.K0(str)) {
                y1Var.f172669p.setVisibility(8);
                y1Var.f172670q.setVisibility(0);
                y1Var.f172670q.setText(str);
                int i16 = this.f172193g;
                if (i16 != -1) {
                    y1Var.f172670q.setTextColor(i16);
                }
            }
        } else {
            y1Var.f172669p.setVisibility(0);
            y1Var.f172669p.setImageBitmap(bitmap);
            y1Var.f172670q.setVisibility(8);
            y1Var.f172675v = true;
        }
        if (this.f172194h) {
            y1Var.f172669p.setOnClickListener(y1Var.D);
            y1Var.f172670q.setOnClickListener(y1Var.D);
        }
    }
}
