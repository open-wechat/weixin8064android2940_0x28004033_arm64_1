package bu0;

import com.tencent.mm.sdk.platformtools.x8;
import wq4.aw;
import wq4.f65;
import wq4.fp5;
import wq4.h23;
import wq4.wc;
import wq4.yi;
import wq4.zi;

/* loaded from: classes7.dex */
public class q extends ht4.l0 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: f, reason: collision with root package name */
    public static final String[] f17915f = {ht4.l0.getCreateSQLs(m.U, "BizEnterprise")};

    /* renamed from: g, reason: collision with root package name */
    public static wc f17916g;

    /* renamed from: d, reason: collision with root package name */
    public final ht4.i0 f17917d;

    /* renamed from: e, reason: collision with root package name */
    public final ht4.t0 f17918e;

    public q(ht4.i0 i0Var) {
        super(i0Var, m.U, "BizEnterprise", null);
        this.f17918e = new n(this);
        this.f17917d = i0Var;
        i0Var.i("BizEnterprise", "CREATE INDEX IF NOT EXISTS BizEnterpriseUserNameIndex ON BizEnterprise ( userName )");
        rg0.j1.n().f345592b.a(1343, this);
        rg0.j1.n().f345592b.a(1228, this);
    }

    public String G0(int i16) {
        if (f17916g == null) {
            f17916g = new wc();
        }
        if (i16 == 0) {
            return f17916g.f413279d;
        }
        if (i16 == 1) {
            return f17916g.f413280e;
        }
        if (i16 != 2) {
            return null;
        }
        return f17916g.f413281f;
    }

    public int O0() {
        if (f17916g == null) {
            f17916g = new wc();
        }
        try {
            return Integer.parseInt(f17916g.f413285m);
        } catch (Throwable unused) {
            return 0;
        }
    }

    public m R0(String str) {
        m mVarX0 = x0(str);
        if (mVarX0 != null) {
            return mVarX0;
        }
        m mVar = new m();
        mVar.field_userName = str;
        mVar.field_qyUin = 0;
        mVar.field_userUin = 0;
        mVar.field_userFlag = 0;
        mVar.field_wwExposeTimes = 0;
        mVar.field_wwMaxExposeTimes = 0;
        mVar.field_wwUserVid = 0L;
        mVar.field_wwCorpId = 0L;
        mVar.field_chatOpen = false;
        mVar.field_wwUnreadCnt = 0;
        return mVar;
    }

    public boolean S0(yi yiVar) {
        int i16;
        m mVarR0 = R0(yiVar.f415206d);
        mVarR0.field_userName = yiVar.f415206d;
        mVarR0.field_qyUin = yiVar.f415207e;
        mVarR0.field_userUin = yiVar.f415208f;
        mVarR0.field_wwMaxExposeTimes = yiVar.f415210h;
        mVarR0.field_wwUserVid = yiVar.f415211i;
        mVarR0.field_wwCorpId = yiVar.f415212m;
        mVarR0.field_userType = yiVar.f415213n;
        mVarR0.field_chatOpen = yiVar.f415214o;
        mVarR0.field_wwUnreadCnt = yiVar.f415215p;
        mVarR0.field_show_confirm = yiVar.f415216q;
        mVarR0.field_use_preset_banner_tips = yiVar.f415218s;
        aw awVar = yiVar.f415219t;
        if (awVar != null) {
            mVarR0.field_hide_create_chat = awVar.f395136d;
            mVarR0.field_hide_mod_chat_member = awVar.f395137e;
        }
        mVarR0.field_hide_colleage_invite = yiVar.f415221v;
        try {
            zi ziVar = new zi();
            ziVar.f416029d = yiVar.f415220u;
            ziVar.f416030e = yiVar.f415222w;
            ziVar.f416031f = yiVar.f415223x;
            ziVar.f416032g = yiVar.f415224y;
            mVarR0.field_raw_attrs = ziVar.toByteArray();
        } catch (Throwable unused) {
        }
        f17916g = yiVar.f415217r;
        if (yiVar.f415211i == 0 && yiVar.f415212m == 0 && (i16 = yiVar.f415207e) != 0) {
            mVarR0.field_wwUserVid = yiVar.f415208f;
            mVarR0.field_wwCorpId = i16;
        }
        int i17 = yiVar.f415209g & (-9);
        yiVar.f415209g = i17;
        mVarR0.field_userFlag = (mVarR0.field_userFlag & 8) | i17;
        return d1(mVarR0);
    }

    public boolean d1(m mVar) {
        if (mVar == null) {
            return false;
        }
        boolean zInsert = super.insert(mVar);
        if (!zInsert) {
            zInsert = super.replace(mVar);
        }
        if (zInsert) {
            o oVar = new o();
            oVar.f17905a = mVar.field_userName;
            ht4.t0 t0Var = this.f17918e;
            t0Var.d(oVar);
            t0Var.c();
        }
        return zInsert;
    }

    public boolean e(String str) {
        if (x8.K0(str)) {
            return false;
        }
        m mVar = new m();
        mVar.field_userName = str;
        boolean zDelete = super.delete(mVar, "userName");
        if (zDelete) {
            o oVar = new o();
            oVar.f17905a = str;
            ht4.t0 t0Var = this.f17918e;
            t0Var.d(oVar);
            t0Var.c();
        }
        return zDelete;
    }

    public boolean e1(String str) {
        m mVarX0 = x0(str);
        if (mVarX0 != null) {
            int i16 = mVarX0.field_userFlag;
            if ((i16 & 1) != 0 && (i16 & 16) != 0) {
                return true;
            }
        }
        return false;
    }

    public boolean g1(String str, com.tencent.mm.modelbase.u0 u0Var) {
        int i16;
        if (x8.K0(str)) {
            return false;
        }
        if (z.i(str)) {
            i16 = 1;
        } else {
            if (!z.g(str)) {
                return false;
            }
            i16 = 2;
        }
        return rg0.j1.n().f345592b.h(new p2(str, i16, u0Var), 0);
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        f65 f65Var;
        yi yiVar;
        com.tencent.mm.protobuf.f fVar;
        f65 f65Var2;
        yi yiVar2;
        com.tencent.mm.protobuf.f fVar2;
        if (i16 == 0 && i17 == 0) {
            fp5 fp5Var = null;
            if (n1Var instanceof p2) {
                p2 p2Var = (p2) n1Var;
                com.tencent.mm.modelbase.o oVar = p2Var.f17913e;
                h23 h23Var = (oVar == null || (fVar2 = oVar.f66621b.f66604a) == null) ? null : (h23) fVar2;
                if (h23Var == null || (f65Var2 = h23Var.f400478d) == null || f65Var2.f398833d != 0 || (yiVar2 = h23Var.f400479e) == null) {
                    return;
                }
                if (!S0(yiVar2)) {
                    i17 = -1;
                }
                com.tencent.mm.modelbase.u0 u0Var = (com.tencent.mm.modelbase.u0) p2Var.f17914f;
                if (u0Var != null) {
                    u0Var.onSceneEnd(i16, i17, str, n1Var);
                }
            }
            if (n1Var instanceof v2) {
                v2 v2Var = (v2) n1Var;
                com.tencent.mm.modelbase.o oVar2 = v2Var.f17962e;
                if (oVar2 != null && (fVar = oVar2.f66621b.f66604a) != null) {
                    fp5Var = (fp5) fVar;
                }
                if (fp5Var == null || (f65Var = fp5Var.f399276d) == null || f65Var.f398833d != 0 || (yiVar = fp5Var.f399277e) == null) {
                    return;
                }
                int i18 = S0(yiVar) ? i17 : -1;
                com.tencent.mm.modelbase.u0 u0Var2 = (com.tencent.mm.modelbase.u0) v2Var.f17963f;
                if (u0Var2 != null) {
                    u0Var2.onSceneEnd(i16, i18, str, n1Var);
                }
            }
        }
    }

    public m x0(String str) {
        if (x8.K0(str)) {
            return null;
        }
        m mVar = new m();
        mVar.field_userName = str;
        if (super.get(mVar, new String[0])) {
            return mVar;
        }
        g1(str, null);
        return null;
    }
}
