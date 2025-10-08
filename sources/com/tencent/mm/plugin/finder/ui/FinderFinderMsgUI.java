package com.tencent.mm.plugin.finder.ui;

import android.content.Intent;
import android.os.Bundle;
import android.util.LongSparseArray;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.FinderMsgUIItemBrowseStruct;
import com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContractNew;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import com.tencent.mm.plugin.finder.viewmodel.component.dr;
import com.tencent.mm.plugin.finder.viewmodel.component.ds;
import com.tencent.mm.plugin.finder.viewmodel.component.gu;
import com.tencent.mm.plugin.finder.viewmodel.component.or;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import org.json.JSONException;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/ui/FinderFinderMsgUI;", "Lcom/tencent/mm/plugin/finder/ui/MMFinderUI;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderFinderMsgUI extends MMFinderUI {

    /* renamed from: q */
    public static final ArrayList f120893q = ph5.c0.d(new int[]{2, 15, 25, 29, 33, 35, 36, 39}, new int[]{3, 5, 28, 40}, new int[]{1, 10, 17, 30});

    /* renamed from: r */
    public static final ArrayList f120894r = ph5.c0.d(new int[]{2, 15, 25, 35, 36}, new int[]{3, 5}, new int[]{1, 10, 17});

    /* renamed from: s */
    public static final int[] f120895s = {3, 4, 5};

    /* renamed from: t */
    public static final int[] f120896t = {12, 13, 14};

    /* renamed from: u */
    public static int f120897u = -1;

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    /* renamed from: N6 */
    public int getA() {
        if (f120897u == -1) {
            getIntent().getIntExtra("key_mention_business_type", -1);
        }
        return f120897u == 1 ? 269 : 7;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void dealContentView(View view) {
        super.dealContentView(view);
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        return ph5.z.y0(new Class[]{or.class, dr.class});
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(R.string.cqn);
        setBackBtn(new x5(this));
        findViewById(R.id.fsn).setOnClickListener(new y5(this));
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        d05.z zVar = d05.z.f207384a;
        ((gu) ((pp2.h8) zVar.a(this).c(pp2.h8.class))).f126493i = true;
        initView();
        FinderNotifyContractNew.f116228a.getClass();
        String strYa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya();
        if (strYa == null) {
            strYa = "";
        }
        FinderMsgUIItemBrowseStruct finderMsgUIItemBrowseStruct = FinderNotifyContractNew.f116229b;
        finderMsgUIItemBrowseStruct.f54590d = finderMsgUIItemBrowseStruct.b("SessionId", strYa, true);
        finderMsgUIItemBrowseStruct.f54604r = 2L;
        ((kq1.a) ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.FinderFinderMsgUI)).sd(this, qq1.a.Finder);
        a20 a20Var = a20.f118939a;
        a20Var.L0().j();
        a20Var.z0().j();
        a20Var.a0().j();
        ((o32.g) ((oh5.n) a20.f119098k9).getValue()).j();
        int intExtra = getIntent().getIntExtra("key_mention_business_type", 0);
        f120897u = intExtra;
        if (intExtra == 0) {
            View viewFindViewById = findViewById(R.id.fsn);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/ui/FinderFinderMsgUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/ui/FinderFinderMsgUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else if (intExtra == 1) {
            View viewFindViewById2 = findViewById(R.id.fsn);
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/ui/FinderFinderMsgUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/ui/FinderFinderMsgUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        ((dr) zVar.a(context).a(dr.class)).f126143h = true;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() throws JSONException {
        FinderNotifyContractNew.NotifyPresenter notifyPresenter;
        com.tencent.mm.sdk.platformtools.m2.j("FinderMsgNotifyUI", "onDestroy lastTabIndex :" + ((or) d05.z.f207384a.a(this).a(or.class)).L3(), null);
        super.onDestroy();
        ArrayList arrayList = new ArrayList();
        or orVar = (or) d05.z.f207384a.a(this).e(or.class);
        if (orVar != null) {
            for (FinderHomeTabFragment fragment : orVar.M3()) {
                kotlin.jvm.internal.o.g(fragment, "fragment");
                ds dsVar = (ds) d05.z.f207384a.b(fragment).e(ds.class);
                if (dsVar != null && (notifyPresenter = dsVar.f126152h) != null) {
                    arrayList.add(notifyPresenter);
                }
            }
        }
        FinderNotifyContractNew.f116228a.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.NotifyContractNew", "reportBrowser", null);
        Iterator it = arrayList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            FinderMsgUIItemBrowseStruct finderMsgUIItemBrowseStruct = FinderNotifyContractNew.f116229b;
            if (!zHasNext) {
                finderMsgUIItemBrowseStruct.k();
                ((fk2.f3) bv4.n0.c(fk2.f3.class)).Dg(finderMsgUIItemBrowseStruct);
                return;
            }
            FinderNotifyContractNew.NotifyPresenter notifyPresenter2 = (FinderNotifyContractNew.NotifyPresenter) it.next();
            if (notifyPresenter2.f116237n) {
                long j16 = notifyPresenter2.f116238o;
                FinderNotifyContractNew.NotifyViewCallback notifyViewCallback = notifyPresenter2.f116245v;
                if (notifyViewCallback == null) {
                    kotlin.jvm.internal.o.o("viewCallback");
                    throw null;
                }
                WxRecyclerAdapter wxRecyclerAdapter = notifyViewCallback.f116284s;
                LongSparseArray longSparseArray = wxRecyclerAdapter != null ? wxRecyclerAdapter.B : null;
                if (longSparseArray != null) {
                    int size = longSparseArray.size();
                    for (int i16 = 0; i16 < size; i16++) {
                        longSparseArray.keyAt(i16);
                        c75.x0 x0Var = (c75.x0) longSparseArray.valueAt(i16);
                        FinderNotifyContractNew.f116228a.getClass();
                        c75.c cVar = x0Var.f20472a;
                        if (cVar instanceof sf2.g) {
                            if (cVar.getItemId() < j16 || j16 == 0) {
                                int i17 = ((sf2.g) cVar).f355358d.field_type;
                                if (i17 == 1) {
                                    finderMsgUIItemBrowseStruct.f54599m++;
                                } else if (i17 == 2) {
                                    finderMsgUIItemBrowseStruct.f54600n++;
                                } else if (i17 == 3) {
                                    finderMsgUIItemBrowseStruct.f54601o++;
                                } else if (i17 == 5) {
                                    finderMsgUIItemBrowseStruct.f54602p++;
                                }
                                finderMsgUIItemBrowseStruct.f54594h++;
                            } else {
                                int i18 = ((sf2.g) cVar).f355358d.field_type;
                                if (i18 == 1) {
                                    finderMsgUIItemBrowseStruct.f54595i++;
                                } else if (i18 == 2) {
                                    finderMsgUIItemBrowseStruct.f54596j++;
                                } else if (i18 == 3) {
                                    finderMsgUIItemBrowseStruct.f54597k++;
                                } else if (i18 == 5) {
                                    finderMsgUIItemBrowseStruct.f54598l++;
                                }
                                finderMsgUIItemBrowseStruct.f54593g++;
                            }
                            finderMsgUIItemBrowseStruct.f54592f++;
                        }
                    }
                }
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() throws JSONException {
        super.onPause();
        com.tencent.mm.sdk.platformtools.m2.j("FinderMsgNotifyUI", "onPause", null);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        com.tencent.mm.sdk.platformtools.m2.j("FinderMsgNotifyUI", "onResume", null);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        d05.u uVar = d05.u.f207372a;
        int iL3 = ((or) uVar.c(this).a(or.class)).L3();
        com.tencent.mm.sdk.platformtools.m2.j("FinderMsgNotifyUI", "onStop lastTabIndex :" + iL3, null);
        int i16 = f120897u == 1 ? 2 : 1;
        to2.t1 t1Var = (to2.t1) uVar.e(dz0.w6.class).a(to2.t1.class);
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        t1Var.F3(i16, iL3, np2.c.e(context));
    }
}
