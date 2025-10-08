package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.graphics.Bitmap;
import android.view.View;
import com.tencent.mm.plugin.emoji.model.EmojiLogic;

/* loaded from: classes.dex */
public class i1 implements xu0.k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f175064a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f175065b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f175066c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y0 f175067d;

    public i1(y0 y0Var, String str, String str2, gj4.y2 y2Var) {
        this.f175067d = y0Var;
        this.f175064a = str;
        this.f175065b = str2;
        this.f175066c = y2Var;
    }

    @Override // xu0.k
    public void a(String str, View view, Bitmap bitmap, Object... objArr) throws Throwable {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "imageLoaderListener onImageLoadComplete %s", str);
        gj4.y2 y2Var = this.f175066c;
        y0 y0Var = this.f175067d;
        if (bitmap == null || objArr == null || objArr.length <= 0) {
            y0Var.j5(y2Var, "shareEmoticon:fail", null);
            return;
        }
        Object obj = objArr[0];
        if (obj == null || !(obj instanceof String)) {
            y0Var.j5(y2Var, "shareEmoticon:fail", null);
            return;
        }
        if (!str.equals(this.f175064a)) {
            y0Var.j5(y2Var, "shareEmoticon:fail", null);
            return;
        }
        com.tencent.mm.vfs.r6 r6Var = new com.tencent.mm.vfs.r6(objArr[0].toString());
        if (!r6Var.m()) {
            y0Var.j5(y2Var, "shareEmoticon:fail", null);
            return;
        }
        String strQ = com.tencent.mm.vfs.w6.q(r6Var.t());
        com.tencent.mm.feature.emoji.api.x5 x5Var = (com.tencent.mm.feature.emoji.api.x5) bv4.n0.c(com.tencent.mm.feature.emoji.api.x5.class);
        ((com.tencent.mm.feature.emoji.z1) ((com.tencent.mm.feature.emoji.api.j6) bv4.n0.c(com.tencent.mm.feature.emoji.api.j6.class))).getClass();
        String strG = ru1.m.g();
        ((com.tencent.mm.feature.emoji.o0) x5Var).getClass();
        com.tencent.mm.vfs.w6.c(r6Var.o(), EmojiLogic.p(strG, "", strQ));
        y0Var.getClass();
        com.tencent.mm.sdk.platformtools.x3.h(new k1(y0Var, strQ, this.f175065b));
    }
}
