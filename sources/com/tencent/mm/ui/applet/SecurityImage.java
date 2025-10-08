package com.tencent.mm.ui.applet;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x;
import com.tencent.mm.ui.widget.dialog.g0;
import rw4.k;

/* loaded from: classes13.dex */
public class SecurityImage extends LinearLayout {

    /* renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ int f185596p = 0;

    /* renamed from: d, reason: collision with root package name */
    public String f185597d;

    /* renamed from: e, reason: collision with root package name */
    public String f185598e;

    /* renamed from: f, reason: collision with root package name */
    public int f185599f;

    /* renamed from: g, reason: collision with root package name */
    public ProgressBar f185600g;

    /* renamed from: h, reason: collision with root package name */
    public ImageView f185601h;

    /* renamed from: i, reason: collision with root package name */
    public Button f185602i;

    /* renamed from: m, reason: collision with root package name */
    public EditText f185603m;

    /* renamed from: n, reason: collision with root package name */
    public g0 f185604n;

    /* renamed from: o, reason: collision with root package name */
    public k f185605o;

    public SecurityImage(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f185597d = null;
        this.f185598e = null;
        this.f185599f = 0;
        this.f185600g = null;
        this.f185601h = null;
        this.f185602i = null;
        this.f185603m = null;
        this.f185604n = null;
    }

    public final void a(boolean z16) {
        this.f185601h.setAlpha(z16 ? 255 : 40);
        this.f185601h.setBackgroundColor(z16 ? 0 : -5592406);
        this.f185600g.setVisibility(z16 ? 4 : 0);
    }

    public void b(int i16, byte[] bArr, String str, String str2) {
        a(true);
        this.f185597d = str;
        this.f185598e = str2;
        this.f185599f = i16;
        Bitmap bitmapC = x.C(bArr);
        if (bitmapC != null) {
            m2.j("MicroMsg.SecurityImage", "dkwt setSecImg sid:%s key:%s imgBuf:%d [%d %d]", str, str2, Integer.valueOf(bArr.length), Integer.valueOf(bitmapC.getWidth()), Integer.valueOf(bitmapC.getHeight()));
            this.f185597d = str;
            this.f185598e = str2;
            this.f185599f = i16;
            this.f185601h.setImageBitmap(bitmapC);
            return;
        }
        Object[] objArr = new Object[3];
        objArr[0] = str;
        objArr[1] = str2;
        objArr[2] = Integer.valueOf(bArr == null ? -1 : bArr.length);
        m2.e("MicroMsg.SecurityImage", "dkwt setSecImg ERROR sid:%s key:%s imgBuf:%d", objArr);
    }

    public int getSecCodeType() {
        return this.f185599f;
    }

    public String getSecImgCode() {
        EditText editText = this.f185603m;
        return editText == null ? "" : editText.getText().toString().trim();
    }

    public String getSecImgEncryptKey() {
        return this.f185598e;
    }

    public String getSecImgSid() {
        return this.f185597d;
    }

    public void setNetworkModel(k kVar) {
        k kVar2 = this.f185605o;
        if (kVar2 != null) {
            kVar2.f350381a = null;
        }
        this.f185605o = kVar;
        kVar.f350381a = this;
    }
}
