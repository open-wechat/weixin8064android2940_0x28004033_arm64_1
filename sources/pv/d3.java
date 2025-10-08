package pv;

import com.tencent.mm.vfs.w6;

/* loaded from: classes7.dex */
public final class d3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ f3 f330856d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d3(f3 f3Var) {
        super(0);
        this.f330856d = f3Var;
    }

    @Override // di5.a
    public Object invoke() {
        String strI = w6.i(py2.a.c(), false);
        kotlin.jvm.internal.o.d(strI);
        this.f330856d.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FlutterBizSharePlugin", "imgCacheDirectory=".concat(strI), null);
        return strI;
    }
}
