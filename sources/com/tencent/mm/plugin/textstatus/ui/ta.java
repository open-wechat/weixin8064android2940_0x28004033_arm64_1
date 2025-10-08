package com.tencent.mm.plugin.textstatus.ui;

import android.graphics.Bitmap;
import java.io.IOException;
import org.json.JSONException;

/* loaded from: classes10.dex */
public final class ta extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d */
    public final /* synthetic */ fn0.b f164353d;

    /* renamed from: e */
    public final /* synthetic */ TextStatusEditVideoPluginLayout f164354e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ta(fn0.b bVar, TextStatusEditVideoPluginLayout textStatusEditVideoPluginLayout) {
        super(3);
        this.f164353d = bVar;
        this.f164354e = textStatusEditVideoPluginLayout;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) throws JSONException, IOException {
        int i16;
        String mixVideo = (String) obj;
        String mixThumb = (String) obj2;
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        kotlin.jvm.internal.o.g(mixVideo, "mixVideo");
        kotlin.jvm.internal.o.g(mixThumb, "mixThumb");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatusEditVideoPluginLayout", "is in main thread:" + com.tencent.mm.sdk.platformtools.x3.e(), null);
        if (zBooleanValue) {
            fn0.b bVar = this.f164353d;
            if (com.tencent.mm.vfs.w6.k(bVar != null ? bVar.f231923a : null)) {
                y10.r0 r0Var = (y10.r0) bv4.n0.c(y10.r0.class);
                kotlin.jvm.internal.o.d(bVar);
                String str = bVar.f231923a;
                ((x10.c0) r0Var).getClass();
                com.tencent.mm.plugin.sight.base.b bVarC = st2.p.f358923a.c(str);
                int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_text_state_image_size, 1920);
                int i17 = bVarC.f152632c;
                int i18 = bVarC.f152633d;
                if (i17 > i18) {
                    int i19 = (i18 * iSa) / i17;
                    i16 = iSa;
                    iSa = i19;
                } else {
                    i16 = (i17 * iSa) / i18;
                }
                StringBuilder sb6 = new StringBuilder("outputHeight:");
                sb6.append(iSa);
                sb6.append(" outputWidth:");
                sb6.append(i16);
                sb6.append(" startTime:");
                int i26 = TextStatusEditVideoPluginLayout.G;
                TextStatusEditVideoPluginLayout textStatusEditVideoPluginLayout = this.f164354e;
                sb6.append(textStatusEditVideoPluginLayout.getPreviewPlugin().f290164o);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatusEditVideoPluginLayout", sb6.toString(), null);
                f50.l lVar = (f50.l) bv4.n0.c(f50.l.class);
                String str2 = bVar.f231923a;
                long j16 = textStatusEditVideoPluginLayout.getPreviewPlugin().f290164o;
                ((e50.i) lVar).getClass();
                Bitmap bitmapQ = s63.d.q(str2, j16);
                if (iSa < bVarC.f152633d || i16 < bVarC.f152632c) {
                    Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapQ, i16, iSa, true);
                    bitmapQ.recycle();
                    bitmapQ = bitmapCreateScaledBitmap;
                }
                if (bitmapQ != null) {
                    com.tencent.mm.vfs.w6.h(mixThumb);
                    com.tencent.mm.sdk.platformtools.x.z0(bitmapQ, 100, Bitmap.CompressFormat.JPEG, mixThumb, true);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
