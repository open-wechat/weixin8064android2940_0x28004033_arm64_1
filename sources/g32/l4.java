package g32;

import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;
import wq4.nt2;
import wq4.qt2;

/* loaded from: classes.dex */
public final class l4 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.u f235543a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f235544b;

    public l4(di5.u uVar, String str) {
        this.f235543a = uVar;
        this.f235544b = str;
    }

    @Override // a65.a
    public Object call(Object obj) {
        nt2 nt2Var;
        nt2 nt2Var2;
        nt2 nt2Var3;
        nt2 nt2Var4;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int integer = 2;
        int integer2 = 0;
        if (fVar.f66520a == 0 && fVar.f66521b == 0) {
            qt2 qt2Var = (qt2) fVar.f66523d;
            String string = (qt2Var == null || (nt2Var4 = (nt2) qt2Var.getCustom(1)) == null) ? null : nt2Var4.getString(0);
            qt2 qt2Var2 = (qt2) fVar.f66523d;
            if (qt2Var2 != null && (nt2Var3 = (nt2) qt2Var2.getCustom(1)) != null) {
                integer2 = nt2Var3.getInteger(1);
            }
            qt2 qt2Var3 = (qt2) fVar.f66523d;
            if (qt2Var3 != null && (nt2Var2 = (nt2) qt2Var3.getCustom(1)) != null) {
                integer = nt2Var2.getInteger(4);
            }
            qt2 qt2Var4 = (qt2) fVar.f66523d;
            FinderJumpInfo finderJumpInfo = (qt2Var4 == null || (nt2Var = (nt2) qt2Var4.getCustom(1)) == null) ? null : (FinderJumpInfo) nt2Var.getCustom(5);
            if (x8.K0(string) || string == null) {
                this.f235543a.K(Integer.valueOf(n4.f235585d), "", this.f235544b, "", Integer.valueOf(integer2), 2, finderJumpInfo);
            } else {
                di5.u uVar = this.f235543a;
                Map map = n4.f235582a;
                uVar.K(0, "", this.f235544b, string, Integer.valueOf(integer2), Integer.valueOf(integer), finderJumpInfo);
            }
        } else {
            this.f235543a.K(Integer.valueOf(fVar.f66521b), fVar.f66522c, this.f235544b, "", 0, 2, null);
        }
        return oh5.f0.f319900a;
    }
}
