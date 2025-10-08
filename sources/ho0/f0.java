package ho0;

import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.b3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import java.io.OutputStream;
import java.util.LinkedList;
import kotlin.Result;
import kotlin.ResultKt;
import wq4.n34;
import wq4.o34;

/* loaded from: classes6.dex */
public final class f0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o34 f263527d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(o34 o34Var) {
        super(1);
        this.f263527d = o34Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        n34 n34Var;
        LinkedList linkedList;
        do0.h uniqueHexKey = (do0.h) obj;
        kotlin.jvm.internal.o.g(uniqueHexKey, "uniqueHexKey");
        oh5.g gVar = do0.m.f215149a;
        oh5.f0 f0Var = oh5.f0.f319900a;
        o34 o34Var = this.f263527d;
        if (o34Var != null) {
            LinkedList linkedList2 = o34Var.f406225e;
            if (!((linkedList2 == null || (n34Var = (n34) ph5.n0.Y(linkedList2, 0)) == null || (linkedList = n34Var.f405348f) == null || !linkedList.isEmpty()) ? false : true)) {
                if (!do0.m.a().m()) {
                    do0.m.a().H();
                }
                r6 r6Var = uniqueHexKey.f215135a;
                if (!r6Var.m()) {
                    r6Var.H();
                }
                String strK = e8.k(uniqueHexKey.f215136b, false, true);
                z7 z7Var = r6Var.f199852d;
                if (strK != null && !strK.isEmpty()) {
                    String str = z7Var.f199965f;
                    z7Var = new z7(z7Var.f199963d, z7Var.f199964e, str + '/' + strK, z7Var.f199966g, z7Var.f199967h);
                }
                b3 b3Var = a3.f199467a;
                oh5.f0 f0Var2 = null;
                z2 z2VarO = b3Var.o(z7Var, null);
                if (!(!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b))) {
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        byte[] bArrC = ah0.v.C(o34Var);
                        if (bArrC != null) {
                            OutputStream outputStreamJ = w6.J(z7Var, b3Var.o(z7Var, z2VarO), false);
                            try {
                                outputStreamJ.write(bArrC);
                                ai5.b.a(outputStreamJ, null);
                                f0Var2 = f0Var;
                            } finally {
                            }
                        }
                        Result.m311constructorimpl(f0Var2);
                    } catch (Throwable th6) {
                        Result.Companion companion2 = Result.INSTANCE;
                        Result.m311constructorimpl(ResultKt.createFailure(th6));
                    }
                }
            }
        }
        return f0Var;
    }
}
