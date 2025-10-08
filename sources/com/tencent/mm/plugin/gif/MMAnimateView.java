package com.tencent.mm.plugin.gif;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import bv4.n0;
import com.tencent.mapsdk.internal.km;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.GifErrorCodeEvent;
import com.tencent.mm.feature.emoji.api.j5;
import com.tencent.mm.feature.emoji.api.u6;
import com.tencent.mm.feature.emoji.la;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.y1;
import com.tencent.mm.vfs.w6;
import java.io.IOException;
import java.lang.ref.WeakReference;

/* loaded from: classes10.dex */
public class MMAnimateView extends AppCompatImageView {

    /* renamed from: f */
    public int f133656f;

    /* renamed from: g */
    public final int f133657g;

    /* renamed from: h */
    public float f133658h;

    /* renamed from: i */
    public String f133659i;

    /* renamed from: m */
    public boolean f133660m;

    public MMAnimateView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    public String getCacheKey() {
        return this.f133659i;
    }

    public int getEmojiDensity() {
        return km.f31538e;
    }

    public float getEmojiDensityScale() {
        if (this.f133658h == 0.0f) {
            float fG = is4.a.g(a3.f181960a) / 1.8181819f;
            this.f133658h = fG;
            if (fG < 1.0f) {
                this.f133658h = 1.0f;
            } else if (fG > 1.8181819f) {
                this.f133658h = 1.8181819f;
            }
        }
        return this.f133658h;
    }

    public int getIntrinsicHeight() {
        if (getDrawable() == null) {
            return 0;
        }
        return getDrawable().getIntrinsicHeight();
    }

    public int getIntrinsicWidth() {
        if (getDrawable() == null) {
            return 0;
        }
        return getDrawable().getIntrinsicWidth();
    }

    public void p() {
        if (eo.i.b()) {
            int i16 = this.f133656f;
            if (i16 > 0) {
                super.setImageResource(i16);
                return;
            }
            return;
        }
        int i17 = this.f133657g;
        if (i17 > 0) {
            super.setImageResource(i17);
        }
    }

    public void pause() {
        if (getDrawable() == null || !(getDrawable() instanceof b)) {
            return;
        }
        ((b) getDrawable()).a();
    }

    public boolean r() {
        if (getDrawable() == null || !(getDrawable() instanceof b)) {
            return false;
        }
        return ((b) getDrawable()).isRunning();
    }

    public void resume() {
        if (getDrawable() == null || !(getDrawable() instanceof b)) {
            return;
        }
        ((b) getDrawable()).d();
    }

