package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.graphics.Bitmap;
import android.view.View;
import com.tencent.mm.plugin.emoji.model.EmojiLogic;

/* loaded from: classes.dex */
public class f1 implements xu0.k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f174980a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f174981b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f174982c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f174983d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y0 f174984e;

    public f1(y0 y0Var, String str, String str2, String str3, gj4.y2 y2Var) {
        this.f174984e = y0Var;
        this.f174980a = str;
        this.f174981b = str2;
        this.f174982c = str3;
        this.f174983d = y2Var;
    }

    @Override // xu0.k
    public void a(String str, View view, Bitmap bitmap, Object... objArr) throws Throwable {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "imageLoaderListener onImageLoadComplete %s", str);
        gj4.y2 y2Var = this.f174983d;
        y0 y0Var = this.f174984e;
        if (bitmap == null || objArr == null || objArr.length <= 0) {
            y0Var.j5(y2Var, "addToEmoticon:fail", null);
            return;
        }
        Object obj = objArr[0];
        if (obj == null || !(obj instanceof String)) {
            y0Var.j5(y2Var, "addToEmoticon:fail", null);
            return;
        }
        if (!str.equals(this.f174980a)) {
            y0Var.j5(y2Var, "addToEmoticon:fail", null);
            return;
        }
        com.tencent.mm.vfs.r6 r6Var = new com.tencent.mm.vfs.r6(objArr[0].toString());
        if (!r6Var.m()) {
            y0Var.j5(y2Var, "addToEmoticon:fail", null);
            return;
        }
        String strQ = com.tencent.mm.vfs.w6.q(r6Var.t());
        com.tencent.mm.feature.emoji.api.x5 x5Var = (com.tencent.mm.feature.emoji.api.x5) bv4.n0.c(com.tencent.mm.feature.emoji.api.x5.class);
        ((com.tencent.mm.feature.emoji.z1) ((com.tencent.mm.feature.emoji.api.j6) bv4.n0.c(com.tencent.mm.feature.emoji.api.j6.class))).getClass();
        String strG = ru1.m.g();
        ((com.tencent.mm.feature.emoji.o0) x5Var).getClass();
        com.tencent.mm.vfs.w6.c(r6Var.o(), EmojiLogic.p(strG, "", strQ));
        y0.J3(y0Var, strQ, this.f174981b, this.f174982c);
    }
}
