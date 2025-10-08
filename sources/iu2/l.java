package iu2;

import com.tencent.mm.app.f5;
import com.tencent.mm.app.q2;
import com.tencent.mm.sdk.platformtools.m2;
import rg0.j1;

/* loaded from: classes9.dex */
public class l extends q2 implements f5 {
    @Override // com.tencent.mm.app.r2
    public void onAppBackground(String str) {
        m2.j("GameChatroomProcListener", "appForegroundListener, onAppBackground(%s)", str);
        bu2.n.f18077c = null;
        if (j1.a() && j1.b().f345558p) {
            j1.b();
            rg0.m.s();
        }
    }

    @Override // com.tencent.mm.app.r2
    public void onAppForeground(String str) {
        m2.j("GameChatroomProcListener", "appForegroundListener, onAppForeground(%s)", str);
        bu2.n.f18077c = str;
        if (j1.a() && j1.b().f345558p) {
            j1.b();
            rg0.m.s();
        }
    }
}
