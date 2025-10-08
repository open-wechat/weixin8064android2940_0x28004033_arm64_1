package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class vb extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ yb f176457d;

    /* renamed from: e */
    public final /* synthetic */ JsApiShowOpenIMContactProfile$JumpProfileData f176458e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.mm.ipcinvoker.r f176459f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vb(yb ybVar, JsApiShowOpenIMContactProfile$JumpProfileData jsApiShowOpenIMContactProfile$JumpProfileData, com.tencent.mm.ipcinvoker.r rVar) {
        super(0);
        this.f176457d = ybVar;
        this.f176458e = jsApiShowOpenIMContactProfile$JumpProfileData;
        this.f176459f = rVar;
    }

    @Override // di5.a
    public Object invoke() {
        yb ybVar = this.f176457d;
        ybVar.getClass();
        JsApiShowOpenIMContactProfile$JumpProfileData jsApiShowOpenIMContactProfile$JumpProfileData = this.f176458e;
        com.tencent.mm.ipcinvoker.r rVar = this.f176459f;
        if (jsApiShowOpenIMContactProfile$JumpProfileData != null) {
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            com.tencent.mm.ui.widget.dialog.r3 r3VarG = com.tencent.mm.ui.widget.dialog.r3.g(context, context.getString(R.string.ggd), true, 3, null);
            r3VarG.setOnCancelListener(new wb(((n60.k) ((o60.b0) bv4.n0.c(o60.b0.class))).ga(context, jsApiShowOpenIMContactProfile$JumpProfileData.f175855d, jsApiShowOpenIMContactProfile$JumpProfileData.f175858g, jsApiShowOpenIMContactProfile$JumpProfileData.f175857f, jsApiShowOpenIMContactProfile$JumpProfileData.f175859h, jsApiShowOpenIMContactProfile$JumpProfileData.f175860i, new xb(rVar, ybVar, r3VarG)), rVar, ybVar));
        } else if (rVar != null) {
            rVar.a(ybVar.a("fail_data_null", null));
        }
        return oh5.f0.f319900a;
    }
}
