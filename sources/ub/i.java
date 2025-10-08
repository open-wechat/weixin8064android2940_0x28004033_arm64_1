package ub;

import com.tencent.thumbplayer.api.TPOptionalID;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import tb.v;

/* loaded from: classes11.dex */
public class i {

    /* renamed from: a, reason: collision with root package name */
    public final vb.a f371722a;

    /* renamed from: b, reason: collision with root package name */
    public int f371723b;

    /* renamed from: c, reason: collision with root package name */
    public m f371724c;

    /* renamed from: d, reason: collision with root package name */
    public final wb.q f371725d = new wb.q();

    /* renamed from: e, reason: collision with root package name */
    public final wb.q f371726e = new wb.q();

    public i(vb.a aVar) {
        this.f371722a = aVar;
    }

    public final int a(l lVar) {
        this.f371724c.a(new k(lVar, h(), 0, null));
        return this.f371723b;
    }

    public final void b() {
        vb.a aVar = this.f371722a;
        ((vb.b) aVar).d();
        long jH = h();
        ((vb.b) aVar).d();
        this.f371726e.w(jH, (String) this.f371725d.o(h()));
    }

    public final void c(long j16) {
        long j17;
        int iA;
        long j18;
        int i16;
        int iD;
        int i17;
        long j19;
        int i18;
        long j26 = j16;
        while (j26 > 0) {
            int i19 = i();
            long jA = j26 - 1;
            if (i19 == 144) {
                j17 = jA;
                iA = a(l.UNREACHABLE);
            } else {
                if (i19 == 195) {
                    System.err.println("+--- PRIMITIVE ARRAY NODATA DUMP");
                    d();
                    throw new IllegalArgumentException("Don't know how to load a nodata array");
                }
                wb.q qVar = this.f371725d;
                vb.a aVar = this.f371722a;
                if (i19 == 254) {
                    j17 = jA;
                    this.f371724c.j(((vb.b) aVar).d(), (String) qVar.o(h()));
                    i16 = this.f371723b;
                } else if (i19 != 255) {
                    switch (i19) {
                        case 1:
                            jA -= a(l.NATIVE_STATIC);
                            h();
                            iD = this.f371723b;
                            j26 = jA - iD;
                        case 2:
                            long jH = h();
                            vb.b bVar = (vb.b) aVar;
                            int iD2 = bVar.d();
                            this.f371724c.a(new k(l.NATIVE_LOCAL, jH, iD2, this.f371724c.f(this.f371724c.g(iD2).f371762b, bVar.d())));
                            i17 = this.f371723b;
                            i16 = i17 + 4;
                            j17 = jA;
                            break;
                        case 3:
                            long jH2 = h();
                            vb.b bVar2 = (vb.b) aVar;
                            int iD3 = bVar2.d();
                            this.f371724c.a(new k(l.JAVA_LOCAL, jH2, iD3, this.f371724c.f(this.f371724c.g(iD3).f371762b, bVar2.d())));
                            i17 = this.f371723b;
                            i16 = i17 + 4;
                            j17 = jA;
                            break;
                        case 4:
                            long jH3 = h();
                            int iD4 = ((vb.b) aVar).d();
                            this.f371724c.a(new k(l.NATIVE_STACK, jH3, iD4, this.f371724c.e(this.f371724c.g(iD4).f371762b)));
                            i16 = this.f371723b;
                            j17 = jA;
                            break;
                        case 5:
                            iA = a(l.SYSTEM_CLASS);
                            j17 = jA;
                            break;
                        case 6:
                            long jH4 = h();
                            int iD5 = ((vb.b) aVar).d();
                            this.f371724c.a(new k(l.THREAD_BLOCK, jH4, iD5, this.f371724c.e(this.f371724c.g(iD5).f371762b)));
                            i16 = this.f371723b;
                            j17 = jA;
                            break;
                        case 7:
                            iA = a(l.BUSY_MONITOR);
                            j17 = jA;
                            break;
                        case 8:
                            vb.b bVar3 = (vb.b) aVar;
                            this.f371724c.f371752c.f371717e.s(bVar3.d(), new p(h(), bVar3.d()));
                            i17 = this.f371723b;
                            i16 = i17 + 4;
                            j17 = jA;
                            break;
                        default:
                            switch (i19) {
                                case 32:
                                    long jH5 = h();
                                    vb.b bVar4 = (vb.b) aVar;
                                    o oVarE = this.f371724c.e(bVar4.d());
                                    long jH6 = h();
                                    h();
                                    h();
                                    h();
                                    h();
                                    h();
                                    int iD6 = bVar4.d();
                                    int i26 = (this.f371723b * 7) + 4 + 4;
                                    int iJ = j();
                                    int i27 = i26 + 2;
                                    int i28 = 0;
                                    while (i28 < iJ) {
                                        j();
                                        int i29 = this.f371724c.f371754e[q.a(i()).f371768d];
                                        k(i29);
                                        i27 += i29 + 1 + 2;
                                        i28++;
                                        iD6 = iD6;
                                    }
                                    int i36 = iD6;
                                    j17 = jA;
                                    e eVar = new e(jH5, oVarE, (String) this.f371726e.o(jH5), bVar4.f380739d);
                                    eVar.f371704m = jH6;
                                    int iJ2 = j();
                                    int i37 = i27 + 2;
                                    f[] fVarArr = new f[iJ2];
                                    for (int i38 = 0; i38 < iJ2; i38++) {
                                        String str = (String) qVar.o(h());
                                        q qVarA = q.a(bVar4.c());
                                        fVarArr[i38] = new f(qVarA, str);
                                        k(this.f371724c.f371754e[qVarA.f371768d]);
                                        i37 += this.f371723b + 1 + this.f371724c.f371754e[qVarA.f371768d];
                                    }
                                    eVar.f371706o = fVarArr;
                                    int iJ3 = j();
                                    f[] fVarArr2 = new f[iJ3];
                                    int i39 = i37 + 2;
                                    for (int i46 = 0; i46 < iJ3; i46++) {
                                        fVarArr2[i46] = new f(q.a(i()), (String) qVar.o(h()));
                                        i39 += this.f371723b + 1;
                                    }
                                    eVar.f371705n = fVarArr2;
                                    eVar.f371707p = i36;
                                    m mVar = this.f371724c;
                                    h hVar = mVar.f371752c;
                                    hVar.f371718f.w(jH5, eVar);
                                    tb.a aVar2 = (tb.a) hVar.f371719g;
                                    Map map = aVar2.f362937g;
                                    String str2 = eVar.f371702h;
                                    Collection collection = (Collection) map.get(str2);
                                    if (collection == null) {
                                        ArrayList arrayList = new ArrayList(((v) aVar2).f362943i);
                                        if (!arrayList.add(eVar)) {
                                            throw new AssertionError("New Collection violated the Collection spec");
                                        }
                                        aVar2.f362938h++;
                                        map.put(str2, arrayList);
                                    } else if (collection.add(eVar)) {
                                        aVar2.f362938h++;
                                    }
                                    eVar.f371729f = mVar.f371752c;
                                    j18 = i39;
                                    j26 = j17 - j18;
                                case 33:
                                    j19 = jA;
                                    long jH7 = h();
                                    vb.b bVar5 = (vb.b) aVar;
                                    o oVarE2 = this.f371724c.e(bVar5.d());
                                    long jH8 = h();
                                    int iD7 = bVar5.d();
                                    c cVar = new c(jH7, oVarE2, bVar5.f380739d);
                                    cVar.f371728e = jH8;
                                    m mVar2 = this.f371724c;
                                    mVar2.f371752c.f371720h.w(jH7, cVar);
                                    cVar.f371729f = mVar2.f371752c;
                                    k(iD7);
                                    int i47 = this.f371723b;
                                    i18 = i47 + 4 + i47 + 4 + iD7;
                                    j26 = j19 - i18;
                                case 34:
                                    long jH9 = h();
                                    vb.b bVar6 = (vb.b) aVar;
                                    o oVarE3 = this.f371724c.e(bVar6.d());
                                    int iD8 = bVar6.d();
                                    long jH10 = h();
                                    j19 = jA;
                                    a aVar3 = new a(jH9, oVarE3, q.OBJECT, iD8, bVar6.f380739d);
                                    aVar3.f371728e = jH10;
                                    m mVar3 = this.f371724c;
                                    mVar3.f371752c.f371720h.w(jH9, aVar3);
                                    aVar3.f371729f = mVar3.f371752c;
                                    int i48 = iD8 * this.f371723b;
                                    k(i48);
                                    int i49 = this.f371723b;
                                    i18 = i49 + 4 + 4 + i49 + i48;
                                    j26 = j19 - i18;
                                case 35:
                                    iD = d();
                                    j26 = jA - iD;
                                default:
                                    switch (i19) {
                                        case 137:
                                            iD = a(l.INTERNED_STRING);
                                            break;
                                        case 138:
                                            iD = a(l.FINALIZING);
                                            break;
                                        case 139:
                                            iD = a(l.DEBUGGER);
                                            break;
                                        case 140:
                                            iD = a(l.REFERENCE_CLEANUP);
                                            break;
                                        case 141:
                                            iD = a(l.VM_INTERNAL);
                                            break;
                                        case TPOptionalID.OPTION_ID_BEFORE_LONG_SEEK_AV_PTS_ALIGN_MAX_THRESHOLD_MS /* 142 */:
                                            long jH11 = h();
                                            vb.b bVar7 = (vb.b) aVar;
                                            int iD9 = bVar7.d();
                                            this.f371724c.a(new k(l.NATIVE_MONITOR, jH11, iD9, this.f371724c.f(this.f371724c.g(iD9).f371762b, bVar7.d())));
                                            iD = this.f371723b + 4 + 4;
                                            break;
                                        default:
                                            StringBuilder sb6 = new StringBuilder("loadHeapDump loop with unknown tag ");
                                            sb6.append(i19);
                                            sb6.append(" with ");
                                            vb.b bVar8 = (vb.b) aVar;
                                            sb6.append(bVar8.f380738c - bVar8.f380739d);
                                            sb6.append(" bytes possibly remaining");
                                            throw new IllegalArgumentException(sb6.toString());
                                    }
                                    jA = jA;
                                    j26 = jA - iD;
                            }
                    }
                } else {
                    j17 = jA;
                    iA = a(l.UNKNOWN);
                }
                iA = i16 + 4;
            }
            j18 = iA;
            j26 = j17 - j18;
        }
    }

