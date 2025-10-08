package id0;

import android.database.Cursor;
import com.tencent.mm.flutter.plugin.proto.n0;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.storage.a2;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import di5.l;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import nt0.w1;
import rg0.j1;

/* loaded from: classes4.dex */
public final class f implements u0 {

    /* renamed from: d, reason: collision with root package name */
    public final String f269293d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f269294e;

    /* renamed from: f, reason: collision with root package name */
    public long f269295f;

    /* renamed from: g, reason: collision with root package name */
    public l f269296g;

    public f(String username) {
        o.g(username, "username");
        this.f269293d = username;
        this.f269294e = o.b(username, w1.s());
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.tencent.mm.flutter.plugin.proto.n0 a(com.tencent.mm.plugin.sns.storage.SnsInfo r13) {
        /*
            Method dump skipped, instructions count: 280
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: id0.f.a(com.tencent.mm.plugin.sns.storage.SnsInfo):com.tencent.mm.flutter.plugin.proto.n0");
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        if (n1Var != null && n1Var.getType() == 212) {
            j1.n().f345592b.s(212, this);
            m2.j("MicroMsg.SnsDataSource", "on snsUserPage sceneEnd, errType:" + i16 + ", errCode:" + i17, null);
            long jCurrentTimeMillis = System.currentTimeMillis();
            a2 a2VarIc = l4.ic();
            String str2 = this.f269293d;
            boolean z16 = this.f269294e;
            a2VarIc.getClass();
            SnsMethodCalculate.markStartTimeMs("getCursorByUserName", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
            Cursor cursorV2 = a2VarIc.v2(true, str2, 0, z16, "", (int) ((jCurrentTimeMillis - this.f269295f) / 1000.0d), (int) (jCurrentTimeMillis / 1000));
            SnsMethodCalculate.markEndTimeMs("getCursorByUserName", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
            com.tencent.mm.flutter.plugin.proto.e eVar = new com.tencent.mm.flutter.plugin.proto.e();
            eVar.f63971e = new LinkedList();
            try {
                if (cursorV2.moveToFirst()) {
                    do {
                        SnsInfo snsInfo = new SnsInfo();
                        snsInfo.convertFrom(cursorV2);
                        n0 n0VarA = a(snsInfo);
                        if (n0VarA != null) {
                            eVar.f63971e.add(n0VarA);
                        }
                    } while (cursorV2.moveToNext());
                    m2.j("MicroMsg.SnsDataSource", "final dataList size:" + eVar.f63971e.size(), null);
                    l lVar = this.f269296g;
                    if (lVar != null) {
                        lVar.invoke(eVar);
                    }
                } else {
                    l lVar2 = this.f269296g;
                    if (lVar2 != null) {
                        lVar2.invoke(eVar);
                    }
                }
                ai5.b.a(cursorV2, null);
            } catch (Throwable th6) {
                try {
                    throw th6;
                } catch (Throwable th7) {
                    ai5.b.a(cursorV2, th6);
                    throw th7;
                }
            }
        }
    }
}
