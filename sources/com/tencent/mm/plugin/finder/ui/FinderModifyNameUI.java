package com.tencent.mm.plugin.finder.ui;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.SpannableString;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.InputPanelFrameLayout;
import java.util.HashSet;
import java.util.regex.Matcher;
import kotlin.Metadata;
import wq4.k04;
import wq4.ta2;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\b\u0012\u0004\u0012\u00020\u00050\u0004B\u0007\u00a2\u0006\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"}, d2 = {"Lcom/tencent/mm/plugin/finder/ui/FinderModifyNameUI;", "Lcom/tencent/mm/plugin/finder/ui/MMFinderUI;", "Ly45/v;", "La45/e;", "Lpp2/xa;", "Lwq4/ta2;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class FinderModifyNameUI extends MMFinderUI implements y45.v, a45.e, pp2.xa {
    public static String M = rg0.j1.u().d().v(com.tencent.mm.storage.y2.USERINFO_FINDER_NICKNAME_MODIFY_WORD_STRING_SYNC, "");
    public static int N = rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_FINDER_NICKNAME_MODIFY_LIMIT_LENGTH_INT_SYNC, 20);
    public TextView A;
    public b32.s1 D;
    public int E;
    public ProgressDialog F;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public final kotlinx.coroutines.x0 f120965J;
    public String K;
    public final q9 L;

    /* renamed from: q, reason: collision with root package name */
    public TextView f120966q;

    /* renamed from: r, reason: collision with root package name */
    public EditText f120967r;

    /* renamed from: s, reason: collision with root package name */
    public TextView f120968s;

    /* renamed from: t, reason: collision with root package name */
    public Button f120969t;

    /* renamed from: u, reason: collision with root package name */
    public View f120970u;

    /* renamed from: v, reason: collision with root package name */
    public View f120971v;

    /* renamed from: w, reason: collision with root package name */
    public View f120972w;

    /* renamed from: x, reason: collision with root package name */
    public ScrollView f120973x;

    /* renamed from: y, reason: collision with root package name */
    public InputPanelFrameLayout f120974y;

    /* renamed from: z, reason: collision with root package name */
    public TextView f120975z;
    public String B = "";
    public final String C = "$nickname$";
    public int G = 400;
    public final int H = 12;

    public FinderModifyNameUI() {
        Object objA = kotlinx.coroutines.r3.a(null, 1, null);
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        this.f120965J = kotlinx.coroutines.y0.a(((kotlinx.coroutines.b3) objA).plus(kotlinx.coroutines.internal.b0.f293133a));
        this.K = "";
        this.L = new q9(this);
    }

    public static final void T6(FinderModifyNameUI finderModifyNameUI, String nickname) {
        String string;
        int i16 = finderModifyNameUI.E;
        String string2 = "";
        if (i16 != 1) {
            if (i16 != 2) {
                return;
            }
            if (com.tencent.mm.ui.tools.q3.f(nickname) > finderModifyNameUI.G) {
                string2 = finderModifyNameUI.getString(R.string.d0z, finderModifyNameUI.getString(R.string.f5h));
                kotlin.jvm.internal.o.f(string2, "getString(...)");
            }
            EditText editText = finderModifyNameUI.f120967r;
            if (editText == null) {
                kotlin.jvm.internal.o.o("edit");
                throw null;
            }
            Editable text = editText.getText();
            kotlin.jvm.internal.o.f(text, "getText(...)");
            int i17 = 0;
            for (int i18 = 0; i18 < text.length(); i18++) {
                if (text.charAt(i18) == '\n') {
                    i17++;
                }
            }
            if (i17 + 1 > finderModifyNameUI.H) {
                string = finderModifyNameUI.getString(R.string.d0x, finderModifyNameUI.getString(R.string.f5h));
                kotlin.jvm.internal.o.f(string, "getString(...)");
                string2 = string;
            }
        } else if (nickname.length() == 0) {
            string = finderModifyNameUI.getString(R.string.d0y, finderModifyNameUI.getString(R.string.er6));
            kotlin.jvm.internal.o.f(string, "getString(...)");
            string2 = string;
        }
        if (string2.length() > 0) {
            Y6(finderModifyNameUI, string2, null, null, 6, null);
            return;
        }
        int i19 = finderModifyNameUI.E;
        if (i19 == 1) {
            ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
            k32.q0 q0Var = k32.q0.f286042e;
            String str = finderModifyNameUI.K;
            q0Var.getClass();
            kotlin.jvm.internal.o.g(nickname, "nickname");
            ta2 ta2Var = new ta2();
            ta2Var.set(0, nickname);
            if (str != null) {
                k32.u0.b(q0Var, str, ta2Var, finderModifyNameUI, false, false, 24, null);
            }
            finderModifyNameUI.F = tw4.e1.P(finderModifyNameUI, "", finderModifyNameUI.getString(R.string.z_), true, false, null);
            return;
        }
        if (i19 != 2) {
            return;
        }
        b32.s1 s1Var = finderModifyNameUI.D;
        if (kotlin.jvm.internal.o.b(nickname, s1Var != null ? s1Var.L0() : null)) {
            finderModifyNameUI.finish();
            return;
        }
        com.tencent.mm.ui.widget.dialog.r3 r3VarP = tw4.e1.P(finderModifyNameUI, "", finderModifyNameUI.getString(R.string.z_), true, false, null);
        finderModifyNameUI.F = r3VarP;
        if (r3VarP != null) {
            r3VarP.show();
        }
        ((zl2.q) d05.z.f207384a.a(finderModifyNameUI).a(zl2.q.class)).C3(new com.tencent.mm.plugin.finder.assist.l9(nickname, null, null, false, false, 30, null), new ca(finderModifyNameUI, nickname));
    }

    public static /* synthetic */ void Y6(FinderModifyNameUI finderModifyNameUI, String str, String str2, String str3, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            str2 = null;
        }
        if ((i16 & 4) != 0) {
            str3 = null;
        }
        finderModifyNameUI.X6(str, str2, str3);
    }

    @Override // y45.v
    public void C2(boolean z16, int i16) {
        q9 q9Var = this.L;
        if (!z16) {
            View view = this.f120970u;
            if (view == null) {
                kotlin.jvm.internal.o.o("edtContainer");
                throw null;
            }
            view.removeOnLayoutChangeListener(q9Var);
            Button button = this.f120969t;
            if (button == null) {
                kotlin.jvm.internal.o.o("modifyBtn");
                throw null;
            }
            ViewGroup.LayoutParams layoutParams = button.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
            layoutParams2.bottomMargin = getResources().getDimensionPixelSize(R.dimen.f36474bu);
            Button button2 = this.f120969t;
            if (button2 == null) {
                kotlin.jvm.internal.o.o("modifyBtn");
                throw null;
            }
            button2.setLayoutParams(layoutParams2);
            View view2 = this.f120971v;
            if (view2 == null) {
                kotlin.jvm.internal.o.o("inputContainer");
                throw null;
            }
            ViewGroup.LayoutParams layoutParams3 = view2.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams3, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) layoutParams3;
            layoutParams4.height = -1;
            View view3 = this.f120971v;
            if (view3 == null) {
                kotlin.jvm.internal.o.o("inputContainer");
                throw null;
            }
            view3.setLayoutParams(layoutParams4);
            View view4 = this.f120971v;
            if (view4 == null) {
                kotlin.jvm.internal.o.o("inputContainer");
                throw null;
            }
            view4.requestLayout();
            View view5 = this.f120971v;
            if (view5 != null) {
                view5.scrollTo(0, 0);
                return;
            } else {
                kotlin.jvm.internal.o.o("inputContainer");
                throw null;
            }
        }
        StringBuilder sb6 = new StringBuilder("keyboardHeight ");
        sb6.append(i16);
        sb6.append(", inputContainer.height ");
        View view6 = this.f120971v;
        if (view6 == null) {
            kotlin.jvm.internal.o.o("inputContainer");
            throw null;
        }
        sb6.append(view6.getHeight());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderModifyNameUI", sb6.toString(), null);
        View view7 = this.f120970u;
        if (view7 == null) {
            kotlin.jvm.internal.o.o("edtContainer");
            throw null;
        }
        view7.addOnLayoutChangeListener(q9Var);
        Button button3 = this.f120969t;
        if (button3 == null) {
            kotlin.jvm.internal.o.o("modifyBtn");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams5 = button3.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams5, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams layoutParams6 = (LinearLayout.LayoutParams) layoutParams5;
        layoutParams6.bottomMargin = 0;
        Button button4 = this.f120969t;
        if (button4 == null) {
            kotlin.jvm.internal.o.o("modifyBtn");
            throw null;
        }
        button4.setLayoutParams(layoutParams6);
        View view8 = this.f120971v;
        if (view8 == null) {
            kotlin.jvm.internal.o.o("inputContainer");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams7 = view8.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams7, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams8 = (FrameLayout.LayoutParams) layoutParams7;
        layoutParams8.height = this.I - i16;
        View view9 = this.f120971v;
        if (view9 == null) {
            kotlin.jvm.internal.o.o("inputContainer");
            throw null;
        }
        view9.setLayoutParams(layoutParams8);
        View view10 = this.f120971v;
        if (view10 != null) {
            view10.requestLayout();
        } else {
            kotlin.jvm.internal.o.o("inputContainer");
            throw null;
        }
    }

    @Override // a45.e
    public void K5(String str) {
        TextView textView = this.f120968s;
        if (textView == null) {
            kotlin.jvm.internal.o.o("editLimit");
            throw null;
        }
        textView.setText(String.valueOf(U6()));
        TextView textView2 = this.f120968s;
        if (textView2 != null) {
            textView2.setTextColor(getResources().getColor(R.color.BW_0_Alpha_0_3));
        } else {
            kotlin.jvm.internal.o.o("editLimit");
            throw null;
        }
    }

    public final int U6() {
        int i16 = this.E;
        if (i16 == 1) {
            return N;
        }
        if (i16 != 2) {
            return Integer.MAX_VALUE;
        }
        return this.G;
    }

    public final void V6() {
        EditText editText = this.f120967r;
        if (editText == null) {
            kotlin.jvm.internal.o.o("edit");
            throw null;
        }
        int iG = com.tencent.mm.ui.tools.q3.g(wk5.n0.q0(editText.getText().toString()).toString());
        TextView textView = this.f120968s;
        if (textView == null) {
            kotlin.jvm.internal.o.o("editLimit");
            throw null;
        }
        textView.setText(getString(R.string.er7, Integer.valueOf(iG), Integer.valueOf(N / 2)));
        TextView textView2 = this.f120968s;
        if (textView2 == null) {
            kotlin.jvm.internal.o.o("editLimit");
            throw null;
        }
        if (textView2.getVisibility() == 4) {
            TextView textView3 = this.f120968s;
            if (textView3 != null) {
                textView3.setVisibility(0);
            } else {
                kotlin.jvm.internal.o.o("editLimit");
                throw null;
            }
        }
    }

    public final void W6() {
        q12.b bVarT = k12.a.T(k12.b.f285577e, this.K, false, 2, null);
        int i16 = bVarT != null ? bVarT.field_extFlag : 0;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderModifyNameUI", "user extFlag " + i16, null);
        if (this.E == 1) {
            boolean z16 = (i16 & 2) != 0;
            EditText editText = this.f120967r;
            if (editText == null) {
                kotlin.jvm.internal.o.o("edit");
                throw null;
            }
            editText.setEnabled(!z16);
            Button button = this.f120969t;
            if (button == null) {
                kotlin.jvm.internal.o.o("modifyBtn");
                throw null;
            }
            button.setEnabled(!z16);
            String nickNameModifyWord = M;
            kotlin.jvm.internal.o.f(nickNameModifyWord, "nickNameModifyWord");
            if (nickNameModifyWord.length() > 0) {
                TextView textView = this.A;
                if (textView == null) {
                    kotlin.jvm.internal.o.o("modifyCountTip");
                    throw null;
                }
                textView.setText(M);
                TextView textView2 = this.A;
                if (textView2 == null) {
                    kotlin.jvm.internal.o.o("modifyCountTip");
                    throw null;
                }
                textView2.setVisibility(0);
            }
            V6();
        }
    }

    public final void X6(String str, String str2, String str3) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderModifyNameUI", "showError " + str, null);
        Matcher matcher = pp2.r.f329563a.matcher(str);
        if (matcher.find()) {
            String strGroup = matcher.group(1);
            if (strGroup == null) {
                strGroup = "";
            }
            String str4 = strGroup;
            StringBuilder sb6 = new StringBuilder();
            if (matcher.start(0) > 0) {
                String strSubstring = str.substring(0, matcher.start(0));
                kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
                sb6.append(strSubstring);
            }
            sb6.append(str4);
            if (matcher.end(0) < str.length()) {
                String strSubstring2 = str.substring(matcher.end(0), str.length());
                kotlin.jvm.internal.o.f(strSubstring2, "substring(...)");
                sb6.append(strSubstring2);
            }
            String string = sb6.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            int iStart = matcher.start(0);
            int length = str4.length() + iStart;
            SpannableString spannableString = new SpannableString(string);
            spannableString.setSpan(new com.tencent.mm.plugin.finder.view.rj(str4, getContext().getResources().getColor(R.color.f35365a5), getContext().getResources().getColor(R.color.Link_Alpha_0_6), false, false, new da(str2, str3), 16, null), iStart, length, 17);
            TextView textView = this.f120975z;
            if (textView == null) {
                kotlin.jvm.internal.o.o("topErrorTip");
                throw null;
            }
            textView.setText(spannableString);
            TextView textView2 = this.f120975z;
            if (textView2 == null) {
                kotlin.jvm.internal.o.o("topErrorTip");
                throw null;
            }
            textView2.setOnTouchListener(new com.tencent.mm.plugin.finder.assist.h8(spannableString, textView2));
        } else {
            TextView textView3 = this.f120975z;
            if (textView3 == null) {
                kotlin.jvm.internal.o.o("topErrorTip");
                throw null;
            }
            textView3.setText(str);
        }
        TextView textView4 = this.f120975z;
        if (textView4 != null) {
            textView4.setVisibility(0);
        } else {
            kotlin.jvm.internal.o.o("topErrorTip");
            throw null;
        }
    }

    @Override // a45.e
    public void f1(String str) {
        int iB = com.tencent.mm.ui.tools.q3.b(U6(), str);
        TextView textView = this.f120968s;
        if (textView == null) {
            kotlin.jvm.internal.o.o("editLimit");
            throw null;
        }
        textView.setText(String.valueOf(iB));
        TextView textView2 = this.f120968s;
        if (textView2 == null) {
            kotlin.jvm.internal.o.o("editLimit");
            throw null;
        }
        textView2.setTextColor(getResources().getColor(R.color.BW_0_Alpha_0_3));
        int iU6 = (int) (U6() * 0.1f);
        if (iU6 < 1) {
            iU6 = 1;
        }
        if (iB <= iU6) {
            TextView textView3 = this.f120968s;
            if (textView3 == null) {
                kotlin.jvm.internal.o.o("editLimit");
                throw null;
            }
            textView3.setVisibility(0);
        } else {
            TextView textView4 = this.f120968s;
            if (textView4 == null) {
                kotlin.jvm.internal.o.o("editLimit");
                throw null;
            }
            textView4.setVisibility(4);
        }
        TextView textView5 = this.f120975z;
        if (textView5 == null) {
            kotlin.jvm.internal.o.o("topErrorTip");
            throw null;
        }
        textView5.setText("");
        TextView textView6 = this.f120975z;
        if (textView6 != null) {
            textView6.setVisibility(8);
        } else {
            kotlin.jvm.internal.o.o("topErrorTip");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.b3e;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0078  */
    @Override // pp2.xa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void i5(java.lang.Object r14, wq4.ns0 r15) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 408
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.ui.FinderModifyNameUI.i5(java.lang.Object, wq4.ns0):void");
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle("");
        setActionbarColor(getResources().getColor(R.color.aaw));
        getController().W0(this, getResources().getColor(R.color.aaw));
        View viewFindViewById = findViewById(R.id.f41396ft1);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f120970u = viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.f41086ei1);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f120971v = viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.f41397ft2);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f120966q = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.ec8);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f120967r = (EditText) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.ec_);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f120968s = (TextView) viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.d9d);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f120972w = viewFindViewById6;
        View viewFindViewById7 = findViewById(R.id.f41395ft0);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        this.f120969t = (Button) viewFindViewById7;
        View viewFindViewById8 = findViewById(R.id.jps);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        this.A = (TextView) viewFindViewById8;
        View viewFindViewById9 = findViewById(R.id.mc9);
        kotlin.jvm.internal.o.f(viewFindViewById9, "findViewById(...)");
        this.f120973x = (ScrollView) viewFindViewById9;
        View viewFindViewById10 = findViewById(R.id.hdq);
        kotlin.jvm.internal.o.f(viewFindViewById10, "findViewById(...)");
        this.f120974y = (InputPanelFrameLayout) viewFindViewById10;
        View viewFindViewById11 = findViewById(R.id.ofn);
        kotlin.jvm.internal.o.f(viewFindViewById11, "findViewById(...)");
        this.f120975z = (TextView) viewFindViewById11;
        Button button = this.f120969t;
        if (button == null) {
            kotlin.jvm.internal.o.o("modifyBtn");
            throw null;
        }
        button.setOnClickListener(new s9(this));
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        kotlin.jvm.internal.f0 f0Var = new kotlin.jvm.internal.f0();
        f0Var.f292775d = -1;
        x9 x9Var = new x9(this, f0Var, h0Var);
        EditText editText = this.f120967r;
        if (editText == null) {
            kotlin.jvm.internal.o.o("edit");
            throw null;
        }
        editText.addTextChangedListener(x9Var);
        EditText editText2 = this.f120967r;
        if (editText2 == null) {
            kotlin.jvm.internal.o.o("edit");
            throw null;
        }
        editText2.setOnTouchListener(new t9(this));
        setBackBtn(new u9(this));
        InputPanelFrameLayout inputPanelFrameLayout = this.f120974y;
        if (inputPanelFrameLayout == null) {
            kotlin.jvm.internal.o.o("inputPanel");
            throw null;
        }
        inputPanelFrameLayout.setExternalListener(this);
        int i16 = this.E;
        if (i16 == 1) {
            EditText editText3 = this.f120967r;
            if (editText3 == null) {
                kotlin.jvm.internal.o.o("edit");
                throw null;
            }
            editText3.setMaxLines(2);
            EditText editText4 = this.f120967r;
            if (editText4 == null) {
                kotlin.jvm.internal.o.o("edit");
                throw null;
            }
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            AppCompatActivity context = getContext();
            b32.s1 s1Var = this.D;
            String strG0 = s1Var != null ? s1Var.G0() : null;
            ((w90.e) xVar).getClass();
            editText4.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, strG0));
            TextView textView = this.f120966q;
            if (textView == null) {
                kotlin.jvm.internal.o.o("titleTv");
                throw null;
            }
            textView.setText(getString(R.string.eop));
            EditText editText5 = this.f120967r;
            if (editText5 == null) {
                kotlin.jvm.internal.o.o("edit");
                throw null;
            }
            editText5.setHint(getString(R.string.eop));
        } else if (i16 == 2) {
            TextView textView2 = this.f120966q;
            if (textView2 == null) {
                kotlin.jvm.internal.o.o("titleTv");
                throw null;
            }
            textView2.setText(getString(R.string.eoq));
            EditText editText6 = this.f120967r;
            if (editText6 == null) {
                kotlin.jvm.internal.o.o("edit");
                throw null;
            }
            editText6.setHint(getString(R.string.eoq));
            EditText editText7 = this.f120967r;
            if (editText7 == null) {
                kotlin.jvm.internal.o.o("edit");
                throw null;
            }
            editText7.setMaxLines(5);
            EditText editText8 = this.f120967r;
            if (editText8 == null) {
                kotlin.jvm.internal.o.o("edit");
                throw null;
            }
            x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
            AppCompatActivity context2 = getContext();
            b32.s1 s1Var2 = this.D;
            String str = s1Var2 != null ? s1Var2.field_signature : null;
            ((w90.e) xVar2).getClass();
            editText8.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context2, str));
        }
        W6();
        EditText editText9 = this.f120967r;
        if (editText9 == null) {
            kotlin.jvm.internal.o.o("edit");
            throw null;
        }
        editText9.requestFocus();
        View view = this.f120971v;
        if (view != null) {
            view.post(new v9(this));
        } else {
            kotlin.jvm.internal.o.o("inputContainer");
            throw null;
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        k04 k04Var;
        super.onActivityResult(i16, i17, intent);
        if (i16 == 20001) {
            showVKB();
            if (intent == null || i17 != -1) {
                return;
            }
            byte[] byteArrayExtra = intent.getByteArrayExtra("key_select_contact");
            if (byteArrayExtra != null) {
                try {
                    k04Var = new k04();
                    k04Var.parseFrom(byteArrayExtra);
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderModifyNameUI", "onActivityResult LocalFinderAtContact parseFrom:%s", e16.getMessage());
                }
            } else {
                k04Var = null;
            }
            if (k04Var == null || com.tencent.mm.sdk.platformtools.x8.K0(k04Var.getString(2))) {
                return;
            }
            EditText editText = this.f120967r;
            if (editText == null) {
                kotlin.jvm.internal.o.o("edit");
                throw null;
            }
            int selectionEnd = editText.getSelectionEnd();
            EditText editText2 = this.f120967r;
            if (editText2 == null) {
                kotlin.jvm.internal.o.o("edit");
                throw null;
            }
            String string = editText2.getText().toString();
            if (this.E == 2) {
                EditText editText3 = this.f120967r;
                if (editText3 == null) {
                    kotlin.jvm.internal.o.o("edit");
                    throw null;
                }
                int selectionEnd2 = editText3.getSelectionEnd();
                if (selectionEnd2 > 0) {
                    int i18 = selectionEnd2 - 1;
                    boolean z16 = true;
                    while (i18 >= 0 && z16) {
                        EditText editText4 = this.f120967r;
                        if (editText4 == null) {
                            kotlin.jvm.internal.o.o("edit");
                            throw null;
                        }
                        if (editText4.getText().toString().charAt(i18) == '@') {
                            i18--;
                        } else {
                            z16 = false;
                        }
                    }
                    selectionEnd = i18 + 1;
                    if (selectionEnd > string.length()) {
                        selectionEnd = string.length();
                    }
                    String strSubstring = string.substring(0, selectionEnd);
                    kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
                    String strSubstring2 = string.substring(selectionEnd2, string.length());
                    kotlin.jvm.internal.o.f(strSubstring2, "substring(...)");
                    string = strSubstring.concat(strSubstring2);
                }
            }
            if (selectionEnd > string.length()) {
                selectionEnd = string.length();
            }
            StringBuilder sb6 = new StringBuilder();
            String strSubstring3 = string.substring(0, selectionEnd);
            kotlin.jvm.internal.o.f(strSubstring3, "substring(...)");
            sb6.append(strSubstring3);
            sb6.append('@');
            sb6.append(k04Var.getString(2));
            sb6.append(' ');
            String strSubstring4 = string.substring(selectionEnd, string.length());
            kotlin.jvm.internal.o.f(strSubstring4, "substring(...)");
            sb6.append(strSubstring4);
            String string2 = sb6.toString();
            String string3 = k04Var.getString(2);
            int length = selectionEnd + (string3 != null ? string3.length() : 0) + 2;
            EditText editText5 = this.f120967r;
            if (editText5 == null) {
                kotlin.jvm.internal.o.o("edit");
                throw null;
            }
            editText5.setText(string2);
            EditText editText6 = this.f120967r;
            if (editText6 != null) {
                editText6.setSelection(length);
            } else {
                kotlin.jvm.internal.o.o("edit");
                throw null;
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        String stringExtra = getIntent().getStringExtra("finder_username");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.K = stringExtra;
        if (stringExtra.length() == 0) {
            AppCompatActivity context = getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            this.K = np2.c.e(context);
        }
        this.D = b32.h.f11556a.b(this.K);
        this.E = getIntent().getIntExtra("key_scene", 0);
        initView();
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        kotlinx.coroutines.l.d(this.f120965J, null, null, new p9(this, null), 3, null);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet set) {
        kotlin.jvm.internal.o.g(set, "set");
        super.superImportUIComponents(set);
        set.add(h12.h1.class);
        set.add(zl2.q.class);
    }

    @Override // a45.e
    public void z0(String str) {
        TextView textView = this.f120968s;
        if (textView == null) {
            kotlin.jvm.internal.o.o("editLimit");
            throw null;
        }
        textView.setText("0");
        TextView textView2 = this.f120968s;
        if (textView2 == null) {
            kotlin.jvm.internal.o.o("editLimit");
            throw null;
        }
        textView2.setVisibility(0);
        TextView textView3 = this.f120968s;
        if (textView3 != null) {
            textView3.setTextColor(getResources().getColor(R.color.Red_100));
        } else {
            kotlin.jvm.internal.o.o("editLimit");
            throw null;
        }
    }
}
