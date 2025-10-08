package com.tencent.mm.plugin.textstatus.ui;

import android.content.Context;
import android.view.ViewGroup;

/* loaded from: classes7.dex */
public final class ef implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ TextStatusShowStatusCardUI f163966d;

    /* renamed from: e */
    public final /* synthetic */ b64.f f163967e;

    /* renamed from: f */
    public final /* synthetic */ ViewGroup f163968f;

    /* renamed from: g */
    public final /* synthetic */ String f163969g;

    public ef(TextStatusShowStatusCardUI textStatusShowStatusCardUI, b64.f fVar, ViewGroup viewGroup, String str) {
        this.f163966d = textStatusShowStatusCardUI;
        this.f163967e = fVar;
        this.f163968f = viewGroup;
        this.f163969g = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Long lValueOf;
        TextStatusShowStatusCardUI textStatusShowStatusCardUI = this.f163966d;
        int i16 = textStatusShowStatusCardUI.f163759f;
        ViewGroup viewGroup = this.f163968f;
        b64.f fVar = this.f163967e;
        if (i16 != 1) {
            if (i16 != 2) {
                return;
            }
            db dbVar = TextStatusHalfScreenLikeListUI.f163690m;
            Context context = viewGroup.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            dbVar.a(context, fVar.field_StatusID);
            return;
        }
        boolean zK0 = fVar.K0();
        df dfVar = TextStatusShowStatusCardUI.f163754g;
        if (com.tencent.mm.sdk.platformtools.x8.K0(TextStatusShowStatusCardUI.f163757m)) {
            lValueOf = 0L;
        } else {
            String str = TextStatusShowStatusCardUI.f163757m;
            lValueOf = str != null ? Long.valueOf(Long.parseLong(str)) : null;
        }
        Long l16 = lValueOf;
        m4 m4Var = TextStatusCommentTransparentActivity.f163562e;
        Context context2 = viewGroup.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        m4.a(m4Var, context2, textStatusShowStatusCardUI.f163759f, this.f163969g, fVar.field_StatusID, Boolean.valueOf(zK0), l16, 11, 0, 128, null);
    }
}
