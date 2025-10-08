package com.tencent.mm.pluginsdk.ui.applet;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import bv4.n0;
import c30.i;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMImageView;
import com.tencent.mm.vfs.w6;
import d30.z;
import de5.c;
import rd5.t0;
import rj.k;
import vj0.b;
import w05.a;
import xp4.h0;
import xp4.i0;

/* loaded from: classes10.dex */
public class CdnImageView extends MMImageView implements a {

    /* renamed from: d */
    public String f179601d;

    /* renamed from: e */
    public int f179602e;

    /* renamed from: f */
    public int f179603f;

    /* renamed from: g */
    public String f179604g;

    /* renamed from: h */
    public String f179605h;

    /* renamed from: i */
    public boolean f179606i;

    /* renamed from: m */
    public boolean f179607m;

    /* renamed from: n */
    public float f179608n;

    /* renamed from: o */
    public final q3 f179609o;

    /* renamed from: p */
    public c f179610p;

    public CdnImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public static void a(CdnImageView cdnImageView, Bitmap bitmap) {
        cdnImageView.getClass();
        if (bitmap != null) {
            try {
                x.z0(bitmap, 100, Bitmap.CompressFormat.PNG, cdnImageView.getCacheFilePath(), false);
            } catch (Exception e16) {
                m2.n("MicroMsg.CdnImageView", e16, "saveBitmapToLocalCache error: %s", e16.getMessage());
            }
        }
    }

    private String getAccImagesPath() {
        return b.D() + "wallet_images/";
    }

    private String getCacheFilePath() {
        if (!x8.K0(this.f179604g)) {
            return this.f179604g;
        }
        if (!x8.K0(this.f179605h)) {
            return this.f179605h + k.g(this.f179601d.getBytes());
        }
        w6.v(getAccImagesPath());
        return getAccImagesPath() + k.g(this.f179601d.getBytes());
    }

    public void b(String str, int i16, int i17, int i18) throws Throwable {
        c(str, i16, i17, i18, null);
    }

    public void c(String str, int i16, int i17, int i18, String str2) throws Throwable {
        int i19;
        Bitmap bitmapD0;
        int i26;
        int i27;
        Bitmap bitmapD02;
        this.f179601d = str;
        this.f179602e = i16;
        this.f179603f = i17;
        if (!x8.K0(str2)) {
            this.f179604g = str2;
        }
        if (!x8.K0(this.f179604g) && (bitmapD02 = x.d0(this.f179604g)) != null && bitmapD02.getWidth() > 0 && bitmapD02.getHeight() > 0) {
            setImageBitmap(bitmapD02);
            setImageBitmapCompleted(bitmapD02);
            return;
        }
        if (str == null || str.length() == 0) {
            setVisibility(8);
            return;
        }
        boolean z16 = false;
        if (!str.startsWith("http")) {
            if (!w6.k(str)) {
                setVisibility(8);
                return;
            }
            int i28 = this.f179602e;
            Bitmap bitmapD03 = (i28 <= 0 || (i19 = this.f179603f) <= 0) ? x.d0(str) : x.O(str, i19, i28, true);
            if (bitmapD03 == null) {
                setVisibility(8);
                return;
            }
            if (this.f179606i) {
                bitmapD03 = this.f179608n > 0.0f ? x.o0(bitmapD03, false, bitmapD03.getWidth() * this.f179608n) : x.o0(bitmapD03, false, bitmapD03.getWidth() * 0.5f);
            }
            setImageBitmap(bitmapD03);
            setImageBitmapCompleted(bitmapD03);
            return;
        }
        Bitmap bitmapFa = ((i) ((z) n0.c(z.class))).fa(str);
        if (bitmapFa != null) {
            int i29 = this.f179602e;
            if (i29 > 0 && (i27 = this.f179603f) > 0) {
                bitmapFa = x.N(bitmapFa, i27, i29, true, false);
            }
            if (this.f179606i && bitmapFa != null) {
                bitmapFa = this.f179608n > 0.0f ? x.o0(bitmapFa, false, bitmapFa.getWidth() * this.f179608n) : x.o0(bitmapFa, false, bitmapFa.getWidth() * 0.5f);
            }
            setImageBitmap(bitmapFa);
            setImageBitmapCompleted(bitmapFa);
            return;
        }
        if (this.f179607m) {
            try {
                String cacheFilePath = getCacheFilePath();
                if (w6.k(cacheFilePath) && (bitmapD0 = x.d0(cacheFilePath)) != null) {
                    int i36 = this.f179602e;
                    if (i36 > 0 && (i26 = this.f179603f) > 0) {
                        bitmapD0 = x.N(bitmapD0, i26, i36, true, false);
                    }
                    if (this.f179606i && bitmapD0 != null) {
                        bitmapD0 = this.f179608n > 0.0f ? x.o0(bitmapD0, false, bitmapD0.getWidth() * this.f179608n) : x.o0(bitmapD0, false, bitmapD0.getWidth() * 0.5f);
                    }
                    setImageBitmap(bitmapD0);
                    setImageBitmapCompleted(bitmapD0);
                    z16 = true;
                }
            } catch (Exception e16) {
                m2.n("MicroMsg.CdnImageView", e16, "setBitmapFromLocalCache error: %s", e16.getMessage());
            }
            if (z16) {
                return;
            }
        }
        if (i18 > 0) {
            setImageResource(i18);
        } else {
            setImageBitmap(null);
        }
        this.f179610p = ((t0) t0.f344539d).p(new i0(str, this.f179609o));
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        c cVar = this.f179610p;
        if (cVar != null) {
            cVar.cancel(false);
        }
    }

    public void setImageBitmapCompleted(Bitmap bitmap) {
    }

    public void setImgSavedDir(String str) {
        if (str != null && !str.endsWith("/")) {
            str = str.concat("/");
        }
        this.f179605h = str;
    }

    public void setImgSavedPath(String str) {
        this.f179604g = str;
    }

    public void setRoundCorner(boolean z16) {
        this.f179606i = z16;
    }

    public void setRoundCornerRate(float f16) {
        this.f179608n = f16;
    }

    public void setUrl(String str) {
        b(str, 0, 0, -1);
    }

    public void setUseSdcardCache(boolean z16) {
        this.f179607m = z16;
    }

    public CdnImageView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f179601d = null;
        this.f179607m = false;
        this.f179609o = new h0(this);
    }
}
