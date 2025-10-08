package j52;

import com.tencent.mm.sdk.platformtools.x8;
import kotlin.Result;
import kotlin.ResultKt;
import wq4.ir2;
import wq4.kr2;

/* loaded from: classes.dex */
public final class w2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ lf0.g f277284d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w2(lf0.g gVar) {
        super(1);
        this.f277284d = gVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ir2 ir2Var;
        com.tencent.mm.protobuf.g gVar;
        com.tencent.mm.plugin.finder.extension.reddot.a it = (com.tencent.mm.plugin.finder.extension.reddot.a) obj;
        kotlin.jvm.internal.o.g(it, "it");
        if (it.f99557a) {
            kr2 kr2Var = it.f99558b;
            if (kr2Var != null && kr2Var.f403379n == 9) {
                byte[] bArrG = (kr2Var == null || (gVar = kr2Var.f403380o) == null) ? null : gVar.g();
                if (bArrG != null) {
                    ir2Var = new ir2();
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        Result.m311constructorimpl(ir2Var.parseFrom(bArrG));
                    } catch (Throwable th6) {
                        Result.Companion companion2 = Result.INSTANCE;
                        Result.m311constructorimpl(ResultKt.createFailure(th6));
                    }
                } else {
                    ir2Var = new ir2();
                }
                String strQ0 = x8.q0(ir2Var.getLong(0));
                if (strQ0 == null) {
                    strQ0 = "";
                }
                lf0.g gVar2 = this.f277284d;
                gVar2.h("objectId", strQ0);
                String string = ir2Var.getString(1);
                gVar2.h("exportId", string != null ? string : "");
            }
        }
        return oh5.f0.f319900a;
    }
}
