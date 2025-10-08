package com.tencent.mm.plugin.finder.nearby.live.square.find;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.i2;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.ui.MMLiveFinderUI;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.platformtools.m2;
import d05.a0;
import dz0.w6;
import g12.g;
import is4.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import kg2.c;
import kotlin.Metadata;
import kotlin.jvm.internal.i0;
import kotlin.jvm.internal.o;
import lq1.v;
import nt0.kc;
import p55.d;
import ph5.z;
import pp2.c7;
import pp2.ja;
import qh2.s;
import qh2.x;
import rg2.t2;
import ux1.i;
import vf2.k;
import vf2.n;
import wf2.b;
import x52.nl;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/nearby/live/square/find/FinderLiveFindPageUI;", "Lcom/tencent/mm/plugin/finder/ui/MMLiveFinderUI;", "<init>", "()V", "plugin-finder-nearby_release"}, k = 1, mv = {1, 9, 0})
@d(0)
/* loaded from: classes9.dex */
public final class FinderLiveFindPageUI extends MMLiveFinderUI {

    /* renamed from: t */
    public boolean f114596t;

    /* renamed from: s */
    public final FinderLiveFindPageFragment f114595s = new FinderLiveFindPageFragment();

    /* renamed from: u */
    public final boolean f114597u = g.f235098a.b();

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    /* renamed from: O6 */
    public String getF103627s() {
        return "FinderLiveFindPageUI";
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMLiveFinderUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        this.f114596t = true;
        x.f337126a.a();
        super.finish();
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return this.f114597u ? R.layout.ass : R.layout.asr;
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        return z.y0(new Class[]{n.class, a0.a(i0.a(ja.class)), b.class, a0.a(i0.a(c7.class)), t2.class});
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.plugin.finder.ui.MMLiveFinderUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setNavigationBarColor(0);
        getWindow().addFlags(134217728);
        d05.z zVar = d05.z.f207384a;
        String contextId = ((jz) zVar.a(this).a(jz.class)).f126832o;
        if ((contextId == null || contextId.length() == 0) == true) {
            m2.j("FinderLiveFindPageUI", "New NearBy activity contextid is null", null);
        } else {
            ((k) ((dc5.g) n0.c(dc5.g.class))).getClass();
            x xVar = x.f337126a;
            o.g(contextId, "contextId");
            m2.j("NearbyTabLifecycleReporter", "Nearby setContextId:".concat(contextId), null);
            x.f337127b = contextId;
        }
        androidx.appcompat.app.b supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.o();
        }
        boolean z16 = this.f114597u;
        if (z16) {
            getController().q0(getContext().getResources().getColor(R.color.u));
            setBackGroundColorResource(R.color.u);
        }
        findViewById(R.id.aae).setOnClickListener(new c(this));
        ((TextView) findViewById(R.id.fnn)).setTextSize(0, a.f(getContext(), R.dimen.b) * a.m(getContext()));
        r32.a aVar = nl.f420478j3;
        int iIntValue = ((Number) aVar.p()).intValue();
        if (iIntValue == 1) {
            View viewFindViewById = findViewById(R.id.md6);
            if (viewFindViewById != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/nearby/live/square/find/FinderLiveFindPageUI", "initNewUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/nearby/live/square/find/FinderLiveFindPageUI", "initNewUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            TextView textView = (TextView) findViewById(R.id.fnn);
            if (textView != null) {
                textView.setText(getContext().getResources().getString(R.string.h6z));
            }
            View viewFindViewById2 = findViewById(R.id.f_h);
            if (viewFindViewById2 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/nearby/live/square/find/FinderLiveFindPageUI", "initNewUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/nearby/live/square/find/FinderLiveFindPageUI", "initNewUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        } else {
            View viewFindViewById3 = findViewById(R.id.md6);
            if (viewFindViewById3 != null) {
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList3.add(0);
                Collections.reverse(arrayList3);
                ie0.a.d(viewFindViewById3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/nearby/live/square/find/FinderLiveFindPageUI", "initOldUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/nearby/live/square/find/FinderLiveFindPageUI", "initOldUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            TextView textView2 = (TextView) findViewById(R.id.fnn);
            if (textView2 != null) {
                textView2.setText(getContext().getResources().getString(R.string.dfa));
            }
            View viewFindViewById4 = findViewById(R.id.f_h);
            if (viewFindViewById4 != null) {
                ArrayList arrayList4 = new ArrayList();
                ThreadLocal threadLocal4 = je0.c.f279565a;
                arrayList4.add(8);
                Collections.reverse(arrayList4);
                ie0.a.d(viewFindViewById4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/nearby/live/square/find/FinderLiveFindPageUI", "initOldUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById4.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(viewFindViewById4, "com/tencent/mm/plugin/finder/nearby/live/square/find/FinderLiveFindPageUI", "initOldUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        m2.j("FinderLiveFindPageUI", "useNewUI:" + iIntValue, null);
        Intent intent = getIntent();
        Bundle extras = intent != null ? intent.getExtras() : null;
        FinderLiveFindPageFragment finderLiveFindPageFragment = this.f114595s;
        finderLiveFindPageFragment.setArguments(extras);
        Bundle arguments = finderLiveFindPageFragment.getArguments();
        if (arguments != null) {
            arguments.putInt("key_use_dark_style", z16 ? 1 : 0);
        }
        i2 i2VarBeginTransaction = getSupportFragmentManager().beginTransaction();
        i2VarBeginTransaction.h(R.id.g7m, finderLiveFindPageFragment, null, 1);
        i2VarBeginTransaction.n(finderLiveFindPageFragment);
        i2VarBeginTransaction.e();
        finderLiveFindPageFragment.h0(this);
        ((n) zVar.a(this).a(n.class)).E3();
        if (((Number) aVar.p()).intValue() == 0) {
            ((w6) n0.c(w6.class)).ke().Q("FinderLiveEntrance");
        }
        this.f114596t = false;
        s sVar = s.f337091a;
        s.f337093c = kc.c();
        m2.j("FinderNearbyLiveLoadingReporter", "tickActivityOnCreate", null);
        L6();
        ((kq1.a) ((v) n0.c(v.class))).Ld(this, qq1.c.NearbyLiveSquareTabFragment);
        ((kq1.a) ((v) n0.c(v.class))).Rd(this, "FinderLiveFindPageUI");
        ((kq1.a) ((v) n0.c(v.class))).ae(this, 40, 25388);
        ((kq1.a) ((v) n0.c(v.class))).da(this, new kg2.d(this));
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        this.f114595s.setArguments(intent != null ? intent.getExtras() : null);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMLiveFinderUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        if (this.f114596t) {
            i iVar = ux1.o.f376758a;
            ux1.o.f376759b = false;
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMLiveFinderUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        i iVar = ux1.o.f376758a;
        ux1.o.f376759b = true;
        super.onResume();
    }
}
