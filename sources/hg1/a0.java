package hg1;

import com.tencent.mm.jniinterface.AesEcb;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.pointers.PByteArray;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentHashMap;
import wq4.hc;

/* loaded from: classes14.dex */
public class a0 extends i {
    public static final /* synthetic */ int A = 0;

    /* renamed from: u */
    public final qg1.a0 f261310u;

    /* renamed from: v */
    public final qg1.b0 f261311v;

    /* renamed from: w */
    public final u0 f261312w;

    /* renamed from: x */
    public int f261313x;

    /* renamed from: y */
    public final PByteArray f261314y;

    /* renamed from: z */
    public final d0 f261315z;

    public a0(final e0 e0Var, String str, d0 d0Var, byte[] bArr, byte[] bArr2, int i16, b0 b0Var) throws Throwable {
        qg1.a0 a0Var = new qg1.a0();
        this.f261310u = a0Var;
        this.f261311v = new qg1.b0();
        this.f261313x = 0;
        this.f261314y = new PByteArray();
        this.f261315z = null;
        a0Var.f336710d = str;
        a0Var.f336711e = 2;
        this.f261312w = new u0() { // from class: hg1.a0$$a
            @Override // com.tencent.mm.modelbase.u0
            public final void onSceneEnd(int i17, int i18, String str2, n1 n1Var) {
                a0 a0Var2 = this.f261316d;
                a0Var2.getClass();
                a0 a0Var3 = (a0) n1Var;
                HashSet hashSet = a0Var3.f261315z.f261341a;
                boolean zContains = hashSet.contains(a0Var3);
                qg1.a0 a0Var4 = a0Var3.f261310u;
                if (!zContains && a0Var4.f336711e == 2) {
                    m2.e("MicroMsg.BackupDataPushScene.BackFileOp", "checkSceneAllFinish Error!! media scene not in sceneHashSet", null);
                }
                hashSet.remove(a0Var3);
                boolean zIsEmpty = hashSet.isEmpty();
                String str3 = a0Var4.f336710d;
                byte[] bArr3 = a0Var3.f261314y.value;
                ((ag1.d0) e0Var).a(zIsEmpty, str3, bArr3 == null ? 0 : bArr3.length, a0Var2.f261313x);
            }
        };
        this.f261315z = d0Var;
        d0Var.f261341a.add(this);
        if (bArr2 == null) {
            m2.s("MicroMsg.BackupDataPushScene", "BackupDataPushScene media backFileOp buff is null", null);
            a0Var.f336716m = null;
            return;
        }
        int i17 = d0Var.f261343c;
        a0Var.f336712f = i17;
        a0Var.f336713g = i16;
        int length = i16 + bArr2.length;
        a0Var.f336714h = length;
        a0Var.f336716m = g0(bArr2, length == i17, bArr);
        h0();
    }

    @Override // hg1.i
    public boolean P() {
        qg1.a0 a0Var = this.f261310u;
        m2.j("MicroMsg.BackupDataPushScene", "BackupDataPushScene type:%d, msgid:%s, size:%d, scope:[%d,%d]", Integer.valueOf(a0Var.f336711e), a0Var.f336710d, Integer.valueOf(a0Var.f336712f), Integer.valueOf(a0Var.f336713g), Integer.valueOf(a0Var.f336714h));
        byte[] bArr = this.f261314y.value;
        int i16 = this.f261313x;
        e eVar = i.f261354m;
        boolean z16 = eVar != null && eVar.b(i16, bArr, 6) == 0;
        if (!z16) {
            this.f261312w.onSceneEnd(1, -2, "doScene failed", this);
        }
        return z16;
    }

    @Override // hg1.i
    public com.tencent.mm.protobuf.f R() {
        return this.f261310u;
    }

    @Override // hg1.i
    public com.tencent.mm.protobuf.f S() {
        return this.f261311v;
    }

    @Override // hg1.i
    public void U(int i16) {
        this.f261312w.onSceneEnd(0, this.f261311v.f336724h, "", this);
    }

    public com.tencent.mm.protobuf.g g0(byte[] bArr, boolean z16, byte[] bArr2) {
        boolean z17 = x8.f182599a;
        if ((bArr2 == null ? -1 : bArr2.length) > 0) {
            if ((bArr != null ? bArr.length : -1) > 0) {
                return new com.tencent.mm.protobuf.g(AesEcb.aesCryptEcb(bArr, bArr2, true, z16));
            }
        }
        return new com.tencent.mm.protobuf.g(bArr, 0, bArr.length);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 6;
    }

    public final void h0() throws Throwable {
        int i16 = i.f261360s;
        i.f261360s = i16 + 1;
        this.f261313x = i16;
        try {
            dg1.f.a(this.f261310u.toByteArray(), this.f261313x, (short) 6, this.f261314y, i.f261355n);
            int i17 = this.f261313x;
            PByteArray pByteArray = this.f261314y;
            PByteArray pByteArray2 = new PByteArray();
            this.f261363e = pByteArray2;
            pByteArray2.value = pByteArray.value;
            ConcurrentHashMap concurrentHashMap = i.f261351g;
            synchronized (concurrentHashMap) {
                concurrentHashMap.put(Integer.valueOf(i17), this);
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.BackupDataPushScene", e16, "PacketBackupDataPush to buf fail:%s", e16.toString());
        }
    }

    public a0(final e0 e0Var, String str, LinkedList linkedList, byte[] bArr, b0 b0Var) throws Throwable {
        qg1.a0 a0Var = new qg1.a0();
        this.f261310u = a0Var;
        this.f261311v = new qg1.b0();
        this.f261313x = 0;
        this.f261314y = new PByteArray();
        byte[] byteArray = null;
        this.f261315z = null;
        boolean z16 = x8.f182599a;
        System.currentTimeMillis();
        a0Var.f336710d = str;
        a0Var.f336711e = 1;
        this.f261312w = new u0() { // from class: hg1.a0$$b
            @Override // com.tencent.mm.modelbase.u0
            public final void onSceneEnd(int i16, int i17, String str2, n1 n1Var) {
                a0 a0Var2 = this.f261318d;
                a0Var2.getClass();
                a0 a0Var3 = (a0) n1Var;
                String str3 = a0Var3.f261310u.f336710d;
                byte[] bArr2 = a0Var3.f261314y.value;
                ((ag1.d0) e0Var).a(true, str3, bArr2 == null ? 0 : bArr2.length, a0Var2.f261313x);
            }
        };
        try {
            hc hcVar = new hc();
            hcVar.f400722e = linkedList;
            hcVar.f400721d = linkedList.size();
            byteArray = hcVar.toByteArray();
        } catch (Exception e16) {
            Object[] objArr = new Object[2];
            objArr[0] = Integer.valueOf(linkedList == null ? -1 : linkedList.size());
            objArr[1] = e16.getMessage();
            m2.e("MicroMsg.BackupDataPushScene", "BackupDataPushScene text, BakChatMsgList to buf error, list size[%d], errMsg:%s", objArr);
        }
        byteArray = byteArray == null ? new byte[0] : byteArray;
        qg1.a0 a0Var2 = this.f261310u;
        a0Var2.f336713g = 0;
        a0Var2.f336714h = byteArray.length;
        a0Var2.f336712f = byteArray.length;
        a0Var2.f336716m = g0(byteArray, true, bArr);
        h0();
        int length = this.f261310u.f336716m.f181696a.length;
        System.currentTimeMillis();
        linkedList.size();
    }
}
