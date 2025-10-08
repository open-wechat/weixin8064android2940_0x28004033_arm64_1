package f02;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.wcdb.core.Database;
import com.tencent.wcdb.core.Table;
import com.tencent.wcdb.orm.Field;
import com.tencent.wcdb.winq.Column;
import com.tencent.wcdb.winq.Expression;
import da5.r;
import gl.l3;
import ht4.q0;
import java.util.Collections;
import java.util.List;
import vz1.k2;
import vz1.w3;

/* loaded from: classes10.dex */
public class h extends q0 implements w3 {

    /* renamed from: d, reason: collision with root package name */
    public final Database f224804d;

    /* renamed from: e, reason: collision with root package name */
    public final Table f224805e;

    public h(Database database) {
        this.f224804d = database;
        this.f224805e = database.getTable("FavSearchInfo", da5.g.f209644b);
    }

    public static r e0(l3 l3Var) {
        if (l3Var == null) {
            return null;
        }
        r rVar = new r();
        rVar.f209730a = l3Var.field_localId;
        rVar.f209731b = l3Var.field_content;
        rVar.f209732c = l3Var.field_tagContent;
        rVar.f209733d = l3Var.field_time;
        rVar.f209734e = l3Var.field_type;
        rVar.f209735f = l3Var.field_subtype;
        return rVar;
    }

    @Override // vz1.w3
    public void H1(long j16) {
        try {
            this.f224805e.deleteObjects(da5.g.f209645c.eq(j16));
        } catch (Exception e16) {
            m2.e("MicroMsg.FavSearchStorage", "Operation failed: " + e16.getMessage(), null);
        }
    }

    @Override // vz1.w3
    public boolean K5(l3 l3Var) {
        try {
            this.f224805e.insertObject(e0(l3Var));
            doNotify(Long.toString(l3Var.field_localId), 2, l3Var);
            return true;
        } catch (Exception e16) {
            m2.e("MicroMsg.FavSearchStorage", "Operation failed: " + e16.getMessage(), null);
            return false;
        }
    }

    @Override // vz1.w3
    public boolean P1(l3 l3Var, String... strArr) {
        try {
            ca5.a.g(e0(l3Var), this.f224805e, strArr);
            doNotify(Long.toString(l3Var.field_localId), 3, l3Var);
            return true;
        } catch (Exception e16) {
            m2.e("MicroMsg.FavSearchStorage", "Operation failed: " + e16.getMessage(), null);
            return false;
        }
    }

    @Override // vz1.w3
    public boolean U2(String str) {
        if (x8.K0(str)) {
            return false;
        }
        try {
            Table table = this.f224805e;
            Expression expressionCount = Column.all().count();
            Field field = da5.g.f209647e;
            StringBuilder sb6 = new StringBuilder("%");
            sb6.append(str);
            sb6.append("%");
            return table.getValue(expressionCount, field.like(sb6.toString())).getInt() > 0;
        } catch (Exception e16) {
            m2.e("MicroMsg.FavSearchStorage", "Operation failed: " + e16.getMessage(), null);
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0368 A[Catch: Exception -> 0x0378, TryCatch #0 {Exception -> 0x0378, blocks: (B:117:0x034d, B:119:0x035d, B:128:0x0370, B:125:0x0368, B:127:0x036c, B:129:0x0373, B:122:0x0362), top: B:134:0x034d }] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0373 A[Catch: Exception -> 0x0378, TRY_LEAVE, TryCatch #0 {Exception -> 0x0378, blocks: (B:117:0x034d, B:119:0x035d, B:128:0x0370, B:125:0x0368, B:127:0x036c, B:129:0x0373, B:122:0x0362), top: B:134:0x034d }] */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:126:0x036a -> B:128:0x0370). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:127:0x036c -> B:128:0x0370). Please report as a decompilation issue!!! */
    @Override // vz1.w3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.List V3(java.util.List r27, java.util.List r28, java.util.List r29) {
        /*
            Method dump skipped, instructions count: 1014
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: f02.h.V3(java.util.List, java.util.List, java.util.List):java.util.List");
    }

    @Override // vz1.w3
    public List Y3() {
        try {
            return this.f224805e.getOneColumnLong(da5.g.f209645c, da5.g.f209647e.notEq(""));
        } catch (Exception e16) {
            m2.e("MicroMsg.FavSearchStorage", "Operation failed: " + e16.getMessage(), null);
            return Collections.emptyList();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // vz1.w3
    public l3 v(long j16) {
        try {
            r rVar = (r) this.f224805e.getFirstObject(da5.g.f209645c.eq(j16));
            if (rVar == null) {
                return null;
            }
            k2 k2Var = new k2();
            k2Var.field_localId = rVar.f209730a;
            k2Var.field_content = rVar.f209731b;
            k2Var.field_tagContent = rVar.f209732c;
            k2Var.field_time = rVar.f209733d;
            k2Var.field_type = rVar.f209734e;
            k2Var.field_subtype = rVar.f209735f;
            return k2Var;
        } catch (Exception e16) {
            m2.e("MicroMsg.FavSearchStorage", "Operation failed: " + e16.getMessage(), null);
            return null;
        }
    }
}
