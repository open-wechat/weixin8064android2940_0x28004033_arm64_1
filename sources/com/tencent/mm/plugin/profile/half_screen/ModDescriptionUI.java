package com.tencent.mm.plugin.profile.half_screen;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextWatcher;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.UpdateSearchIndexAtOnceEvent;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.t6;
import com.tencent.mm.storage.v9;
import com.tencent.mm.storage.x9;
import com.tencent.mm.ui.base.MMLimitedClearEditText;
import com.tencent.mm.ui.base.NestedScrollEditText;
import com.tencent.mm.ui.tools.z3;
import java.util.HashSet;
import kotlin.Metadata;
import r53.i3;
import wq4.xc4;
import yy0.t1;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0005B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/profile/half_screen/ModDescriptionUI;", "Lcom/tencent/mm/plugin/profile/half_screen/BaseRemarkUI;", "Lcom/tencent/mm/ui/base/MMLimitedClearEditText;", "<init>", "()V", "com/tencent/mm/plugin/profile/half_screen/g", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class ModDescriptionUI extends BaseRemarkUI<MMLimitedClearEditText> {

    /* renamed from: r, reason: collision with root package name */
    public String f144635r;

    /* renamed from: s, reason: collision with root package name */
    public final TextWatcher f144636s = new j(this);

    /* renamed from: t, reason: collision with root package name */
    public final int[] f144637t = new int[3];

    @Override // com.tencent.mm.plugin.profile.half_screen.BaseRemarkUI
    public boolean M6() {
        MMLimitedClearEditText mMLimitedClearEditText = (MMLimitedClearEditText) this.f144629i;
        if (mMLimitedClearEditText == null) {
            return false;
        }
        String string = mMLimitedClearEditText.getText().toString();
        String str = this.f144635r;
        if (str == null || !kotlin.jvm.internal.o.b(str, string)) {
            return (x8.K0(this.f144635r) && x8.K0(string)) ? false : true;
        }
        return false;
    }

    @Override // com.tencent.mm.plugin.profile.half_screen.BaseRemarkUI
    public boolean N6() {
        MMLimitedClearEditText mMLimitedClearEditText = (MMLimitedClearEditText) this.f144629i;
        return (mMLimitedClearEditText == null || mMLimitedClearEditText.c()) ? false : true;
    }

    @Override // com.tencent.mm.plugin.profile.half_screen.BaseRemarkUI
    public View O6(String username, d3 contact) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(contact, "contact");
        MMLimitedClearEditText mMLimitedClearEditText = new MMLimitedClearEditText(this, null, 2, 0 == true ? 1 : 0);
        mMLimitedClearEditText.setTextLimitLength(mMLimitedClearEditText.getResources().getInteger(R.integer.f43919y));
        mMLimitedClearEditText.getEditText().setInputType(131073);
        mMLimitedClearEditText.setHint(is4.a.r(this, R.string.gxw));
        mMLimitedClearEditText.getEditText().setImeOptions(5);
        NestedScrollEditText editText = mMLimitedClearEditText.getEditText();
        int iD = is4.a.d(this, R.color.FG_0);
        SnsMethodCalculate.markStartTimeMs("setTextColor", "com.tencent.mm.plugin.sns.ad.dsl.DSLViewAttributeKt");
        editText.setTextColor(iD);
        SnsMethodCalculate.markEndTimeMs("setTextColor", "com.tencent.mm.plugin.sns.ad.dsl.DSLViewAttributeKt");
        mMLimitedClearEditText.setHintToText(false);
        mMLimitedClearEditText.setShowClearBtn(false);
        mMLimitedClearEditText.getEditText().setMinimumHeight(mMLimitedClearEditText.getEditText().getLineHeight() * 5);
        mMLimitedClearEditText.setId(R.id.d98);
        String str = contact.f248410r1;
        if (str == null) {
            str = "";
        }
        this.f144635r = str;
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        String str2 = this.f144635r;
        ((w90.e) xVar).getClass();
        mMLimitedClearEditText.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(this, str2));
        mMLimitedClearEditText.setSelection(mMLimitedClearEditText.getText().length());
        mMLimitedClearEditText.b(this.f144636s);
        mMLimitedClearEditText.setEdited(false);
        int iF = is4.a.f(this, R.dimen.f36506cn);
        TextView textView = this.f144628h;
        if (textView != null) {
            textView.setPadding(iF, 0, iF, 0);
        }
        f fVar = (f) d05.z.f207384a.a(this).a(f.class);
        Activity ctx = getContainerActivity();
        fVar.getClass();
        kotlin.jvm.internal.o.g(ctx, "ctx");
        z3 z3Var = new z3(ctx);
        fVar.f144675d = z3Var;
        z3Var.f197543b = mMLimitedClearEditText;
        Window window = ctx.getWindow();
        if (window != null) {
            window.setSoftInputMode(48);
        }
        return mMLimitedClearEditText;
    }

    @Override // com.tencent.mm.plugin.profile.half_screen.BaseRemarkUI
    public boolean Q6(d3 d3Var) {
        String string;
        MMLimitedClearEditText mMLimitedClearEditText = (MMLimitedClearEditText) this.f144629i;
        if (mMLimitedClearEditText != null && (string = mMLimitedClearEditText.getText().toString()) != null && d3Var != null) {
            if (d3Var.u2()) {
                String strH1 = d3Var.h1();
                kotlin.jvm.internal.o.d(strH1);
                m2.j("MicroMsg.ModDescriptionUI", "[dealModRemarkDesc] :%s", strH1);
                xc4 xc4Var = new xc4();
                xc4Var.f414205d = strH1;
                xc4Var.f414206e = string;
                ((lv0.b0) ((u1) ((i3) rg0.j1.s(i3.class))).Ma()).f(new s53.h0(54, xc4Var));
                m2.j("MicroMsg.ModDescriptionUI", "Set New Description : " + d3Var.h1() + " -> " + string, null);
                d3 d3VarN = ((u1) ((i3) rg0.j1.s(i3.class))).fa().n(strH1, true);
                if (d3VarN == null || ((int) d3VarN.f61774x2) <= 0 || !d3VarN.u2()) {
                    m2.e("MicroMsg.ModDescriptionUI", "[saveRemarkInfo] is error!", null);
                } else {
                    d3VarN.e3(string);
                    ((u1) ((i3) rg0.j1.s(i3.class))).fa().o0(strH1, d3VarN);
                    m2.j("MicroMsg.ModDescriptionUI", "remarkDesc (%s, %s)", Integer.valueOf(string.length()), x8.G1(string));
                    new UpdateSearchIndexAtOnceEvent().e();
                }
            } else {
                d3Var.e3(string);
                v9 v9VarG0 = ((x9) ((u1) ((i3) rg0.j1.s(i3.class))).Ra()).G0(d3Var.h1());
                if ((v9VarG0 == null || x8.K0(v9VarG0.field_encryptUsername)) && !x8.K0(d3Var.Q0())) {
                    v9VarG0 = ((x9) ((u1) ((i3) rg0.j1.s(i3.class))).Ra()).G0(d3Var.Q0());
                }
                if (v9VarG0 != null) {
                    v9VarG0.field_conDescription = string;
                    ((x9) ((u1) ((i3) rg0.j1.s(i3.class))).Ra()).replace(v9VarG0);
                }
                ((u1) ((i3) rg0.j1.s(i3.class))).fa().l0(d3Var);
            }
        }
        return true;
    }

    @Override // com.tencent.mm.plugin.profile.half_screen.BaseRemarkUI
    public long R6() {
        return 5L;
    }

    @Override // com.tencent.mm.plugin.profile.half_screen.BaseRemarkUI
    public int S6() {
        return R.string.o0h;
    }

    @Override // com.tencent.mm.plugin.profile.half_screen.BaseRemarkUI, com.tencent.mm.hellhoundlib.activities.HellActivity, vj.m6
    public void g5() {
        super.g5();
        Intent intent = new Intent();
        intent.putExtra("Contact_get_desc_report_data", this.f144637t);
        setResult(-1, intent);
    }

    @Override // com.tencent.mm.plugin.profile.half_screen.BaseRemarkUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        MMLimitedClearEditText mMLimitedClearEditText = (MMLimitedClearEditText) this.f144629i;
        if (mMLimitedClearEditText == null) {
            return;
        }
        String digest = getIntent().getStringExtra("Contact_verify_string");
        if (digest == null || wk5.n0.K(digest)) {
            t6 t6VarD1 = yv0.w.da().d1(this.f144631n);
            if (t6VarD1 == null) {
                return;
            }
            dq4.r rVarB = dq4.r.b(this, t6VarD1);
            if (x8.K0(rVarB.f215594b) || kotlin.jvm.internal.o.b(rVarB.f215594b, getString(R.string.fbh))) {
                return;
            }
            digest = rVarB.f215594b;
            kotlin.jvm.internal.o.f(digest, "digest");
        }
        if (t1.b(digest)) {
            return;
        }
        this.f144637t[0] = 1;
        TextView textView = this.f144628h;
        if (textView != null) {
            textView.setVisibility(0);
        }
        TextView textView2 = this.f144628h;
        if (textView2 != null) {
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            String string = getString(R.string.bh9, digest);
            boolean z16 = x8.f182599a;
            if (string == null) {
                string = "";
            }
            ((w90.e) xVar).getClass();
            textView2.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(this, string));
        }
        com.tencent.mm.pluginsdk.ui.span.d0 d0Var = new com.tencent.mm.pluginsdk.ui.span.d0(getString(R.string.la7));
        d0Var.b(new g(this, digest, new h(mMLimitedClearEditText), new i(this, mMLimitedClearEditText)), 0, d0Var.length(), 17);
        TextView textView3 = this.f144628h;
        if (textView3 != null) {
            textView3.append(" ");
        }
        TextView textView4 = this.f144628h;
        if (textView4 != null) {
            textView4.append(d0Var);
        }
        TextView textView5 = this.f144628h;
        if (textView5 == null) {
            return;
        }
        textView5.setMovementMethod(LinkMovementMethod.getInstance());
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        MMLimitedClearEditText mMLimitedClearEditText = (MMLimitedClearEditText) this.f144629i;
        if (mMLimitedClearEditText != null) {
            mMLimitedClearEditText.e(this.f144636s);
        }
    }

    @Override // com.tencent.mm.plugin.profile.half_screen.BaseRemarkUI, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet set) {
        kotlin.jvm.internal.o.g(set, "set");
        super.superImportUIComponents(set);
        set.add(f.class);
    }
}
