package oh3;

import android.database.Cursor;
import java.util.Vector;

/* loaded from: classes7.dex */
public class t1 extends ht4.l0 implements mh3.u {

    /* renamed from: d, reason: collision with root package name */
    public final ht4.i0 f319833d;

    /* renamed from: e, reason: collision with root package name */
    public final Vector f319834e;

    public t1(ht4.i0 i0Var) {
        super(i0Var, mh3.y.W, "RecordCDNInfo", null);
        this.f319834e = new Vector();
        this.f319833d = i0Var;
    }

    @Override // ht4.l0
    /* renamed from: G0, reason: merged with bridge method [inline-methods] */
    public boolean delete(mh3.y yVar, String... strArr) {
        if (!super.delete(yVar, strArr)) {
            return false;
        }
        S0(0, yVar);
        return true;
    }

    public mh3.y O0(String str) {
        mh3.y yVar = null;
        Cursor cursorA = this.f319833d.a("SELECT * FROM RecordCDNInfo WHERE mediaId='" + str + "'", null, 2);
        if (cursorA != null && cursorA.moveToFirst()) {
            yVar = new mh3.y();
            yVar.convertFrom(cursorA);
        }
        if (cursorA != null) {
            cursorA.close();
        }
        return yVar;
    }

    @Override // ht4.l0, ht4.g0
    /* renamed from: R0, reason: merged with bridge method [inline-methods] */
    public boolean insert(mh3.y yVar) {
        if (yVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RecordMsgCDNStorage", "insert null record cdn info", null);
            return false;
        }
        if (!super.insert(yVar)) {
            return false;
        }
        S0(2, yVar);
        return true;
    }

    public final void S0(int i16, mh3.y yVar) {
        rg0.j1.e().j(new s1(this, i16, yVar));
    }

    public void d1(mh3.t tVar) {
        rg0.j1.e().j(new r1(this, tVar));
    }

    @Override // ht4.l0
    /* renamed from: e1, reason: merged with bridge method [inline-methods] */
    public boolean replace(mh3.y yVar) {
        if (!super.replace(yVar)) {
            return false;
        }
        S0(1, yVar);
        return true;
    }

    @Override // ht4.l0, ht4.g0
    /* renamed from: g1, reason: merged with bridge method [inline-methods] */
    public boolean update(mh3.y yVar, String... strArr) {
        if (!super.update(yVar, strArr)) {
            return false;
        }
        S0(1, yVar);
        return true;
    }

    @Override // ht4.l0
    public boolean update(long j16, ht4.f0 f0Var) {
        mh3.y yVar = (mh3.y) f0Var;
        if (!super.update(j16, yVar)) {
            return false;
        }
        S0(1, yVar);
        return true;
    }

    public void x0(mh3.t tVar) {
        rg0.j1.e().j(new q1(this, tVar));
    }
}
