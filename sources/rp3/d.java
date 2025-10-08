package rp3;

import bv4.n0;
import com.tencent.mm.ui.MMActivity;
import ds2.a0;
import ds2.b0;
import oh5.f0;

/* loaded from: classes3.dex */
public final class d extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f347695d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f347696e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(y yVar, String str) {
        super(1);
        this.f347695d = yVar;
        this.f347696e = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String imgPath = (String) obj;
        kotlin.jvm.internal.o.g(imgPath, "imgPath");
        String str = this.f347696e;
        y yVar = this.f347695d;
        c cVar = new c(str, yVar, imgPath);
        ((b0) n0.c(b0.class)).getClass();
        ey4.a aVar = new ey4.a();
        aVar.s(imgPath);
        a0 a0Var = (a0) n0.c(a0.class);
        MMActivity mMActivity = yVar.f347718a;
        ds2.t tVar = new ds2.t();
        tVar.f215825a = cVar;
        tVar.f215829e.f215830a = 8;
        ((b45.b0) a0Var).aa(mMActivity, aVar, str, tVar);
        return f0.f319900a;
    }
}
