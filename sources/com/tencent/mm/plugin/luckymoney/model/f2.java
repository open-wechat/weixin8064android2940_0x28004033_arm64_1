package com.tencent.mm.plugin.luckymoney.model;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class f2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f136608d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f136609e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f136610f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ i13.e f136611g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ImageView f136612h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ long f136613i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ r2 f136614m;

    public f2(r2 r2Var, Bitmap bitmap, int i16, String str, i13.e eVar, ImageView imageView, long j16) {
        this.f136614m = r2Var;
        this.f136608d = bitmap;
        this.f136609e = i16;
        this.f136610f = str;
        this.f136611g = eVar;
        this.f136612h = imageView;
        this.f136613i = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        i13.e eVar = this.f136611g;
        int i16 = this.f136609e;
        Bitmap bitmap = this.f136608d;
        if (bitmap == null || bitmap.isRecycled()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyEnvelopeLogic", "load error: %s, %s", Integer.valueOf(i16), this.f136610f);
            if (eVar != null) {
                eVar.onComplete(false);
                return;
            }
            return;
        }
        ImageView imageView = this.f136612h;
        int iIntValue = ((Integer) imageView.getTag(R.id.j19)).intValue();
        if (iIntValue <= 0 || iIntValue != i16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyEnvelopeLogic", "pss subType: %s, %s", Integer.valueOf(iIntValue), Integer.valueOf(i16));
        } else {
            imageView.setImageBitmap(bitmap);
        }
        if (eVar != null) {
            eVar.onComplete(true);
        }
        if (imageView.getId() == R.id.nni) {
            r2.aa(this.f136614m, this.f136612h, this.f136610f, 3, this.f136609e, this.f136613i);
        }
    }
}