    public final int d() {
        long jH = h();
        vb.b bVar = (vb.b) this.f371722a;
        o oVarE = this.f371724c.e(bVar.d());
        int iD = bVar.d();
        q qVarA = q.a(i());
        int i16 = this.f371724c.f371754e[qVarA.f371768d];
        a aVar = new a(jH, oVarE, qVarA, iD, bVar.f380739d);
        m mVar = this.f371724c;
        mVar.f371752c.f371720h.w(jH, aVar);
        aVar.f371729f = mVar.f371752c;
        int i17 = iD * i16;
        k(i17);
        return this.f371723b + 4 + 4 + 1 + i17;
    }

    public final void e() {
        long jH = h();
        long jH2 = h();
        wb.q qVar = this.f371725d;
        String str = (String) qVar.o(jH2);
        String str2 = (String) qVar.o(h());
        String str3 = (String) qVar.o(h());
        vb.a aVar = this.f371722a;
        n nVar = new n(jH, str, str2, str3, ((vb.b) aVar).d(), ((vb.b) aVar).d());
        h hVar = this.f371724c.f371752c;
        hVar.getClass();
        hVar.f371714b.w(jH, nVar);
    }

    public final void f() {
        vb.a aVar = this.f371722a;
        int iD = ((vb.b) aVar).d();
        int iD2 = ((vb.b) aVar).d();
        int iD3 = ((vb.b) aVar).d();
        n[] nVarArr = new n[iD3];
        for (int i16 = 0; i16 < iD3; i16++) {
            m mVar = this.f371724c;
            nVarArr[i16] = (n) mVar.f371752c.f371714b.o(h());
        }
        o oVar = new o(iD, iD2, nVarArr);
        h hVar = this.f371724c.f371752c;
        hVar.getClass();
        hVar.f371715c.s(iD, oVar);
    }

