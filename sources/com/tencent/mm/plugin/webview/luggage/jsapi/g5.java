package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import com.tencent.mm.plugin.emoji.model.EmojiLogic;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;

/* loaded from: classes.dex */
public class g5 implements xu0.k {

    /* renamed from: a */
    public final /* synthetic */ String f172285a;

    /* renamed from: b */
    public final /* synthetic */ Context f172286b;

    /* renamed from: c */
    public final /* synthetic */ q5 f172287c;

    /* renamed from: d */
    public final /* synthetic */ h5 f172288d;

    public g5(h5 h5Var, String str, Context context, q5 q5Var) {
        this.f172288d = h5Var;
        this.f172285a = str;
        this.f172286b = context;
        this.f172287c = q5Var;
    }

    @Override // xu0.k
    public void a(String str, View view, Bitmap bitmap, Object... objArr) throws Throwable {
        Object obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiShareEmotion", "imageLoaderListener onImageLoadComplete %s", str);
        q5 q5Var = this.f172287c;
        if (bitmap != null && objArr != null && objArr.length > 0 && (obj = objArr[0]) != null && (obj instanceof String) && str.equals(this.f172285a)) {
            r6 r6Var = new r6(objArr[0].toString());
            if (r6Var.m()) {
                String strQ = w6.q(r6Var.t());
                com.tencent.mm.feature.emoji.api.x5 x5Var = (com.tencent.mm.feature.emoji.api.x5) bv4.n0.c(com.tencent.mm.feature.emoji.api.x5.class);
                ((com.tencent.mm.feature.emoji.z1) ((com.tencent.mm.feature.emoji.api.j6) bv4.n0.c(com.tencent.mm.feature.emoji.api.j6.class))).getClass();
                String strG = ru1.m.g();
                ((com.tencent.mm.feature.emoji.o0) x5Var).getClass();
                w6.c(r6Var.o(), EmojiLogic.p(strG, "", strQ));
                this.f172288d.f(this.f172286b, strQ, q5Var);
                return;
            }
        }
        q5Var.a("fail", null);
    }
}
