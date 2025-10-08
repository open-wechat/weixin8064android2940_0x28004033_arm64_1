package com.tencent.mm.plugin.finder.convert;

import android.widget.ImageView;
import android.widget.TextView;

/* loaded from: classes2.dex */
public final class gt implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ jt f97903d;

    /* renamed from: e */
    public final /* synthetic */ ImageView f97904e;

    public gt(jt jtVar, ImageView imageView) {
        this.f97903d = jtVar;
        this.f97904e = imageView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TextView textView = this.f97903d.f98149v;
        if (textView != null) {
            ImageView imageView = this.f97904e;
            if (imageView.getRight() > textView.getLeft()) {
                imageView.setVisibility(8);
            }
        }
    }
}
