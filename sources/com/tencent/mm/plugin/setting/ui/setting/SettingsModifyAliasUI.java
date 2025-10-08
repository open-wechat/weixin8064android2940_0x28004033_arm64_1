package com.tencent.mm.plugin.setting.ui.setting;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.ModifyAliasLogStruct;
import com.tencent.mm.ui.MMWizardActivity;
import com.tencent.mm.ui.base.MMClearEditText;
import com.tencent.mm.ui.widget.InputPanelLinearLayout;
import com.tencent.mm.view.CheckBoxLicenseView;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class SettingsModifyAliasUI extends MMWizardActivity implements com.tencent.mm.modelbase.u0, y45.v {

    /* renamed from: s, reason: collision with root package name */
    public static final /* synthetic */ int f151129s = 0;

    /* renamed from: f, reason: collision with root package name */
    public InputPanelLinearLayout f151130f;

    /* renamed from: g, reason: collision with root package name */
    public MMClearEditText f151131g;

    /* renamed from: h, reason: collision with root package name */
    public Button f151132h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f151133i;

    /* renamed from: m, reason: collision with root package name */
    public ScrollView f151134m;

    /* renamed from: n, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.r3 f151135n;

    /* renamed from: o, reason: collision with root package name */
    public vz0.b0 f151136o;

    /* renamed from: p, reason: collision with root package name */
    public lp3.y f151137p;

    /* renamed from: q, reason: collision with root package name */
    public ArrayList f151138q;

    /* renamed from: r, reason: collision with root package name */
    public ArrayList f151139r;

    @Override // y45.v
    public void C2(boolean z16, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsModifyAliasUI", "keyboard show %s, keyboardHeight %d", Boolean.valueOf(z16), Integer.valueOf(i16));
        if (!z16) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f151132h.getLayoutParams();
            layoutParams.bottomMargin = getResources().getDimensionPixelSize(R.dimen.f36474bu);
            layoutParams.topMargin = 0;
            this.f151132h.setLayoutParams(layoutParams);
            InputPanelLinearLayout inputPanelLinearLayout = this.f151130f;
            inputPanelLinearLayout.setPadding(inputPanelLinearLayout.getPaddingLeft(), this.f151130f.getPaddingTop(), this.f151130f.getPaddingRight(), 0);
            this.f151134m.scrollBy(0, 0);
            return;
        }
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f151132h.getLayoutParams();
        layoutParams2.bottomMargin = getResources().getDimensionPixelSize(R.dimen.f36506cn);
        layoutParams2.topMargin = getResources().getDimensionPixelSize(R.dimen.f36506cn);
        this.f151132h.setLayoutParams(layoutParams2);
        InputPanelLinearLayout inputPanelLinearLayout2 = this.f151130f;
        inputPanelLinearLayout2.setPadding(inputPanelLinearLayout2.getPaddingLeft(), this.f151130f.getPaddingTop(), this.f151130f.getPaddingRight(), i16);
        int height = this.f151134m.getHeight();
        this.f151130f.requestLayout();
        this.f151130f.post(new jg(this, height));
    }

    public final void Q6(String str) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            this.f151133i.setVisibility(8);
        } else {
            this.f151133i.setVisibility(0);
            this.f151133i.setText(str);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.clp;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle("");
        hideActionbarLine();
        setActionbarColor(getResources().getColor(R.color.aaw));
        InputPanelLinearLayout inputPanelLinearLayout = (InputPanelLinearLayout) findViewById(R.id.hdf);
        this.f151130f = inputPanelLinearLayout;
        inputPanelLinearLayout.a(this);
        this.f151132h = (Button) findViewById(R.id.kao);
        this.f151131g = (MMClearEditText) findViewById(R.id.f39675s8);
        this.f151133i = (TextView) findViewById(R.id.dhj);
        this.f151134m = (ScrollView) findViewById(R.id.mcm);
        this.f151132h.setOnClickListener(new fg(this));
        this.f151131g.requestFocus();
        this.f151131g.addTextChangedListener(new gg(this));
        setBackBtn(new hg(this));
    }

    @Override // com.tencent.mm.ui.MMWizardActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f151138q = getIntent().getIntegerArrayListExtra("key_ticket_type");
        ArrayList<String> stringArrayListExtra = getIntent().getStringArrayListExtra("key_ticket");
        this.f151139r = stringArrayListExtra;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsModifyAliasUI", "ticketTypes %s, tickets %s", this.f151138q, stringArrayListExtra);
        initView();
        rg0.j1.d().a(3516, this);
        rg0.j1.d().a(177, this);
        if (((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("EnableModAlias", 0) == 0) {
            finish();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        rg0.j1.d().s(3516, this);
        rg0.j1.d().s(177, this);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsModifyAliasUI", "errType %d, errCode %d, errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f151135n;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        if (n1Var.getType() == 3516) {
            ModifyAliasLogStruct modifyAliasLogStruct = new ModifyAliasLogStruct();
            modifyAliasLogStruct.f56335e = 4L;
            modifyAliasLogStruct.p(SettingsAliasUI.f150921r);
            if (n1Var != this.f151136o) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SettingsModifyAliasUI", "check alias, not my scene, ignore!", null);
                return;
            }
            if (i16 == 0 && i17 == 0) {
                com.tencent.mm.ui.widget.dialog.o3 o3Var = new com.tencent.mm.ui.widget.dialog.o3(this);
                o3Var.i(R.layout.cl_);
                TextView textView = (TextView) o3Var.f198538g.findViewById(R.id.moo);
                String str2 = ((vz0.b0) n1Var).f387227f;
                textView.setText(str2);
                Button button = (Button) o3Var.f198538g.findViewById(R.id.kao);
                button.setOnClickListener(new kg(this, str2));
                CheckBoxLicenseView checkBoxLicenseView = (CheckBoxLicenseView) o3Var.f198538g.findViewById(R.id.jpf);
                checkBoxLicenseView.setTermText(getString(R.string.gy6));
                checkBoxLicenseView.setCheckStateChangeListener(new lg(this, button));
                checkBoxLicenseView.setLicenseClickListener(new mg(this));
                ImageView imageView = (ImageView) o3Var.f198538g.findViewById(R.id.jpg);
                if (com.tencent.mm.ui.oj.C()) {
                    imageView.setImageResource(R.drawable.f37537b8);
                }
                imageView.setOnClickListener(new ng(this, o3Var));
                o3Var.A();
            } else {
                modifyAliasLogStruct.f56336f = 6L;
                if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                    Q6(getString(R.string.f46362to));
                } else {
                    tl.a aVarB = tl.a.b(str);
                    if (aVarB != null) {
                        Q6(aVarB.f365352b);
                    } else {
                        Q6(str);
                    }
                }
            }
            modifyAliasLogStruct.k();
            return;
        }
        if (n1Var.getType() == 177) {
            if (n1Var != this.f151137p) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SettingsModifyAliasUI", "general set, not my scene, ignore!", null);
                return;
            }
            if (i16 != 0 || i17 != 0) {
                if (i17 == -7 || i17 == -10) {
                    tw4.e1.i(getContext(), R.string.hv5, R.string.gyf);
                    return;
                }
                if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                    tw4.e1.i(getContext(), R.string.f46362to, R.string.gyf);
                    return;
                }
                tl.a aVarB2 = tl.a.b(str);
                if (aVarB2 != null) {
                    aVarB2.d(this, null);
                    return;
                } else {
                    tw4.e1.r(this, str, getString(R.string.gyf));
                    return;
                }
            }
            tw4.e1.S(this, getString(R.string.f46451w9));
            String str3 = this.f151137p.f299190f;
            String str4 = (String) rg0.j1.u().d().l(42, null);
            com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
            com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_LAST_LOGIN_USERNAME_STRING;
            String str5 = (String) r2VarD.m(y2Var, null);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsModifyAliasUI", "newAlias %s, oldAlias %s, lastLogin %s", str3, str4, str5);
            rg0.j1.u().d().w(42, str3);
            if (com.tencent.mm.sdk.platformtools.x8.K0(str4) || str4.equals(str5)) {
                rg0.j1.u().d().x(y2Var, str3);
                nt0.wb.f314525c.i(nt0.w1.s(), "login_user_name", str3);
                nt0.l8.f314322c.d("login_user_name", str3);
            }
            nt0.l8.f314322c.d("last_login_alias", str3);
            nt0.wb.f314525c.i(nt0.w1.s(), "last_login_alias", str3);
            N6(-1);
            setResult(-1);
        }
    }
}
