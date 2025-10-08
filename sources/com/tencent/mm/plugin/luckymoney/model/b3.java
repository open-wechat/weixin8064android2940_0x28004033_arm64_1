package com.tencent.mm.plugin.luckymoney.model;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.tencent.mm.R;
import com.tencent.mm.chatting.component.ListScrollPAGView;
import com.tencent.mm.rfx.RfxPagFile;
import com.tencent.mm.rfx.RfxPagImage;
import com.tencent.mm.vfs.w6;
import java.lang.reflect.InvocationTargetException;
import org.libpag.PAGFile;
import org.libpag.PAGImage;

/* loaded from: classes3.dex */
public final class b3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f136512d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ListScrollPAGView f136513e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f136514f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f136515g;

    public b3(int i16, ListScrollPAGView listScrollPAGView, String str, boolean z16) {
        this.f136512d = i16;
        this.f136513e = listScrollPAGView;
        this.f136514f = str;
        this.f136515g = z16;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, Resources.NotFoundException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        int i16 = this.f136512d;
        if (i16 != 0) {
            boolean z16 = true;
            if (i16 == 1) {
                Drawable drawable = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDrawable(R.drawable.c9o);
                kotlin.jvm.internal.o.f(drawable, "getDrawable(...)");
                Bitmap bitmapG0 = com.tencent.mm.sdk.platformtools.x.G0(drawable);
                kotlin.jvm.internal.o.f(bitmapG0, "transformDrawableToBitmap(...)");
                if (this.f136513e.getUseRfx()) {
                    RfxPagImage rfxPagImageFromBitmap = RfxPagImage.FromBitmap(bitmapG0);
                    String str = this.f136514f;
                    if (str != null && str.length() != 0) {
                        z16 = false;
                    }
                    if (z16) {
                        return;
                    }
                    RfxPagFile rfxPagFileLoad = RfxPagFile.Load(this.f136514f);
                    if (rfxPagFileLoad == null) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyEnvelopePagLogic", "file == null\uff0ctargetFilePath is %s", this.f136514f);
                        if (w6.k(this.f136514f)) {
                            w6.h(this.f136514f);
                            return;
                        }
                        return;
                    }
                    rfxPagFileLoad.replaceImage(0, rfxPagImageFromBitmap);
                    this.f136513e.setComposition(rfxPagFileLoad);
                } else {
                    PAGImage pAGImageFromBitmap = PAGImage.FromBitmap(bitmapG0);
                    String str2 = this.f136514f;
                    if (str2 != null && str2.length() != 0) {
                        z16 = false;
                    }
                    if (z16) {
                        return;
                    }
                    PAGFile pAGFileLoad = PAGFile.Load(this.f136514f);
                    if (pAGFileLoad == null) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyEnvelopePagLogic", "file == null\uff0ctargetFilePath is %s", this.f136514f);
                        if (w6.k(this.f136514f)) {
                            w6.h(this.f136514f);
                            return;
                        }
                        return;
                    }
                    pAGFileLoad.replaceImage(0, pAGImageFromBitmap);
                    this.f136513e.setComposition(pAGFileLoad);
                }
            } else if (i16 != 9) {
                this.f136513e.setPath(this.f136514f);
            }
            this.f136513e.setProgress(0.0d);
            this.f136513e.d();
            if (this.f136515g) {
                ((rd5.t0) rd5.t0.f344539d).B(new a3(this.f136513e));
                return;
            }
            return;
        }
        if (!this.f136513e.m(this.f136514f)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyEnvelopePagLogic", "file == null\uff1abubble\uff0ctargetFilePath is %s", this.f136514f);
            if (w6.k(this.f136514f)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyEnvelopePagLogic", "delete\uff1abubble targetFilePath is %s", this.f136514f);
                w6.h(this.f136514f);
                return;
            }
            return;
        }
        this.f136513e.setProgress(0.0d);
        this.f136513e.d();
        rd5.u0 u0Var = rd5.t0.f344539d;
        z2 z2Var = new z2(this.f136513e);
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.z(z2Var, 150L, false);
    }
}
