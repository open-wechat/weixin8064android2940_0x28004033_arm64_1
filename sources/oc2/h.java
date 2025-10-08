package oc2;

import ah0.v;
import com.tencent.mm.sdk.platformtools.m2;
import gf5.fz;
import gf5.kb0;
import kotlin.jvm.internal.q;
import oh5.f0;
import wq4.su1;

/* loaded from: classes3.dex */
public final class h extends q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kb0 f317849d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k f317850e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ su1 f317851f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(kb0 kb0Var, k kVar, su1 su1Var) {
        super(3);
        this.f317849d = kb0Var;
        this.f317850e = kVar;
        this.f317851f = su1Var;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        fz fzVar = (fz) obj3;
        k kVar = this.f317850e;
        if (zBooleanValue) {
            kb0 kb0Var = this.f317849d;
            kb0Var.j(fzVar);
            v.V(new g(kb0Var, kVar, this.f317851f));
        } else {
            m2.e(kVar.f317857m, "cannot get ting item for " + kVar.f317855h + ", failed to open Ting Activity", null);
        }
        return f0.f319900a;
    }
}
