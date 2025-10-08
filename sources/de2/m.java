package de2;

import com.tencent.mm.plugin.finder.live.plugin.aa0;
import com.tencent.mm.plugin.finder.live.plugin.ah;
import com.tencent.mm.plugin.finder.live.plugin.eh;
import com.tencent.mm.plugin.finder.live.plugin.za0;
import wq4.tx3;

/* loaded from: classes3.dex */
public final class m extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k4 f210469d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(k4 k4Var) {
        super(2);
        this.f210469d = k4Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        tx3 tx3Var = (tx3) obj;
        tx3 tx3Var2 = (tx3) obj2;
        k4 k4Var = this.f210469d;
        za0 za0Var = k4Var.f210438j;
        if (za0Var != null) {
            ah0.v.V(new aa0(za0Var, tx3Var));
        }
        eh ehVar = k4Var.f210426b0;
        if (ehVar != null) {
            ah0.v.V(new ah(ehVar, tx3Var2));
        }
        return oh5.f0.f319900a;
    }
}
