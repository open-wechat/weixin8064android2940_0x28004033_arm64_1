package hm;

import android.content.Context;
import r53.v2;
import r53.w2;

/* loaded from: classes4.dex */
public final class c implements com.tencent.mm.ipcinvoker.wx_extension.v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f263232a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w2 f263233b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ v2 f263234c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f263235d;

    public c(kotlin.jvm.internal.h0 h0Var, w2 w2Var, v2 v2Var, Context context) {
        this.f263232a = h0Var;
        this.f263233b = w2Var;
        this.f263234c = v2Var;
        this.f263235d = context;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public final void a(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar) {
        ah0.v.V(new b(this.f263232a, oVar, i16, i17, this.f263233b, this.f263234c, this.f263235d));
    }
}
