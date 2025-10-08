package nc2;

import androidx.lifecycle.j0;
import di5.l;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes.dex */
public final class a extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f309881d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.f f309882e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l f309883f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(f fVar, com.tencent.mm.modelbase.f fVar2, l lVar) {
        super(0);
        this.f309881d = fVar;
        this.f309882e = fVar2;
        this.f309883f = lVar;
    }

    @Override // di5.a
    public Object invoke() {
        j0 j0Var = this.f309881d.f309896c;
        com.tencent.mm.modelbase.f fVar = this.f309882e;
        j0Var.postValue(new g(fVar.f66521b, 2, null, null, null, fVar.f66522c, 16, null));
        l lVar = this.f309883f;
        if (lVar != null) {
            lVar.invoke(-1L);
        }
        return f0.f319900a;
    }
}
