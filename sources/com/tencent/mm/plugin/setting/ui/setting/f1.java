package com.tencent.mm.plugin.setting.ui.setting;

import android.graphics.Bitmap;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class f1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ColorfulSelfQRCodeUI f151551d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f151552e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(ColorfulSelfQRCodeUI colorfulSelfQRCodeUI, Bitmap bitmap) {
        super(0);
        this.f151551d = colorfulSelfQRCodeUI;
        this.f151552e = bitmap;
    }

    @Override // di5.a
    public Object invoke() {
        ColorfulSelfQRCodeUI colorfulSelfQRCodeUI = this.f151551d;
        AppCompatActivity context = colorfulSelfQRCodeUI.getContext();
        ((i70.e) ((j70.o) bv4.n0.c(j70.o.class))).getClass();
        co.a.makeText(context, colorfulSelfQRCodeUI.getString(R.string.f48145g00, mt4.c.e()), 1).show();
        this.f151552e.recycle();
        return oh5.f0.f319900a;
    }
}
