package com.tencent.luggage.game.jsapi.keyboard;

import android.app.Activity;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import com.tencent.luggage.game.widget.input.WAGamePanelInputEditText;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.plugin.appbrand.widget.input.k2;
import com.tencent.mm.plugin.appbrand.widget.input.t3;
import com.tencent.mm.plugin.appbrand.widget.input.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.n9;
import com.tencent.mm.ui.tools.o3;
import java.util.Objects;
import ue.y;
import ue.z;

/* loaded from: classes12.dex */
public class i implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ t8 f28743d;

    /* renamed from: e */
    public final /* synthetic */ String f28744e;

    /* renamed from: f */
    public final /* synthetic */ int f28745f;

    /* renamed from: g */
    public final /* synthetic */ boolean f28746g;

    /* renamed from: h */
    public final /* synthetic */ boolean f28747h;

    /* renamed from: i */
    public final /* synthetic */ ge1.c f28748i;

    /* renamed from: m */
    public final /* synthetic */ b f28749m;

    /* renamed from: n */
    public final /* synthetic */ boolean f28750n;

    /* renamed from: o */
    public final /* synthetic */ boolean f28751o;

    /* renamed from: p */
    public final /* synthetic */ boolean f28752p;

    /* renamed from: q */
    public final /* synthetic */ boolean f28753q;

    /* renamed from: r */
    public final /* synthetic */ int f28754r;

    /* renamed from: s */
    public final /* synthetic */ r f28755s;

    public i(r rVar, t8 t8Var, String str, int i16, boolean z16, boolean z17, ge1.c cVar, b bVar, boolean z18, boolean z19, boolean z26, boolean z27, int i17) {
        this.f28755s = rVar;
        this.f28743d = t8Var;
        this.f28744e = str;
        this.f28745f = i16;
        this.f28746g = z16;
        this.f28747h = z17;
        this.f28748i = cVar;
        this.f28749m = bVar;
        this.f28750n = z18;
        this.f28751o = z19;
        this.f28752p = z26;
        this.f28753q = z27;
        this.f28754r = i17;
    }

    @Override // java.lang.Runnable
    public void run() {
        p5 p5VarL0;
        int iC;
        boolean z16;
        fe1.o oVar;
        fe1.o oVar2;
        r rVar = this.f28755s;
        t8 t8Var = this.f28743d;
        String strSubstring = this.f28744e;
        int i16 = this.f28745f;
        boolean z17 = this.f28746g;
        boolean z18 = this.f28747h;
        ge1.c cVar = this.f28748i;
        b bVar = this.f28749m;
        boolean z19 = this.f28750n;
        boolean z26 = this.f28751o;
        boolean z27 = this.f28752p;
        boolean z28 = this.f28753q;
        int i17 = this.f28754r;
        rVar.getClass();
        if (!t8Var.isRunning() || (p5VarL0 = t8Var.l0()) == null) {
            return;
        }
        float fG = is4.a.g(p5VarL0.getF139119d());
        ViewGroup viewGroup = p5VarL0.F;
        Objects.requireNonNull(viewGroup);
        pd.d dVarO = pd.d.O(viewGroup, z28);
        b bVar2 = b.f28735f;
        dVarO.setCanSmileyInput(bVar2 == bVar);
        if (dVarO.f86416t && (oVar2 = dVarO.f86412p) != null) {
            oVar2.p(z19);
        }
        if (dVarO.f86416t && (oVar = dVarO.f86412p) != null) {
            oVar.r(z26);
        }
        WAGamePanelInputEditText attachedEditText = dVarO.getAttachedEditText();
        j jVar = new j(rVar, dVarO, attachedEditText);
        t8Var.getRuntime().M.a(jVar);
        boolean z29 = !z17;
        attachedEditText.setSingleLine(z29);
        attachedEditText.setMaxLength(i16);
        u1 u1VarG = u1.g(attachedEditText);
        u1VarG.f1004f = 0;
        u1VarG.f1003e = i16;
        u1VarG.f999a = false;
        u1VarG.f1005g = o3.MODE_CHINESE_AS_1;
        u1VarG.d(new k(rVar, attachedEditText, t8Var));
        if (x8.K0(strSubstring)) {
            attachedEditText.setText("");
        } else {
            if (strSubstring.length() > i16) {
                strSubstring = strSubstring.substring(0, i16);
            }
            attachedEditText.setText(strSubstring);
            attachedEditText.setSelection(attachedEditText.getText().length());
        }
        attachedEditText.addTextChangedListener(new l(rVar, t8Var));
        attachedEditText.setComposingDismissedListener(new m(rVar, attachedEditText, t8Var));
        dVarO.setOnConfirmClickListener(new n(rVar, attachedEditText, t8Var, z18, dVarO, jVar));
        dVarO.setOnVisibilityChangedListener(new o(rVar, attachedEditText, t8Var, dVarO, fG, i17));
        dVarO.setOnSmileyChosenListener(new p(rVar, attachedEditText));
        dVarO.setOnEmoticonOperationListener(new q(rVar, t8Var));
        if (z17) {
            attachedEditText.setOnEditorActionListener(null);
        } else {
            attachedEditText.setOnEditorActionListener(new h(rVar, attachedEditText, t8Var, z18));
        }
        nb1.m mVarA = t8Var.C.getOrientationHandler().a();
        Activity activityU = t8Var.getRuntime().U();
        dVarO.setCanSmileyInput(bVar == bVar2);
        if (mVarA == nb1.m.LANDSCAPE_SENSOR || mVarA == nb1.m.LANDSCAPE_LOCKED || nb1.m.LANDSCAPE_LEFT == mVarA || nb1.m.LANDSCAPE_RIGHT == mVarA) {
            int iA = n9.a(activityU);
            if (activityU == null) {
                iC = 0;
            } else {
                z zVar = y.f372556b;
                iC = zVar != null ? zVar.c(activityU) : n9.b(activityU);
            }
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) dVarO.E.getLayoutParams();
            m2.j("MicroMsg.WAGameInputPanel", "EditBar setEditText cutoutHeight(%d),leftMargin(%d).", Integer.valueOf(iC), Integer.valueOf(layoutParams.leftMargin));
            if (iC > 0) {
                layoutParams.setMargins(iC, layoutParams.topMargin, layoutParams.rightMargin, layoutParams.bottomMargin);
            } else {
                layoutParams.setMargins(layoutParams.leftMargin, layoutParams.topMargin, layoutParams.rightMargin, layoutParams.bottomMargin);
            }
            dVarO.E.setLayoutParams(layoutParams);
            pd.b bVar3 = dVarO.D;
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) bVar3.f326613d.getLayoutParams();
            m2.j("MicroMsg.WAGameInputPanel", "EditBar setmConfirmButtonPadding tolerate(%d),rightMargin(%d).", Integer.valueOf(iA), Integer.valueOf(layoutParams2.rightMargin));
            layoutParams2.setMargins(layoutParams2.leftMargin, layoutParams2.topMargin, layoutParams2.rightMargin + iA, layoutParams2.bottomMargin);
            bVar3.f326613d.setLayoutParams(layoutParams2);
        }
        ge1.c cVar2 = cVar == null ? ge1.c.DONE : cVar;
        dVarO.getAttachedEditText().setImeOptions(cVar2.f237696d);
        dVarO.getAttachedEditText().setSingleLine(z29);
        if (bVar == b.f28736g) {
            dVarO.getAttachedEditText().setInputType(2);
            z16 = true;
        } else if (z17) {
            z16 = true;
            dVarO.getAttachedEditText().setInputType(131073);
        } else {
            z16 = true;
            dVarO.getAttachedEditText().setInputType(1);
        }
        dVarO.getAttachedEditText().setFocusable(z16);
        dVarO.getAttachedEditText().setFocusableInTouchMode(z16);
        dVarO.I();
        int iOrdinal = cVar2.ordinal();
        if (iOrdinal == 0) {
            ((Button) dVarO.D.b()).setText(R.string.a1b);
        } else if (iOrdinal == z16) {
            ((Button) dVarO.D.b()).setText(R.string.a1e);
        } else if (iOrdinal == 2) {
            ((Button) dVarO.D.b()).setText(R.string.a1d);
        } else if (iOrdinal == 3) {
            ((Button) dVarO.D.b()).setText(R.string.a1c);
        } else if (iOrdinal == 4) {
            ((Button) dVarO.D.b()).setText(R.string.a1f);
        }
        if (z27) {
            int i18 = t3.C;
            dVarO.f86421y.hideVKB();
            t3.w(dVarO);
            dVarO.d(k2.c(dVarO.f86420x));
            dVarO.f86415s.setSelected(true);
        }
    }
}
