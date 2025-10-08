package com.tencent.mm.plugin.setting.ui.setting;

import android.graphics.Bitmap;
import androidx.appcompat.app.AppCompatActivity;
import java.io.ByteArrayOutputStream;

/* loaded from: classes4.dex */
public final class s0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f151991d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f151992e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ColorfulChatroomQRCodeUI f151993f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.a f151994g;

    public s0(Bitmap bitmap, String str, ColorfulChatroomQRCodeUI colorfulChatroomQRCodeUI, di5.a aVar) {
        this.f151991d = bitmap;
        this.f151992e = str;
        this.f151993f = colorfulChatroomQRCodeUI;
        this.f151994g = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        if (this.f151991d != null) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            this.f151991d.compress(Bitmap.CompressFormat.PNG, 90, byteArrayOutputStream);
            h0Var.f292782d = byteArrayOutputStream.toByteArray();
        }
        Object obj = h0Var.f292782d;
        if (obj == null || ((byte[]) obj).length <= 0) {
            return;
        }
        com.tencent.mm.vfs.r6 r6Var = new com.tencent.mm.vfs.r6(this.f151992e);
        try {
            q0 q0Var = new q0(h0Var);
            boolean z16 = com.tencent.mm.sdk.platformtools.x.f182570a;
            com.tencent.mm.sdk.platformtools.x.k0(r6Var.o(), q0Var);
            ((rd5.t0) rd5.t0.f344539d).B(new r0(this.f151994g));
            j70.o oVar = (j70.o) bv4.n0.c(j70.o.class);
            String strO = r6Var.o();
            AppCompatActivity context = this.f151993f.getContext();
            ((i70.e) oVar).getClass();
            mt4.c.f(strO, context);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ColorfulChatroomQRCodeUI", e16, "", new Object[0]);
        }
    }
}
