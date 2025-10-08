package km;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.t33;
import wq4.u33;

/* loaded from: classes7.dex */
public class s extends n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f291424d;

    /* renamed from: e, reason: collision with root package name */
    public u0 f291425e;

    /* renamed from: f, reason: collision with root package name */
    public String f291426f;

    /* renamed from: g, reason: collision with root package name */
    public String f291427g;

    /* renamed from: h, reason: collision with root package name */
    public int f291428h;

    /* renamed from: i, reason: collision with root package name */
    public String f291429i;

    /* renamed from: m, reason: collision with root package name */
    public int f291430m;

    /* renamed from: n, reason: collision with root package name */
    public final String f291431n;

    public s(String str) {
        this.f291431n = "";
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        this.f291431n = str;
        t33 t33Var = new t33();
        t33Var.f410438d = str;
        lVar.f66574a = t33Var;
        lVar.f66575b = new u33();
        lVar.f66576c = "/cgi-bin/micromsg-bin/getchatroominfodetail";
        lVar.f66577d = 223;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        this.f291424d = lVar.a();
        Object[] objArr = new Object[2];
        objArr[0] = str == null ? "" : str;
        objArr[1] = c4.b(true);
        m2.j("MicroMsg.NetSceneGetChatRoomInfoDetail", "chatRoomName:%s stack:%s", objArr);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f291425e = u0Var;
        return dispatch(sVar, this.f291424d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 223;
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x040a  */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    @Override // com.tencent.mm.network.l0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onGYNetEnd(int r24, int r25, int r26, java.lang.String r27, com.tencent.mm.network.v0 r28, byte[] r29) {
        /*
            Method dump skipped, instructions count: 1062
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: km.s.onGYNetEnd(int, int, int, java.lang.String, com.tencent.mm.network.v0, byte[]):void");
    }
}
