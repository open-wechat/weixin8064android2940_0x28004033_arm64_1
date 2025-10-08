package com.tencent.mm.plugin.exdevice.ui;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.SparseArray;
import android.view.Display;
import android.view.GestureDetector;
import android.view.View;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.OplogServiceResultEvent;
import com.tencent.mm.plugin.secdata.ui.MMSecDataActivity;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.base.MMPullDownView;
import dl.xn;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import wq4.s47;

/* loaded from: classes7.dex */
public class ExdeviceProfileUI extends MMSecDataActivity implements uv1.e {
    public static int N;
    public boolean B;
    public String C;
    public GestureDetector L;

    /* renamed from: e, reason: collision with root package name */
    public String f93760e;

    /* renamed from: f, reason: collision with root package name */
    public String f93761f;

    /* renamed from: g, reason: collision with root package name */
    public String f93762g;

    /* renamed from: h, reason: collision with root package name */
    public String f93763h;

    /* renamed from: i, reason: collision with root package name */
    public vv1.a f93764i;

    /* renamed from: m, reason: collision with root package name */
    public ArrayList f93765m;

    /* renamed from: n, reason: collision with root package name */
    public s47 f93766n;

    /* renamed from: o, reason: collision with root package name */
    public ExdeviceProfileAffectedUserView f93767o;

    /* renamed from: p, reason: collision with root package name */
    public ImageView f93768p;

    /* renamed from: q, reason: collision with root package name */
    public ListView f93769q;

    /* renamed from: r, reason: collision with root package name */
    public ExdeviceProfileListHeader f93770r;

    /* renamed from: s, reason: collision with root package name */
    public o3 f93771s;

    /* renamed from: t, reason: collision with root package name */
    public View f93772t;

    /* renamed from: u, reason: collision with root package name */
    public String f93773u;

    /* renamed from: v, reason: collision with root package name */
    public String f93774v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f93775w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f93776x;

    /* renamed from: y, reason: collision with root package name */
    public int f93777y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f93778z = false;
    public com.tencent.mm.ui.widget.dialog.r3 A = null;
    public final lv1.b D = new h4(this);
    public final TextPaint E = new TextPaint(1);
    public int F = 0;
    public final tw4.t4 G = new y4(this);
    public final lv1.b H = new a5(this);
    public final lv1.b I = new x3(this);

    /* renamed from: J, reason: collision with root package name */
    public final lv1.b f93759J = new l4(this);
    public final IListener K = new IListener<OplogServiceResultEvent>(com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.plugin.exdevice.ui.ExdeviceProfileUI.28
        {
            this.__eventId = 1984241019;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            OplogServiceResultEvent oplogServiceResultEvent = (OplogServiceResultEvent) iEvent;
            oplogServiceResultEvent.f51950g.getClass();
            xn xnVar = oplogServiceResultEvent.f51950g;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sport.ExdeviceProfileUI", "count: %d ret: %s title: %s content: %s", 0, Integer.valueOf(xnVar.f214588a), xnVar.f214589b, xnVar.f214590c);
            ExdeviceProfileUI exdeviceProfileUI = ExdeviceProfileUI.this;
            com.tencent.mm.ui.widget.dialog.r3 r3Var = exdeviceProfileUI.A;
            if (r3Var != null && r3Var.isShowing()) {
                exdeviceProfileUI.A.dismiss();
            }
            exdeviceProfileUI.K.dead();
            Intent intent = new Intent();
            intent.putExtra("KeyNeedUpdateRank", true);
            exdeviceProfileUI.setResult(-1, intent);
            exdeviceProfileUI.finish();
            return false;
        }
    };
    public final tw4.h5 M = new p4(this);

