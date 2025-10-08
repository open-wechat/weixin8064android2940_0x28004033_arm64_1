package py;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.sdk.platformtools.m2;
import gf5.x5;
import jy.c;
import kotlin.jvm.internal.o;
import pp2.f5;
import y42.l0;
import y42.t2;

/* loaded from: classes7.dex */
public final class b extends ny.a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(String name) {
        super(name);
        o.g(name, "name");
    }

    @Override // jy.b
    public void b(np.a context, x5 jumpInfo, c callback) {
        o.g(context, "context");
        o.g(jumpInfo, "jumpInfo");
        o.g(callback, "callback");
        try {
            if (jumpInfo.e().b().f181696a.length == 0) {
                m2.e("ECS_O.NativeHandler.FinderJump", "handle jump finder error: params == null", null);
                return;
            }
            FinderJumpInfo finderJumpInfo = new FinderJumpInfo();
            finderJumpInfo.parseFrom(jumpInfo.e().b().f181696a);
            ((f5) n0.c(f5.class)).getClass();
            Context context2 = context.f313045a;
            o.g(context2, "context");
            t2 t2Var = t2.f429717a;
            l0 l0Var = new l0(finderJumpInfo);
            l0Var.f429624n = 0;
            t2.g(t2Var, context2, l0Var, 0, null, 8, null);
        } catch (Exception e16) {
            m2.e("ECS_O.NativeHandler.FinderJump", "handle jump CommonProfile error:" + e16, null);
        }
    }
}
