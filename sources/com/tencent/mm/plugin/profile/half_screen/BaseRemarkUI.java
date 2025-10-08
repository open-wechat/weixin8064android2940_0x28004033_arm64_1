package com.tencent.mm.plugin.profile.half_screen;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.exifinterface.media.ExifInterface;
import com.tencent.mm.R;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.base.FlowLayout;
import com.tencent.mm.ui.widget.dialog.r1;
import java.util.HashSet;
import java.util.Map;
import kotlin.Metadata;
import r53.i3;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/profile/half_screen/BaseRemarkUI;", "Landroid/view/View;", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "Lcom/tencent/mm/plugin/mvvmbase/BaseMvvmActivity;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public abstract class BaseRemarkUI<V extends View> extends BaseMvvmActivity {

    /* renamed from: e */
    public boolean f144625e;

    /* renamed from: f */
    public LinearLayout f144626f;

    /* renamed from: g */
    public FlowLayout f144627g;

    /* renamed from: h */
    public TextView f144628h;

    /* renamed from: i */
    public View f144629i;

    /* renamed from: m */
    public d3 f144630m;

    /* renamed from: n */
    public String f144631n;

    /* renamed from: o */
    public boolean f144632o;

    /* renamed from: p */
    public boolean f144633p;

    /* renamed from: q */
    public int f144634q;

    public static final void L6(BaseRemarkUI baseRemarkUI) {
        if (!baseRemarkUI.M6()) {
            m2.j("MicroMsg.BaseRemarkUI", "onSaveWrapper(): not change, exit", null);
            baseRemarkUI.g5();
            baseRemarkUI.finish();
            return;
        }
        boolean z16 = true;
        if (!baseRemarkUI.N6()) {
            m2.j("MicroMsg.BaseRemarkUI", "onSaveWrapper(): not valid", null);
            r1 r1Var = new r1(baseRemarkUI);
            r1Var.g(baseRemarkUI.getString(R.string.n_j));
            r1Var.a(true);
            r1Var.n(baseRemarkUI.getString(R.string.h));
            r1Var.o();
            return;
        }
        baseRemarkUI.f144632o = true;
        d3 d3VarN = ((u1) ((i3) rg0.j1.s(i3.class))).fa().n(baseRemarkUI.f144631n, true);
        if (d3VarN != null) {
            String strH1 = d3VarN.h1();
            if (strH1 != null && !wk5.n0.K(strH1)) {
                z16 = false;
            }
            if (!z16) {
                baseRemarkUI.f144630m = d3VarN;
            }
        }
        if (!baseRemarkUI.Q6(baseRemarkUI.f144630m)) {
            m2.j("MicroMsg.BaseRemarkUI", "onSaveWrapper: onSave() == false", null);
            return;
        }
        m2.j("MicroMsg.BaseRemarkUI", "onSaveWrapper: onSave() == true, exit", null);
        baseRemarkUI.g5();
        baseRemarkUI.finish();
    }

    public abstract boolean M6();

    public boolean N6() {
        return true;
    }

    public abstract View O6(String str, d3 d3Var);

    public boolean P6() {
        if (!M6()) {
            m2.j("MicroMsg.BaseRemarkUI", "onCancelClick(): not change, exit", null);
            g5();
            return true;
        }
        r1 r1Var = new r1(this);
        r1Var.g(getString(R.string.bgj));
        r1Var.a(true);
        r1Var.n(getString(R.string.bgl));
        r1Var.j(getString(R.string.bgk));
        r1Var.b(new a(this));
        r1Var.o();
        return false;
    }

    public abstract boolean Q6(d3 d3Var);

    public abstract long R6();

    public abstract int S6();

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, vj.m6
    public void g5() {
        long jR6 = R6();
        if (jR6 < 0) {
            return;
        }
        oh5.l[] lVarArr = new oh5.l[4];
        lVarArr[0] = new oh5.l("profile_half_screen_source", Long.valueOf(jR6));
        lVarArr[1] = new oh5.l("half_screen_exit_type", Integer.valueOf(this.f144632o ? 1 : 2));
        lVarArr[2] = new oh5.l("chat_name", this.f144631n);
        lVarArr[3] = new oh5.l("finish_is_revise", this.f144632o ? 1 : null);
        Map mapK = ph5.c1.k(lVarArr);
        m2.j("MicroMsg.BaseRemarkUI", "username(" + this.f144631n + "), reportMap: " + mapK, null);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).lc("page_unexp", mapK, 34575);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.e1e;
    }

    public void onChange() {
        enableOptionMenu(N6() && M6());
    }

    @Override // com.tencent.mm.ui.vas.VASActivity
    public boolean onClickDialogSpaceOnHalfScreenMode() {
        return M6();
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x00d5  */
    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r14) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 570
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.profile.half_screen.BaseRemarkUI.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.ui.vas.VASActivity
    public boolean onVasBackPressed() {
        return !P6();
    }

    @Override // com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet set) {
        kotlin.jvm.internal.o.g(set, "set");
        super.superImportUIComponents(set);
        set.add(e.class);
    }
}
