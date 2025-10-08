package com.tencent.mm.plugin.wallet.pwd.ui;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.WCPaySaftyClickReportStruct;
import com.tencent.mm.pluginsdk.ui.wallet.WalletIconImageView;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import com.tencent.mm.wallet_core.ui.formview.WalletFormView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;

@tw4.a(3)
/* loaded from: classes10.dex */
public class WalletIdCardCheckUI extends WalletBaseUI implements z95.i0, TextView.OnEditorActionListener {

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ int f168882n = 0;

    /* renamed from: e, reason: collision with root package name */
    public WalletFormView f168883e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f168884f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f168885g;

    /* renamed from: h, reason: collision with root package name */
    public Button f168886h;

    /* renamed from: i, reason: collision with root package name */
    public RelativeLayout f168887i;

    /* renamed from: m, reason: collision with root package name */
    public int f168888m = 1;

    public final void N6(boolean z16) {
        this.mKeyboard.post(new a1(this, z16));
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public void forceCancel() {
        cleanScenes();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.d5y;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() throws Resources.NotFoundException {
        this.f168883e = (WalletFormView) findViewById(R.id.f41760h83);
        this.f168884f = (TextView) findViewById(R.id.pbe);
        this.f168887i = (RelativeLayout) findViewById(R.id.m7j);
        TextView textView = (TextView) findViewById(R.id.pbm);
        this.f168885g = textView;
        oj.o0(textView.getPaint(), 0.8f);
        this.f168883e.setOnInputValidChangeListener(this);
        this.f168883e.setOnEditorActionListener(this);
        int iB = is4.a.b(getContext(), 19);
        int iB2 = is4.a.b(getContext(), 8);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iB, iB);
        layoutParams.gravity = 17;
        layoutParams.rightMargin = iB2;
        layoutParams.leftMargin = iB2;
        this.f168883e.getInfoIv().setLayoutParams(layoutParams);
        this.f168883e.getInfoIv().setScaleType(ImageView.ScaleType.FIT_CENTER);
        WalletIconImageView infoIv = this.f168883e.getInfoIv();
        int color = getResources().getColor(R.color.FG_2);
        infoIv.f181579u = R.raw.icons_filled_close2;
        infoIv.f181580v = color;
        this.f168884f.setVisibility(4);
        this.f168886h = (Button) findViewById(R.id.f41796he1);
        z95.p.e(this.f168883e);
        setEditFocusListener(this.f168883e, 1, false, false, true);
        this.f168883e.getContentEt().setSingleLine(false);
        EditText contentEt = this.f168883e.getContentEt();
        this.f168883e.getContentEt().setPadding(contentEt.getPaddingLeft(), contentEt.getPaddingTop(), contentEt.getPaddingLeft(), getBodyView().getPaddingBottom());
        View viewFindViewById = findViewById(R.id.o1v);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/wallet/pwd/ui/WalletIdCardCheckUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/wallet/pwd/ui/WalletIdCardCheckUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f168886h.setOnClickListener(new v0(this));
        this.f168888m = ((pb0.a3) bv4.n0.c(pb0.a3.class)).Ma().o();
        rf4.v1 v1Var = ((pb0.a3) bv4.n0.c(pb0.a3.class)).Ma().f345168f;
        String strB = v1Var != null ? v1Var.field_cre_name : "";
        com.tencent.mm.sdk.platformtools.m2.j("Micromsg.WalletIdCardCheckUI", "mIdentityType %d %s", Integer.valueOf(this.f168888m), strB);
        if (x8.K0(strB)) {
            strB = ((pb0.a3) bv4.n0.c(pb0.a3.class)).f326223d.b(this, this.f168888m);
        }
        WalletFormView walletFormView = this.f168883e;
        int i16 = this.f168888m;
        aa5.b logicDelegate = walletFormView.getLogicDelegate();
        if (logicDelegate instanceof z95.n) {
            ((z95.n) logicDelegate).f(i16);
        }
        this.f168883e.setTitleText(strB);
        ViewGroup.LayoutParams layoutParams2 = this.f168883e.getTitleTv().getLayoutParams();
        layoutParams2.width = -2;
        this.f168883e.getTitleTv().setLayoutParams(layoutParams2);
        if (x8.K0(this.f168883e.getText())) {
            this.f168886h.setEnabled(false);
        }
        this.f168883e.d();
        if (this.f168888m == 1) {
            setEditFocusListener(this.f168883e, 1, false, false, true);
        } else {
            setEditFocusListener(this.f168883e, 1, true);
        }
        this.f168883e.setHint(getString(R.string.ktt, com.tencent.mm.wallet_core.ui.r1.i0(((pb0.a3) bv4.n0.c(pb0.a3.class)).Ma().q())));
        setTenpayKBStateListener(new w0(this));
        N6(this.mKeyboard.getVisibility() == 0);
        this.f168883e.setmWalletFormViewListener(new x0(this));
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        setMMTitle("");
        setActionbarColor(getResources().getColor(R.color.aaw));
        addSceneEndListener(1580);
        initView();
        setBackBtn(new u0(this));
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        removeSceneEndListener(1580);
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView textView, int i16, KeyEvent keyEvent) {
        return false;
    }

    @Override // z95.i0
    public void onInputValidChange(boolean z16) {
        this.f168884f.setVisibility(4);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i16, KeyEvent keyEvent) {
        View view = this.mKBLayout;
        if (view == null || !view.isShown()) {
            return super.onKeyUp(i16, keyEvent);
        }
        View view2 = this.mKBLayout;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/wallet/pwd/ui/WalletIdCardCheckUI", "onKeyUp", "(ILandroid/view/KeyEvent;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/wallet/pwd/ui/WalletIdCardCheckUI", "onKeyUp", "(ILandroid/view/KeyEvent;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        return true;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onPreSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        if (i16 != 0 || i17 != 0 || !(n1Var instanceof com.tencent.mm.wallet_core.model.t0)) {
            return true;
        }
        WCPaySaftyClickReportStruct wCPaySaftyClickReportStruct = new WCPaySaftyClickReportStruct();
        wCPaySaftyClickReportStruct.f59182d = 1L;
        wCPaySaftyClickReportStruct.f59183e = 2L;
        wCPaySaftyClickReportStruct.k();
        Toast toastMakeText = co.a.makeText(getContext(), "", 0);
        View viewInflate = View.inflate(getContext(), R.layout.f44481rq, null);
        ((WeImageView) viewInflate.findViewById(R.id.f43532oe2)).setImageResource(R.raw.icons_filled_done);
        ((TextView) viewInflate.findViewById(R.id.f43533oe3)).setText(getString(R.string.ktw));
        toastMakeText.setGravity(17, 0, 0);
        toastMakeText.setView(viewInflate);
        toastMakeText.show();
        rd5.u0 u0Var = rd5.t0.f344539d;
        y0 y0Var = new y0(this, toastMakeText);
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.z(y0Var, 750L, false);
        return true;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        return false;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.plugin.secdata.ui.MMSecDataActivity, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(b1.class);
    }
}
