package pa0;

import android.util.ArrayMap;
import gf5.uc0;
import gf5.vc0;

/* loaded from: classes9.dex */
public final class x1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ vc0 f326103d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f326104e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x1(vc0 vc0Var, String str) {
        super(1);
        this.f326103d = vc0Var;
        this.f326104e = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        uc0 it = (uc0) obj;
        kotlin.jvm.internal.o.g(it, "it");
        uc0 uc0Var = new uc0();
        uc0Var.parseFrom(it.getData());
        uc0Var.f244989d = this.f326103d.f245476d;
        Boolean bool = Boolean.TRUE;
        ArrayMap arrayMap = uc0Var.Z1;
        arrayMap.put(1, bool);
        uc0Var.G1 = 1;
        arrayMap.put(808, bool);
        uc0Var.f245023z1 = this.f326104e;
        arrayMap.put(Integer.valueOf(com.tencent.mm.plugin.appbrand.jsapi.share.o0.CTRL_INDEX), bool);
        return uc0Var;
    }
}
