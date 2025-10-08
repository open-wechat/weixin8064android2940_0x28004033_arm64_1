package com.tencent.mm.pluginsdk.ui.emoji;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gif.MMGIFException;
import com.tencent.mm.plugin.gif.b;
import com.tencent.mm.plugin.gif.d;
import com.tencent.mm.plugin.gif.k;
import com.tencent.mm.plugin.gif.u;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.y1;
import com.tencent.mm.storage.emotion.EmojiInfo;
import gz.g;
import java.io.IOException;
import java.lang.ref.WeakReference;
import on0.f;
import qt1.s;

/* loaded from: classes10.dex */
public class PopEmojiView extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public MMEmojiView f180387d;

    /* renamed from: e, reason: collision with root package name */
    public ViewGroup f180388e;

    public PopEmojiView(Context context) {
        super(context);
        a(context);
    }

    public final void a(Context context) {
        ViewGroup viewGroup = (ViewGroup) View.inflate(getContext(), R.layout.c_u, null);
        this.f180388e = viewGroup;
        MMEmojiView mMEmojiView = (MMEmojiView) viewGroup.findViewById(R.id.h88);
        this.f180387d = mMEmojiView;
        mMEmojiView.setIsMaxSizeLimit(true);
        this.f180387d.setMaxSize(context.getResources().getDimensionPixelSize(R.dimen.f37208wm) - (context.getResources().getDimensionPixelSize(R.dimen.f36695hx) * 3));
        addView(this.f180388e, -1, -1);
    }

    public void setEmojiInfo(EmojiInfo emojiInfo) throws Throwable {
        b uVar;
        MMEmojiView mMEmojiView = this.f180387d;
        if (mMEmojiView != null) {
            mMEmojiView.f180383n = emojiInfo;
            String strX0 = emojiInfo.X0();
            if ((emojiInfo.field_reserved4 & 1) != 1) {
                mMEmojiView.v(strX0, true, "");
                return;
            }
            f fVar = (f) d.c().f133663b;
            if ((fVar.get("") != null ? (b) ((WeakReference) fVar.get("")).get() : null) != null) {
                f fVar2 = (f) d.c().f133663b;
                mMEmojiView.setImageDrawable(fVar2.get("") != null ? (b) ((WeakReference) fVar2.get("")).get() : null);
                return;
            }
            EmojiInfo emojiInfo2 = mMEmojiView.f180383n;
            byte[] bArrZ = ((g) ((s) n0.c(s.class))).fa().z(mMEmojiView.f180383n);
            mMEmojiView.f180383n = emojiInfo2;
            try {
                if (!x8.M0(bArrZ)) {
                    if (x8.K0("")) {
                        uVar = (y1.h(bArrZ) && ((g) ((s) n0.c(s.class))).fa().e()) ? new u(bArrZ) : new k(bArrZ, false);
                        if (!uVar.isRunning()) {
                            uVar.c();
                        }
                    } else {
                        mMEmojiView.setCacheKey("");
                        uVar = d.c().b(mMEmojiView.getCacheKey(), bArrZ);
                    }
                    mMEmojiView.setImageDrawable(uVar);
                    return;
                }
            } catch (MMGIFException e16) {
                mMEmojiView.s(e16);
                if (e16.getErrorCode() == 103) {
                    Bitmap bitmapC = x.C(bArrZ);
                    if (bitmapC != null) {
                        bitmapC.setDensity(mMEmojiView.getEmojiDensity());
                        mMEmojiView.setImageBitmap(bitmapC);
                        return;
                    }
                    m2.s("MicroMsg.emoji.MMEmojiView", "setMMGIFFileByteArray failed bitmap is null. bytes %s", bArrZ.toString());
                    EmojiInfo emojiInfo3 = mMEmojiView.f180383n;
                    if (emojiInfo3 != null) {
                        emojiInfo3.S();
                        m2.j("MicroMsg.emoji.MMEmojiView", "delete file.", null);
                    }
                    mMEmojiView.p();
                    return;
                }
                m2.e("MicroMsg.emoji.MMEmojiView", "setMMGIFFileByteArray failed. %s", e16.toString());
                EmojiInfo emojiInfo4 = mMEmojiView.f180383n;
                if (emojiInfo4 != null) {
                    emojiInfo4.S();
                    m2.j("MicroMsg.emoji.MMEmojiView", "delete file.", null);
                }
            } catch (IOException e17) {
                m2.e("MicroMsg.emoji.MMEmojiView", "setMMGIFFileByteArray failed. %s", e17.toString());
            } catch (NullPointerException e18) {
                m2.e("MicroMsg.emoji.MMEmojiView", "setMMGIFFileByteArray failed. %s", e18.toString());
            }
            EmojiInfo emojiInfo5 = mMEmojiView.f180383n;
            if (emojiInfo5 != null) {
                emojiInfo5.S();
                m2.j("MicroMsg.emoji.MMEmojiView", "delete file.", null);
            }
            mMEmojiView.p();
        }
    }

    public void setImageBitmap(Bitmap bitmap) {
        if (this.f180387d == null || bitmap == null || bitmap.isRecycled()) {
            return;
        }
        bitmap.setDensity(this.f180387d.getEmojiDensity());
        this.f180387d.setImageBitmap(bitmap);
    }

    public void setImageResource(int i16) {
        MMEmojiView mMEmojiView = this.f180387d;
        if (mMEmojiView != null) {
            mMEmojiView.setImageResource(i16);
        }
    }

    public PopEmojiView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }

    public PopEmojiView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        a(context);
    }
}
