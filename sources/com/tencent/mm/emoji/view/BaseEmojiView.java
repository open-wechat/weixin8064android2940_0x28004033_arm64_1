package com.tencent.mm.emoji.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import bv4.n0;
import com.tencent.mapsdk.internal.km;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.feature.emoji.api.f6;
import com.tencent.mm.feature.emoji.api.j5;
import com.tencent.mm.feature.emoji.p1;
import com.tencent.mm.plugin.gif.MMAnimateView;
import com.tencent.mm.plugin.gif.MMGIFException;
import com.tencent.mm.plugin.gif.b;
import com.tencent.mm.plugin.gif.k;
import com.tencent.mm.plugin.gif.u;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.y1;
import com.tencent.mm.storage.emotion.EmojiInfo;
import gz.g;
import java.io.IOException;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import nt1.e;
import qt1.s;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u00a2\u0006\u0004\b\u0018\u0010\u0019B\u001d\b\u0016\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u00a2\u0006\u0004\b\u0018\u0010\u001aJ\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\u0012\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016R.\u0010\u0011\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\t8\u0016@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010\u00a8\u0006\u001b"}, d2 = {"Lcom/tencent/mm/emoji/view/BaseEmojiView;", "Lcom/tencent/mm/plugin/gif/MMAnimateView;", "", "bytes", "Loh5/f0;", "setMMGIFFileByteArray", "Landroid/graphics/Bitmap;", "bm", "setImageBitmap", "Lcom/tencent/mm/api/IEmojiInfo;", "value", "o", "Lcom/tencent/mm/api/IEmojiInfo;", "getEmojiInfo", "()Lcom/tencent/mm/api/IEmojiInfo;", "setEmojiInfo", "(Lcom/tencent/mm/api/IEmojiInfo;)V", "emojiInfo", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "emojisdk-lib_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public class BaseEmojiView extends MMAnimateView {

    /* renamed from: n */
    public final String f61830n;

    /* renamed from: o, reason: from kotlin metadata */
    public IEmojiInfo emojiInfo;

    public BaseEmojiView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f61830n = "MicroMsg.BaseEmojiView";
    }

    private final void setMMGIFFileByteArray(byte[] bArr) {
        b uVar;
        String str = this.f61830n;
        try {
            if (!x8.M0(bArr)) {
                if (y1.h(bArr) && ((p1) ((f6) n0.c(f6.class))).da()) {
                    uVar = new u(bArr);
                } else {
                    k kVar = new k(bArr, false);
                    if (kVar.f133673f != 0) {
                        uVar = kVar;
                    } else {
                        Bitmap bitmapC = x.C(bArr);
                        if (bitmapC != null) {
                            bitmapC.setDensity(getEmojiDensity());
                            setImageBitmap(bitmapC);
                            return;
                        }
                        uVar = null;
                    }
                }
                if (uVar != null && !uVar.isRunning()) {
                    uVar.c();
                }
                setImageDrawable(uVar);
                return;
            }
        } catch (MMGIFException e16) {
            s(e16);
            if (e16.getErrorCode() == 103) {
                Bitmap bitmapC2 = x.C(bArr);
                if (bitmapC2 != null) {
                    bitmapC2.setDensity(getEmojiDensity());
                    setImageBitmap(bitmapC2);
                    return;
                }
                m2.s(str, "setMMGIFFileByteArray failed bitmap is null. bytes %s", String.valueOf(bArr));
                IEmojiInfo emojiInfo = getEmojiInfo();
                if (emojiInfo != null) {
                    emojiInfo.S();
                }
                p();
                return;
            }
            m2.e(str, "setMMGIFFileByteArray failed. %s", e16.toString());
            IEmojiInfo emojiInfo2 = getEmojiInfo();
            if (emojiInfo2 != null) {
                emojiInfo2.S();
            }
        } catch (IOException e17) {
            m2.e(str, "setMMGIFFileByteArray failed. %s", e17.toString());
        } catch (NullPointerException e18) {
            m2.e(str, "setMMGIFFileByteArray failed. %s", e18.toString());
        }
        p();
    }

    public IEmojiInfo getEmojiInfo() {
        return this.emojiInfo;
    }

    public void setEmojiInfo(IEmojiInfo iEmojiInfo) {
        b kVar;
        if (o.b(this.emojiInfo, iEmojiInfo)) {
            return;
        }
        this.emojiInfo = iEmojiInfo;
        if (iEmojiInfo != null) {
            if (iEmojiInfo.getGroup() == 18 || iEmojiInfo.getGroup() == 50 || iEmojiInfo.getGroup() == 49) {
                setImageBitmap(iEmojiInfo.g0(getContext(), 300));
                return;
            }
            if (!iEmojiInfo.N1()) {
                f6 f6Var = (f6) n0.c(f6.class);
                IEmojiInfo emojiInfo = getEmojiInfo();
                ((p1) f6Var).getClass();
                setMMGIFFileByteArray(((g) ((s) n0.c(s.class))).fa().z((EmojiInfo) emojiInfo));
                return;
            }
            InputStream inputStreamA = e.a(getContext(), iEmojiInfo.getName());
            try {
                if (x8.K0("")) {
                    kVar = new k(inputStreamA);
                } else {
                    setCacheKey("");
                    kVar = ((com.tencent.mm.feature.emoji.e) ((j5) n0.c(j5.class))).aa(getCacheKey(), inputStreamA);
                }
                setImageDrawable(kVar);
            } catch (MMGIFException e16) {
                s(e16);
                if (e16.getErrorCode() != 103) {
                    m2.e("MicroMsg.GIF.MMGIFImageView", "setMMGIFFileInputStream failed. %s", e16.toString());
                    p();
                }
                Bitmap bitmapK = x.K(inputStreamA);
                if (bitmapK != null) {
                    bitmapK.setDensity(getEmojiDensity());
                    setImageBitmap(bitmapK);
                } else {
                    m2.s("MicroMsg.GIF.MMGIFImageView", "setMMGIFFileInputStream failedbitmap is null. bytes %s", null);
                    p();
                }
            } catch (IOException e17) {
                m2.e("MicroMsg.GIF.MMGIFImageView", "setMMGIFFileInputStream failed. %s", e17.toString());
                p();
            }
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        if (bitmap != null) {
            bitmap.setDensity(km.f31538e);
        }
        super.setImageBitmap(bitmap);
    }

    public BaseEmojiView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
