package nz4;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.msgquote.model.MsgQuoteItem;
import com.tencent.mm.pluginsdk.model.app.l5;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import java.util.ArrayList;
import r53.i3;

/* loaded from: classes13.dex */
public final class b extends ob3.a implements s53.z, ht4.o0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    public final jy4.e I3() {
        ft4.f fVarD3 = D3();
        if (fVarD3 != null) {
            return (jy4.e) fVarD3.getState();
        }
        return null;
    }

    public final oh5.l J3(String str, long j16, int i16) {
        MsgQuoteItem msgQuoteItem;
        i8 i8VarN = sn0.g0.U0.n(str, j16);
        if (i8VarN == null) {
            return null;
        }
        jy4.e eVarI3 = I3();
        if (eVarI3 != null) {
            eVarI3.f284733e = i8VarN;
        }
        g73.d dVarNa = ((ww.h) ((hs.a0) bv4.n0.c(hs.a0.class))).Na(i8VarN);
        if (dVarNa.getLong(dVarNa.f236587d + 0) != 0) {
            return new oh5.l(dVarNa, Boolean.FALSE);
        }
        if (i16 != 1 || (msgQuoteItem = (MsgQuoteItem) getIntent().getParcelableExtra("key_quoted_msg")) == null) {
            return null;
        }
        g73.f fVar = new g73.f();
        int i17 = msgQuoteItem.f140681d;
        int i18 = fVar.f236587d;
        fVar.set(i18 + 4, Integer.valueOf(i17));
        fVar.set(i18 + 1, Long.valueOf(msgQuoteItem.f140682e));
        String fromusr = msgQuoteItem.f140683f;
        kotlin.jvm.internal.o.f(fromusr, "fromusr");
        fVar.set(i18 + 3, fromusr);
        String msgsource = msgQuoteItem.f140686i;
        kotlin.jvm.internal.o.f(msgsource, "msgsource");
        fVar.set(i18 + 12, msgsource);
        String content = msgQuoteItem.f140687m;
        kotlin.jvm.internal.o.f(content, "content");
        fVar.set(i18 + 13, content);
        if (x8.D0(msgQuoteItem.f140684g, nt0.w1.s())) {
            fVar.set(i18 + 9, 1);
        }
        return new oh5.l(fVar, Boolean.TRUE);
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x042e  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0435 A[PHI: r4
  0x0435: PHI (r4v20 java.lang.String) = (r4v14 java.lang.String), (r4v21 java.lang.String) binds: [B:210:0x0430, B:208:0x042c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:229:0x049c  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x04a2  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x04ae  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x04c3  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x052f  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x054c  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x054f  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0574  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x0610  */
    /* JADX WARN: Removed duplicated region for block: B:311:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x019f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void K3(boolean r40) {
        /*
            Method dump skipped, instructions count: 1563
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: nz4.b.K3(boolean):void");
    }

    public final String L3(String str) {
        int i16 = yy0.t1.f440489a;
        return str == null ? "" : str;
    }

    @Override // s53.z
    public void T0(s53.e0 e0Var, s53.d0 d0Var) {
        oh5.f0 f0Var;
        if (e0Var == null || d0Var == null) {
            return;
        }
        jy4.e eVarI3 = I3();
        if (eVarI3 == null) {
            f0Var = null;
        } else {
            if (eVarI3.f284736h == null || eVarI3.f284746u == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.File.AppAttachDataUIC", "talker or mediaId is null", null);
                return;
            }
            f0Var = oh5.f0.f319900a;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.File.AppAttachDataUIC", "initParams is null", null);
            return;
        }
        jy4.e eVarI32 = I3();
        Integer numValueOf = eVarI32 != null ? Integer.valueOf(eVarI32.f284744s) : null;
        if (numValueOf != null && numValueOf.intValue() == 74) {
            ft4.f fVarD3 = D3();
            if (fVarD3 != null) {
                fVarD3.v(new jy4.q(d0Var));
                return;
            }
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == 6) {
            int intExtra = getIntent().getIntExtra("msg_type", 0);
            ArrayList msgList = d0Var.f351946c;
            kotlin.jvm.internal.o.f(msgList, "msgList");
            ArrayList<i8> arrayList = new ArrayList();
            for (Object obj : msgList) {
                i8 i8Var = (i8) obj;
                jy4.e eVarI33 = I3();
                if ((eVarI33 != null && (eVarI33.f284735g > i8Var.getMsgId() ? 1 : (eVarI33.f284735g == i8Var.getMsgId() ? 0 : -1)) == 0) && i8Var.j() != null) {
                    arrayList.add(obj);
                }
            }
            for (i8 i8Var2 : arrayList) {
                jy4.e eVarI34 = I3();
                if (eVarI34 != null) {
                    eVarI34.f284733e = i8Var2;
                    g73.f fVar = eVarI34.f284737i;
                    if (fVar != null) {
                        String strJ = i8Var2.j();
                        kotlin.jvm.internal.o.f(strJ, "getContent(...)");
                        fVar.set(fVar.f236587d + 13, strJ);
                    }
                    oh5.l lVarJ3 = J3(i8Var2.V0(), i8Var2.getMsgId(), intExtra);
                    eVarI34.f284737i = lVarJ3 != null ? (g73.f) lVarJ3.f319907d : null;
                }
                ft4.f fVarD32 = D3();
                if (fVarD32 != null) {
                    fVarD32.v(new jy4.w(false));
                }
            }
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ft4.f fVarD3 = D3();
        if (fVarD3 != null) {
            fVarD3.r(getActivity(), new a(this));
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateAfter(Bundle bundle) {
        super.onCreateAfter(bundle);
        K3(true);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        l5.aa().remove(this);
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).Ka().cb(this);
    }

    @Override // ht4.o0
    public void onNotifyChange(String str, ht4.u0 u0Var) {
        ft4.f fVarD3 = D3();
        if (fVarD3 != null) {
            fVarD3.v(new jy4.s(u0Var != null ? u0Var.f264843b : -1));
        }
    }
}
