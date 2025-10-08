package tl4;

import android.os.SystemClock;
import android.text.Spannable;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FavoriteOperationEvent;
import com.tencent.mm.plugin.wenote.model.nativenote.manager.WXRTEditText;
import com.tencent.mm.plugin.wenote.ui.nativenote.NoteEditorUI;
import com.tencent.mm.plugin.wenote.ui.nativenote.x1;
import com.tencent.mm.sdk.platformtools.d2;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.oj;
import dl.ba;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import qo4.l1;
import rd5.t0;

/* loaded from: classes13.dex */
public class n0 implements sl4.d {

    /* renamed from: v */
    public static n0 f365664v;

    /* renamed from: w */
    public static int f365665w;

    /* renamed from: x */
    public static DisplayMetrics f365666x;

    /* renamed from: a */
    public boolean f365667a;

    /* renamed from: h */
    public final x1 f365674h;

    /* renamed from: j */
    public String f365676j;

    /* renamed from: s */
    public m0 f365685s;

    /* renamed from: b */
    public long f365668b = -1;

    /* renamed from: c */
    public String f365669c = "";

    /* renamed from: d */
    public String f365670d = "";

    /* renamed from: e */
    public String f365671e = "";

    /* renamed from: f */
    public String f365672f = "";

    /* renamed from: i */
    public long f365675i = -1;

    /* renamed from: k */
    public long f365677k = -1;

    /* renamed from: l */
    public sl4.c f365678l = null;

    /* renamed from: m */
    public boolean f365679m = false;

    /* renamed from: n */
    public int f365680n = -1;

    /* renamed from: o */
    public String f365681o = null;

    /* renamed from: p */
    public long f365682p = -1;

    /* renamed from: q */
    public int f365683q = 0;

    /* renamed from: r */
    public boolean f365684r = false;

    /* renamed from: t */
    public final View.OnKeyListener f365686t = new j0(this);

    /* renamed from: u */
    public final e4 f365687u = new e4(new k0(this), true);

    /* renamed from: g */
    public final transient ArrayList f365673g = new ArrayList();

    public n0(x1 x1Var) {
        this.f365676j = "";
        this.f365674h = x1Var;
        f365664v = this;
        NoteEditorUI noteEditorUI = (NoteEditorUI) x1Var;
        l1.a(noteEditorUI.getContext());
        oj.q(noteEditorUI.getContext());
        f365665w = d2.f(noteEditorUI.getContext())[0];
        DisplayMetrics displayMetrics = noteEditorUI.getContext().getResources().getDisplayMetrics();
        f365666x = displayMetrics;
        TypedValue.applyDimension(1, 8.0f, displayMetrics);
        this.f365676j = noteEditorUI.C1.p(false);
        vl4.n.f384380h = 0.0f;
    }

    public static void e(boolean z16) {
        n0 n0Var = f365664v;
        if (n0Var != null) {
            NoteEditorUI noteEditorUI = (NoteEditorUI) n0Var.f365674h;
            noteEditorUI.getClass();
            noteEditorUI.d7(z16);
        }
    }

    public void a() {
        ((t0) t0.f344539d).h(new l0(this), "AddFavNoteSync");
    }

    public WXRTEditText b() {
        d dVar = ((NoteEditorUI) this.f365674h).C1;
        ArrayList arrayList = this.f365673g;
        dVar.getClass();
        if (arrayList != null) {
            arrayList.clear();
            synchronized (dVar) {
                List<pl4.c> list = dVar.f365597a;
                if (list != null) {
                    for (pl4.c cVar : list) {
                        WXRTEditText wXRTEditText = cVar.f328360f;
                        if (wXRTEditText != null) {
                            arrayList.add(wXRTEditText);
                        } else {
                            WXRTEditText wXRTEditText2 = cVar.f328358d;
                            if (wXRTEditText2 != null && cVar.f328359e != null) {
                                arrayList.add(wXRTEditText2);
                                arrayList.add(cVar.f328359e);
                            }
                            if (((LinkedList) cVar.f328361g).size() > 0) {
                                arrayList.addAll(cVar.f328361g);
                            }
                        }
                    }
                }
            }
        }
        ArrayList arrayList2 = this.f365673g;
        if (arrayList2 == null) {
            return null;
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            WXRTEditText wXRTEditText3 = (WXRTEditText) it.next();
            if (wXRTEditText3.hasFocus()) {
                return wXRTEditText3;
            }
        }
        return null;
    }

