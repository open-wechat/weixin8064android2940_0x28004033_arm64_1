package pi3;

import android.os.Bundle;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class z2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f327718d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e3 f327719e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z2(ArrayList arrayList, e3 e3Var, Continuation continuation) {
        super(2, continuation);
        this.f327718d = arrayList;
        this.f327719e = e3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new z2(this.f327718d, this.f327719e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        z2 z2Var = (z2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        z2Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        for (qe0.j jVar : this.f327718d) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveEditPhotoUndoPlugin", "collect event >> " + jVar.f335891a, null);
            e3 e3Var = this.f327719e;
            Bundle bundle = jVar.f335892b;
            int i16 = jVar.f335891a;
            if (i16 == 1) {
                e3Var.z(e3Var.D(), bundle.getBoolean("BUNDLE_KEY_BOOLEAN_1"));
            } else if (i16 == 2) {
                e3Var.z(e3Var.B(), bundle.getBoolean("BUNDLE_KEY_BOOLEAN_1"));
            }
        }
        return oh5.f0.f319900a;
    }
}
