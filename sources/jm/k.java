package jm;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.m2;
import km.z;
import rg0.j1;
import wq4.gh5;

/* loaded from: classes7.dex */
public class k implements u0 {
    public k() {
        j1.d().a(3618, this);
        j1.d().a(3854, this);
    }

    public void a(String str, int i16, gh5 gh5Var) {
        j1.d().g(new z(str, i16, gh5Var));
    }

    public void finalize() throws Throwable {
        j1.d().s(3618, this);
        j1.d().s(3854, this);
        super.finalize();
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        m2.j("MicroMsg.roomTodo.RoomTodoMsg", "onSceneEnd errType = %d, errCode = %d, errMsg = %s, scenetype:%s", Integer.valueOf(i16), Integer.valueOf(i17), str, Integer.valueOf(n1Var.getType()));
    }
}