    public boolean c(WXRTEditText wXRTEditText, Class cls) {
        if (wXRTEditText != null && wXRTEditText.getEditTextType() == 0) {
            Iterator it = vl4.w.f384413g.iterator();
            while (it.hasNext()) {
                if (cls.isInstance((vl4.v) it.next())) {
                    return !r2.d(wXRTEditText.getText(), r2.c(wXRTEditText), vl4.u.SPAN_FLAGS).isEmpty();
                }
            }
        }
        return false;
    }

    public WXRTEditText d() {
        WXRTEditText wXRTEditTextB = b();
        if (wXRTEditTextB != null) {
            return wXRTEditTextB;
        }
        ArrayList arrayList = this.f365673g;
        return arrayList.size() >= 1 ? (WXRTEditText) arrayList.get(arrayList.size() - 1) : wXRTEditTextB;
    }

    public void f() {
        this.f365687u.d();
        this.f365675i = -1L;
        if (f365664v == this) {
            f365664v = null;
        }
    }

    public void g(vl4.v vVar, Object obj) {
        WXRTEditText wXRTEditTextB = b();
        if (wXRTEditTextB != null) {
            if (wXRTEditTextB.getEditTextType() == 0) {
                int i16 = wXRTEditTextB.getSelection().f365717d;
                int length = wXRTEditTextB.getText().length();
                if ((obj instanceof Boolean) && ((Boolean) obj).booleanValue() && i16 == length) {
                    wXRTEditTextB.v();
                    wXRTEditTextB.getText().append("\n");
                    wXRTEditTextB.B();
                    wXRTEditTextB.setSelection(i16);
                }
                wXRTEditTextB.s(vVar, obj);
            } else {
                wXRTEditTextB.N = true;
                wXRTEditTextB.M = vVar.b();
                wXRTEditTextB.getText().append("\n");
            }
        }
        n(wXRTEditTextB);
    }

    public void h(WXRTEditText wXRTEditText, Spannable spannable, Spannable spannable2, int i16, int i17, int i18, int i19) {
        View viewFindViewById;
        String strU = wXRTEditText.u(h0.f365651b);
        int editTextType = wXRTEditText.getEditTextType();
        x1 x1Var = this.f365674h;
        if (editTextType == 0) {
            pl4.c cVarL = ((NoteEditorUI) x1Var).C1.l(wXRTEditText.getRecyclerItemPosition());
            if (cVarL != null && cVarL.c() == 1) {
                int iH = (spannable2 == null ? 0 : xl4.c.h(spannable2.toString())) - (spannable == null ? 0 : xl4.c.h(spannable.toString()));
                if (((NoteEditorUI) x1Var).C1.f(iH, 0)) {
                    NoteEditorUI noteEditorUI = (NoteEditorUI) x1Var;
                    noteEditorUI.getClass();
                    noteEditorUI.j7();
                    NoteEditorUI noteEditorUI2 = (NoteEditorUI) x1Var;
                    noteEditorUI2.getClass();
                    noteEditorUI2.f3(wXRTEditText.getRecyclerItemPosition(), 0L);
                } else {
                    ((NoteEditorUI) x1Var).C1.h();
                    pl4.i iVar = (pl4.i) cVarL;
                    iVar.f328357c = i19;
                    iVar.f328407s = strU;
                    iVar.f328356b = true;
                    m2.j("MicroMsg.Note.NoteDataManager", "[onTextChanged] content = " + iVar.f328407s, null);
                    cVarL.f328362h = false;
                    d dVar = ((NoteEditorUI) x1Var).C1;
                    dVar.f365601e += iH;
                    m2.j("MicroMsg.Note.NoteDataManager", "[updateTextItemLength] mMaxTextLength = " + dVar.f365601e, null);
                }
            }
        } else {
            wXRTEditText.setText("");
            if (x8.K0(strU)) {
                return;
            }
            pl4.i iVar2 = new pl4.i();
            iVar2.f328407s = strU.equals("<br/>") ? "" : strU;
            j jVar = j.f365657a;
            d dataManager = ((NoteEditorUI) x1Var).C1;
            kotlin.jvm.internal.o.g(dataManager, "dataManager");
            if (!jVar.a(dataManager, wXRTEditText, strU, ph5.b0.c(iVar2))) {
                int iT = ((NoteEditorUI) x1Var).C1.t(iVar2, wXRTEditText, true, true, true, false, false);
                ((NoteEditorUI) x1Var).C1.e(iT - 1, iT + 1, true);
            }
        }
        wXRTEditText.setContentDescription(xl4.c.k(strU, wXRTEditText.getContext()));
        m0 m0Var = this.f365685s;
        if (m0Var == null || (viewFindViewById = ((com.tencent.mm.plugin.wenote.ui.nativenote.z) m0Var).f178098a.findViewById(R.id.fq)) == null) {
            return;
        }
        if (wXRTEditText.length() > 0) {
            viewFindViewById.setTag(R.id.nwn, "0");
        } else {
            viewFindViewById.setTag(R.id.nwn, "1");
        }
    }

