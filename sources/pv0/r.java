package pv0;

import ah0.v;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import rg0.j1;
import wq4.nh5;
import wq4.og6;
import wq4.pg6;

/* loaded from: classes.dex */
public final class r {

    /* renamed from: a */
    public final String f331089a;

    /* renamed from: b */
    public final LinkedList f331090b;

    /* renamed from: c */
    public final int f331091c;

    /* renamed from: d */
    public final String f331092d;

    public r(String str, LinkedList imgPathList) {
        kotlin.jvm.internal.o.g(imgPathList, "imgPathList");
        this.f331089a = str;
        LinkedList linkedList = new LinkedList();
        this.f331090b = linkedList;
        this.f331092d = j1.b().h() + "" + System.currentTimeMillis();
        linkedList.clear();
        linkedList.addAll(imgPathList);
        this.f331091c = linkedList.size();
    }

    public final int a(di5.l callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        m2.j("MicroMsg.UploadCardImgCgi", "start upload cgi", null);
        og6 og6Var = new og6();
        og6Var.set(6, this.f331089a);
        og6Var.set(2, 0);
        og6Var.set(3, 0);
        nh5 nh5Var = new nh5();
        nh5Var.d(new byte[0]);
        og6Var.set(5, nh5Var);
        og6Var.set(4, 0);
        og6Var.set(1, this.f331092d);
        og6Var.set(7, Integer.valueOf(this.f331091c));
        og6Var.set(8, this.f331090b);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 575;
        lVar.f66576c = "/cgi-bin/micromsg-bin/uploadcardimg";
        lVar.f66574a = og6Var;
        lVar.f66575b = new pg6();
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        com.tencent.mm.modelbase.i iVar = new com.tencent.mm.modelbase.i();
        iVar.k(oVarA);
        ma5.g gVarJ = iVar.j();
        if (gVarJ != null) {
            v.S(gVarJ, new q(this, callback));
        }
        return 0;
    }
}
