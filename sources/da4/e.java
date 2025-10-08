package da4;

import android.content.ContentValues;
import bv4.n0;
import com.tencent.mm.autogen.events.TranslateMessageResultEvent;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.k6;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import dl.hz;
import gl.db;
import ha4.b0;
import ha4.f0;
import ht4.i0;
import il.l;
import il.m;
import lt4.c1;
import r53.i3;
import rg0.j1;
import sn0.g0;

/* loaded from: classes4.dex */
public class e implements k6 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f209558d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f0 f209559e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f f209560f;

    public e(f fVar, int i16, f0 f0Var) {
        this.f209560f = fVar;
        this.f209558d = i16;
        this.f209559e = f0Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.k6
    public boolean a() {
        f0 f0Var = this.f209559e;
        String str = f0Var.f260273d;
        if (this.f209558d != 0) {
            m2.e("MicroMsg.SubCoreTranslate", "translate error", null);
            return true;
        }
        int i16 = f0Var.f260280k;
        if (i16 != 0) {
            m2.e("MicroMsg.SubCoreTranslate", "translate ret not ok : %s", Integer.valueOf(i16));
            return true;
        }
        if (x8.K0(f0Var.f260272c)) {
            m2.e("MicroMsg.SubCoreTranslate", "translate return null", null);
            return true;
        }
        int i17 = f0Var.f260278i;
        if (i17 == 0 || i17 == 1) {
            this.f209560f.f209561a.getClass();
            i8 i8VarCh = g0.ch(f0Var.f260274e, x8.E1(f0Var.f260273d));
            if (i8VarCh != null) {
                i8VarCh.K1(f0Var.f260272c);
                String str2 = f0Var.f260275f;
                if (str2 == null) {
                    str2 = "";
                }
                x8.n(str2);
                i8VarCh.J1(str2);
                i8VarCh.T = f0Var.f260276g;
                i8VarCh.f253154r = true;
                if (f0Var.f260277h == 1) {
                    if (i8VarCh.l2()) {
                        i8VarCh.t1(i8VarCh.F | 1024);
                    }
                } else if (i8VarCh.l2()) {
                    i8VarCh.t1(i8VarCh.F & (-1025));
                }
                ((u1) ((i3) j1.s(i3.class))).Ka().vb(i8VarCh.getMsgId(), i8VarCh, true);
                m mVar = new m();
                mVar.G0(Long.toString(i8VarCh.P0()));
                mVar.J0(i8VarCh.V0());
                mVar.I0(i8VarCh.Y0());
                mVar.K0(f0Var.f260271b);
                m2.j("MicroMsg.SubCoreTranslate", "Save code: " + mVar.F0() + ", receiver: " + mVar.D0() + ", srvId:" + i8VarCh.P0() + ", talker:" + i8VarCh.V0(), null);
                ((u1) ((i3) j1.s(i3.class))).getClass();
                ((b0) ((ea4.f) n0.c(ea4.f.class))).getClass();
                String strY0 = mVar.y0();
                String strE0 = mVar.E0();
                boolean z16 = false;
                if (strY0 == null || strY0.trim().isEmpty() || strE0 == null || strE0.trim().isEmpty()) {
                    m2.e("MicroMsg.TranslateService", "saveTranslateContext failed, params invalid, contentId: " + strY0 + ", senderId: " + strE0, null);
                } else {
                    ((il.b) ((l) n0.c(l.class))).getClass();
                    i0 i0VarL2 = il.a.E3().L2();
                    if (i0VarL2 == null) {
                        m2.e("MicroMsg.TranslateService", "saveTranslateContext failed, basisDB is null", null);
                    } else {
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("receiverId", mVar.D0());
                        contentValues.put("targetLangCode", mVar.F0());
                        lt4.i iVarD = db.f248999m.j(strY0).d(db.f249000n.j(strE0));
                        c1 c1VarJ = db.f248998i.j(contentValues);
                        c1VarJ.f300459c = iVarD;
                        int iF = c1VarJ.a().f(i0VarL2);
                        if (iF < 0) {
                            long jInsertToDB = mVar.insertToDB(i0VarL2, false);
                            if (jInsertToDB == -1) {
                                m2.e("MicroMsg.TranslateService", "saveTranslateContext failed, basisDB error: " + jInsertToDB, null);
                            } else {
                                m2.j("MicroMsg.TranslateService", "saveTranslateContext successfully, translateContext: " + mVar + ", result: " + jInsertToDB, null);
                            }
                        } else {
                            m2.j("MicroMsg.TranslateService", "saveTranslateContext successfully, translateContext: " + mVar + ", rowsAffected: " + iF, null);
                        }
                        z16 = true;
                    }
                }
                m2.j("MicroMsg.SubCoreTranslate", "Save translateContext result: " + z16, null);
            }
        }
        return true;
    }

    @Override // com.tencent.mm.sdk.platformtools.k6
    public boolean b() {
        f0 f0Var = this.f209559e;
        int i16 = this.f209558d;
        if (i16 == 0) {
            i16 = f0Var.f260280k;
        }
        TranslateMessageResultEvent translateMessageResultEvent = new TranslateMessageResultEvent();
        hz hzVar = translateMessageResultEvent.f52244g;
        hzVar.f213098a = i16;
        hzVar.f213099b = f0Var.f260270a;
        hzVar.f213101d = f0Var.f260273d;
        hzVar.f213100c = f0Var.f260272c;
        hzVar.f213102e = f0Var.f260278i;
        hzVar.f213103f = f0Var.f260274e;
        hzVar.f213104g = f0Var.f260275f;
        hzVar.f213105h = f0Var.f260276g;
        hzVar.f213106i = f0Var.f260277h;
        translateMessageResultEvent.e();
        return false;
    }
}
