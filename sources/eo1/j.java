package eo1;

import bv4.n0;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelimage.e0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.gallery.w1;
import d30.a0;
import ln.o;

/* loaded from: classes3.dex */
public class j implements a0 {

    /* renamed from: d */
    public final /* synthetic */ k f222472d;

    public j(k kVar) {
        this.f222472d = kVar;
    }

    @Override // d30.a0
    public void f(long j16, long j17, String str, int i16, int i17, Object obj, int i18, int i19, String str2, n1 n1Var) {
        m2.j("MicroMsg.MsgFileWorker_Image", "[onImgTaskEnd] imgLocalId:%s msgLocalId:%s err[%s:%s:%s]", Long.valueOf(j16), Long.valueOf(j17), Integer.valueOf(i18), Integer.valueOf(i19), str2);
        o oVar = (o) n0.c(o.class);
        k kVar = this.f222472d;
        i8 i8Var = kVar.f222473m;
        ((fx4.g) oVar).getClass();
        e0 e0VarV = w1.v(i8Var);
        o oVar2 = (o) n0.c(o.class);
        i8 i8Var2 = kVar.f222473m;
        ((fx4.g) oVar2).getClass();
        String strX = w1.x(i8Var2, e0VarV, false);
        m2.j("MicroMsg.MsgFileWorker_Image", "imgPath:%s", strX);
        if (x8.K0(strX)) {
            kVar.a();
        } else {
            kVar.k(strX);
        }
    }

    @Override // d30.a0
    public void p(long j16, long j17, String str, int i16, int i17, Object obj) {
        this.f222472d.a();
    }

    @Override // d30.a0
    public void q(long j16, long j17, String str, int i16, int i17, Object obj, int i18, int i19, n1 n1Var) {
        this.f222472d.b(i18, i19);
    }
}
