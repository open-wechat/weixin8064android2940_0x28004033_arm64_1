package vp1;

import android.text.Spannable;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.component.editor.EditorUI;
import com.tencent.mm.plugin.component.editor.model.nativenote.manager.WXRTEditText;
import com.tencent.mm.plugin.component.editor.t1;
import com.tencent.mm.sdk.platformtools.d2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.oj;
import java.util.ArrayList;
import java.util.Iterator;
import qo4.l1;

/* loaded from: classes13.dex */
public class z implements up1.c {

    /* renamed from: f */
    public static int f385359f;

    /* renamed from: g */
    public static DisplayMetrics f385360g;

    /* renamed from: b */
    public final sp1.a f385362b;

    /* renamed from: a */
    public final transient ArrayList f385361a = new ArrayList();

    /* renamed from: c */
    public up1.b f385363c = null;

    /* renamed from: d */
    public boolean f385364d = false;

    /* renamed from: e */
    public final View.OnKeyListener f385365e = new y(this);

    public z(sp1.a aVar) {
        this.f385362b = aVar;
        EditorUI editorUI = (EditorUI) aVar;
        l1.a(editorUI.getContext());
        oj.q(editorUI.getContext());
        f385359f = d2.f(editorUI.getContext())[0];
        DisplayMetrics displayMetrics = editorUI.getContext().getResources().getDisplayMetrics();
        f385360g = displayMetrics;
        TypedValue.applyDimension(1, 8.0f, displayMetrics);
        xp1.k.f425799h = 0.0f;
    }

    public static boolean a(z zVar, WXRTEditText wXRTEditText, int i16) {
        zVar.getClass();
        int selectionStart = wXRTEditText.getSelectionStart();
        if (selectionStart != wXRTEditText.getSelectionEnd()) {
            return false;
        }
        if (selectionStart == wXRTEditText.getParagraphsInSelection().f385345d) {
            wXRTEditText.L = true;
            xp1.s sVar = xp1.v.f425835b;
            Boolean bool = Boolean.FALSE;
            zVar.d(sVar, bool);
            zVar.d(xp1.v.f425836c, bool);
            zVar.d(xp1.v.f425837d, bool);
            zVar.d(xp1.v.f425834a, bool);
            yp1.q qVar = (yp1.q) zVar.f385363c;
            qVar.f438338k = false;
            qVar.f438332e.setPressed(false);
            yp1.q qVar2 = (yp1.q) zVar.f385363c;
            qVar2.f438339l = false;
            qVar2.f438333f.setPressed(false);
            yp1.q qVar3 = (yp1.q) zVar.f385363c;
            qVar3.f438340m = false;
            qVar3.f438334g.setPressed(false);
            wXRTEditText.L = false;
        }
        return selectionStart == 0 && i16 != 0;
    }

