package hm;

import android.content.Context;

/* loaded from: classes4.dex */
public final class q implements com.tencent.mm.ipcinvoker.wx_extension.v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f263296a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f263297b;

    public q(kotlin.jvm.internal.h0 h0Var, Context context) {
        this.f263296a = h0Var;
        this.f263297b = context;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public final void a(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar) {
        ah0.v.V(new p(this.f263296a, oVar, i16, i17, this.f263297b));
    }
}
