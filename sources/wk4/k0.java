package wk4;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.Map;
import wq4.ni0;
import wq4.oi0;

/* loaded from: classes6.dex */
public class k0 extends n1 implements com.tencent.mm.network.l0 {

    /* renamed from: g, reason: collision with root package name */
    public static final Map f393214g;

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f393215d;

    /* renamed from: e, reason: collision with root package name */
    public final int f393216e;

    /* renamed from: f, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f393217f;

    static {
        HashMap map = new HashMap();
        f393214g = map;
        map.put(14, 1);
        map.put(15, 2);
        map.put(37, 37);
        map.put(38, 38);
        map.put(39, 39);
    }

    public k0(int i16, int i17, String str, int i18) {
        this.f393216e = i16;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        ni0 ni0Var = new ni0();
        oi0 oi0Var = new oi0();
        lVar.f66574a = ni0Var;
        lVar.f66575b = oi0Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/extdevicecontrol";
        lVar.f66577d = c61.w.CTRL_INDEX;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        ni0Var.f405663d = i16;
        ni0Var.f405664e = i17;
        ni0Var.f405665f = str;
        ni0Var.f405666g = i18;
        this.f393217f = lVar.a();
        Object[] objArr = new Object[4];
        objArr[0] = Integer.valueOf(i16);
        objArr[1] = Integer.valueOf(i17);
        objArr[2] = str != null ? Integer.valueOf(str.length()) : "-1";
        objArr[3] = Integer.valueOf(i18);
        m2.j("MicroMsg.NetSceneExtDeviceControl", "NetSceneExtDeviceControl() called with opCode:%s device:%s uuid:%s scene:%s", objArr);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f393215d = u0Var;
        return dispatch(sVar, this.f393217f, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return c61.w.CTRL_INDEX;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        com.tencent.mm.modelbase.u0 u0Var = this.f393215d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