    public void i(int i16, long j16) {
        NoteEditorUI noteEditorUI = (NoteEditorUI) this.f365674h;
        noteEditorUI.getClass();
        noteEditorUI.m7(i16, j16);
    }

    public void j(boolean z16, long j16) {
        NoteEditorUI noteEditorUI = (NoteEditorUI) this.f365674h;
        noteEditorUI.getClass();
        noteEditorUI.n7(z16, j16);
    }

    public void k(WXRTEditText wXRTEditText) {
        if (wXRTEditText.D == 0) {
            wXRTEditText.setTextSize(0, is4.a.h(wXRTEditText.getContext(), R.dimen.ia));
        }
        b.f365594d = wXRTEditText.getTextSize();
        wXRTEditText.f177920s = this;
        wXRTEditText.setRichTextEditing(null);
        wXRTEditText.setOnKeyListener(this.f365686t);
    }

    public final void l() {
        if (this.f365675i >= 0 || this.f365677k <= 0) {
            return;
        }
        this.f365687u.c(60000L, 60000L);
        boolean z16 = x8.f182599a;
        this.f365675i = SystemClock.elapsedRealtime();
        this.f365676j = ((NoteEditorUI) this.f365674h).C1.p(false);
    }

    public final synchronized void m(String str, boolean z16) {
        FavoriteOperationEvent favoriteOperationEvent = new FavoriteOperationEvent();
        ba baVar = favoriteOperationEvent.f51591g;
        baVar.f212390a = 19;
        baVar.f212393d = ((NoteEditorUI) this.f365674h).C1.n(str);
        ba baVar2 = favoriteOperationEvent.f51591g;
        if (baVar2.f212393d == null) {
            m2.e("MicroMsg.Note.WXRTManager", "updateNoteInfoStorage error, favProtoItem is null", null);
            return;
        }
        baVar2.f212391b = str;
        baVar2.f212394e = this.f365677k;
        baVar2.f212402m = z16 ? 1 : 0;
        baVar2.f212392c = "fav_update_note_storage";
        favoriteOperationEvent.e();
        if (z16) {
            this.f365680n = favoriteOperationEvent.f51591g.f212396g.getIntExtra("fav_note_item_status", -1);
            this.f365681o = favoriteOperationEvent.f51591g.f212396g.getStringExtra("fav_note_xml");
            this.f365682p = favoriteOperationEvent.f51591g.f212396g.getLongExtra("fav_note_item_updatetime", -1L);
        }
    }

    public void n(WXRTEditText wXRTEditText) {
        ((am4.t) this.f365678l).a(am4.s.Bold, c(wXRTEditText, vl4.b.class) && wXRTEditText.hasFocus());
        ((am4.t) this.f365678l).a(am4.s.Highlight, c(wXRTEditText, vl4.f.class) && wXRTEditText.hasFocus());
        ((am4.t) this.f365678l).a(am4.s.Paragraph_UL, c(wXRTEditText, vl4.c.class) && wXRTEditText.hasFocus());
        ((am4.t) this.f365678l).a(am4.s.Paragraph_OL, c(wXRTEditText, vl4.m.class) && wXRTEditText.hasFocus());
        ((am4.t) this.f365678l).a(am4.s.Paragraph_Todo, c(wXRTEditText, vl4.k.class) && wXRTEditText.hasFocus());
    }
}
