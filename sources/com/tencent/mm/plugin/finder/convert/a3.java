package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;

/* loaded from: classes2.dex */
public final class a3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ c75.s0 f97338d;

    /* renamed from: e */
    public final /* synthetic */ String f97339e;

    /* renamed from: f */
    public final /* synthetic */ sf2.y0 f97340f;

    /* renamed from: g */
    public final /* synthetic */ FinderJumpInfo f97341g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a3(c75.s0 s0Var, String str, sf2.y0 y0Var, FinderJumpInfo finderJumpInfo) {
        super(1);
        this.f97338d = s0Var;
        this.f97339e = str;
        this.f97340f = y0Var;
        this.f97341g = finderJumpInfo;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        a20 a20Var = a20.f118939a;
        rj2.e eVar = new rj2.e(((Number) ((o32.g) ((oh5.n) a20.O6).getValue()).p()).intValue() == 1 ? 2 : 1, 48, 25);
        eVar.f346551e = this.f97339e;
        eVar.f346550d = this.f97340f.f355659d.field_feedId;
        eVar.f346559m = true;
        y42.t2.f429717a.w(this.f97341g);
        bv4.m mVarC = bv4.n0.c(w00.e.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        Context context = this.f97338d.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        w00.e.Hc((w00.e) mVarC, context, eVar, null, 4, null);
        return oh5.f0.f319900a;
    }
}
