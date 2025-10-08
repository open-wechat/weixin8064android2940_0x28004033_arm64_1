package com.tencent.mm.ui.chatting.viewitems;

import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class o4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f191957d;

    /* renamed from: e */
    public final /* synthetic */ View f191958e;

    /* renamed from: f */
    public final /* synthetic */ ImageView f191959f;

    /* renamed from: g */
    public final /* synthetic */ ImageView f191960g;

    /* renamed from: h */
    public final /* synthetic */ String f191961h;

    /* renamed from: i */
    public final /* synthetic */ boolean f191962i;

    public o4(String str, View view, ImageView imageView, ImageView imageView2, String str2, boolean z16) {
        this.f191957d = str;
        this.f191958e = view;
        this.f191959f = imageView;
        this.f191960g = imageView2;
        this.f191961h = str2;
        this.f191962i = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemAppMsgC2CHoneyPay", "get background url: %s", this.f191957d);
        View view = this.f191958e;
        int height = view.getHeight();
        int width = view.getWidth();
        ImageView imageView = this.f191959f;
        if (height > 0 && width > 0) {
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            layoutParams.width = width;
            layoutParams.height = height;
            imageView.setLayoutParams(layoutParams);
            ImageView imageView2 = this.f191960g;
            ViewGroup.LayoutParams layoutParams2 = imageView2.getLayoutParams();
            layoutParams2.width = width;
            layoutParams2.height = height;
            imageView2.setLayoutParams(layoutParams2);
        }
        c30.i iVar = (c30.i) ((d30.z) bv4.n0.c(d30.z.class));
        String str = this.f191961h;
        Bitmap bitmapFa = iVar.fa(str);
        if (bitmapFa != null) {
            imageView.setImageBitmap(u4.g(bitmapFa, height, width, !this.f191962i));
            return;
        }
        imageView.setTag(R.id.nvv, str);
        ((c30.i) ((d30.m0) bv4.n0.c(d30.m0.class))).sa(str, new n4(this, height, width));
    }
}
