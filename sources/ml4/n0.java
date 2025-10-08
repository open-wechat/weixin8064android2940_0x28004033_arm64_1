package ml4;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import hu0.x2;
import vz1.d2;
import vz1.h4;
import vz1.s1;

/* loaded from: classes13.dex */
public class n0 implements h4, mh3.x, x2 {

    /* renamed from: d, reason: collision with root package name */
    public static tl4.d f305841d;

    /* JADX WARN: Removed duplicated region for block: B:79:0x01cc A[Catch: Exception -> 0x01d7, TRY_LEAVE, TryCatch #0 {Exception -> 0x01d7, blocks: (B:69:0x016d, B:71:0x017c, B:79:0x01cc, B:75:0x01bc, B:77:0x01c6), top: B:85:0x016d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(ol4.j r18) {
        /*
            Method dump skipped, instructions count: 486
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ml4.n0.b(ol4.j):void");
    }

    @Override // mh3.x
    public void b1(int i16, mh3.y yVar) {
        b(ol4.j.a(yVar));
    }

    public void f(s1 s1Var) {
        pl4.m mVar;
        d2 d2VarA = ol4.k.a(s1Var.field_favLocalId);
        if (d2VarA == null) {
            ol4.h hVar = ((ol4.f) ol4.f.aa()).f320551d;
            if (hVar == null || (mVar = hVar.f320557d) == null) {
                return;
            }
            long j16 = s1Var.field_favLocalId;
            if (j16 != mVar.f328377c) {
                m2.j("MicroMsg.Note.WNNoteFavCdnChangedListener", "info null and not match localId:%s, %s", Long.valueOf(j16), Long.valueOf(hVar.f320557d.f328377c));
                return;
            }
        } else if (d2VarA.field_type != 18) {
            m2.j("MicroMsg.Note.WNNoteFavCdnChangedListener", "Not Note CDN onCdnStatusChanged %d", Long.valueOf(s1Var.field_favLocalId));
            return;
        }
        if (s1Var.field_status == 3 && w6.k(s1Var.field_path) && s1Var.field_path.endsWith("..htm")) {
            ol4.k.h(s1Var.field_favLocalId, s1Var.field_path);
        }
        ol4.j jVar = new ol4.j();
        jVar.field_favLocalId = s1Var.field_favLocalId;
        jVar.field_dataId = s1Var.field_dataId;
        jVar.field_status = s1Var.field_status;
        jVar.field_offset = s1Var.field_offset;
        jVar.field_totalLen = s1Var.field_totalLen;
        jVar.field_path = s1Var.field_path;
        b(jVar);
    }
}
