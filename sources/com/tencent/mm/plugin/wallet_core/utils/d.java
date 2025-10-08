package com.tencent.mm.plugin.wallet_core.utils;

import android.widget.ImageView;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rf4.k f170828d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImageView f170829e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l f170830f;

    public d(m mVar, rf4.k kVar, ImageView imageView, l lVar) {
        this.f170828d = kVar;
        this.f170829e = imageView;
        this.f170830f = lVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        rf4.k kVar = this.f170828d;
        boolean zK0 = x8.K0(kVar.f345051c);
        ImageView imageView = this.f170829e;
        if (zK0) {
            int i16 = kVar.f345054f;
            if (i16 > 0) {
                imageView.setImageResource(i16);
                return;
            }
            return;
        }
        s20.f fVar = (s20.f) bv4.n0.c(s20.f.class);
        xf4.c1 c1Var = new xf4.c1(kVar.f345051c);
        ((r20.e) fVar).getClass();
        imageView.setImageBitmap(yy0.w0.d(c1Var));
        ((r20.e) ((s20.f) bv4.n0.c(s20.f.class))).aa(this.f170830f);
    }
}
