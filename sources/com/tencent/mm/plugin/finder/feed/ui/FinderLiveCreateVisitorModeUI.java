package com.tencent.mm.plugin.finder.feed.ui;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.Editable;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.ui.MMLiveFinderUI;
import com.tencent.mm.ui.widget.MMEditText;
import kotlin.Metadata;

@tw4.a(32)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderLiveCreateVisitorModeUI;", "Lcom/tencent/mm/plugin/finder/ui/MMLiveFinderUI;", "<init>", "()V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class FinderLiveCreateVisitorModeUI extends MMLiveFinderUI {
    public static final /* synthetic */ int P = 0;
    public Button A;
    public int B;
    public String D;
    public String E;
    public String F;
    public String G;
    public String H;
    public String I;
    public int K;
    public com.tencent.mm.ui.tools.z3 L;
    public int M;
    public long N;

    /* renamed from: v, reason: collision with root package name */
    public View f103561v;

    /* renamed from: w, reason: collision with root package name */
    public ImageView f103562w;

    /* renamed from: x, reason: collision with root package name */
    public MMEditText f103563x;

    /* renamed from: y, reason: collision with root package name */
    public ImageView f103564y;

    /* renamed from: z, reason: collision with root package name */
    public View f103565z;

    /* renamed from: s, reason: collision with root package name */
    public final String f103558s = "FinderLiveCreateVisitorModeUI";

    /* renamed from: t, reason: collision with root package name */
    public final int f103559t = 1000;

    /* renamed from: u, reason: collision with root package name */
    public final int f103560u = 1001;
    public boolean C = true;

    /* renamed from: J, reason: collision with root package name */
    public int f103557J = 28;

    public static final void U6(FinderLiveCreateVisitorModeUI finderLiveCreateVisitorModeUI) {
        String str = finderLiveCreateVisitorModeUI.I;
        if (str == null || str.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.j(finderLiveCreateVisitorModeUI.f103558s, "continuePost nickNameStr:" + finderLiveCreateVisitorModeUI.I + " is empty!", null);
            finderLiveCreateVisitorModeUI.V6(true);
            return;
        }
        String strW = finderLiveCreateVisitorModeUI.G;
        if (!(strW == null || strW.length() == 0) && kotlin.jvm.internal.o.b(finderLiveCreateVisitorModeUI.G, finderLiveCreateVisitorModeUI.H) && finderLiveCreateVisitorModeUI.C) {
            String str2 = finderLiveCreateVisitorModeUI.G;
            strW = str2 != null ? wk5.n0.W(str2, "/96") : null;
        }
        String str3 = finderLiveCreateVisitorModeUI.I;
        String str4 = str3 == null ? "" : str3;
        if (strW == null) {
            strW = "";
        }
        new i62.f0(str4, strW, finderLiveCreateVisitorModeUI.M, finderLiveCreateVisitorModeUI.N, new x8(finderLiveCreateVisitorModeUI)).j();
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    /* renamed from: O6, reason: from getter */
    public String getF103558s() {
        return this.f103558s;
    }

    public final void V6(boolean z16) {
        Button button = this.A;
        if (button != null) {
            button.setEnabled(z16);
        }
        if (z16) {
            if (com.tencent.mm.ui.oj.C()) {
                Button button2 = this.A;
                if (button2 != null) {
                    button2.setTextColor(getContext().getResources().getColor(R.color.BW_100_Alpha_0_8));
                    return;
                }
                return;
            }
            Button button3 = this.A;
            if (button3 != null) {
                button3.setTextColor(getContext().getResources().getColor(R.color.f35393an));
                return;
            }
            return;
        }
        if (com.tencent.mm.ui.oj.C()) {
            Button button4 = this.A;
            if (button4 != null) {
                button4.setTextColor(getContext().getResources().getColor(R.color.BW_100_Alpha_0_2));
                return;
            }
            return;
        }
        Button button5 = this.A;
        if (button5 != null) {
            button5.setTextColor(getContext().getResources().getColor(R.color.BW_0_Alpha_0_2));
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.apr;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) throws Throwable {
        String string;
        Editable text;
        int i18 = this.f103559t;
        int i19 = this.f103560u;
        if (i16 == i18) {
            if (intent == null || i17 != -1) {
                return;
            }
            setIntent(new Intent());
            getIntent().putExtra("key_source_img_path", com.tencent.mm.ui.tools.p0.b(getContext(), intent, py2.a.a()));
            ((w00.e) bv4.n0.c(w00.e.class)).getClass();
            rj2.t.f346601a.a(this, getIntent(), i19);
            return;
        }
        if (i16 == i19 && intent != null && i17 == -1) {
            String stringExtra = intent.getStringExtra("key_result_img_path");
            this.F = stringExtra;
            com.tencent.mm.sdk.platformtools.m2.j(this.f103558s, "avatar path %s file length %d KB", stringExtra, Long.valueOf(com.tencent.mm.vfs.w6.l(stringExtra) / 1024));
            String str = this.F;
            if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                return;
            }
            Bitmap bitmapO = com.tencent.mm.sdk.platformtools.x.O(str, 256, 256, false);
            if (bitmapO != null) {
                ImageView imageView = this.f103562w;
                if (imageView != null) {
                    imageView.setImageBitmap(bitmapO);
                }
                MMEditText mMEditText = this.f103563x;
                if (mMEditText == null || (text = mMEditText.getText()) == null || (string = text.toString()) == null) {
                    string = "";
                }
                String strB = j42.k.b(string);
                this.I = strB;
                V6(!(strB.length() == 0));
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMLiveFinderUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        String strD;
        super.onCreate(bundle);
        x52.nl nlVar = x52.nl.f420402a;
        int iIntValue = ((Number) ((o32.g) ((oh5.n) x52.nl.L1).getValue()).p()).intValue();
        if (iIntValue > 0 && iIntValue < Integer.MAX_VALUE) {
            this.f103557J = iIntValue;
        }
        String str = "";
        setMMTitle("");
        setActionbarColor(getContext().getResources().getColor(R.color.aay));
        setBackBtn(new e9(this), R.raw.icons_filled_back);
        this.C = ((Number) ((o32.g) ((oh5.n) x52.nl.M1).getValue()).p()).intValue() == 0;
        String str2 = "initConfigValue filterMyAvatarUrl:" + this.C;
        String str3 = this.f103558s;
        com.tencent.mm.sdk.platformtools.m2.j(str3, str2, null);
        Intent intent = getIntent();
        this.E = intent != null ? intent.getStringExtra("KEY_ALIAS_VISITOR_NICKNAME") : null;
        Intent intent2 = getIntent();
        this.D = intent2 != null ? intent2.getStringExtra("KEY_ALIAS_VISITOR_AVATAR") : null;
        Intent intent3 = getIntent();
        this.B = intent3 != null ? intent3.getIntExtra("KEY_SOURCE", 0) : 0;
        Intent intent4 = getIntent();
        this.M = intent4 != null ? intent4.getIntExtra("KEY_REPORT_TO_SVR_SCENE", 0) : 0;
        Intent intent5 = getIntent();
        this.N = intent5 != null ? intent5.getLongExtra("KEY_REPORT_TO_SVR_TS", 0L) : 0L;
        this.f103561v = findViewById(R.id.a_0);
        this.f103562w = (ImageView) findViewById(R.id.a_4);
        MMEditText mMEditText = (MMEditText) findViewById(R.id.kbn);
        this.f103563x = mMEditText;
        if (mMEditText != null) {
            String str4 = this.E;
            if (str4 == null) {
                str4 = "";
            }
            mMEditText.setText(str4);
        }
        ImageView imageView = (ImageView) findViewById(R.id.kbi);
        this.f103564y = imageView;
        if (imageView != null) {
            imageView.setOnClickListener(new y8(this));
        }
        this.A = (Button) findViewById(R.id.c9z);
        ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
        com.tencent.mm.modelavatar.q0 q0VarQ0 = com.tencent.mm.modelavatar.b1.ma().q0(nt0.w1.s());
        if (q0VarQ0 != null && (strD = q0VarQ0.d()) != null) {
            str = strD;
        }
        this.H = str;
        String str5 = this.D;
        this.G = str5 == null || str5.length() == 0 ? this.H : this.D;
        ImageView imageView2 = this.f103562w;
        if (imageView2 != null) {
            oe2.p1 p1Var = oe2.p1.f319052a;
            p1Var.l().c(new oe2.w(this.G, null, 2, null), imageView2, p1Var.h(oe2.o1.f319033o));
        }
        View view = this.f103561v;
        if (view != null) {
            view.setOnClickListener(new z8(this));
        }
        int i16 = this.f103557J;
        int i17 = i16 / 2;
        md2.k4.f304092a.Y2(this.f103563x, null, i16, i17 <= 0 ? i16 : i17, (48 & 16) != 0, (48 & 32) != 0 ? com.tencent.mm.ui.tools.o3.MODE_CHINESE_AS_2 : null, new a9(this));
        this.f103565z = findViewById(R.id.f43289nf2);
        V6(false);
        Button button = this.A;
        if (button != null) {
            button.setOnClickListener(new d9(this));
        }
        Button button2 = this.A;
        ViewGroup.LayoutParams layoutParams = button2 != null ? button2.getLayoutParams() : null;
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        int i18 = marginLayoutParams != null ? marginLayoutParams.bottomMargin : 0;
        this.K = i18;
        if (i18 <= 0) {
            this.K = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimensionPixelOffset(R.dimen.f36543dn);
        }
        if (this.B == 1) {
            Button button3 = this.A;
            if (button3 != null) {
                button3.setBackgroundResource(R.drawable.f38531a52);
            }
        } else {
            Button button4 = this.A;
            if (button4 != null) {
                button4.setBackgroundResource(R.drawable.a0z);
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j(str3, "initConfirmBtnConfig:" + this.K + ", sourceType:" + this.B, null);
        StringBuilder sb6 = new StringBuilder("maxNickNameLength:");
        sb6.append(this.f103557J);
        com.tencent.mm.sdk.platformtools.m2.j(str3, sb6.toString(), null);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMLiveFinderUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        com.tencent.mm.ui.tools.z3 z3Var = this.L;
        if (z3Var != null) {
            z3Var.d();
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMLiveFinderUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        View decorView;
        super.onResume();
        Window window = getWindow();
        if (window == null || (decorView = window.getDecorView()) == null) {
            return;
        }
        decorView.post(new g9(this));
    }
}
