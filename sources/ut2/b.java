package ut2;

import com.tencent.mm.modelbase.h3;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.protobuf.f;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import rg0.j1;
import vv2.r;
import vv2.t2;

/* loaded from: classes2.dex */
public final class b implements h3 {

    /* renamed from: d, reason: collision with root package name */
    public static final b f375633d = new b();

    @Override // com.tencent.mm.modelbase.h3
    public final int callback(int i16, int i17, String str, o oVar, n1 n1Var) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        f fVar;
        vv2.o oVar2;
        r rVar;
        vv2.o oVar3;
        r rVar2;
        if (i16 == 0 && i17 == 0 && (fVar = oVar.f66621b.f66604a) != null) {
            kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.plugin.game.protobuf.GetUserGameCenterAccountInfoResponse");
            t2 t2Var = (t2) fVar;
            vv2.b bVar = t2Var.f386783d;
            long j16 = (bVar == null || (oVar3 = bVar.f386280d) == null || (rVar2 = oVar3.f386644d) == null) ? -1L : rVar2.f386709f;
            c.f375635b = t2Var.f386784e;
            int i18 = (bVar == null || (oVar2 = bVar.f386280d) == null || (rVar = oVar2.f386644d) == null) ? 0 : rVar.f386708e;
            m2.j("GameAccountManager", "gamelog.account, manage , handleCgiAccountState state = " + i18, null);
            if (i18 == 0) {
                if (j16 != -1) {
                    r2 r2VarD = j1.u().d();
                    y2 y2Var = y2.GAME_ACCOUNT_APPLY_DEL_TIME_LONG_SYNC;
                    long jT = r2VarD.t(y2Var, -1L);
                    if (jT != -1) {
                        if (j16 >= jT) {
                            c.b();
                        } else {
                            j1.u().d().x(y2Var, -1L);
                        }
                    }
                } else {
                    r2 r2VarD2 = j1.u().d();
                    y2 y2Var2 = y2.GAME_ACCOUNT_APPLY_DEL_TIME_LONG_SYNC;
                    if (r2VarD2.t(y2Var2, -1L) != -1) {
                        j1.u().d().x(y2Var2, -1L);
                    }
                }
                c.f375634a = 0;
            } else if (i18 == 1) {
                c.f375634a = 1;
                r2 r2VarD3 = j1.u().d();
                y2 y2Var3 = y2.GAME_ACCOUNT_APPLY_DEL_TIME_LONG_SYNC;
                if (r2VarD3.t(y2Var3, -1L) == -1) {
                    j1.u().d().x(y2Var3, Long.valueOf(System.currentTimeMillis() / 1000));
                    c.a();
                }
            } else if (i18 == 2 || i18 == 3) {
                c.b();
                c.f375634a = 3;
            } else {
                m2.e("GameAccountManager", "gamelog.account, manage , handleCgiAccountState state = " + i18, null);
            }
        } else {
            m2.e("GameAccountManager", "gamelog.cgi getusergamecenteraccountinfo CGI return, errType = " + i16 + ", errCode = " + str, null);
        }
        return 0;
    }
}
