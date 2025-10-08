package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class lv extends s65.o3 {

    /* renamed from: a */
    public final /* synthetic */ ov f98299a;

    /* renamed from: b */
    public final /* synthetic */ Context f98300b;

    /* renamed from: c */
    public final /* synthetic */ gl.dd f98301c;

    /* renamed from: d */
    public final /* synthetic */ kotlin.jvm.internal.h0 f98302d;

    /* renamed from: e */
    public final /* synthetic */ ArrayList f98303e;

    /* renamed from: f */
    public final /* synthetic */ RefreshLoadMoreLayout f98304f;

    public lv(ov ovVar, Context context, gl.dd ddVar, kotlin.jvm.internal.h0 h0Var, ArrayList arrayList, RefreshLoadMoreLayout refreshLoadMoreLayout) {
        this.f98299a = ovVar;
        this.f98300b = context;
        this.f98301c = ddVar;
        this.f98302d = h0Var;
        this.f98303e = arrayList;
        this.f98304f = refreshLoadMoreLayout;
    }

    @Override // s65.o3
    public void b(int i16) {
        xn xnVar = this.f98299a.f98521e;
        int i17 = xnVar.f99265a;
        int i18 = xnVar.f99266b;
        Context context = this.f98300b;
        String strE = np2.c.e(context);
        long j16 = this.f98301c.field_svrMentionId;
        kotlin.jvm.internal.h0 h0Var = this.f98302d;
        new zo.a(i17, i18, strE, j16, (com.tencent.mm.protobuf.g) h0Var.f292782d).j().K(new kv(h0Var, this.f98303e, this.f98304f, context));
    }
}
