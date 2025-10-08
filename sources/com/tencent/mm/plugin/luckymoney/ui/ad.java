package com.tencent.mm.plugin.luckymoney.ui;

import android.widget.ImageView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class ad implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f138041d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ cd f138042e;

    public ad(boolean z16, cd cdVar) {
        this.f138041d = z16;
        this.f138042e = cdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f138041d) {
            return;
        }
        cd cdVar = this.f138042e;
        ImageView imageView = (ImageView) cdVar.findViewById(R.id.tfn);
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        ImageView imageView2 = (ImageView) cdVar.findViewById(R.id.tfo);
        if (imageView2 != null) {
            imageView2.setImageBitmap(null);
        }
    }
}
