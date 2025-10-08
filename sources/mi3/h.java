package mi3;

import android.content.res.Resources;
import android.text.TextUtils;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.i1;
import com.tencent.wcdb.fts.BuiltinTokenizer;
import iw1.d0;
import iw1.e0;
import tw4.g4;
import tw4.o4;

/* loaded from: classes4.dex */
public final class h implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f305523d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l f305524e;

    public h(i1 i1Var, l lVar) {
        this.f305523d = i1Var;
        this.f305524e = lVar;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) throws Resources.NotFoundException {
        String strOptString;
        this.f305523d.o(null);
        g4Var.clear();
        l lVar = this.f305524e;
        String str = "";
        if (lVar.f305546w) {
            String strFa = ((oy1.e) ((e0) n0.c(e0.class))).Fa(d0.clicfg_pop_wordig_finder, "", true);
            m2.j("MicroMsg.SecondCutConfig", "PopupFinderWordingConfig: " + strFa, null);
            if (!TextUtils.isEmpty(strFa)) {
                kotlin.jvm.internal.o.d(strFa);
                try {
                    lf0.g gVar = new lf0.g(strFa);
                    if (k2.l()) {
                        strFa = gVar.optString(BuiltinTokenizer.Simple);
                        kotlin.jvm.internal.o.d(strFa);
                    } else if (k2.m()) {
                        strFa = gVar.optString("tradition");
                        kotlin.jvm.internal.o.d(strFa);
                    } else {
                        strFa = gVar.optString("english");
                        kotlin.jvm.internal.o.d(strFa);
                    }
                } catch (lf0.f unused) {
                    m2.e("MicroMsg.SecondCutConfig", "parse wording JSON error", null);
                    strFa = "";
                }
                m2.j("MicroMsg.SecondCutConfig", "PopupFinderWordingParse: ".concat(strFa), null);
            }
            kotlin.jvm.internal.o.d(strFa);
            if (TextUtils.isEmpty(strFa)) {
                strFa = lVar.f305530d.getContext().getResources().getString(R.string.btn);
            }
            g4Var.f(0, strFa);
        }
        if (lVar.f305548y) {
            String strFa2 = ((oy1.e) ((e0) n0.c(e0.class))).Fa(d0.clicfg_pop_wording_second_cut, "", true);
            m2.j("MicroMsg.SecondCutConfig", "PopupSecondCutWordingConfig: " + strFa2, null);
            if (!TextUtils.isEmpty(strFa2)) {
                kotlin.jvm.internal.o.d(strFa2);
                try {
                    lf0.g gVar2 = new lf0.g(strFa2);
                    if (k2.l()) {
                        strFa2 = gVar2.optString(BuiltinTokenizer.Simple);
                        kotlin.jvm.internal.o.d(strFa2);
                    } else if (k2.m()) {
                        strFa2 = gVar2.optString("tradition");
                        kotlin.jvm.internal.o.d(strFa2);
                    } else {
                        strFa2 = gVar2.optString("english");
                        kotlin.jvm.internal.o.d(strFa2);
                    }
                } catch (lf0.f unused2) {
                    m2.e("MicroMsg.SecondCutConfig", "parse wording JSON error", null);
                    strFa2 = "";
                }
                m2.j("MicroMsg.SecondCutConfig", "PopupSecondCutWordingParse: ".concat(strFa2), null);
            }
            kotlin.jvm.internal.o.d(strFa2);
            if (TextUtils.isEmpty(strFa2)) {
                strFa2 = lVar.f305530d.getContext().getResources().getString(R.string.bto);
            }
            g4Var.f(2, strFa2);
        }
        if (lVar.f305547x) {
            String strFa3 = ((oy1.e) ((e0) n0.c(e0.class))).Fa(d0.clicfg_pop_wording_wesee, "", true);
            m2.j("MicroMsg.SecondCutConfig", "PopupWeSeeWordingConfig: " + strFa3, null);
            if (!TextUtils.isEmpty(strFa3)) {
                kotlin.jvm.internal.o.d(strFa3);
                try {
                    lf0.g gVar3 = new lf0.g(strFa3);
                    if (k2.l()) {
                        strOptString = gVar3.optString(BuiltinTokenizer.Simple);
                        kotlin.jvm.internal.o.d(strOptString);
                    } else if (k2.m()) {
                        strOptString = gVar3.optString("tradition");
                        kotlin.jvm.internal.o.d(strOptString);
                    } else {
                        strOptString = gVar3.optString("english");
                        kotlin.jvm.internal.o.d(strOptString);
                    }
                    str = strOptString;
                } catch (lf0.f unused3) {
                    m2.e("MicroMsg.SecondCutConfig", "parse wording JSON error", null);
                }
                m2.j("MicroMsg.SecondCutConfig", "PopupWeSeeWordingParse: ".concat(str), null);
                strFa3 = str;
            }
            kotlin.jvm.internal.o.d(strFa3);
            if (TextUtils.isEmpty(strFa3)) {
                strFa3 = lVar.f305530d.getContext().getResources().getString(R.string.btp);
            }
            g4Var.f(1, strFa3);
        }
    }
}
