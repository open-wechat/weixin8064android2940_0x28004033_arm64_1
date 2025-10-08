package com.tencent.mm.plugin.setting.ui.setting;

import android.graphics.Bitmap;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ColorfulChatroomQRCodeUI f151370d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f151371e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(ColorfulChatroomQRCodeUI colorfulChatroomQRCodeUI, Bitmap bitmap) {
        super(0);
        this.f151370d = colorfulChatroomQRCodeUI;
        this.f151371e = bitmap;
    }

    @Override // di5.a
    public Object invoke() {
        ColorfulChatroomQRCodeUI colorfulChatroomQRCodeUI = this.f151370d;
        AppCompatActivity context = colorfulChatroomQRCodeUI.getContext();
        ((i70.e) ((j70.o) bv4.n0.c(j70.o.class))).getClass();
        co.a.makeText(context, colorfulChatroomQRCodeUI.getString(R.string.f48145g00, mt4.c.e()), 1).show();
        this.f151371e.recycle();
        return oh5.f0.f319900a;
    }
}
