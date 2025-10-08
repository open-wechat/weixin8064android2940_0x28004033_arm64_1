package vi2;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Point;
import android.text.Editable;
import android.text.SpannableString;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.post.PostMainUIC;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.c70;
import com.tencent.mm.plugin.finder.view.FinderPostEditText;
import com.tencent.mm.plugin.finder.view.FinderPostFooter;
import com.tencent.mm.plugin.finder.view.FinderPostTextModifyView;
import com.tencent.mm.plugin.finder.view.hf;
import com.tencent.mm.plugin.finder.view.ko;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.kk;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.wj;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import sf2.n6;
import sf2.p6;
import tw4.d5;
import wq4.k04;

/* loaded from: classes2.dex */
public final class u0 extends UIComponent implements hf, b32.k1, ko {
    public boolean A;
    public int B;
    public int C;
    public String D;
    public int E;
    public int F;
    public FinderPostTextModifyView G;
    public boolean H;
    public int I;

    /* renamed from: J */
    public r55.t f382394J;
    public r55.t K;
    public r L;

    /* renamed from: d */
    public View f382395d;

    /* renamed from: e */
    public FinderPostEditText f382396e;

    /* renamed from: f */
    public TextView f382397f;

    /* renamed from: g */
    public FinderPostFooter f382398g;

    /* renamed from: h */
    public View f382399h;

    /* renamed from: i */
    public TextView f382400i;

    /* renamed from: m */
    public RelativeLayout f382401m;

    /* renamed from: n */
    public FinderPostEditText f382402n;

    /* renamed from: o */
    public TextView f382403o;

    /* renamed from: p */
    public ImageView f382404p;

    /* renamed from: q */
    public View f382405q;

    /* renamed from: r */
    public TextView f382406r;

    /* renamed from: s */
    public boolean f382407s;

    /* renamed from: t */
    public boolean f382408t;

    /* renamed from: u */
    public int f382409u;

    /* renamed from: v */
    public io2.u f382410v;

    /* renamed from: w */
    public int f382411w;

    /* renamed from: x */
    public d5 f382412x;

    /* renamed from: y */
    public final oh5.g f382413y;

