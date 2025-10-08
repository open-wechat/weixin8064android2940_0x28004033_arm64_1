package y53;

import ah0.v;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.storage.i8;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.h0;
import oh5.f0;

/* loaded from: classes4.dex */
public final class f implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h0 f430070d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i8 f430071e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f430072f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Context f430073g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Intent f430074h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f430075i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ i f430076m;

    public f(h0 h0Var, i8 i8Var, boolean z16, Context context, Intent intent, int i16, i iVar) {
        this.f430070d = h0Var;
        this.f430071e = i8Var;
        this.f430072f = z16;
        this.f430073g = context;
        this.f430074h = intent;
        this.f430075i = i16;
        this.f430076m = iVar;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        zt0.a aVar = (zt0.a) obj;
        if (aVar.f9202a == au0.f.f9194e) {
            v.V(new e(this.f430070d, aVar, this.f430071e, this.f430072f, this.f430073g, this.f430074h, this.f430075i, this.f430076m));
        }
        return f0.f319900a;
    }
}
