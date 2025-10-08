package hm;

import android.content.Context;
import r53.w2;
import r53.x2;

/* loaded from: classes4.dex */
public final class i implements com.tencent.mm.ipcinvoker.wx_extension.v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f263261a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w2 f263262b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f263263c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x2 f263264d;

    public i(kotlin.jvm.internal.h0 h0Var, w2 w2Var, Context context, x2 x2Var) {
        this.f263261a = h0Var;
        this.f263262b = w2Var;
        this.f263263c = context;
        this.f263264d = x2Var;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public final void a(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar) {
        ah0.v.V(new h(this.f263261a, oVar, i16, i17, this.f263262b, this.f263263c, this.f263264d));
    }
}
