package com.tencent.mm.plugin.profile.half_screen;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.flexbox.FlexboxLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pluginsdk.ui.tools.g7;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.x1;
import com.tencent.mm.vfs.z7;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.p1;
import u70.k2;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0005B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/profile/half_screen/ModImageDescriptionUI;", "Lcom/tencent/mm/plugin/profile/half_screen/BaseRemarkUI;", "Lcom/tencent/mm/view/recyclerview/WxRecyclerView;", "<init>", "()V", "com/tencent/mm/plugin/profile/half_screen/t", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class ModImageDescriptionUI extends BaseRemarkUI<WxRecyclerView> {

    /* renamed from: w, reason: collision with root package name */
    public static final t f144638w = new t(null);

    /* renamed from: r, reason: collision with root package name */
    public final LifecycleScope f144639r = new LifecycleScope("MicroMsg.ModImageDescriptionUI", this, 0, 4, null);

    /* renamed from: s, reason: collision with root package name */
    public final List f144640s = new ArrayList();

    /* renamed from: t, reason: collision with root package name */
    public final List f144641t = new ArrayList();

    /* renamed from: u, reason: collision with root package name */
    public final oh5.g f144642u = oh5.h.a(new z(this));

    /* renamed from: v, reason: collision with root package name */
    public final oh5.g f144643v = oh5.h.a(new y(this));

    public static final Object T6(ModImageDescriptionUI modImageDescriptionUI, c4 c4Var, List list, Continuation continuation) {
        modImageDescriptionUI.getClass();
        m2.j("MicroMsg.ModImageDescriptionUI", ph5.n0.e0(list, null, null, null, 0, null, null, 63, null), null);
        Object objG = kotlinx.coroutines.l.g(p1.f293216c, new f0(list, modImageDescriptionUI, new ArrayList(), c4Var, null), continuation);
        return objG == uh5.a.f373049d ? objG : oh5.f0.f319900a;
    }

    @Override // com.tencent.mm.plugin.profile.half_screen.BaseRemarkUI
    public boolean M6() {
        List list = this.f144641t;
        int size = ((ArrayList) list).size();
        List list2 = this.f144640s;
        if (size != ((ArrayList) list2).size()) {
            return true;
        }
        int size2 = ((ArrayList) list).size();
        for (int i16 = 0; i16 < size2; i16++) {
            if (!kotlin.jvm.internal.o.b(((ArrayList) list).get(i16), ((ArrayList) list2).get(i16))) {
                return true;
            }
        }
        return false;
    }

    @Override // com.tencent.mm.plugin.profile.half_screen.BaseRemarkUI
    public View O6(String username, d3 contact) {
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(contact, "contact");
        WxRecyclerView wxRecyclerView = new WxRecyclerView(this);
        wxRecyclerView.setAdapter((pb3.t0) ((oh5.n) this.f144643v).getValue());
        FlexboxLayoutManager flexboxLayoutManager = new FlexboxLayoutManager(this, 0, 1);
        flexboxLayoutManager.D(0);
        wxRecyclerView.setLayoutManager(flexboxLayoutManager);
        d3 d3Var = this.f144630m;
        if (d3Var != null) {
            kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
            com.tencent.mm.plugin.profile.j1.f144791a.g(d3Var, new LifecycleScope("MicroMsg.ModImageDescriptionUI", this, 0, 4, null), new b0(h0Var, this), new d0(h0Var, this));
        }
        return wxRecyclerView;
    }

    @Override // com.tencent.mm.plugin.profile.half_screen.BaseRemarkUI
    public boolean Q6(d3 d3Var) {
        return kotlin.jvm.internal.o.b(f144638w.b(new WeakReference(this), this.f144639r, d3Var, this.f144641t, new n0(this)), Boolean.TRUE);
    }

    @Override // com.tencent.mm.plugin.profile.half_screen.BaseRemarkUI
    public long R6() {
        return this.f144633p ? 0L : 6L;
    }

    @Override // com.tencent.mm.plugin.profile.half_screen.BaseRemarkUI
    public int S6() {
        return this.f144633p ? R.string.n_6 : R.string.o0i;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        m2.j("MicroMsg.ModImageDescriptionUI", "onAcvityResult requestCode:%d, resultCode:%d", Integer.valueOf(i16), Integer.valueOf(i17));
        String str = this.f144631n;
        if (str == null) {
            return;
        }
        if (i16 == 100) {
            j70.o oVar = (j70.o) bv4.n0.c(j70.o.class);
            String strA = py2.a.a();
            ((i70.e) oVar).getClass();
            String strB = g7.b(this, intent, strA);
            if (strB == null) {
                return;
            }
            int i18 = c4.f198366n;
            b4 b4Var = new b4(this);
            b4Var.d(R.string.n_1);
            b4Var.f198357g = 2;
            b4Var.f198356f = false;
            kotlinx.coroutines.l.d(us4.m.b(this), null, null, new j0(str, strB, this, b4Var.c(), null), 3, null);
            return;
        }
        if (i16 == 200) {
            if (intent == null) {
                m2.e("MicroMsg.ModImageDescriptionUI", "data shouldnot be null", null);
                return;
            }
            int i19 = c4.f198366n;
            b4 b4Var2 = new b4(this);
            b4Var2.d(R.string.n_1);
            b4Var2.f198357g = 2;
            b4Var2.f198356f = false;
            kotlinx.coroutines.l.d(us4.m.b(this), null, null, new k0(intent, this, b4Var2.c(), null), 3, null);
            return;
        }
        if (i16 != 400) {
            super.onActivityResult(i16, i17, intent);
            return;
        }
        if (intent == null) {
            m2.e("MicroMsg.ModImageDescriptionUI", "data shouldnot be null", null);
            return;
        }
        ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("remark_image_path");
        if (stringArrayListExtra != null) {
            ((ArrayList) this.f144641t).removeIf(new l0(stringArrayListExtra));
            onChange();
        }
    }

    @Override // com.tencent.mm.plugin.profile.half_screen.BaseRemarkUI
    public void onChange() {
        super.onChange();
        if (((ArrayList) this.f144641t).size() < 9 || this.f144633p) {
            TextView textView = this.f144628h;
            if (textView != null) {
                textView.setVisibility(8);
            }
        } else {
            TextView textView2 = this.f144628h;
            if (textView2 != null) {
                textView2.setVisibility(0);
            }
        }
        MvvmList.q(((pb3.t0) ((oh5.n) this.f144643v).getValue()).H, null, 1, null);
    }

    @Override // com.tencent.mm.plugin.profile.half_screen.BaseRemarkUI, com.tencent.mm.ui.vas.VASActivity
    public boolean onClickDialogSpaceOnHalfScreenMode() {
        if (this.f144633p) {
            return false;
        }
        return M6();
    }

    @Override // com.tencent.mm.plugin.profile.half_screen.BaseRemarkUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        int iF = is4.a.f(this, R.dimen.f36490c9);
        int iF2 = is4.a.f(this, R.dimen.f36462bl);
        ((LinearLayout) findViewById(R.id.m7j)).setPadding(iF, 0, iF, 0);
        TextView textView = this.f144628h;
        if (textView != null) {
            textView.setText(getString(R.string.o0n));
        }
        TextView textView2 = this.f144628h;
        if (textView2 != null) {
            textView2.setTextSize(0, is4.a.p(this, R.dimen.f36443b3));
        }
        TextView textView3 = this.f144628h;
        if (textView3 != null) {
            textView3.setPadding(iF2, 0, iF2, 0);
        }
        if (this.f144633p) {
            View viewFindViewById = findViewById(R.id.m7j);
            kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
            int iF3 = is4.a.f(this, R.dimen.amq);
            SnsMethodCalculate.markStartTimeMs("setPadding_bottom", "com.tencent.mm.plugin.sns.ad.dsl.DSLLayoutAttributeKt");
            viewFindViewById.setPadding(viewFindViewById.getPaddingLeft(), viewFindViewById.getPaddingTop(), viewFindViewById.getPaddingRight(), iF3);
            SnsMethodCalculate.markEndTimeMs("setPadding_bottom", "com.tencent.mm.plugin.sns.ad.dsl.DSLLayoutAttributeKt");
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        Iterable<x1> iterableT;
        super.onDestroy();
        List list = this.f144632o ? this.f144641t : this.f144640s;
        pv0.o oVarH = pv0.o.h();
        String strF = oVarH != null ? oVarH.f(this.f144631n) : null;
        if (strF == null) {
            return;
        }
        pv0.o oVarH2 = pv0.o.h();
        String strA = oVarH2 != null ? oVarH2.a(this.f144631n) : null;
        if (strA == null) {
            return;
        }
        m2.j("MicroMsg.ModImageDescriptionUI", "saved images desc file: " + ph5.n0.e0(list, null, null, null, 0, null, a0.f144653d, 31, null) + ", prefix: " + strF + ", remarkDir: " + strA, null);
        r6 r6Var = new r6(z7.a(strA));
        if (r6Var.m() && r6Var.w() && (iterableT = w6.t(strA, true)) != null) {
            for (x1 x1Var : iterableT) {
                if (x1Var != null) {
                    String name = x1Var.f199918b;
                    kotlin.jvm.internal.o.f(name, "name");
                    boolean z16 = false;
                    if (wk5.i0.w(name, strF, false)) {
                        if (!list.isEmpty()) {
                            Iterator it = list.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (kotlin.jvm.internal.o.b(((rf3.h) it.next()).f344942d, name)) {
                                        z16 = true;
                                        break;
                                    }
                                } else {
                                    break;
                                }
                            }
                        }
                        if (!z16) {
                            m2.j("MicroMsg.ModImageDescriptionUI", "delete useless file: ".concat(name), null);
                            x1Var.a();
                        }
                    }
                }
            }
        }
    }

    @Override // com.tencent.mm.plugin.profile.half_screen.BaseRemarkUI, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet set) {
        kotlin.jvm.internal.o.g(set, "set");
        super.superImportUIComponents(set);
        set.add(k2.class);
    }
}
