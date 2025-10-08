package fz4;

import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.storage.b4;
import com.tencent.mm.ui.chatting.component.q6;
import r53.i3;
import rg0.j1;

/* loaded from: classes7.dex */
public class h implements n {

    /* renamed from: a */
    public final String f234427a;

    /* renamed from: b */
    public final int f234428b;

    /* renamed from: c */
    public final int f234429c;

    /* renamed from: d */
    public long f234430d;

    /* renamed from: e */
    public final q6 f234431e;

    public h(String str, int i16, int i17, hy4.m mVar, q6 q6Var) {
        this.f234427a = str;
        this.f234428b = i16;
        this.f234429c = i17;
        this.f234431e = q6Var;
    }

    @Override // fz4.n
    public int a() {
        return this.f234429c;
    }

    @Override // fz4.n
    public void b(hy4.n nVar) {
        this.f234430d = ((b4) ((u1) ((i3) j1.s(i3.class))).ma()).e0(this.f234427a);
        nVar.next();
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x017a  */
    @Override // fz4.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(java.util.List r24, fz4.m r25) {
        /*
            Method dump skipped, instructions count: 408
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fz4.h.c(java.util.List, fz4.m):void");
    }

    @Override // fz4.n
    public void close() {
    }

    @Override // fz4.n
    public long d() {
        return this.f234430d;
    }
}