    public static void L6(ExdeviceProfileUI exdeviceProfileUI) {
        exdeviceProfileUI.removeAllOptionMenu();
        if (nt0.w1.s().equals(exdeviceProfileUI.f93761f)) {
            exdeviceProfileUI.addIconOptionMenu(0, R.raw.icons_outlined_more, new q4(exdeviceProfileUI));
            return;
        }
        boolean zH = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().h(exdeviceProfileUI.f93761f);
        boolean z16 = (((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(exdeviceProfileUI.f93761f, true).getType() & 524288) != 0;
        if (exdeviceProfileUI.f93775w && zH) {
            exdeviceProfileUI.addIconOptionMenu(0, R.raw.icons_outlined_more, new s4(exdeviceProfileUI));
        } else {
            if (z16) {
                return;
            }
            exdeviceProfileUI.addIconOptionMenu(0, R.raw.icons_outlined_more, new u4(exdeviceProfileUI));
        }
    }

    public static void M6(ExdeviceProfileUI exdeviceProfileUI) {
        float f16;
        float f17;
        View childAt = exdeviceProfileUI.f93769q.getChildAt(0);
        int[] iArr = new int[2];
        if (childAt == null || exdeviceProfileUI.f93769q.getFirstVisiblePosition() != 0) {
            return;
        }
        childAt.getLocationOnScreen(iArr);
        if (N == 0) {
            N = iArr[1];
        }
        int i16 = iArr[1];
        int i17 = N;
        if (i16 <= (-i17) / 2) {
            exdeviceProfileUI.f93767o.setAlpha(0.0f);
            exdeviceProfileUI.f93767o.setVisibility(8);
            return;
        }
        if (i16 > 0) {
            f16 = i16 * 2;
            f17 = i17 * 2.0f;
        } else {
            f16 = i16;
            f17 = i17;
        }
        exdeviceProfileUI.f93767o.setAlpha(f16 / f17);
        exdeviceProfileUI.f93767o.setVisibility(0);
    }

    public final void N6() {
        vv1.a aVar = this.f93764i;
        if (aVar == null) {
            this.f93768p.setImageResource(R.color.f35698jc);
            this.f93773u = null;
            return;
        }
        String str = this.f93773u;
        String str2 = aVar.field_championUrl;
        if (str != str2) {
            if (str == null || !str.equals(str2)) {
                ImageView imageView = this.f93768p;
                String str3 = this.f93764i.field_championUrl;
                nh5.a.g(null, imageView != null);
                if (com.tencent.mm.sdk.platformtools.x3.e()) {
                    tv1.g.b(this, imageView, str3, R.color.f35698jc);
                } else {
                    com.tencent.mm.sdk.platformtools.x3.h(new tv1.d(this, imageView, str3, R.color.f35698jc));
                }
                this.f93773u = this.f93764i.field_championUrl;
            }
        }
    }

    public final void O6() {
        ExdeviceProfileListHeader exdeviceProfileListHeader;
        View view;
        String strS = nt0.w1.s();
        View view2 = this.f93772t;
        if (view2 != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/exdevice/ui/ExdeviceProfileUI", "updateChangeCoverViewStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/exdevice/ui/ExdeviceProfileUI", "updateChangeCoverViewStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (x8.K0(strS) || !strS.equals(this.f93761f)) {
            vv1.a aVar = this.f93764i;
            if (aVar == null || x8.K0(aVar.field_championUrl) || (exdeviceProfileListHeader = this.f93770r) == null) {
                return;
            }
            exdeviceProfileListHeader.setOnClickListener(new j4(this));
            return;
        }
        vv1.a aVar2 = this.f93764i;
        if (aVar2 != null && x8.K0(aVar2.field_championUrl) && (view = this.f93772t) != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/exdevice/ui/ExdeviceProfileUI", "updateChangeCoverViewStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/exdevice/ui/ExdeviceProfileUI", "updateChangeCoverViewStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        ExdeviceProfileListHeader exdeviceProfileListHeader2 = this.f93770r;
        if (exdeviceProfileListHeader2 != null) {
            exdeviceProfileListHeader2.setOnClickListener(new g4(this));
        }
    }

    @Override // uv1.e
    public void a1(String str, uv1.d dVar) {
        if ("HardDeviceChampionInfo".equals(str) && this.f93761f.equals(dVar.f376237b)) {
            this.f93764i = com.tencent.mm.plugin.exdevice.model.l3.aa().x0(this.f93761f);
            runOnUiThread(new m4(this));
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.a_7;
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        HashSet hashSet = new HashSet(super.importUIComponents());
        hashSet.add(dw1.s.class);
        hashSet.add(cw1.b.class);
        return hashSet;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) throws IOException {
        ArrayList arrayListP1;
        super.onActivityResult(i16, i17, intent);
        if (tv1.g.a(this, i16, i17, intent, this.f93763h)) {
            return;
        }
        if (i16 == 1) {
            if (i17 == -1) {
                String stringExtra = intent == null ? null : intent.getStringExtra("Select_Conv_User");
                String strO = new com.tencent.mm.vfs.r6(getCacheDir(), "sport_share_bitmap.jpg").o();
                if (stringExtra == null || stringExtra.length() == 0) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sport.ExdeviceProfileUI", "select conversation failed, toUser is null.", null);
                    return;
                } else {
                    com.tencent.mm.plugin.exdevice.model.f3.c(this, stringExtra, strO, intent.getStringExtra("custom_send_text"), this.f93774v);
                    tw4.e1.S(getContext(), getResources().getString(R.string.f46532yi));
                    return;
                }
            }
            return;
        }
        if (i16 == 2) {
            if (i17 == -1) {
                Toast.makeText(this, R.string.j3v, 1).show();
            }
        } else if (i16 == 3 && i17 == -1 && (arrayListP1 = x8.P1(intent.getStringExtra("Select_Contact").split(","))) != null) {
            com.tencent.mm.ui.widget.dialog.r3 r3Var = this.A;
            if (r3Var != null) {
                r3Var.show();
            }
            rg0.j1.n().f345592b.g(new tv1.h(arrayListP1, this.f93759J));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v43 */
    /* JADX WARN: Type inference failed for: r12v45, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v72 */
    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        SpannableString spannableStringI;
        CharSequence charSequenceI;
        int dimensionPixelSize;
        super.onCreate(bundle);
        Intent intent = getIntent();
        this.f93760e = intent.getStringExtra("rank_id");
        this.f93761f = intent.getStringExtra(gl.d4.COL_USERNAME);
        this.f93762g = intent.getStringExtra("usernickname");
        String strS = nt0.w1.s();
        if (strS != null) {
            this.f93776x = strS.equals(this.f93761f);
        }
        this.f93763h = getIntent().getStringExtra("app_username");
        this.f93775w = com.tencent.mm.plugin.exdevice.model.l3.sa().x0(this.f93761f);
        nh5.a.g(null, !x8.K0(this.f93761f));
        this.f93764i = com.tencent.mm.plugin.exdevice.model.l3.aa().x0(this.f93761f);
        this.f93765m = getIntent().getStringArrayListExtra("key_affected_semi");
        d05.z zVar = d05.z.f207384a;
        ((dw1.s) zVar.a(this).a(dw1.s.class)).f216829d = this.f93760e;
        ((dw1.s) zVar.a(this).a(dw1.s.class)).f216830e = this.f93763h;
        AppCompatActivity activity = getContext();
        kotlin.jvm.internal.o.g(activity, "activity");
        ((pz4.r0) d05.z.f207384a.a(activity).a(pz4.r0.class)).B3();
        this.A = tw4.e1.Q(this, getString(R.string.f46545yv), getString(R.string.ggc), true, true, new z3(this));
        this.f93767o = (ExdeviceProfileAffectedUserView) findViewById(R.id.dit);
        this.f93768p = (ImageView) findViewById(R.id.diw);
        this.f93769q = (ListView) findViewById(R.id.dj_);
        MMPullDownView mMPullDownView = (MMPullDownView) findViewById(R.id.lcw);
        this.f93767o.setAffectedUserInfo(this.f93765m);
        N6();
        this.f93772t = findViewById(R.id.mn7);
        this.L = new GestureDetector(getContext(), new b5(this, null));
        mMPullDownView.setIsBottomShowAll(false);
        mMPullDownView.setTopViewVisible(false);
        mMPullDownView.setBottomViewVisible(false);
        mMPullDownView.setIsBottomShowAll(false);
        mMPullDownView.setIsTopShowAll(false);
        mMPullDownView.setCanOverScrool(true);
        mMPullDownView.setOnInterceptTouchEventListener(this.M);
        mMPullDownView.setAtBottomCallBack(new a4(this));
        mMPullDownView.setAtTopCallBack(new b4(this));
        mMPullDownView.setOnBottomLoadDataListener(new c4(this));
        mMPullDownView.setOnScrollChangedListener(new d4(this));
        ExdeviceProfileListHeader exdeviceProfileListHeader = new ExdeviceProfileListHeader(this);
        int iD = ew1.i.d(this, getResources().getDimensionPixelSize(R.dimen.f36557e2));
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int dimensionPixelSize2 = displayMetrics.widthPixels > displayMetrics.heightPixels ? getResources().getDimensionPixelSize(R.dimen.f36437ax) : getResources().getDimensionPixelSize(R.dimen.f36438ay);
        int dimensionPixelSize3 = getResources().getDimensionPixelSize(R.dimen.f36565ea);
        int dimensionPixelSize4 = getResources().getDimensionPixelSize(R.dimen.e_);
        Display defaultDisplay = getWindowManager().getDefaultDisplay();
        int height = ((((defaultDisplay.getHeight() / 2) - iD) - dimensionPixelSize2) - (dimensionPixelSize3 / 2)) - dimensionPixelSize4;
        if (defaultDisplay.getHeight() <= 0 || height <= 0) {
            height = getResources().getDimensionPixelSize(R.dimen.f36551dw);
        }
        exdeviceProfileListHeader.setMinimumHeight(height);
        exdeviceProfileListHeader.setMinimumWidth(defaultDisplay.getWidth());
        exdeviceProfileListHeader.setTag(Integer.valueOf(((defaultDisplay.getHeight() / 2) - iD) - dimensionPixelSize2));
        this.f93770r = exdeviceProfileListHeader;
        this.f93769q.addHeaderView(exdeviceProfileListHeader, null, false);
        o3 o3Var = new o3(getContext(), this.f93761f);
        this.f93771s = o3Var;
        this.f93769q.setAdapter((ListAdapter) o3Var);
        this.f93769q.setOnScrollListener(new e4(this));
        this.f93767o.setUsername(this.f93761f);
        this.f93772t.setOnClickListener(new f4(this));
        mMPullDownView.setCanOverScrool(false);
        this.f93768p.setLayoutParams(new RelativeLayout.LayoutParams(is4.a.B(this), ((Integer) this.f93770r.getTag()).intValue()));
        O6();
        com.tencent.mm.plugin.exdevice.model.l3.Na().b(this);
        com.tencent.mm.modelbase.s1 s1Var = rg0.j1.n().f345592b;
        String str = this.f93761f;
        String str2 = this.f93763h;
        if (str2 == null) {
            str2 = "";
        }
        s1Var.g(new tv1.j(this, str, str2, this.D));
        int i16 = 60;
        i16 = 60;
        try {
            try {
                dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.f36569ee);
                this.F = dimensionPixelSize;
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.Sport.ExdeviceProfileUI", e16, "", new Object[0]);
                if (this.F <= 0) {
                }
            }
            if (dimensionPixelSize <= 0) {
                this.F = 60;
            }
            i16 = this.f93776x;
            if (i16 != 0) {
                charSequenceI = getString(R.string.c4e);
            } else {
                x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
                Object[] objArr = new Object[1];
                String str3 = this.f93761f;
                int i17 = this.F;
                ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).getClass();
                String strC = nt0.x1.c(str3);
                if (!str3.equalsIgnoreCase(strC) || x8.K0(this.f93762g)) {
                    x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
                    AppCompatActivity context = getContext();
                    ((w90.e) xVar2).getClass();
                    spannableStringI = com.tencent.mm.pluginsdk.ui.span.a0.i(context, strC);
                } else {
                    x90.x xVar3 = (x90.x) bv4.n0.c(x90.x.class);
                    AppCompatActivity context2 = getContext();
                    String str4 = this.f93762g;
                    ((w90.e) xVar3).getClass();
                    spannableStringI = com.tencent.mm.pluginsdk.ui.span.a0.i(context2, str4);
                }
                objArr[0] = TextUtils.ellipsize(spannableStringI, this.E, i17, TextUtils.TruncateAt.END);
                String string = getString(R.string.c4h, objArr);
                ((w90.e) xVar).getClass();
                charSequenceI = com.tencent.mm.pluginsdk.ui.span.a0.i(this, string);
            }
            setMMTitle(charSequenceI);
            setBackBtn(new w4(this));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sport.ExdeviceProfileUI", "mUsername:" + this.f93761f, null);
            if (nt0.w1.s().equals(this.f93761f)) {
                ((m14.f) com.tencent.mm.sdk.event.q.f181913a.a(m14.f.class)).B3(3);
            }
        } catch (Throwable th6) {
            if (this.F <= 0) {
                this.F = i16;
            }
            throw th6;
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        this.K.dead();
        this.f93778z = true;
        super.onDestroy();
        uv1.a aVarNa = com.tencent.mm.plugin.exdevice.model.l3.Na();
        aVarNa.getClass();
        SparseArray sparseArray = aVarNa.f376231a;
        if (sparseArray == null) {
            return;
        }
        sparseArray.remove(hashCode());
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        runOnUiThread(new v4(this));
        if (this.f93776x) {
            return;
        }
        com.tencent.mm.plugin.exdevice.model.l3.sa().x0(this.f93761f);
        runOnUiThread(new y3(this));
    }
}
