package com.tencent.mm.pluginsdk.model.app;

import android.database.Cursor;
import com.tencent.wcdb.support.CancellationSignal;

/* loaded from: classes7.dex */
public class g0 extends ht4.l0 implements ds.l0 {

    /* renamed from: f, reason: collision with root package name */
    public static final String[] f178670f = {ht4.l0.getCreateSQLs(rn0.t.E, "AppMessage")};

    /* renamed from: g, reason: collision with root package name */
    public static final String[] f178671g = {"CREATE INDEX IF NOT EXISTS AppMessage_Talker_LocalId ON AppMessage ( msgTalker,msgId )", "CREATE INDEX IF NOT EXISTS AppMessage_Talker_SvrId ON AppMessage ( msgTalker,msgSvrId )"};

    /* renamed from: d, reason: collision with root package name */
    public final f0 f178672d;

    /* renamed from: e, reason: collision with root package name */
    public final ht4.i0 f178673e;

    public g0(ht4.i0 i0Var) {
        super(i0Var, rn0.t.E, "AppMessage", null);
        this.f178672d = new f0(null);
        this.f178673e = i0Var;
    }

    public Cursor G0(int i16, CancellationSignal cancellationSignal) {
        ht4.i0 i0Var = this.f178673e;
        if (!(i0Var instanceof xu4.a0)) {
            return null;
        }
        return ((xu4.a0) i0Var).r().query(false, "AppMessage", rn0.t.E.f264827c, "msgTalker IS NULL", new String[0], null, null, null, i16 + "", cancellationSignal);
    }

    public /* bridge */ /* synthetic */ boolean O0(rn0.t tVar) {
        return super.insert(tVar);
    }

    @Override // ht4.l0
    /* renamed from: R0, reason: merged with bridge method [inline-methods] */
    public boolean insertNotify(rn0.t tVar, boolean z16) {
        long j16 = tVar.field_msgId;
        f0 f0Var = this.f178672d;
        return f0Var.d(j16) ? f0Var.b(tVar, z16) : super.insertNotify(tVar, z16);
    }

    public /* bridge */ /* synthetic */ boolean S0(rn0.t tVar, String[] strArr) {
        return super.update(tVar, strArr);
    }

    @Override // ht4.l0
    public boolean replace(ht4.f0 f0Var, boolean z16) {
        rn0.t tVar = (rn0.t) f0Var;
        long j16 = tVar.field_msgId;
        f0 f0Var2 = this.f178672d;
        return f0Var2.d(j16) ? f0Var2.c(tVar, z16) : super.replace(tVar, z16);
    }

    @Override // ht4.l0
    public boolean updateNotify(ht4.f0 f0Var, boolean z16, String[] strArr) {
        rn0.t tVar = (rn0.t) f0Var;
        long j16 = tVar.field_msgId;
        f0 f0Var2 = this.f178672d;
        return f0Var2.d(j16) ? f0Var2.e(tVar, z16, strArr) : super.updateNotify(tVar, z16, strArr);
    }

    public rn0.t x0(String str, long j16) {
        f0 f0Var = this.f178672d;
        if (f0Var.d(j16)) {
            return f0Var.a(j16);
        }
        rn0.t tVar = new rn0.t();
        if (sn0.p.T0.a("AppMessage")) {
            tVar.field_msgId = j16;
            tVar.field_msgTalker = str;
        } else {
            tVar.field_msgId = j16;
        }
        if (super.get(tVar, new String[0])) {
            return tVar;
        }
        return null;
    }

    public g0(ht4.i0 i0Var, String[] strArr) {
        super(i0Var, rn0.t.E, "AppMessage", strArr);
        this.f178672d = new f0(null);
        this.f178673e = i0Var;
    }
}
