package com.tencent.mm.ui.chatting.gallery;

import android.content.pm.PackageManager;
import android.content.res.Resources;
import com.tencent.mm.autogen.events.RecogQBarOfImageFileFailedEvent;
import com.tencent.mm.autogen.events.RecogQBarOfImageFileResultEvent;
import com.tencent.mm.plugin.scanner.ImageQBarDataBean;
import com.tencent.mm.plugin.scanner.ScanCodeSheetItemLogic;
import dl.eq;
import dl.fq;
import java.io.IOException;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class b5 implements zx4.u {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ImageGalleryUI f188811a;

    public b5(ImageGalleryUI imageGalleryUI) {
        this.f188811a = imageGalleryUI;
    }

    @Override // zx4.u
    public void a(RecogQBarOfImageFileResultEvent recogQBarOfImageFileResultEvent) throws Resources.NotFoundException, PackageManager.NameNotFoundException, IOException {
        com.tencent.mm.ui.widget.dialog.i1 i1Var;
        int i16 = ImageGalleryUI.f188615m4;
        ImageGalleryUI imageGalleryUI = this.f188811a;
        String strO2 = imageGalleryUI.o2();
        String strI = com.tencent.mm.vfs.w6.i(strO2, false);
        if (strI == null || !strI.equals(recogQBarOfImageFileResultEvent.f52010g.f212846a)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImageGalleryUI", "not same filepath", null);
            return;
        }
        imageGalleryUI.P2 = Long.valueOf(System.currentTimeMillis() - imageGalleryUI.Q2.longValue());
        z7 z7Var = imageGalleryUI.D3;
        z7Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "onScanFinishPathChecked#ScanState", null);
        z7Var.f189564a = 2;
        ArrayList arrayListA = com.tencent.mm.pluginsdk.ui.tools.i6.f181266a.a(recogQBarOfImageFileResultEvent);
        Integer numValueOf = Integer.valueOf(arrayListA.size());
        fq fqVar = recogQBarOfImageFileResultEvent.f52010g;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "scanCode onSuccess data size: %d, recognizeType: %d, curPath: %s, path: %s", numValueOf, Integer.valueOf(fqVar.f212856k), strI, strO2);
        if (!com.tencent.mm.sdk.platformtools.x8.L0(arrayListA)) {
            com.tencent.mm.storage.i8 i8VarY = imageGalleryUI.f188641h.y(imageGalleryUI.M3);
            String strValueOf = i8VarY != null ? String.valueOf(i8VarY.P0()) : null;
            imageGalleryUI.f188646i2.a(recogQBarOfImageFileResultEvent);
            zx4.y0 y0Var = imageGalleryUI.f188646i2;
            y0Var.f448163m = strI;
            y0Var.f448164n = strValueOf;
            if (fqVar.f212856k == 1) {
                imageGalleryUI.f188649j2.a(recogQBarOfImageFileResultEvent);
                zx4.y0 y0Var2 = imageGalleryUI.f188649j2;
                y0Var2.f448163m = strI;
                y0Var2.f448164n = strValueOf;
            }
            imageGalleryUI.f188663n2.i(2, 1);
            imageGalleryUI.f188663n2.g(2, new p4(this));
            int i17 = fqVar.f212856k;
            if (2 == i17) {
                if (imageGalleryUI.f188646i2.f448151a.size() == 1) {
                    ImageQBarDataBean imageQBarDataBean = (ImageQBarDataBean) imageGalleryUI.f188646i2.f448151a.get(0);
                    zx4.y0 y0Var3 = imageGalleryUI.f188646i2;
                    y0Var3.f448153c = imageQBarDataBean;
                    y0Var3.f448152b = null;
                    ((ScanCodeSheetItemLogic) imageGalleryUI.T2).j(imageQBarDataBean.f149282e, imageGalleryUI.E7(imageQBarDataBean.f149281d), 1000L);
                } else {
                    ArrayList arrayList = (ArrayList) com.tencent.mm.plugin.scanner.b0.a(imageGalleryUI, imageGalleryUI.C7(imageGalleryUI.f188641h, imageGalleryUI.f188665o), imageGalleryUI.f188646i2.f448151a, 0).f319907d;
                    if (arrayList.size() == 1) {
                        ImageQBarDataBean imageQBarDataBean2 = (ImageQBarDataBean) arrayList.get(0);
                        zx4.y0 y0Var4 = imageGalleryUI.f188646i2;
                        y0Var4.f448152b = imageQBarDataBean2;
                        y0Var4.f448153c = imageQBarDataBean2;
                        ((ScanCodeSheetItemLogic) imageGalleryUI.T2).j(imageQBarDataBean2.f149282e, imageGalleryUI.E7(imageQBarDataBean2.f149281d), 1000L);
                    } else {
                        zx4.y0 y0Var5 = imageGalleryUI.f188646i2;
                        y0Var5.f448152b = null;
                        y0Var5.f448153c = null;
                        com.tencent.mm.ui.widget.dialog.i1 i1Var2 = imageGalleryUI.f188638g2;
                        if (i1Var2 != null && i1Var2.i()) {
                            imageGalleryUI.d9(false);
                        }
                    }
                }
            } else if (3 == i17) {
                zx4.y0 y0Var6 = imageGalleryUI.f188646i2;
                y0Var6.f448153c = null;
                y0Var6.f448152b = null;
                ImageGalleryUI.M6(imageGalleryUI, true);
            }
        }
        if (imageGalleryUI.j8() || nt0.s9.B(imageGalleryUI.f188641h.y(imageGalleryUI.M3)) || (i1Var = imageGalleryUI.f188638g2) == null || !i1Var.i() || imageGalleryUI.G3 == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "scanCode onSuccess, show enhance bottomSheet", null);
        imageGalleryUI.G3.n(ra1.y0.ENABLE);
    }

    @Override // zx4.u
    public void b(RecogQBarOfImageFileFailedEvent recogQBarOfImageFileFailedEvent) throws Resources.NotFoundException {
        com.tencent.mm.ui.widget.dialog.i1 i1Var;
        int i16 = ImageGalleryUI.f188615m4;
        ImageGalleryUI imageGalleryUI = this.f188811a;
        String strO2 = imageGalleryUI.o2();
        String strI = com.tencent.mm.vfs.w6.i(strO2, false);
        if (strI == null || !strI.equals(recogQBarOfImageFileFailedEvent.f52009g.f212733a)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImageGalleryUI", "not same filepath", null);
            return;
        }
        eq eqVar = recogQBarOfImageFileFailedEvent.f52009g;
        int i17 = eqVar.f212734b;
        if (i17 == 3) {
            zx4.y0 y0Var = imageGalleryUI.f188649j2;
            y0Var.f448153c = null;
            y0Var.f448152b = null;
            imageGalleryUI.f188646i2 = y0Var;
            ImageGalleryUI.M6(imageGalleryUI, true);
        } else if (eqVar.f212735c && i17 == 2) {
            ImageGalleryUI imageGalleryUI2 = this.f188811a;
            imageGalleryUI2.l7(2, imageGalleryUI2.B7(imageGalleryUI2.f188641h, imageGalleryUI2.f188665o), com.tencent.mm.vfs.w6.i(strO2, false), null, true, imageGalleryUI.f188635f3);
        }
        z7 z7Var = imageGalleryUI.D3;
        z7Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "onScanFinishPathChecked#ScanState", null);
        z7Var.f189564a = 2;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "scanCode onFailed result: %s, curPath: %s, path: %s", null, strI, strO2);
        if (imageGalleryUI.f188663n2.d(2, 2) != 1) {
            imageGalleryUI.f188663n2.i(2, 2);
        }
        imageGalleryUI.d7(2, false);
        if (imageGalleryUI.j8() || (i1Var = imageGalleryUI.f188638g2) == null || !i1Var.i() || imageGalleryUI.G3 == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "scanCode onFailed, show enhance bottomSheet", null);
        imageGalleryUI.G3.n(ra1.y0.ENABLE);
    }

    @Override // zx4.u
    public void c(String str) {
        z7 z7Var = this.f188811a.D3;
        if (z7Var != null) {
            z7Var.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "onScanStart#ScanState, realScanImgPath: " + str, null);
            ImageGalleryUI imageGalleryUI = z7Var.f189565b;
            int i16 = ImageGalleryUI.f188615m4;
            if (com.tencent.mm.sdk.platformtools.x8.D0(com.tencent.mm.vfs.w6.i(imageGalleryUI.o2(), false), str)) {
                z7Var.f189564a = 1;
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "onScanStart#ScanState, not match", null);
            }
        }
    }
}
