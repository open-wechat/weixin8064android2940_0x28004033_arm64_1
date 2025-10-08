package es0;

import com.tencent.maas.model.MJMusicInfo;
import com.tencent.mm.sdk.platformtools.m2;
import j1.d5;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class f0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ a1.f1 f223388d;

    /* renamed from: e */
    public final /* synthetic */ ft0.c f223389e;

    /* renamed from: f */
    public final /* synthetic */ di5.l f223390f;

    /* renamed from: g */
    public final /* synthetic */ d5 f223391g;

    /* renamed from: h */
    public final /* synthetic */ d5 f223392h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(a1.f1 f1Var, ft0.c cVar, di5.l lVar, d5 d5Var, d5 d5Var2, Continuation continuation) {
        super(2, continuation);
        this.f223388d = f1Var;
        this.f223389e = cVar;
        this.f223390f = lVar;
        this.f223391g = d5Var;
        this.f223392h = d5Var2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f0(this.f223388d, this.f223389e, this.f223390f, this.f223391g, this.f223392h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        f0 f0Var = (f0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        f0Var.invokeSuspend(f0Var2);
        return f0Var2;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        ft0.s sVarD;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        if (!this.f223388d.b() && (sVarD = this.f223389e.d()) != null) {
            String musicID = ((MJMusicInfo) z0.h(this.f223391g).get(sVarD.a())).getMusicID();
            kotlin.jvm.internal.o.f(musicID, "getMusicID(...)");
            this.f223390f.invoke(musicID);
            m2.j("MusicSelectorExpand", "select to " + ((String) this.f223392h.getValue()), null);
        }
        return oh5.f0.f319900a;
    }
}
