package com.tencent.mm.ui.mvvm;

import a15.a0;
import android.content.Intent;
import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.UpdateSearchIndexAtOnceEvent;
import com.tencent.mm.plugin.mvvmlist.BaseMvvmListActivity;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import d35.j1;
import d35.k4;
import d35.x2;
import d45.y;
import hl.i1;
import java.util.HashSet;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import lq1.v;
import o25.a;
import o25.b;
import o25.e;
import o25.f;
import oh5.g;
import oh5.h;
import oh5.n;
import qq1.c;
import s25.j;
import vr.y1;
import x25.l0;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/ui/mvvm/MvvmContactListUI;", "Lcom/tencent/mm/plugin/mvvmlist/BaseMvvmListActivity;", "Ls25/j;", "<init>", "()V", "ui-selectcontact_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public class MvvmContactListUI extends BaseMvvmListActivity<j> {

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f196108i = 0;

    /* renamed from: e, reason: collision with root package name */
    public final g f196109e = h.a(new o25.h(this));

    /* renamed from: f, reason: collision with root package name */
    public final g f196110f = h.a(new a(this));

    /* renamed from: g, reason: collision with root package name */
    public final g f196111g = h.a(new o25.g(this));

    /* renamed from: h, reason: collision with root package name */
    public final g f196112h = h.a(new f(this));

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
        if (((Boolean) ((n) this.f196111g).getValue()).booleanValue()) {
            overridePendingTransition(R.anim.f34573p, R.anim.f34702dd);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return ((Number) ((n) this.f196112h).getValue()).intValue();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.c5o;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity
    public boolean isContentAtTop() {
        g gVar = this.f196109e;
        o.d(((i1) ((n) gVar).getValue()).h().getVisibility() == 0 ? ((i1) ((n) gVar).getValue()).h() : ((i1) ((n) gVar).getValue()).k());
        return !r0.canScrollVertically(-1);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        l0 l0Var;
        hideVKB();
        ft4.f stateCenter = getStateCenter();
        if (stateCenter != null) {
            stateCenter.v(new x25.a());
        }
        if (((Boolean) ((n) this.f196110f).getValue()).booleanValue()) {
            ft4.f stateCenter2 = getStateCenter();
            boolean z16 = false;
            if (stateCenter2 != null && (l0Var = (l0) stateCenter2.getState()) != null && !l0Var.e()) {
                z16 = true;
            }
            if (!z16) {
                return;
            }
        }
        super.onBackPressed();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setBackBtn(new b(this));
        ft4.f stateCenter = getStateCenter();
        if (stateCenter != null) {
            stateCenter.r(this, new e(this));
        }
        v vVar = (v) n0.c(v.class);
        Intent intent = getIntent();
        c cVar = c.MainUI;
        kq1.a aVar = (kq1.a) vVar;
        aVar.Kd(this, intent.getIntExtra("key_select_contact_report_page_id", 1107));
        aVar.sd(this, qq1.a.NewGroupChat);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        UpdateSearchIndexAtOnceEvent updateSearchIndexAtOnceEvent = new UpdateSearchIndexAtOnceEvent();
        updateSearchIndexAtOnceEvent.f52264g.f212357a = 0L;
        updateSearchIndexAtOnceEvent.e();
        if (getIntent().getIntExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0) == 16) {
            ((a0) ((y1) n0.c(y1.class))).getClass();
            y.f208167d.getClass();
            y.f208168e = false;
        }
    }

    @Override // com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet set) {
        o.g(set, "set");
        super.superImportUIComponents(set);
        set.add(j1.class);
        set.add(k4.class);
        set.add(x2.class);
        set.add(a35.b.class);
    }
}
