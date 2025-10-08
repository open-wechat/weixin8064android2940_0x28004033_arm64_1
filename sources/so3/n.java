package so3;

import androidx.lifecycle.c1;
import com.tencent.mm.sdk.storage.mvvm.MvvmStorage;
import oh5.f0;
import rg0.j1;

/* loaded from: classes4.dex */
public final class n extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ int f357743d;

    /* renamed from: e */
    public final /* synthetic */ String f357744e;

    /* renamed from: f */
    public final /* synthetic */ qo3.q f357745f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(int i16, String str, qo3.q qVar) {
        super(0);
        this.f357743d = i16;
        this.f357744e = str;
        this.f357745f = qVar;
    }

    @Override // di5.a
    public Object invoke() {
        c1 c1VarA;
        synchronized (ug0.k.f372755i) {
            j1.b().c();
            if (!ug0.k.class.isAssignableFrom(to3.a.class)) {
                throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
            }
            c1VarA = new androidx.lifecycle.j1(j1.b().f345549g, new ug0.h()).a(to3.a.class);
        }
        to3.d dVar = (to3.d) ((to3.a) c1VarA).C3(to3.d.class);
        String id6 = this.f357743d + '_' + this.f357744e;
        kotlin.jvm.internal.o.g(id6, "id");
        to3.b bVarL3 = dVar.L3(id6);
        int iF3 = bVarL3 != null ? MvvmStorage.F3(dVar, bVarL3, false, false, 6, null) : 0;
        qo3.q qVar = this.f357745f;
        if (qVar != null) {
            qVar.a(4, iF3 > 0, null, null);
        }
        return f0.f319900a;
    }
}
