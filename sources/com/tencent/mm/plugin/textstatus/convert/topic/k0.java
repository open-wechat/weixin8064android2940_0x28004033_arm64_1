package com.tencent.mm.plugin.textstatus.convert.topic;

import android.content.Context;
import c75.s0;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import pb3.t0;

/* loaded from: classes10.dex */
public final class k0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ p0 f163396d;

    /* renamed from: e */
    public final /* synthetic */ s0 f163397e;

    /* renamed from: f */
    public final /* synthetic */ oh5.g f163398f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(p0 p0Var, s0 s0Var, oh5.g gVar) {
        super(0);
        this.f163396d = p0Var;
        this.f163397e = s0Var;
        this.f163398f = gVar;
    }

    @Override // di5.a
    public Object invoke() {
        MvvmList mvvmList = (MvvmList) this.f163398f.getValue();
        final Context context = this.f163397e.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        final p0 p0Var = this.f163396d;
        p0Var.getClass();
        return new t0(mvvmList, new c75.s() { // from class: com.tencent.mm.plugin.textstatus.convert.topic.TopicSquareItemConvert$buildItemConvertFactory$1
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                i iVar = new i();
                iVar.f163390e = new f0(p0Var, context);
                return iVar;
            }
        }, false, 4, null);
    }
}
