package e23;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.model.h1;
import wq4.dd3;
import wq4.ed3;

/* loaded from: classes2.dex */
public class a extends h1 {

    /* renamed from: q, reason: collision with root package name */
    public final String f218028q;

    public a(String str, boolean z16, String str2) {
        dd3 dd3Var = new dd3();
        l lVar = new l();
        lVar.f66574a = dd3Var;
        lVar.f66575b = new ed3();
        lVar.f66577d = 3634;
        lVar.f66576c = "/cgi-bin/micromsg-bin/getredpacketstory";
        lVar.f66588o = 1;
        dd3Var.f397283d = str;
        dd3Var.f397284e = str2;
        if (!z16) {
            lVar.f66582i = 5000;
        }
        o oVarA = lVar.a();
        oVarA.setIsUserCmd(z16);
        k(oVarA);
        this.f218028q = str;
        m2.j("MicroMsg.CgiRedPacketStoryInfo", "packet id: %s", str);
    }
}
