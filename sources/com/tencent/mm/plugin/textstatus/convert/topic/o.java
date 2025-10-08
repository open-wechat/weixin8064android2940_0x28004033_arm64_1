package com.tencent.mm.plugin.textstatus.convert.topic;

import android.content.Context;
import c75.s0;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import pb3.t0;

/* loaded from: classes10.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ q f163415d;

    /* renamed from: e */
    public final /* synthetic */ s0 f163416e;

    /* renamed from: f */
    public final /* synthetic */ oh5.g f163417f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(q qVar, s0 s0Var, oh5.g gVar) {
        super(0);
        this.f163415d = qVar;
        this.f163416e = s0Var;
        this.f163417f = gVar;
    }

    @Override // di5.a
    public Object invoke() {
        MvvmList mvvmList = (MvvmList) this.f163417f.getValue();
        final Context context = this.f163416e.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        final q qVar = this.f163415d;
        qVar.getClass();
        return new t0(mvvmList, new c75.s() { // from class: com.tencent.mm.plugin.textstatus.convert.topic.SquareItemConvert$buildItemConvertFactory$1
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                u uVar = new u(qVar.f163442v);
                uVar.f163451e = new k(qVar, context);
                return uVar;
            }
        }, false, 4, null);
    }
}
