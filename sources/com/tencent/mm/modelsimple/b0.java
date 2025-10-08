package com.tencent.mm.modelsimple;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;

/* loaded from: classes9.dex */
public class b0 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public com.tencent.mm.modelbase.u0 f67147d;

    /* renamed from: e */
    public com.tencent.mm.modelbase.o f67148e;

    /* renamed from: f */
    public final List f67149f;

    /* renamed from: g */
    public final int f67150g;

    /* renamed from: h */
    public final String f67151h;

    public b0(int i16, List list, String str) {
        this.f67150g = i16;
        this.f67149f = list;
        this.f67151h = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:307:0x0393  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x03cc  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x03f5  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x01f3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:370:0x0413 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:372:? A[SYNTHETIC] */
    @Override // com.tencent.mm.modelbase.n1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int doScene(com.tencent.mm.network.s r33, com.tencent.mm.modelbase.u0 r34) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1157
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.modelsimple.b0.doScene(com.tencent.mm.network.s, com.tencent.mm.modelbase.u0):int");
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 837;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneCheckSysShare", "errType %d, errCode %d, errMsg", Integer.valueOf(i17), Integer.valueOf(i18), str);
        this.f67147d.onSceneEnd(i17, i18, str, this);
    }
}
