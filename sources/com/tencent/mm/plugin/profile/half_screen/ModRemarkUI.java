package com.tencent.mm.plugin.profile.half_screen;

import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextWatcher;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.base.FlowLayout;
import com.tencent.mm.ui.base.MMLimitedClearEditText;
import java.util.HashSet;
import kotlin.Metadata;
import u70.k2;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0005B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/profile/half_screen/ModRemarkUI;", "Lcom/tencent/mm/plugin/profile/half_screen/BaseRemarkUI;", "Lcom/tencent/mm/ui/base/MMLimitedClearEditText;", "<init>", "()V", "com/tencent/mm/plugin/profile/half_screen/x0", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class ModRemarkUI extends BaseRemarkUI<MMLimitedClearEditText> {

    /* renamed from: t, reason: collision with root package name */
    public static final x0 f144649t = new x0(null);

    /* renamed from: r, reason: collision with root package name */
    public String f144650r;

    /* renamed from: s, reason: collision with root package name */
    public final TextWatcher f144651s = new a1(this);

    @Override // com.tencent.mm.plugin.profile.half_screen.BaseRemarkUI
    public boolean M6() {
        MMLimitedClearEditText mMLimitedClearEditText = (MMLimitedClearEditText) this.f144629i;
        if (mMLimitedClearEditText == null || !mMLimitedClearEditText.isEdited) {
            return false;
        }
        String string = mMLimitedClearEditText.getText().toString();
        String str = this.f144650r;
        if (str == null || !kotlin.jvm.internal.o.b(str, string)) {
            return (x8.K0(this.f144650r) && x8.K0(string)) ? false : true;
        }
        return false;
    }

    @Override // com.tencent.mm.plugin.profile.half_screen.BaseRemarkUI
    public boolean N6() {
        MMLimitedClearEditText mMLimitedClearEditText = (MMLimitedClearEditText) this.f144629i;
        return (mMLimitedClearEditText == null || mMLimitedClearEditText.c()) ? false : true;
    }

    @Override // com.tencent.mm.plugin.profile.half_screen.BaseRemarkUI
    public View O6(String username, d3 contact) {
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(contact, "contact");
        MMLimitedClearEditText mMLimitedClearEditText = new MMLimitedClearEditText(this, null, 2, 0 == true ? 1 : 0);
        mMLimitedClearEditText.setTextLimitLength(mMLimitedClearEditText.getResources().getInteger(R.integer.f43921a0));
        mMLimitedClearEditText.getLayoutParams();
        mMLimitedClearEditText.getEditText().setInputType(131073);
        mMLimitedClearEditText.setMaxHeight(is4.a.f(this, R.dimen.an_));
        mMLimitedClearEditText.setHint(is4.a.r(this, R.string.f48372gy1));
        mMLimitedClearEditText.getEditText().setImeOptions(5);
        mMLimitedClearEditText.setHintToText(true);
        mMLimitedClearEditText.setShowClearBtn(true);
        String strF0 = contact.F0();
        if (strF0 == null) {
            strF0 = "";
        }
        if (strF0.length() > 0) {
            ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).getClass();
            mMLimitedClearEditText.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(this, strF0));
            this.f144650r = strF0;
        }
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        String strK2 = contact.k2();
        String str = strK2 != null ? strK2 : "";
        ((w90.e) xVar).getClass();
        mMLimitedClearEditText.setHint(com.tencent.mm.pluginsdk.ui.span.a0.i(this, str));
        mMLimitedClearEditText.setSelection(mMLimitedClearEditText.getText().length());
        mMLimitedClearEditText.b(this.f144651s);
        mMLimitedClearEditText.setOnFocusChangeListener(new z0(this));
        mMLimitedClearEditText.setEdited(false);
        return mMLimitedClearEditText;
    }

    @Override // com.tencent.mm.plugin.profile.half_screen.BaseRemarkUI
    public boolean Q6(d3 d3Var) {
        MMLimitedClearEditText mMLimitedClearEditText = (MMLimitedClearEditText) this.f144629i;
        if (mMLimitedClearEditText == null || d3Var == null) {
            return true;
        }
        String string = mMLimitedClearEditText.getText().toString();
        m2.j("MicroMsg.ModRemarkUI", "Set New RemarkName : " + string + ", Report kvStat, addContactScene = " + this.f144634q, null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(10448, Integer.valueOf(this.f144634q));
        f144649t.a(d3Var, string);
        return true;
    }

    @Override // com.tencent.mm.plugin.profile.half_screen.BaseRemarkUI
    public long R6() {
        return 2L;
    }

    @Override // com.tencent.mm.plugin.profile.half_screen.BaseRemarkUI
    public int S6() {
        return R.string.o0m;
    }

    @Override // com.tencent.mm.plugin.profile.half_screen.BaseRemarkUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        String str;
        FlowLayout flowLayout;
        super.onCreate(bundle);
        MMLimitedClearEditText mMLimitedClearEditText = (MMLimitedClearEditText) this.f144629i;
        if (mMLimitedClearEditText == null || (str = this.f144631n) == null || (flowLayout = this.f144627g) == null) {
            return;
        }
        flowLayout.setVisibility(0);
        androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a(this).a(k2.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        ((k2) c1VarA).L3(str, flowLayout, new y0(mMLimitedClearEditText), null);
    }

    @Override // com.tencent.mm.plugin.profile.half_screen.BaseRemarkUI, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet set) {
        kotlin.jvm.internal.o.g(set, "set");
        super.superImportUIComponents(set);
        set.add(k2.class);
    }
}