    /* renamed from: z */
    public final oh5.g f382414z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f382407s = true;
        this.f382408t = true;
        this.f382411w = -1;
        oh5.i iVar = oh5.i.f319905f;
        this.f382413y = oh5.h.b(iVar, new p0(activity));
        this.f382414z = oh5.h.b(iVar, new q0(activity));
        this.D = "";
        p6 p6Var = p6.f355522d;
    }

    public final void B3(String str, String str2) {
        String string;
        int selectionStart = J3().getSelectionStart();
        String string2 = J3().getText().toString();
        int length = str2.length() > 0 ? selectionStart - str2.length() : 0;
        if (selectionStart == 0) {
            string = str + string2;
        } else if (selectionStart == string2.length()) {
            if (length > 0) {
                StringBuilder sb6 = new StringBuilder();
                String strSubstring = string2.substring(0, length);
                kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
                sb6.append(strSubstring);
                sb6.append(str);
                String strSubstring2 = string2.substring(length + 1, string2.length());
                kotlin.jvm.internal.o.f(strSubstring2, "substring(...)");
                sb6.append(strSubstring2);
                string = sb6.toString();
            } else {
                string = string2 + str;
            }
        } else if (length > 0) {
            StringBuilder sb7 = new StringBuilder();
            String strSubstring3 = string2.substring(0, length);
            kotlin.jvm.internal.o.f(strSubstring3, "substring(...)");
            sb7.append(strSubstring3);
            sb7.append(str);
            String strSubstring4 = string2.substring(length + 1, string2.length());
            kotlin.jvm.internal.o.f(strSubstring4, "substring(...)");
            sb7.append(strSubstring4);
            string = sb7.toString();
        } else {
            StringBuilder sb8 = new StringBuilder();
            String strSubstring5 = string2.substring(0, selectionStart);
            kotlin.jvm.internal.o.f(strSubstring5, "substring(...)");
            sb8.append(strSubstring5);
            sb8.append(str);
            String strSubstring6 = string2.substring(selectionStart, string2.length());
            kotlin.jvm.internal.o.f(strSubstring6, "substring(...)");
            sb8.append(strSubstring6);
            string = sb8.toString();
        }
        this.f382411w = length > 0 ? length + str.length() : selectionStart + str.length();
        FinderPostEditText finderPostEditTextJ3 = J3();
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Activity context = getContext();
        ((w90.e) xVar).getClass();
        finderPostEditTextJ3.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, string));
        J3().requestFocus();
        J3().setSelection(this.f382411w);
    }

    public final void C3() {
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        ((PostMainUIC) d05.z.f207384a.a(activity).a(PostMainUIC.class)).F3();
    }

    public final void D3(int i16) {
        if (T3()) {
            return;
        }
        oh5.g gVar = c70.f119444a;
        int iIntValue = ((Number) ((o32.g) ((oh5.n) c70.f119445b).getValue()).p()).intValue();
        boolean zU3 = U3();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.PostEditUIC", "[checkShowShortTitle] textLimit=" + iIntValue + " textCount=" + i16 + " enableShortTitle=" + zU3, null);
        if (!zU3) {
            RelativeLayout relativeLayout = this.f382401m;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(8);
                return;
            } else {
                kotlin.jvm.internal.o.o("shortTitleLayout");
                throw null;
            }
        }
        if (i16 > iIntValue) {
            RelativeLayout relativeLayout2 = this.f382401m;
            if (relativeLayout2 == null) {
                kotlin.jvm.internal.o.o("shortTitleLayout");
                throw null;
            }
            if (relativeLayout2.getVisibility() == 8) {
                RelativeLayout relativeLayout3 = this.f382401m;
                if (relativeLayout3 == null) {
                    kotlin.jvm.internal.o.o("shortTitleLayout");
                    throw null;
                }
                relativeLayout3.setVisibility(0);
                RelativeLayout relativeLayout4 = this.f382401m;
                if (relativeLayout4 != null) {
                    relativeLayout4.post(new x(this));
                } else {
                    kotlin.jvm.internal.o.o("shortTitleLayout");
                    throw null;
                }
            }
        }
    }

    public final void E3(r55.t tVar) {
        if (tVar != null) {
            tVar.h();
        }
        if (tVar != null) {
            tVar.H = true;
        }
        if (tVar != null) {
            tVar.I = true;
        }
        if (tVar != null) {
            tVar.f();
        }
    }

    public final com.tencent.mm.plugin.finder.assist.n0 F3(int i16, int i17) {
        Object next;
        Iterator it = Q3().b().f271714c.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            com.tencent.mm.plugin.finder.assist.n0 n0Var = (com.tencent.mm.plugin.finder.assist.n0) next;
            if (i16 >= n0Var.f96926a && i17 <= n0Var.f96927b) {
                break;
            }
        }
        return (com.tencent.mm.plugin.finder.assist.n0) next;
    }

    public final String G3() {
        List<n6> deleteList;
        if (!T3()) {
            return wk5.n0.s0(J3().getText().toString()).toString();
        }
        String string = wk5.n0.s0(I3().getText().toString()).toString();
        FinderPostTextModifyView finderPostTextModifyView = this.G;
        if (finderPostTextModifyView == null || (deleteList = finderPostTextModifyView.getDeleteList()) == null) {
            return string;
        }
        for (n6 n6Var : deleteList) {
            string = wk5.n0.U(string, n6Var.f355489c, n6Var.f355490d).toString();
        }
        return string;
    }

    public final TextView I3() {
        TextView textView = this.f382400i;
        if (textView != null) {
            return textView;
        }
        kotlin.jvm.internal.o.o("descModTv");
        throw null;
    }

    public final FinderPostEditText J3() {
        FinderPostEditText finderPostEditText = this.f382396e;
        if (finderPostEditText != null) {
            return finderPostEditText;
        }
        kotlin.jvm.internal.o.o("descTv");
        throw null;
    }

    public final FinderPostFooter K3() {
        FinderPostFooter finderPostFooter = this.f382398g;
        if (finderPostFooter != null) {
            return finderPostFooter;
        }
        kotlin.jvm.internal.o.o("footer");
        throw null;
    }

    @Override // b32.k1
    public void L0(q12.b account) {
        kotlin.jvm.internal.o.g(account, "account");
        D3(this.B);
    }

    public final View L3() {
        View view = this.f382399h;
        if (view != null) {
            return view;
        }
        kotlin.jvm.internal.o.o("footerContainer");
        throw null;
    }

    public final String M3() {
        a20 a20Var = a20.f118939a;
        String strD = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("FinderPostShortValidTokenList");
        if (strD == null) {
            strD = "";
        }
        if (x8.K0(strD)) {
            strD = "\u300a_\u300b_\"_\u201c_\u201d__:_\uff1a_+_?_\uff1f_%_\u2103_ _";
        }
        return wk5.i0.r("[^a-zA-Z0-9\u4e00-\u9fa5#]", "#", wk5.i0.r(strD, "_", "", false), false);
    }

    public final String N3() {
        String string;
        if (T3()) {
            CharSequence text = O3().getText();
            if (text == null || (string = text.toString()) == null) {
                return "";
            }
        } else {
            Editable text2 = P3().getText();
            if (text2 == null || (string = text2.toString()) == null) {
                return "";
            }
        }
        return string;
    }

    public final TextView O3() {
        TextView textView = this.f382406r;
        if (textView != null) {
            return textView;
        }
        kotlin.jvm.internal.o.o("shortTitleModTv");
        throw null;
    }

    public final FinderPostEditText P3() {
        FinderPostEditText finderPostEditText = this.f382402n;
        if (finderPostEditText != null) {
            return finderPostEditText;
        }
        kotlin.jvm.internal.o.o("shortTitleTv");
        throw null;
    }

    public final io2.u Q3() {
        io2.u uVar = this.f382410v;
        if (uVar != null) {
            return uVar;
        }
        kotlin.jvm.internal.o.o("styleManager");
        throw null;
    }

    public final r55.t R3(TextView textView, p6 p6Var) {
        int dimensionPixelSize = (getContext().getResources().getDimensionPixelSize(R.dimen.u_) - ((int) ((textView.getPaint().getFontMetrics().bottom - textView.getPaint().getFontMetrics().top) / 4))) + getContext().getResources().getDimensionPixelSize(R.dimen.dv);
        o55.r rVar = new o55.r(getContext(), textView);
        rVar.C = true;
        rVar.Q = false;
        rVar.f316751y = new y(this);
        rVar.f316750x = new z(this, p6Var);
        rVar.L = a0.f382177d;
        r55.m mVar = new r55.m(textView, rVar, null, null, null);
        mVar.f342633g = R.color.a3y;
        mVar.f342632f = R.color.j6;
        int i16 = -dimensionPixelSize;
        kk.a("SelectableTextHelper", "setMenuAdjustY:%s", Integer.valueOf(i16));
        mVar.f342636j = i16;
        r55.t tVar = new r55.t(mVar);
        tVar.f342683y = textView.length();
        tVar.f342662d = new i0(this, tVar, textView, getResources().getDimensionPixelSize(R.dimen.dv), p6Var);
        return tVar;
    }

    public final void S3(View view, String str, int i16) {
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).pe(view, str);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(view, i16, 25496);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).da(view, new l0(this));
    }

    public final boolean T3() {
        return 1 == this.C;
    }

    public final boolean U3() {
        b32.s1 s1VarB = b32.h.f11556a.b(np2.c.e(getActivity()));
        long j16 = s1VarB != null ? s1VarB.field_additionalFlag : 0L;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.PostEditUIC", "[isShortTitleEnable] additionalFlag=" + j16, null);
        if ((j16 & 8) == 8) {
            return true;
        }
        oh5.g gVar = c70.f119444a;
        return ((Number) ((o32.g) ((oh5.n) c70.f119448e).getValue()).p()).intValue() == 1;
    }

    public final void V3(boolean z16) throws Resources.NotFoundException {
        View contentView;
        int[] iArr = new int[2];
        FinderPostTextModifyView finderPostTextModifyView = this.G;
        if (finderPostTextModifyView != null && (contentView = finderPostTextModifyView.getContentView()) != null) {
            contentView.getLocationInWindow(iArr);
        }
        int i16 = iArr[1];
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        PostMainUIC postMainUIC = (PostMainUIC) d05.z.f207384a.a(activity).a(PostMainUIC.class);
        int i17 = this.I;
        postMainUIC.getClass();
        Point point = new Point();
        postMainUIC.getActivity().getWindowManager().getDefaultDisplay().getSize(point);
        int dimensionPixelSize = postMainUIC.getResources().getDimensionPixelSize(R.dimen.cn);
        postMainUIC.m4((point.y - i16) + dimensionPixelSize);
        int i18 = (i17 - i16) + (dimensionPixelSize * 2);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPostUI", "[checkBottomAndScroll] selectY:" + i17 + " bottomY:" + i16 + " offset:" + i18, null);
        if (z16) {
            View view = postMainUIC.f115611h;
            if (view != null) {
                view.post(new v2(postMainUIC, i18));
            } else {
                kotlin.jvm.internal.o.o("bottomSpace");
                throw null;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void W3(String oldStr, String newStr, int i16, int i17, p6 textType, boolean z16, boolean z17) {
        FinderPostTextModifyView finderPostTextModifyView;
        kotlin.jvm.internal.o.g(oldStr, "oldStr");
        kotlin.jvm.internal.o.g(newStr, "newStr");
        kotlin.jvm.internal.o.g(textType, "textType");
        p6 p6Var = p6.f355523e;
        E3(textType == p6Var ? this.f382394J : this.K);
        AppCompatActivity activity = getActivity();
        MMActivity mMActivity = activity instanceof MMActivity ? (MMActivity) activity : null;
        if (mMActivity != null) {
            mMActivity.hideVKB();
        }
        TextView textViewI3 = textType == p6Var ? I3() : O3();
        float dimension = textType == p6Var ? getContext().getResources().getDimension(R.dimen.r) : getContext().getResources().getDimension(R.dimen.gz);
        CharSequence text = textViewI3.getText();
        if (z16) {
            SpannableString spannableString = text instanceof SpannableString ? (SpannableString) text : null;
            if (spannableString != null) {
                for (Object obj : spannableString.getSpans(0, spannableString.length(), tw4.g.class)) {
                    spannableString.removeSpan((tw4.g) obj);
                }
            }
        }
        int length = i17 > text.length() ? text.length() : i17;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.PostEditUIC", "[onModify] text.length:" + text.length() + " oldStr:" + oldStr + " newStr:" + newStr + " start:" + i16 + " end:" + i17 + " realEnd:" + length + " isRevert:" + z16, null);
        String string = text.subSequence(0, i16).toString();
        String string2 = text.subSequence(length, text.length()).toString();
        StringBuilder sb6 = new StringBuilder();
        sb6.append(string);
        sb6.append(newStr);
        sb6.append(string2);
        String element = sb6.toString();
        StringBuilder sb7 = new StringBuilder("[onModify] preStr:");
        sb7.append(string);
        sb7.append(" realStr:");
        sb7.append(newStr);
        sb7.append(" after:");
        sb7.append(string2);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.PostEditUIC", sb7.toString(), null);
        FinderPostTextModifyView finderPostTextModifyView2 = this.G;
        if (finderPostTextModifyView2 != null) {
            Iterator it = ((ArrayList) finderPostTextModifyView2.c(textType)).iterator();
            while (it.hasNext()) {
                n6 n6Var = (n6) it.next();
                int color = n6Var.f355492f == sf2.a.f355240f ? getContext().getResources().getColor(R.color.Red_Alpha_0_3) : getContext().getResources().getColor(R.color.a3y);
                kotlin.jvm.internal.o.f(element, "element");
                int i18 = n6Var.f355489c;
                int i19 = n6Var.f355490d;
                SpannableString spannableString2 = new SpannableString(element);
                spannableString2.setSpan(new tw4.g(textViewI3, color, i18, i19), i18, i19, 33);
                element = spannableString2;
            }
        }
        ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).getClass();
        textViewI3.setText(com.tencent.mm.pluginsdk.ui.span.a0.n(getContext(), element, dimension));
        if (!z17 || (finderPostTextModifyView = this.G) == null) {
            return;
        }
        finderPostTextModifyView.post(new n0(this));
    }

    public final void X3(int i16, Intent intent, boolean z16) {
        String string;
        int length;
        int selectionEnd;
        FinderPostTextModifyView finderPostTextModifyView;
        if (intent != null) {
            boolean z17 = true;
            int intExtra = intent.getIntExtra("key_scene", 1);
            if (i16 != -1) {
                Q3().b().d(0, "");
                if (intExtra == 2) {
                    String string2 = J3().getText().toString();
                    int selectionEnd2 = J3().getSelectionEnd();
                    if (selectionEnd2 > 0) {
                        int i17 = selectionEnd2 - 1;
                        boolean z18 = true;
                        while (i17 >= 0 && z18) {
                            if (J3().getText().toString().charAt(i17) == '@') {
                                i17--;
                            } else {
                                z18 = false;
                            }
                        }
                        int length2 = i17 + 1;
                        if (length2 > string2.length()) {
                            length2 = string2.length();
                        }
                        String strSubstring = string2.substring(0, length2);
                        kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
                        String strSubstring2 = string2.substring(selectionEnd2, string2.length());
                        kotlin.jvm.internal.o.f(strSubstring2, "substring(...)");
                        J3().setText(strSubstring.concat(strSubstring2));
                        J3().setSelection(length2);
                        return;
                    }
                    return;
                }
                return;
            }
            int intExtra2 = intent.getIntExtra("key_source", 2);
            byte[] byteArrayExtra = intent.getByteArrayExtra("key_select_contact");
            k04 k04Var = null;
            if (byteArrayExtra != null) {
                try {
                    k04 k04Var2 = new k04();
                    k04Var2.parseFrom(byteArrayExtra);
                    k04Var = k04Var2;
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("Finder.PostEditUIC", "onActivityResult LocalFinderAtContact parseFrom:%s", e16.getMessage());
                }
            }
            io2.d dVarB = Q3().b();
            if (k04Var == null || (string = k04Var.getString(2)) == null) {
                string = "";
            }
            dVarB.d(intExtra2, string);
            Q3().b().a(k04Var);
            if (k04Var != null) {
                if (T3()) {
                    String string3 = k04Var.getString(2);
                    if (string3 != null && string3.length() != 0) {
                        z17 = false;
                    }
                    if (z17) {
                        return;
                    }
                    String string4 = k04Var.getString(2);
                    String strConcat = "@".concat(string4 != null ? string4 : "");
                    if (kotlin.jvm.internal.o.b(strConcat, this.D) || (finderPostTextModifyView = this.G) == null) {
                        return;
                    }
                    finderPostTextModifyView.h(strConcat, this.D, this.E, this.F, p6.f355523e, k04Var);
                    return;
                }
                if (x8.K0(k04Var.getString(2))) {
                    return;
                }
                int selectionEnd3 = J3().getSelectionEnd();
                String string5 = J3().getText().toString();
                if (intExtra == 2 && (selectionEnd = J3().getSelectionEnd()) > 0) {
                    int i18 = selectionEnd - 1;
                    boolean z19 = true;
                    while (i18 >= 0 && z19) {
                        if (J3().getText().toString().charAt(i18) == '@') {
                            i18--;
                        } else {
                            z19 = false;
                        }
                    }
                    selectionEnd3 = i18 + 1;
                    if (selectionEnd3 > string5.length()) {
                        selectionEnd3 = string5.length();
                    }
                    String strSubstring3 = string5.substring(0, selectionEnd3);
                    kotlin.jvm.internal.o.f(strSubstring3, "substring(...)");
                    String strSubstring4 = string5.substring(selectionEnd, string5.length());
                    kotlin.jvm.internal.o.f(strSubstring4, "substring(...)");
                    string5 = strSubstring3.concat(strSubstring4);
                }
                if (selectionEnd3 > string5.length()) {
                    selectionEnd3 = string5.length();
                }
                String strSubstring5 = string5.substring(0, selectionEnd3);
                kotlin.jvm.internal.o.f(strSubstring5, "substring(...)");
                if (z16) {
                    strSubstring5 = strSubstring5.concat("@");
                }
                StringBuilder sb6 = new StringBuilder();
                sb6.append(strSubstring5);
                sb6.append(k04Var.getString(2));
                sb6.append(' ');
                String strSubstring6 = string5.substring(selectionEnd3, string5.length());
                kotlin.jvm.internal.o.f(strSubstring6, "substring(...)");
                sb6.append(strSubstring6);
                String string6 = sb6.toString();
                if (z16) {
                    String string7 = k04Var.getString(2);
                    length = selectionEnd3 + (string7 != null ? string7.length() : 0) + 2;
                } else {
                    String string8 = k04Var.getString(2);
                    length = selectionEnd3 + (string8 != null ? string8.length() : 0) + 1;
                }
                FinderPostEditText finderPostEditTextJ3 = J3();
                x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
                Activity context = getContext();
                ((w90.e) xVar).getClass();
                finderPostEditTextJ3.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, string6));
                J3().setSelection(length);
            }
        }
    }

    public final z4 Y3() {
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a(activity).a(z4.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        return (z4) c1VarA;
    }

    public final void a4(int i16) {
        if (i16 == 0) {
            J3().setMaxHeight((int) getContext().getResources().getDimension(R.dimen.by));
            return;
        }
        int i17 = nk.b(getContext()).y;
        int i18 = nk.i(getContext(), -1);
        View view = this.f382405q;
        if (view == null) {
            kotlin.jvm.internal.o.o("header");
            throw null;
        }
        int height = view.getHeight();
        View view2 = this.f382405q;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("header");
            throw null;
        }
        int iB = height + wj.b(view2);
        View view3 = this.f382405q;
        if (view3 == null) {
            kotlin.jvm.internal.o.o("header");
            throw null;
        }
        int iA = iB + wj.a(view3);
        J3().setMaxHeight(((i17 - i18) - iA) - ((int) getContext().getResources().getDimension(R.dimen.c0)));
    }

    public final void b4(String str) {
        View contentView;
        d5 d5Var = this.f382412x;
        if (d5Var == null) {
            if (this.A) {
                this.f382412x = com.tencent.mm.ui.widget.dialog.v3.b(getActivity(), R.layout.d1a, R.raw.icons_outlined_info, getActivity().getResources().getColor(R.color.c), str, 0L);
                return;
            } else {
                P3().post(new t0(this, str));
                return;
            }
        }
        TextView textView = (d5Var == null || (contentView = d5Var.getContentView()) == null) ? null : (TextView) contentView.findViewById(R.id.obb);
        if (textView == null) {
            return;
        }
        textView.setText(str);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        Q3();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        super.onPause();
        this.H = true;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        if (!this.A) {
            String stringExtra = getActivity().getIntent().getStringExtra("KEY_FINDER_POST_TOPIC_WORD");
            if (stringExtra == null) {
                stringExtra = "";
            }
            boolean booleanExtra = getActivity().getIntent().getBooleanExtra("KEY_FINDER_POST_IS_HIGHLIGHT_TOPIC", false);
            if ((stringExtra.length() > 0) && !booleanExtra) {
                B3("#".concat(stringExtra), "");
            }
        }
        this.A = true;
        this.H = false;
    }
}