    public void s(MMGIFException mMGIFException) {
        ((la) ((u6) n0.c(u6.class))).getClass();
        GifErrorCodeEvent gifErrorCodeEvent = new GifErrorCodeEvent();
        gifErrorCodeEvent.f51769g.f214644a = mMGIFException.getErrorCode();
        gifErrorCodeEvent.e();
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.view.View
    public void setBackgroundResource(int i16) {
        w(getResources(), i16, false, null);
    }

    public void setBoundaryCheckInvalid(boolean z16) {
        this.f133660m = z16;
    }

    public void setCacheKey(String str) {
        this.f133659i = str;
    }

    public void setDefaultBackgroundResource(int i16) {
        this.f133656f = i16;
    }

    public void setDefaultImageResource(int i16) {
        this.f133656f = i16;
    }

    public void setImageFilePath(String str) {
        v(str, true, null);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i16) {
        w(getResources(), i16, true, null);
    }

    public void t() {
        if (getDrawable() == null || !(getDrawable() instanceof k)) {
            return;
        }
        ((k) getDrawable()).b();
    }

    public void u(byte[] bArr, String str) {
        b kVar;
        try {
            if (bArr == null) {
                m2.e("MicroMsg.GIF.MMGIFImageView", "[setMMGIFFileByteArray] bytes is null! src:%s cacheKey:%s", Boolean.TRUE, str);
                return;
            }
            if (x8.K0(str)) {
                if (y1.h(bArr)) {
                    kVar = new u(bArr);
                } else {
                    if (!y1.d(bArr)) {
                        Bitmap bitmapC = com.tencent.mm.sdk.platformtools.x.C(bArr);
                        if (bitmapC != null) {
                            bitmapC.setDensity(getEmojiDensity());
                            setImageBitmap(bitmapC);
                            return;
                        } else {
                            m2.s("MicroMsg.GIF.MMGIFImageView", "setMMGIFFileByteArray failed bitmap is null. bytes %s", bArr.toString());
                            p();
                            return;
                        }
                    }
                    kVar = new k(bArr, this.f133660m);
                }
                kVar.start();
            } else {
                setCacheKey(str);
                j5 j5Var = (j5) n0.c(j5.class);
                String cacheKey = getCacheKey();
                ((com.tencent.mm.feature.emoji.e) j5Var).getClass();
                kVar = d.c().b(cacheKey, bArr);
            }
            setImageDrawable(kVar);
        } catch (MMGIFException e16) {
            s(e16);
            if (e16.getErrorCode() != 103) {
                m2.e("MicroMsg.GIF.MMGIFImageView", "setMMGIFFileByteArray failed. %s", e16.toString());
                p();
            }
            Bitmap bitmapC2 = com.tencent.mm.sdk.platformtools.x.C(bArr);
            if (bitmapC2 != null) {
                bitmapC2.setDensity(getEmojiDensity());
                setImageBitmap(bitmapC2);
            } else {
                m2.s("MicroMsg.GIF.MMGIFImageView", "setMMGIFFileByteArray failed bitmap is null. bytes %s", bArr.toString());
                p();
            }
        } catch (IOException e17) {
            m2.e("MicroMsg.GIF.MMGIFImageView", "setMMGIFFileByteArray failed. %s", e17.toString());
            p();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:119:0x00ee -> B:124:0x010a). Please report as a decompilation issue!!! */
    public final void v(String str, boolean z16, String str2) throws Throwable {
        Drawable kVar;
        try {
            if (y1.g(str)) {
                u uVar = new u(w6.O(str, 0, -1));
                uVar.start();
                if (z16) {
                    setImageDrawable(uVar);
                    return;
                } else {
                    setBackgroundDrawable(uVar);
                    return;
                }
            }
            if (y1.c(str)) {
                if (x8.K0(str2)) {
                    kVar = new k(str, this.f133660m);
                } else {
                    setCacheKey(str2);
                    j5 j5Var = (j5) n0.c(j5.class);
                    String cacheKey = getCacheKey();
                    ((com.tencent.mm.feature.emoji.e) j5Var).getClass();
                    kVar = d.c().a(cacheKey, str);
                }
                if (z16) {
                    setImageDrawable(kVar);
                    return;
                } else {
                    setBackgroundDrawable(kVar);
                    return;
                }
            }
            try {
                Bitmap bitmapF = com.tencent.mm.sdk.platformtools.x.F(str, null);
                if (bitmapF != null) {
                    bitmapF.setDensity(getEmojiDensity());
                    if (z16) {
                        setImageBitmap(bitmapF);
                    } else {
                        setBackgroundDrawable(new BitmapDrawable(bitmapF));
                    }
                } else {
                    m2.s("MicroMsg.GIF.MMGIFImageView", "setMMGIFFilePath failedbitmap is null. show default and delete file. path %s", str);
                    p();
                }
            } catch (OutOfMemoryError e16) {
                m2.n("MicroMsg.GIF.MMGIFImageView", e16, "setMMGIFFilePath failed, oom happened. show default. path %s", str);
                p();
            }
        } catch (MMGIFException e17) {
            try {
                s(e17);
                str = str;
                if (e17.getErrorCode() == 103) {
                    try {
                        Bitmap bitmapF2 = com.tencent.mm.sdk.platformtools.x.F(str, null);
                        if (bitmapF2 != null) {
                            bitmapF2.setDensity(getEmojiDensity());
                            if (z16) {
                                setImageBitmap(bitmapF2);
                                str = str;
                            } else {
                                setBackgroundDrawable(new BitmapDrawable(bitmapF2));
                                str = str;
                            }
                        } else {
                            m2.s("MicroMsg.GIF.MMGIFImageView", "setMMGIFFilePath failedbitmap is null. show default and delete file. path %s", str);
                            p();
                            w6.h(str);
                            str = str;
                        }
                    } catch (OutOfMemoryError e18) {
                        Object[] objArr = {str};
                        m2.n("MicroMsg.GIF.MMGIFImageView", e18, "setMMGIFFilePath failed, oom happened. show default. path %s", objArr);
                        p();
                        str = objArr;
                    }
                }
            } catch (Exception e19) {
                boolean z17 = x8.f182599a;
                m2.e("MicroMsg.GIF.MMGIFImageView", "setMMGIFFilePath failed1. %s", c4.c(e19));
            }
        } catch (IOException e26) {
            boolean z18 = x8.f182599a;
            m2.e("MicroMsg.GIF.MMGIFImageView", "setMMGIFFilePath failed3. %s", c4.c(e26));
            w6.h(str);
            p();
        } catch (NullPointerException unused) {
            p();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v9, types: [com.tencent.mm.plugin.gif.b] */
    /* JADX WARN: Type inference failed for: r9v0, types: [androidx.appcompat.widget.AppCompatImageView, com.tencent.mm.plugin.gif.MMAnimateView] */
    public final void w(Resources resources, int i16, boolean z16, String str) {
        k kVar;
        try {
            boolean z17 = true;
            if (x8.K0(str)) {
                kVar = new k(resources, i16, this.f133660m);
                if (kVar.f133673f == 0) {
                    z17 = false;
                }
            } else {
                setCacheKey(str);
                ((com.tencent.mm.feature.emoji.e) ((j5) n0.c(j5.class))).getClass();
                on0.f fVar = (on0.f) d.c().f133663b;
                kVar = fVar.get(str) != null ? (b) ((WeakReference) fVar.get(str)).get() : null;
                if (kVar == null) {
                    kVar = new k(resources, i16, false);
                    fVar.put(str, new WeakReference(kVar));
                }
            }
            if (z17) {
                if (z16) {
                    setImageDrawable(kVar);
                    return;
                } else {
                    setBackgroundDrawable(kVar);
                    return;
                }
            }
        } catch (IOException e16) {
            m2.e("MicroMsg.GIF.MMGIFImageView", "setMMGIFResource failed. %s" + e16.toString(), null);
        }
        if (z16) {
            super.setImageResource(i16);
        } else {
            super.setBackgroundResource(i16);
        }
    }

    public void x() {
        if (getDrawable() == null || !(getDrawable() instanceof b)) {
            return;
        }
        ((b) getDrawable()).start();
    }

    public void y() {
        if (getDrawable() == null || !(getDrawable() instanceof b)) {
            return;
        }
        ((b) getDrawable()).stop();
    }

    public MMAnimateView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f133656f = R.drawable.emoji_download_icon;
        this.f133657g = R.drawable.lw;
        this.f133658h = 0.0f;
        this.f133660m = false;
    }
}
