package com.tencent.mm.plugin.luckymoney.model;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.tencent.mm.R;
import com.tencent.mm.rfx.RfxPagFile;
import com.tencent.mm.rfx.RfxPagImage;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.view.MMPAGView;
import java.lang.reflect.InvocationTargetException;
import org.libpag.PAGFile;
import org.libpag.PAGImage;

/* loaded from: classes3.dex */
public final class y2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f136999d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MMPAGView f137000e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f137001f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f137002g;

    public y2(int i16, MMPAGView mMPAGView, String str, boolean z16) {
        this.f136999d = i16;
        this.f137000e = mMPAGView;
        this.f137001f = str;
        this.f137002g = z16;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, Resources.NotFoundException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        int i16 = this.f136999d;
        if (i16 != 0) {
            boolean z16 = true;
            if (i16 == 1) {
                Drawable drawable = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDrawable(R.drawable.c9o);
                kotlin.jvm.internal.o.f(drawable, "getDrawable(...)");
                Bitmap bitmapG0 = com.tencent.mm.sdk.platformtools.x.G0(drawable);
                kotlin.jvm.internal.o.f(bitmapG0, "transformDrawableToBitmap(...)");
                if (this.f137000e.getUseRfx()) {
                    RfxPagImage rfxPagImageFromBitmap = RfxPagImage.FromBitmap(bitmapG0);
                    String str = this.f137001f;
                    if (str != null && str.length() != 0) {
                        z16 = false;
                    }
                    if (z16) {
                        return;
                    }
                    RfxPagFile rfxPagFileLoad = RfxPagFile.Load(this.f137001f);
                    if (rfxPagFileLoad == null) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyEnvelopePagLogic", "file == null\uff0ccover targetFilePath is %s", this.f137001f);
                        if (w6.k(this.f137001f)) {
                            w6.h(this.f137001f);
                            return;
                        }
                        return;
                    }
                    rfxPagFileLoad.replaceImage(0, rfxPagImageFromBitmap);
                    this.f137000e.setComposition(rfxPagFileLoad);
                } else {
                    PAGImage pAGImageFromBitmap = PAGImage.FromBitmap(bitmapG0);
                    String str2 = this.f137001f;
                    if (str2 != null && str2.length() != 0) {
                        z16 = false;
                    }
                    if (z16) {
                        return;
                    }
                    PAGFile pAGFileLoad = PAGFile.Load(this.f137001f);
                    if (pAGFileLoad == null) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyEnvelopePagLogic", "file == null\uff0ccover targetFilePath is %s", this.f137001f);
                        if (w6.k(this.f137001f)) {
                            w6.h(this.f137001f);
                            return;
                        }
                        return;
                    }
                    pAGFileLoad.replaceImage(0, pAGImageFromBitmap);
                    this.f137000e.setComposition(pAGFileLoad);
                }
            } else if (i16 != 9) {
                if (!this.f137000e.m(this.f137001f)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyEnvelopePagLogic", "file == null\uff0ctype\uff1a%s\uff0ctargetFilePath is %s", Integer.valueOf(this.f136999d), this.f137001f);
                    if (w6.k(this.f137001f)) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyEnvelopePagLogic", "delete file\uff0ctype\uff1a%s\uff0ctargetFilePath is %s", Integer.valueOf(this.f136999d), this.f137001f);
                        w6.h(this.f137001f);
                        return;
                    }
                    return;
                }
            }
            this.f137000e.setProgress(0.0d);
            this.f137000e.d();
            if (this.f137002g) {
                ((rd5.t0) rd5.t0.f344539d).B(new x2(this.f137000e));
                return;
            }
            return;
        }
        this.f137000e.setPath(this.f137001f);
        this.f137000e.setProgress(0.0d);
        this.f137000e.d();
        rd5.u0 u0Var = rd5.t0.f344539d;
        w2 w2Var = new w2(this.f137000e);
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.z(w2Var, 150L, false);
    }
}