    public WXRTEditText b() {
        d dVarQ = d.q();
        ArrayList arrayList = this.f385361a;
        dVarQ.getClass();
        if (arrayList != null) {
            arrayList.clear();
            synchronized (dVarQ) {
                ArrayList arrayList2 = dVarQ.f385312a;
                if (arrayList2 != null) {
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        qp1.a aVar = (qp1.a) it.next();
                        WXRTEditText wXRTEditText = aVar.f338702f;
                        if (wXRTEditText != null) {
                            arrayList.add(wXRTEditText);
                        } else {
                            WXRTEditText wXRTEditText2 = aVar.f338700d;
                            if (wXRTEditText2 != null && aVar.f338701e != null) {
                                arrayList.add(wXRTEditText2);
                                arrayList.add(aVar.f338701e);
                            }
                        }
                    }
                }
            }
        }
        ArrayList arrayList3 = this.f385361a;
        if (arrayList3 == null) {
            return null;
        }
        Iterator it5 = arrayList3.iterator();
        while (it5.hasNext()) {
            WXRTEditText wXRTEditText3 = (WXRTEditText) it5.next();
            if (wXRTEditText3.hasFocus()) {
                return wXRTEditText3;
            }
        }
        return null;
    }

    public WXRTEditText c() {
        WXRTEditText wXRTEditTextB = b();
        if (wXRTEditTextB != null) {
            return wXRTEditTextB;
        }
        ArrayList arrayList = this.f385361a;
        return arrayList.size() >= 1 ? (WXRTEditText) arrayList.get(arrayList.size() - 1) : wXRTEditTextB;
    }

    public void d(xp1.u uVar, Object obj) {
        WXRTEditText wXRTEditTextB = b();
        if (wXRTEditTextB != null) {
            if (wXRTEditTextB.getEditTextType() != 0) {
                wXRTEditTextB.N = true;
                wXRTEditTextB.M = uVar.b();
                wXRTEditTextB.getText().append("\n");
                return;
            }
            int i16 = wXRTEditTextB.getSelection().f385345d;
            int length = wXRTEditTextB.getText().length();
            if ((obj instanceof Boolean) && ((Boolean) obj).booleanValue() && i16 == length) {
                wXRTEditTextB.v();
                wXRTEditTextB.getText().append("\n");
                wXRTEditTextB.A();
                wXRTEditTextB.setSelection(i16);
            }
            wXRTEditTextB.s(uVar, obj);
        }
    }

    public void e(WXRTEditText wXRTEditText, Spannable spannable, Spannable spannable2, int i16, int i17, int i18, int i19) {
        String strU = wXRTEditText.u(w.f385354b);
        int editTextType = wXRTEditText.getEditTextType();
        sp1.a aVar = this.f385362b;
        if (editTextType == 0) {
            qp1.a aVarL = d.q().l(wXRTEditText.getRecyclerItemPosition());
            if (aVarL != null && aVarL.b() == 1) {
                int iH = (spannable2 == null ? 0 : t1.h(spannable2.toString())) - (spannable == null ? 0 : t1.h(spannable.toString()));
                if (d.q().f(iH, 0)) {
                    EditorUI editorUI = (EditorUI) aVar;
                    editorUI.getClass();
                    editorUI.X6();
                    EditorUI editorUI2 = (EditorUI) aVar;
                    editorUI2.getClass();
                    editorUI2.f3(wXRTEditText.getRecyclerItemPosition(), 0L);
                } else {
                    d.q().i();
                    qp1.l lVar = (qp1.l) aVarL;
                    lVar.f338699c = i19;
                    lVar.f338724s = strU;
                    lVar.f338698b = true;
                    aVarL.f338703g = false;
                    d.q().f385316e += iH;
                }
            }
        } else {
            wXRTEditText.setText("");
            if (x8.K0(strU)) {
                return;
            }
            qp1.l lVar2 = new qp1.l();
            if (strU.equals("<br/>")) {
                strU = "";
            }
            lVar2.f338724s = strU;
            int iR = d.q().r(lVar2, wXRTEditText, true, true, true, false, false);
            d.q().d(iR - 1, iR + 1, true);
        }
        EditorUI editorUI3 = (EditorUI) aVar;
        editorUI3.getClass();
        editorUI3.T3();
    }

    public void f(WXRTEditText wXRTEditText) {
        if (wXRTEditText.C == 0) {
            wXRTEditText.setTextSize(0, is4.a.h(wXRTEditText.getContext(), R.dimen.ia));
        }
        q.f385350d = wXRTEditText.getTextSize();
        wXRTEditText.f91178s = this;
        wXRTEditText.setRichTextEditing(null);
        wXRTEditText.setOnKeyListener(this.f385365e);
    }

    public void g(int i16, long j16) {
        EditorUI editorUI = (EditorUI) this.f385362b;
        editorUI.getClass();
        editorUI.b7(i16, j16);
    }

    public void h(boolean z16, long j16) {
        EditorUI editorUI = (EditorUI) this.f385362b;
        editorUI.getClass();
        editorUI.c7(z16, j16);
    }
}
