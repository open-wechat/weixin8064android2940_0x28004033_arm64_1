package com.tencent.mm.plugin.finder.ui;

import android.app.ProgressDialog;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.SpannableString;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FinderCreateAccountResultEvent;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.widget.InputPanelFrameLayout;
import com.tencent.mm.ui.widget.MMSwitchBtn;
import com.tencent.thumbplayer.core.common.TPPixelFormat;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.regex.Matcher;
import kotlin.Metadata;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.al2;
import wq4.au0;
import wq4.ic2;
import wq4.z43;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001\rB\u0007\u00a2\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\t\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\n\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u00a8\u0006\u000e"}, d2 = {"Lcom/tencent/mm/plugin/finder/ui/FinderCreateContactUI;", "Lcom/tencent/mm/plugin/finder/ui/MMFinderUI;", "Lcom/tencent/mm/modelbase/u0;", "Ly45/v;", "Lrt/e0;", "Landroid/view/View;", "view", "Loh5/f0;", "onClickEditSex", "onTipsCheckBoxClick", "onClickEditDistrict", "<init>", "()V", "com/tencent/mm/plugin/finder/ui/a3", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class FinderCreateContactUI extends MMFinderUI implements com.tencent.mm.modelbase.u0, y45.v, rt.e0 {
    public static String A1 = "";
    public static String B1 = "";
    public static int C1 = 0;
    public static int D1 = 0;
    public static int E1 = 0;
    public static String F1 = "";
    public static String G1 = "";
    public static String H1 = "";
    public static boolean I1 = true;
    public static String J1 = "";

    /* renamed from: y1, reason: collision with root package name */
    public static String f120843y1 = "";

    /* renamed from: z1, reason: collision with root package name */
    public static String f120844z1 = "";
    public View A;
    public View B;
    public String C;
    public Button D;
    public View E;
    public View F;
    public View G;
    public InputPanelFrameLayout H;
    public View I;

    /* renamed from: J, reason: collision with root package name */
    public TextView f120845J;
    public TextView K;
    public View L;
    public View M;
    public View N;
    public CheckBox P;
    public TextView Q;
    public ProgressDialog R;
    public int S;
    public int T;
    public int U;
    public int V;
    public long W;
    public ic2 X;

    /* renamed from: q, reason: collision with root package name */
    public View f120849q;

    /* renamed from: r, reason: collision with root package name */
    public ImageView f120851r;

    /* renamed from: s, reason: collision with root package name */
    public TextView f120853s;

    /* renamed from: s1, reason: collision with root package name */
    public boolean f120854s1;

    /* renamed from: t, reason: collision with root package name */
    public EditText f120855t;

    /* renamed from: t1, reason: collision with root package name */
    public boolean f120856t1;

    /* renamed from: u, reason: collision with root package name */
    public TextView f120857u;

    /* renamed from: v, reason: collision with root package name */
    public TextView f120859v;

    /* renamed from: w, reason: collision with root package name */
    public View f120861w;

    /* renamed from: w1, reason: collision with root package name */
    public int f120862w1;

    /* renamed from: x, reason: collision with root package name */
    public View f120863x;

    /* renamed from: y, reason: collision with root package name */
    public View f120865y;

    /* renamed from: z, reason: collision with root package name */
    public View f120867z;

    /* renamed from: x1, reason: collision with root package name */
    public static final a3 f120842x1 = new a3(null);
    public static final HashMap K1 = new HashMap();
    public int Y = 20;
    public final int Z = 400;

    /* renamed from: p0, reason: collision with root package name */
    public final boolean f120847p0 = true;

    /* renamed from: x0, reason: collision with root package name */
    public final oh5.g f120864x0 = oh5.h.a(new e4(this));

    /* renamed from: y0, reason: collision with root package name */
    public final oh5.g f120866y0 = oh5.h.a(new b3(this));

    /* renamed from: l1, reason: collision with root package name */
    public final oh5.g f120846l1 = oh5.h.a(new c4(this));

    /* renamed from: p1, reason: collision with root package name */
    public final oh5.g f120848p1 = oh5.h.a(new h4(this));

    /* renamed from: q1, reason: collision with root package name */
    public final oh5.g f120850q1 = oh5.h.a(new i4(this));

    /* renamed from: r1, reason: collision with root package name */
    public boolean f120852r1 = true;

    /* renamed from: u1, reason: collision with root package name */
    public String f120858u1 = "";

    /* renamed from: v1, reason: collision with root package name */
    public String f120860v1 = "";

    public static final void T6(FinderCreateContactUI finderCreateContactUI, int i16) throws JSONException {
        finderCreateContactUI.getClass();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("CreateScene", finderCreateContactUI.S);
        fk2.p5 p5Var = fk2.p5.f230556a;
        jz jzVar = (jz) d05.z.f207384a.a(finderCreateContactUI).a(jz.class);
        fk2.p5.e(p5Var, jzVar != null ? jzVar.J3() : null, "create_account", i16, jSONObject, false, 16, null);
    }

    public static /* synthetic */ void d7(FinderCreateContactUI finderCreateContactUI, String str, String str2, String str3, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            str2 = null;
        }
        if ((i16 & 4) != 0) {
            str3 = null;
        }
        finderCreateContactUI.c7(str, str2, str3);
    }

    @Override // y45.v
    public void C2(boolean z16, int i16) {
        View view = this.f120849q;
        if (view != null) {
            view.post(new y3(z16, this, i16));
        } else {
            kotlin.jvm.internal.o.o("scrollContainer");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    /* renamed from: N6 */
    public int getA() {
        return TPPixelFormat.TP_PIX_FMT_MEDIACODEC;
    }

    @Override // rt.e0
    public void U(String str) throws NoSuchAlgorithmException {
        if (kotlin.jvm.internal.o.b(str, nt0.w1.s())) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCreateContactUI", "[notifyChanged] user:" + str + ",avatarPath:" + this.C, null);
            ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
            String strG = com.tencent.mm.modelavatar.b1.da().g(nt0.w1.s(), false);
            int iL = (int) com.tencent.mm.vfs.w6.l(strG);
            String str2 = this.C;
            if (!(str2 == null || str2.length() == 0) || iL <= 0) {
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCreateContactUI", "[notifyChanged] filesize:" + iL, null);
            this.C = strG;
        }
    }

    public final void U6() {
        TextView textView = this.f120845J;
        if (textView == null) {
            kotlin.jvm.internal.o.o("topErrorTip");
            throw null;
        }
        textView.setText("");
        TextView textView2 = this.f120845J;
        if (textView2 != null) {
            textView2.setVisibility(8);
        } else {
            kotlin.jvm.internal.o.o("topErrorTip");
            throw null;
        }
    }

    public final void V6(EditText editText, TextView textView, View view, String str, int i16, di5.l lVar) {
        editText.setText(str);
        editText.addTextChangedListener(new u3(this, i16, editText, lVar, textView));
        editText.setOnEditorActionListener(new q3(editText));
        view.setOnClickListener(new r3(editText));
        editText.setOnFocusChangeListener(new s3(view));
    }

    public final boolean W6() {
        if (F1.length() == 0) {
            if (G1.length() == 0) {
                if (H1.length() == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void X6(String str) {
        au0 au0Var = new au0();
        au0 au0Var2 = new au0();
        kotlin.jvm.internal.f0 f0Var = new kotlin.jvm.internal.f0();
        kotlin.jvm.internal.f0 f0Var2 = new kotlin.jvm.internal.f0();
        String str2 = A1;
        if (kotlin.jvm.internal.o.b(str2, "female")) {
            f0Var.f292775d = 0;
            au0Var.set(3, 2);
        } else if (kotlin.jvm.internal.o.b(str2, "male")) {
            f0Var.f292775d = 0;
            au0Var.set(3, 1);
        } else {
            f0Var.f292775d = 1;
            au0Var.set(3, 0);
        }
        if (kotlin.jvm.internal.o.b(F1, "unshow")) {
            f0Var2.f292775d = 1;
        } else {
            f0Var2.f292775d = 0;
            au0Var.set(0, F1);
            au0Var.set(1, G1);
            au0Var.set(2, H1);
        }
        kotlinx.coroutines.l.d(getLifecycleAsyncScope(), null, null, new b4(this, str, au0Var, au0Var2, f0Var, f0Var2, null), 3, null);
    }

    public final void Y6() {
        int integer = k12.b.f285577e.u1().e().getInteger(4);
        ic2 ic2Var = this.X;
        if (ic2Var != null) {
            integer = ic2Var.getInteger(6);
        }
        this.Y = integer > 0 ? integer : 20;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCreateContactUI", "nicknameMaxLength \uff1a " + integer + ", " + this.Y + ", prepareResp:" + this.X, null);
    }

    public final void Z6(int i16) {
        FinderCreateAccountResultEvent finderCreateAccountResultEvent = new FinderCreateAccountResultEvent();
        finderCreateAccountResultEvent.f51616g.f212296a = i16;
        finderCreateAccountResultEvent.e();
    }

    public final void a7(String str) {
        Bitmap bitmapO;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str) || (bitmapO = com.tencent.mm.sdk.platformtools.x.O(str, 256, 256, false)) == null) {
            return;
        }
        ImageView imageView = this.f120851r;
        if (imageView != null) {
            imageView.setImageBitmap(bitmapO);
        } else {
            kotlin.jvm.internal.o.o("avatarView");
            throw null;
        }
    }

    public final void b7(String str, String str2, String str3) {
        String strL = com.tencent.mm.storage.e9.k().l(str);
        String strM = com.tencent.mm.storage.e9.k().m(str, str2);
        String strF = com.tencent.mm.storage.e9.k().f(str, str2, str3);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(strF)) {
            TextView textView = this.f120859v;
            if (textView == null) {
                kotlin.jvm.internal.o.o("districtTV");
                throw null;
            }
            textView.setText(((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).ma(strM) + ' ' + strF);
            return;
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(strM)) {
            TextView textView2 = this.f120859v;
            if (textView2 == null) {
                kotlin.jvm.internal.o.o("districtTV");
                throw null;
            }
            textView2.setText(strL + ' ' + strM);
            return;
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(strL)) {
            TextView textView3 = this.f120859v;
            if (textView3 != null) {
                textView3.setText(strL);
                return;
            } else {
                kotlin.jvm.internal.o.o("districtTV");
                throw null;
            }
        }
        if (kotlin.jvm.internal.o.b(str, "unshow")) {
            TextView textView4 = this.f120859v;
            if (textView4 != null) {
                textView4.setText(getString(R.string.f4f));
            } else {
                kotlin.jvm.internal.o.o("districtTV");
                throw null;
            }
        }
    }

    public final void c7(String str, String str2, String str3) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCreateContactUI", "showError " + str, null);
        Matcher matcher = pp2.r.f329563a.matcher(str);
        if (matcher.find()) {
            String strGroup = matcher.group(1);
            StringBuilder sb6 = new StringBuilder();
            if (matcher.start(0) > 0) {
                String strSubstring = str.substring(0, matcher.start(0));
                kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
                sb6.append(strSubstring);
            }
            sb6.append(strGroup);
            if (matcher.end(0) < str.length()) {
                String strSubstring2 = str.substring(matcher.end(0), str.length());
                kotlin.jvm.internal.o.f(strSubstring2, "substring(...)");
                sb6.append(strSubstring2);
            }
            String string = sb6.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            int iStart = matcher.start(0);
            int length = strGroup.length() + iStart;
            SpannableString spannableString = new SpannableString(string);
            spannableString.setSpan(new com.tencent.mm.plugin.finder.view.rj(strGroup, getContext().getResources().getColor(R.color.f35365a5), getContext().getResources().getColor(R.color.Link_Alpha_0_6), false, false, new d4(str2, str3, this), 16, null), iStart, length, 17);
            TextView textView = this.f120845J;
            if (textView == null) {
                kotlin.jvm.internal.o.o("topErrorTip");
                throw null;
            }
            textView.setText(spannableString);
            TextView textView2 = this.f120845J;
            if (textView2 == null) {
                kotlin.jvm.internal.o.o("topErrorTip");
                throw null;
            }
            textView2.setOnTouchListener(new com.tencent.mm.plugin.finder.assist.h8(spannableString, textView2));
        } else {
            TextView textView3 = this.f120845J;
            if (textView3 == null) {
                kotlin.jvm.internal.o.o("topErrorTip");
                throw null;
            }
            textView3.setText(str);
        }
        TextView textView4 = this.f120845J;
        if (textView4 != null) {
            textView4.setVisibility(0);
        } else {
            kotlin.jvm.internal.o.o("topErrorTip");
            throw null;
        }
    }

    public final void e7(boolean z16) {
        oh5.f0 f0Var;
        if (z16) {
            z43 z43Var = ((to2.c0) d05.u.f207372a.e(dz0.w6.class).a(to2.c0.class)).f366176e;
            if (z43Var != null) {
                String Country = z43Var.f415729d;
                kotlin.jvm.internal.o.f(Country, "Country");
                F1 = Country;
                String Province = z43Var.f415730e;
                kotlin.jvm.internal.o.f(Province, "Province");
                G1 = Province;
                String City = z43Var.f415731f;
                kotlin.jvm.internal.o.f(City, "City");
                H1 = City;
                kotlin.jvm.internal.o.f(z43Var.f415729d, "Country");
                kotlin.jvm.internal.o.f(z43Var.f415730e, "Province");
                kotlin.jvm.internal.o.f(z43Var.f415731f, "City");
                View view = this.f120861w;
                if (view == null) {
                    kotlin.jvm.internal.o.o("locationIcon");
                    throw null;
                }
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/ui/FinderCreateContactUI", "updateDistrict", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/ui/FinderCreateContactUI", "updateDistrict", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view2 = this.f120863x;
                if (view2 == null) {
                    kotlin.jvm.internal.o.o("locationArrowIcon");
                    throw null;
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/ui/FinderCreateContactUI", "updateDistrict", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/finder/ui/FinderCreateContactUI", "updateDistrict", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view3 = this.f120865y;
                if (view3 == null) {
                    kotlin.jvm.internal.o.o("locationInfoIcon");
                    throw null;
                }
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(8);
                Collections.reverse(arrayList3);
                ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/ui/FinderCreateContactUI", "updateDistrict", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/finder/ui/FinderCreateContactUI", "updateDistrict", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view4 = this.f120865y;
                if (view4 == null) {
                    kotlin.jvm.internal.o.o("locationInfoIcon");
                    throw null;
                }
                view4.setOnClickListener(new f4(this));
                D1 = 1;
                b7(F1, G1, H1);
                f0Var = oh5.f0.f319900a;
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                F1 = "";
                G1 = "";
                H1 = "";
                D1 = 3;
            }
        } else {
            View view5 = this.f120861w;
            if (view5 == null) {
                kotlin.jvm.internal.o.o("locationIcon");
                throw null;
            }
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(view5, arrayList4.toArray(), "com/tencent/mm/plugin/finder/ui/FinderCreateContactUI", "updateDistrict", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/plugin/finder/ui/FinderCreateContactUI", "updateDistrict", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            b7(F1, G1, H1);
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCreateContactUI", "updateDistrict " + F1 + ' ' + G1 + ' ' + H1, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void f7() {
        /*
            Method dump skipped, instructions count: 460
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.ui.FinderCreateContactUI.f7():void");
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.afv;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        switch (i16) {
            case 1000:
                if (intent != null && i17 == -1) {
                    setIntent(new Intent());
                    getIntent().putExtra("key_source_img_path", com.tencent.mm.ui.tools.p0.b(getContext(), intent, py2.a.a()));
                    com.tencent.mm.plugin.finder.assist.j0 j0Var = (com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
                    Intent intent2 = getIntent();
                    j0Var.getClass();
                    ((w00.e) bv4.n0.c(w00.e.class)).getClass();
                    rj2.t.f346601a.a(this, intent2, 1001);
                    break;
                }
                break;
            case 1001:
                if (intent != null && i17 == -1) {
                    String stringExtra = intent.getStringExtra("key_result_img_path");
                    this.C = stringExtra;
                    if (stringExtra != null) {
                        f120843y1 = stringExtra;
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCreateContactUI", "avatar file length %d KB", Long.valueOf(com.tencent.mm.vfs.w6.l(stringExtra) / 1024));
                    E1 = 2;
                    a7(this.C);
                    break;
                }
                break;
            case 1002:
                if (intent != null && i17 == -1) {
                    String stringExtra2 = intent.getStringExtra("key_output_sex");
                    A1 = stringExtra2 != null ? stringExtra2 : "";
                    f7();
                    C1 = 2;
                    break;
                }
                break;
            case 1003:
                if (intent != null && i17 == -1) {
                    String stringExtra3 = intent.getStringExtra("Country");
                    if (stringExtra3 == null) {
                        stringExtra3 = "";
                    }
                    F1 = stringExtra3;
                    String stringExtra4 = intent.getStringExtra("Contact_Province");
                    if (stringExtra4 == null) {
                        stringExtra4 = "";
                    }
                    G1 = stringExtra4;
                    String stringExtra5 = intent.getStringExtra("Contact_City");
                    H1 = stringExtra5 != null ? stringExtra5 : "";
                    e7(false);
                    D1 = 2;
                    break;
                }
                break;
        }
        U6();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        setResult(2);
        Z6(2);
        super.onBackPressed();
        fk2.k2.f230402a.B(5, null);
        fk2.f3 f3Var = (fk2.f3) bv4.n0.c(fk2.f3.class);
        int i16 = E1;
        int i17 = D1;
        int i18 = C1;
        int i19 = this.S;
        boolean z16 = I1;
        String str = J1;
        EditText editText = this.f120855t;
        if (editText == null) {
            kotlin.jvm.internal.o.o("nickEdt");
            throw null;
        }
        boolean z17 = !kotlin.jvm.internal.o.b(str, editText.getText().toString());
        jz jzVar = (jz) d05.z.f207384a.a(this).a(jz.class);
        f3Var.Na(0, 0, i16, false, i17, i18, i19, z16, z17, jzVar != null ? jzVar.J3() : null);
    }

    public final void onClickEditDistrict(View view) {
        EditText editText = this.f120855t;
        if (editText == null) {
            kotlin.jvm.internal.o.o("nickEdt");
            throw null;
        }
        editText.clearFocus();
        hideVKB();
        C2(false, 0);
        Intent intent = new Intent();
        intent.putExtra("GetAddress", true);
        intent.putExtra("ShowSelectedLocation", true);
        intent.putExtra("SetSelectLocation", true);
        intent.putExtra("SelectedCountryCode", F1);
        intent.putExtra("SelectedProvinceCode", G1);
        intent.putExtra("SelectedCityCode", H1);
        intent.putExtra("NeedUnshowItem", true);
        oq4.l.v(getContext(), ".ui.tools.MultiStageCitySelectUI", intent, 1003);
    }

    public final void onClickEditSex(View view) throws ClassNotFoundException {
        EditText editText = this.f120855t;
        if (editText == null) {
            kotlin.jvm.internal.o.o("nickEdt");
            throw null;
        }
        editText.clearFocus();
        hideVKB();
        C2(false, 0);
        if (this.f120847p0) {
            Intent intent = new Intent();
            intent.putExtra("key_input_sex", A1);
            ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).getClass();
            intent.setClass(this, FinderSelectSexUI.class);
            startActivityForResult(intent, 1002);
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws NoSuchAlgorithmException {
        int i16;
        String strK2;
        super.onCreate(bundle);
        this.f120854s1 = getIntent().getBooleanExtra("KEY_OTHER_USER", false);
        this.f120856t1 = getIntent().getBooleanExtra("KEY_CREATE_CLUB_USER", false);
        this.S = getIntent().getIntExtra("key_create_scene", 0);
        String stringExtra = getIntent().getStringExtra("KEY_WX_USERNAME");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f120858u1 = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("KEY_CREATE_SOURCE_ID");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        this.f120860v1 = stringExtra2;
        this.V = getIntent().getIntExtra("KEY_CREATE_SCENE_USER_TYPE", 0);
        this.W = getIntent().getLongExtra("KEY_CREATE_SCENE_FEED_ID", 0L);
        this.f120862w1 = getIntent().getIntExtra("KEY_POST_ENTERSCENE", 0);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCreateContactUI", "[onCreate] createSceneUserType:" + this.V + " createScene:" + this.S + " sourceId:" + this.f120860v1 + " postEnterScene:" + this.f120862w1, null);
        setMMTitle("");
        setActionbarColor(getResources().getColor(R.color.aaw));
        getController().W0(this, getResources().getColor(R.color.aaw));
        View viewFindViewById = findViewById(R.id.mc9);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f120849q = viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.e_f);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f120851r = (ImageView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.ebg);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f120853s = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.fuu);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f120855t = (EditText) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.g2b);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f120857u = (TextView) viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.f41030ec4);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f120859v = (TextView) viewFindViewById6;
        View viewFindViewById7 = findViewById(R.id.d0s);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        this.B = viewFindViewById7;
        View viewFindViewById8 = findViewById(R.id.in7);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        this.f120861w = viewFindViewById8;
        View viewFindViewById9 = findViewById(R.id.a4s);
        kotlin.jvm.internal.o.f(viewFindViewById9, "findViewById(...)");
        this.f120863x = viewFindViewById9;
        View viewFindViewById10 = findViewById(R.id.hcn);
        kotlin.jvm.internal.o.f(viewFindViewById10, "findViewById(...)");
        this.f120865y = viewFindViewById10;
        View viewFindViewById11 = findViewById(R.id.mqb);
        kotlin.jvm.internal.o.f(viewFindViewById11, "findViewById(...)");
        this.f120867z = viewFindViewById11;
        View viewFindViewById12 = findViewById(R.id.mqc);
        kotlin.jvm.internal.o.f(viewFindViewById12, "findViewById(...)");
        this.A = viewFindViewById12;
        View viewFindViewById13 = findViewById(R.id.eaz);
        kotlin.jvm.internal.o.f(viewFindViewById13, "findViewById(...)");
        this.D = (Button) viewFindViewById13;
        View viewFindViewById14 = findViewById(R.id.hdq);
        kotlin.jvm.internal.o.f(viewFindViewById14, "findViewById(...)");
        this.H = (InputPanelFrameLayout) viewFindViewById14;
        View viewFindViewById15 = findViewById(R.id.f41086ei1);
        kotlin.jvm.internal.o.f(viewFindViewById15, "findViewById(...)");
        this.I = viewFindViewById15;
        View viewFindViewById16 = findViewById(R.id.d9h);
        kotlin.jvm.internal.o.f(viewFindViewById16, "findViewById(...)");
        this.E = viewFindViewById16;
        View viewFindViewById17 = findViewById(R.id.d9g);
        kotlin.jvm.internal.o.f(viewFindViewById17, "findViewById(...)");
        this.F = viewFindViewById17;
        View viewFindViewById18 = findViewById(R.id.d9d);
        kotlin.jvm.internal.o.f(viewFindViewById18, "findViewById(...)");
        this.G = viewFindViewById18;
        View viewFindViewById19 = findViewById(R.id.ofn);
        kotlin.jvm.internal.o.f(viewFindViewById19, "findViewById(...)");
        this.f120845J = (TextView) viewFindViewById19;
        View viewFindViewById20 = findViewById(R.id.fuw);
        kotlin.jvm.internal.o.f(viewFindViewById20, "findViewById(...)");
        this.K = (TextView) viewFindViewById20;
        View viewFindViewById21 = findViewById(R.id.bxz);
        kotlin.jvm.internal.o.f(viewFindViewById21, "findViewById(...)");
        this.L = viewFindViewById21;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById21, arrayList.toArray(), "com/tencent/mm/plugin/finder/ui/FinderCreateContactUI", "initContentView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById21.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById21, "com/tencent/mm/plugin/finder/ui/FinderCreateContactUI", "initContentView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewFindViewById22 = findViewById(R.id.oa8);
        kotlin.jvm.internal.o.f(viewFindViewById22, "findViewById(...)");
        this.M = viewFindViewById22;
        View viewFindViewById23 = findViewById(R.id.g4a);
        kotlin.jvm.internal.o.f(viewFindViewById23, "findViewById(...)");
        this.N = viewFindViewById23;
        View viewFindViewById24 = findViewById(R.id.oa7);
        kotlin.jvm.internal.o.f(viewFindViewById24, "findViewById(...)");
        this.P = (CheckBox) viewFindViewById24;
        View viewFindViewById25 = findViewById(R.id.ob7);
        kotlin.jvm.internal.o.f(viewFindViewById25, "findViewById(...)");
        this.Q = (TextView) viewFindViewById25;
        TextView textView = this.f120853s;
        if (textView == null) {
            kotlin.jvm.internal.o.o("titleTv");
            throw null;
        }
        com.tencent.mm.ui.oj.o0(textView.getPaint(), 0.8f);
        a20 a20Var = a20.f118939a;
        int iIntValue = ((Number) ((o32.g) ((oh5.n) a20.J0).getValue()).p()).intValue();
        oh5.g gVar = this.f120848p1;
        if (iIntValue != 1 || this.f120854s1) {
            ((LinearLayout) ((oh5.n) gVar).getValue()).setVisibility(8);
        } else {
            ((LinearLayout) ((oh5.n) gVar).getValue()).setVisibility(0);
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_WXPROFILE_ENTRY_EDU_INT_SYNC, 1);
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_WXPROFILE_ENTRY_EDU2_INT_SYNC, 1);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCreateContactUI", "showWxProfileTips set USERINFO_FINDER_WXPROFILE_ENTRY_EDU_INT_SYNC 1", null);
        }
        if (this.f120856t1) {
            View viewFindViewById26 = findViewById(R.id.ay_);
            if (viewFindViewById26 != null) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(viewFindViewById26, arrayList2.toArray(), "com/tencent/mm/plugin/finder/ui/FinderCreateContactUI", "initClub", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById26.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewFindViewById26, "com/tencent/mm/plugin/finder/ui/FinderCreateContactUI", "initClub", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            ((LinearLayout) ((oh5.n) this.f120846l1).getValue()).setVisibility(8);
            View view = this.B;
            if (view == null) {
                kotlin.jvm.internal.o.o("districtLayout");
                throw null;
            }
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view, arrayList3.toArray(), "com/tencent/mm/plugin/finder/ui/FinderCreateContactUI", "initClub", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/ui/FinderCreateContactUI", "initClub", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ((LinearLayout) ((oh5.n) gVar).getValue()).setVisibility(8);
            String roomId = this.f120860v1;
            kotlin.jvm.internal.o.g(roomId, "roomId");
            com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(roomId, true);
            String strK22 = d3VarN.k2();
            kotlin.jvm.internal.o.f(strK22, "getDisplayNick(...)");
            if (wk5.i0.l(strK22, "@chatroom", false)) {
                strK2 = "";
            } else {
                strK2 = d3VarN.k2();
                kotlin.jvm.internal.o.d(strK2);
            }
            f120844z1 = strK2;
            EditText editText = (EditText) findViewById(R.id.e_t);
            TextView textView2 = (TextView) findViewById(R.id.e_r);
            View viewFindViewById27 = findViewById(R.id.ay8);
            kotlin.jvm.internal.o.d(editText);
            kotlin.jvm.internal.o.d(textView2);
            kotlin.jvm.internal.o.d(viewFindViewById27);
            V6(editText, textView2, viewFindViewById27, B1, 2, l3.f121774d);
        }
        if (this.S == 16) {
            Button button = this.D;
            if (button == null) {
                kotlin.jvm.internal.o.o("createBtn");
                throw null;
            }
            button.setText(getResources().getText(R.string.crp));
        }
        Button button2 = this.D;
        if (button2 == null) {
            kotlin.jvm.internal.o.o("createBtn");
            throw null;
        }
        s65.a1.h(button2, new n3(this));
        Button button3 = this.D;
        if (button3 == null) {
            kotlin.jvm.internal.o.o("createBtn");
            throw null;
        }
        button3.setOnClickListener(new p3(this));
        EditText editText2 = this.f120855t;
        if (editText2 == null) {
            kotlin.jvm.internal.o.o("nickEdt");
            throw null;
        }
        TextView textView3 = this.K;
        if (textView3 == null) {
            kotlin.jvm.internal.o.o("editNickNameLimit");
            throw null;
        }
        View view2 = this.L;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("clearNameBtn");
            throw null;
        }
        V6(editText2, textView3, view2, f120844z1, 1, v3.f122175d);
        setBackBtn(new k3(this));
        InputPanelFrameLayout inputPanelFrameLayout = this.H;
        if (inputPanelFrameLayout == null) {
            kotlin.jvm.internal.o.o("inputPanel");
            throw null;
        }
        inputPanelFrameLayout.setExternalListener(this);
        View view3 = this.f120849q;
        if (view3 == null) {
            kotlin.jvm.internal.o.o("scrollContainer");
            throw null;
        }
        view3.post(new m3(this));
        ((LinearLayout) ((oh5.n) this.f120866y0).getValue()).setOnClickListener(new j3(this));
        ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
        com.tencent.mm.modelavatar.y yVarDa = com.tencent.mm.modelavatar.b1.da();
        String strG = yVarDa.g(nt0.w1.s(), false);
        if (!(f120843y1.length() == 0) || this.f120856t1) {
            String str = f120843y1;
            this.C = str;
            a7(str);
        } else {
            rt.z zVar = (rt.z) bv4.n0.c(rt.z.class);
            ImageView imageView = this.f120851r;
            if (imageView == null) {
                kotlin.jvm.internal.o.o("avatarView");
                throw null;
            }
            ((com.tencent.mm.feature.avatar.w) zVar).aa(imageView, nt0.w1.s());
            this.C = strG;
            if (((int) com.tencent.mm.vfs.w6.l(strG)) == 0) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCreateContactUI", "WX avatar file size is zero", null);
                yVarDa.a(this);
                this.C = "";
            }
        }
        if (kotlin.jvm.internal.o.b(this.C, strG)) {
            i16 = 1;
        } else {
            String str2 = this.C;
            i16 = str2 == null || str2.length() == 0 ? 3 : 2;
        }
        E1 = i16;
        if (A1.length() == 0) {
            int iQ = rg0.j1.u().d().q(12290, 0);
            if (iQ == 0) {
                A1 = "";
                C1 = 3;
            } else if (iQ == 1) {
                A1 = "male";
                C1 = 1;
            } else if (iQ == 2) {
                A1 = "female";
                C1 = 1;
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCreateContactUI", "lastSelectSex = ".concat(A1), null);
        }
        oh5.g gVar2 = this.f120850q1;
        ((MMSwitchBtn) ((oh5.n) gVar2).getValue()).setCheck(I1);
        ((MMSwitchBtn) ((oh5.n) gVar2).getValue()).setSwitchListener(w3.f122207a);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCreateContactUI", "lastWxProfileChecked = " + I1, null);
        com.tencent.mm.plugin.finder.assist.i8 i8Var = com.tencent.mm.plugin.finder.assist.i8.f96776a;
        TextView textView4 = this.Q;
        if (textView4 == null) {
            kotlin.jvm.internal.o.o("tipsWarningTV");
            throw null;
        }
        i8Var.e(this, textView4, "Finder.FinderCreateContactUI");
        f7();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCreateContactUI", "isLastSelectDistrictEmpty = " + W6(), null);
        e7(W6());
        rg0.j1.d().a(7289, this);
        this.T = getIntent().getIntExtra("key_mv_status", 0);
        this.f120852r1 = getIntent().getBooleanExtra("key_router_to_profile", true);
        getIntent().getIntExtra("KEY_GO_TO_AFTER_CREATE_SUCCESS", 0);
        if (getIntent().hasExtra("key_prepare_resp")) {
            this.X = new ic2();
            byte[] byteArrayExtra = getIntent().getByteArrayExtra("key_prepare_resp");
            if (byteArrayExtra != null) {
                try {
                    ic2 ic2Var = this.X;
                    if (ic2Var != null) {
                        ic2Var.parseFrom(byteArrayExtra);
                    }
                } catch (Exception unused) {
                }
            }
        }
        Y6();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1279L, 30L, 1L);
        a20 a20Var2 = a20.f118939a;
        if (((Number) ((o32.g) ((oh5.n) a20.L0).getValue()).p()).intValue() == 1) {
            ma5.g gVarJ = new g32.l2(0).j();
            gVarJ.m(this);
            gVarJ.K(new x3(this));
        }
        int i17 = this.T;
        if (i17 == 1) {
            TextView textView5 = this.f120853s;
            if (textView5 == null) {
                kotlin.jvm.internal.o.o("titleTv");
                throw null;
            }
            textView5.setText(getResources().getText(R.string.crz));
            Button button4 = this.D;
            if (button4 == null) {
                kotlin.jvm.internal.o.o("createBtn");
                throw null;
            }
            button4.setText(getResources().getText(R.string.crq));
        } else if (i17 == 2) {
            TextView textView6 = this.f120853s;
            if (textView6 == null) {
                kotlin.jvm.internal.o.o("titleTv");
                throw null;
            }
            textView6.setText(getResources().getText(R.string.crz));
            Button button5 = this.D;
            if (button5 == null) {
                kotlin.jvm.internal.o.o("createBtn");
                throw null;
            }
            button5.setText(getResources().getText(R.string.crp));
        }
        al2 al2VarJ3 = ((jz) ((pp2.k9) d05.z.f207384a.a(this).c(pp2.k9.class))).J3();
        kq1.a aVar = (kq1.a) ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.FinderCreateContactUI);
        aVar.sd(this, qq1.a.Finder);
        aVar.xd(this, 12, 1, false);
        aVar.Xd(this, ph5.c1.j(new oh5.l("ref_commentscene", Integer.valueOf(al2VarJ3.getInteger(7))), new oh5.l("comment_scene", Integer.valueOf(al2VarJ3.getInteger(5))), new oh5.l("behaviour_session_id", al2VarJ3.getString(0)), new oh5.l("finder_context_id", al2VarJ3.getString(1)), new oh5.l("finder_tab_context_id", al2VarJ3.getString(2)), new oh5.l("enter_scene", Integer.valueOf(this.f120862w1))));
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() throws JSONException {
        super.onDestroy();
        rg0.j1.d().s(7289, this);
        ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
        com.tencent.mm.modelavatar.b1.da().n(this);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.X == null) {
            kotlinx.coroutines.l.d(getLifecycleAsyncScope(), null, null, new z3(null), 3, null);
        }
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCreateContactUI", "errType %d, errCode %d, errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        boolean z16 = false;
        if (n1Var != null && n1Var.getType() == 7289) {
            z16 = true;
        }
        if (z16) {
            com.tencent.mm.network.v0 reqResp = n1Var.getReqResp();
            com.tencent.mm.modelbase.o oVar = reqResp instanceof com.tencent.mm.modelbase.o ? (com.tencent.mm.modelbase.o) reqResp : null;
            Object obj = oVar != null ? oVar.f66621b.f66604a : null;
            this.X = obj instanceof ic2 ? (ic2) obj : null;
            Y6();
        }
    }

    public final void onTipsCheckBoxClick(View view) {
        CheckBox checkBox = this.P;
        if (checkBox == null) {
            kotlin.jvm.internal.o.o("tipsCheckCB");
            throw null;
        }
        if (checkBox == null) {
            kotlin.jvm.internal.o.o("tipsCheckCB");
            throw null;
        }
        checkBox.setChecked(!checkBox.isChecked());
        View view2 = this.N;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("tipsCBLayout");
            throw null;
        }
        CheckBox checkBox2 = this.P;
        if (checkBox2 != null) {
            view2.setContentDescription(checkBox2.isChecked() ? getContext().getString(R.string.d_) : getContext().getString(R.string.f45816db));
        } else {
            kotlin.jvm.internal.o.o("tipsCheckCB");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet set) {
        kotlin.jvm.internal.o.g(set, "set");
        super.superImportUIComponents(set);
        set.add(h12.m.class);
    }
}