    public final void g(int i16) {
        long jH = h();
        byte[] bArr = new byte[i16];
        vb.b bVar = (vb.b) this.f371722a;
        int iA = bVar.a();
        ByteBuffer[] byteBufferArr = bVar.f380737b;
        byteBufferArr[iA].position(bVar.b());
        if (i16 <= byteBufferArr[iA].remaining()) {
            byteBufferArr[iA].get(bArr, 0, i16);
        } else {
            int iPosition = 1073741824 - byteBufferArr[iA].position();
            byteBufferArr[iA].get(bArr, 0, iPosition);
            int i17 = iA + 1;
            byteBufferArr[i17].position(0);
            byteBufferArr[i17].get(bArr, iPosition, i16 - iPosition);
        }
        bVar.f380739d += i16;
        this.f371725d.w(jH, new String(bArr, ProtocolPackage.ServerEncoding));
    }

    public final long h() {
        int i16 = this.f371723b;
        vb.a aVar = this.f371722a;
        if (i16 == 1) {
            return ((vb.b) aVar).c();
        }
        if (i16 == 2) {
            return ((vb.b) aVar).f();
        }
        if (i16 == 4) {
            return ((vb.b) aVar).d();
        }
        if (i16 == 8) {
            return ((vb.b) aVar).e();
        }
        throw new IllegalArgumentException("ID Length must be 1, 2, 4, or 8");
    }

    public final int i() {
        return ((vb.b) this.f371722a).c() & 255;
    }

    public final int j() {
        return ((vb.b) this.f371722a).f() & 65535;
    }

    public final void k(long j16) {
        ((vb.b) this.f371722a).f380739d += j16;
    }
}
