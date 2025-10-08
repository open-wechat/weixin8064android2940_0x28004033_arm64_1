package com.tencent.mm.plugin.finder.ui;

import android.content.Intent;
import android.os.Bundle;
import android.util.LongSparseArray;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.FinderMsgUIItemBrowseStruct;
import com.tencent.mm.plugin.finder.presenter.contract.FinderMsgOperateVM;
import com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContract;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.viewmodel.component.ba0;
import com.tencent.mm.plugin.finder.viewmodel.component.dr;
import com.tencent.mm.plugin.finder.viewmodel.component.gu;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import org.json.JSONException;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/ui/FinderWxMsgUI;", "Lcom/tencent/mm/plugin/finder/ui/MMFinderUI;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderWxMsgUI extends MMFinderUI {

    /* renamed from: r, reason: collision with root package name */
    public static final ArrayList f121145r = ph5.c0.d(new int[]{7, 2, 8, 18, 25, 35, 36, 39}, new int[]{3, 5, 40});

    /* renamed from: s, reason: collision with root package name */
    public static final int[] f121146s = {7, 8};

    /* renamed from: q, reason: collision with root package name */
    public final FinderNotifyContract.NotifyPresenter f121147q = new FinderNotifyContract.NotifyPresenter(2, f121146s, f121145r);

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    /* renamed from: N6 */
    public int getA() {
        return 117;
    }

    public final boolean T6() {
        a20 a20Var = a20.f118939a;
        return ((Number) ((o32.g) ((oh5.n) a20.f119064i5).getValue()).p()).intValue() == 1;
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        return !T6() ? ph5.z.y0(new Class[]{ba0.class, xo2.f.class, dr.class}) : ph5.z.y0(new Class[]{xo2.f.class, lp2.e.class, dr.class});
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        if (T6()) {
            setBackBtn(new fj(this));
        }
        View viewFindViewById = findViewById(R.id.fsn);
        viewFindViewById.setContentDescription(getString(R.string.enf));
        viewFindViewById.setOnClickListener(new gj(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        FinderMsgOperateVM finderMsgOperateVM;
        super.onActivityResult(i16, i17, intent);
        if (!T6() || (finderMsgOperateVM = this.f121147q.f116092p) == null) {
            return;
        }
        finderMsgOperateVM.d(i16, i16, intent);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (T6()) {
            ((gu) ((pp2.h8) d05.z.f207384a.a(this).c(pp2.h8.class))).f126493i = true;
            initView();
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_WX_MENTION_COMMENT_INT_SYNC, 0);
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_WX_MENTION_LIKE_INT_SYNC, 0);
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_WX_MENTION_OBJECT_LIEK_LIKE_INT_SYNC, 0);
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_WX_MENTION_OBJECT_RECOMMEND_LIKE_INT_SYNC, 0);
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_WX_MENTION_FOLLOW_ACCEPT_INT_SYNC, 0);
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_WX_MENTION_FRIEND_RECOMMEND_INT_SYNC, 0);
            ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).ke().Q("TLWxBubble");
            FinderNotifyContract.NotifyPresenter notifyPresenter = this.f121147q;
            notifyPresenter.f116096t.alive();
            notifyPresenter.f116098v.alive();
            notifyPresenter.f116097u.alive();
            int i16 = notifyPresenter.f116083d;
            if (i16 == 1 || i16 == 2) {
                String strYa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya();
                if (strYa == null) {
                    strYa = "";
                }
                FinderMsgUIItemBrowseStruct finderMsgUIItemBrowseStruct = notifyPresenter.f116094r;
                finderMsgUIItemBrowseStruct.f54590d = finderMsgUIItemBrowseStruct.b("SessionId", strYa, true);
                finderMsgUIItemBrowseStruct.f54604r = 2L;
            }
        }
        a20 a20Var = a20.f118939a;
        a20Var.L0().j();
        a20Var.z0().j();
        a20Var.a0().j();
        View viewFindViewById = findViewById(R.id.fsn);
        if (((Number) ((o32.g) ((oh5.n) a20.f118988d3).getValue()).p()).intValue() == 1) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/ui/FinderWxMsgUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/ui/FinderWxMsgUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/finder/ui/FinderWxMsgUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/ui/FinderWxMsgUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        ((kq1.a) ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.FinderWxMsgUI)).sd(this, qq1.a.Finder);
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        ((dr) d05.z.f207384a.a(context).a(dr.class)).f126143h = true;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() throws JSONException {
        char c16;
        super.onDestroy();
        if (T6()) {
            FinderNotifyContract.NotifyPresenter notifyPresenter = this.f121147q;
            notifyPresenter.f116096t.dead();
            notifyPresenter.f116098v.dead();
            notifyPresenter.f116097u.dead();
            ArrayList arrayList = notifyPresenter.f116091o;
            char c17 = 2;
            boolean z16 = true;
            int i16 = notifyPresenter.f116083d;
            if (i16 == 1 || i16 == 2) {
                Iterator it = arrayList.iterator();
                int i17 = 0;
                while (true) {
                    boolean zHasNext = it.hasNext();
                    FinderMsgUIItemBrowseStruct finderMsgUIItemBrowseStruct = notifyPresenter.f116094r;
                    if (!zHasNext) {
                        finderMsgUIItemBrowseStruct.k();
                        ((fk2.f3) bv4.n0.c(fk2.f3.class)).Dg(finderMsgUIItemBrowseStruct);
                        break;
                    }
                    Object next = it.next();
                    int i18 = i17 + 1;
                    if (i17 < 0) {
                        ph5.c0.p();
                        throw null;
                    }
                    FinderNotifyContract.NotifyViewCallback notifyViewCallback = (FinderNotifyContract.NotifyViewCallback) next;
                    List list = notifyPresenter.f116087h;
                    if (!((i17 < 0 || i17 >= ((ArrayList) list).size()) ? false : z16)) {
                        list = null;
                    }
                    if (list != null ? ((Boolean) list.get(i17)).booleanValue() : false) {
                        Long l16 = (Long) notifyPresenter.f116088i.get(Integer.valueOf(i17));
                        long jLongValue = l16 == null ? 0L : l16.longValue();
                        WxRecyclerAdapter wxRecyclerAdapter = notifyViewCallback.f116164m;
                        LongSparseArray longSparseArray = wxRecyclerAdapter != null ? wxRecyclerAdapter.B : null;
                        if (longSparseArray != null) {
                            int size = longSparseArray.size();
                            int i19 = 0;
                            while (i19 < size) {
                                longSparseArray.keyAt(i19);
                                c75.c cVar = ((c75.x0) longSparseArray.valueAt(i19)).f20472a;
                                if (cVar instanceof sf2.g) {
                                    if (cVar.getItemId() < jLongValue || jLongValue == 0) {
                                        int i26 = ((sf2.g) cVar).f355358d.field_type;
                                        if (i26 != 1) {
                                            c16 = 2;
                                            if (i26 == 2) {
                                                finderMsgUIItemBrowseStruct.f54600n++;
                                            } else if (i26 == 3) {
                                                finderMsgUIItemBrowseStruct.f54601o++;
                                            } else if (i26 == 5) {
                                                finderMsgUIItemBrowseStruct.f54602p++;
                                            }
                                        } else {
                                            c16 = 2;
                                            finderMsgUIItemBrowseStruct.f54599m++;
                                        }
                                        finderMsgUIItemBrowseStruct.f54594h++;
                                    } else {
                                        int i27 = ((sf2.g) cVar).f355358d.field_type;
                                        if (i27 == 1) {
                                            finderMsgUIItemBrowseStruct.f54595i++;
                                        } else if (i27 == 2) {
                                            finderMsgUIItemBrowseStruct.f54596j++;
                                        } else if (i27 == 3) {
                                            finderMsgUIItemBrowseStruct.f54597k++;
                                        } else if (i27 == 5) {
                                            finderMsgUIItemBrowseStruct.f54598l++;
                                        }
                                        finderMsgUIItemBrowseStruct.f54593g++;
                                        c16 = 2;
                                    }
                                    finderMsgUIItemBrowseStruct.f54592f++;
                                } else {
                                    c16 = 2;
                                }
                                i19++;
                                c17 = c16;
                            }
                        }
                    }
                    c17 = c17;
                    i17 = i18;
                    z16 = true;
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j(notifyPresenter.f116086g, "onDetach " + notifyPresenter.f116084e, null);
            arrayList.clear();
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        FinderNotifyContract.NotifyViewCallback notifyViewCallback;
        WxRecyclerAdapter wxRecyclerAdapter;
        super.onResume();
        if (T6()) {
            FinderNotifyContract.NotifyPresenter notifyPresenter = this.f121147q;
            notifyPresenter.getClass();
            notifyPresenter.f116090n = System.currentTimeMillis();
            if (!notifyPresenter.f116099w) {
                Iterator it = notifyPresenter.f116093q.iterator();
                int i16 = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    int i17 = i16 + 1;
                    if (i16 < 0) {
                        ph5.c0.p();
                        throw null;
                    }
                    ArrayList arrayList = (ArrayList) next;
                    if (arrayList.size() > 0 && (notifyViewCallback = (FinderNotifyContract.NotifyViewCallback) ph5.n0.Y(notifyPresenter.f116091o, i16)) != null && (wxRecyclerAdapter = notifyViewCallback.f116164m) != null) {
                        wxRecyclerAdapter.notifyItemRangeChanged(0, arrayList.size(), 3);
                    }
                    i16 = i17;
                }
            }
            notifyPresenter.f116099w = false;
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        if (T6()) {
            FinderNotifyContract.NotifyPresenter notifyPresenter = this.f121147q;
            notifyPresenter.getClass();
            notifyPresenter.f116094r.f54603q = System.currentTimeMillis() - notifyPresenter.f116090n;
            d05.u uVar = d05.u.f207372a;
            int iL3 = ((lp2.e) uVar.c(this).a(lp2.e.class)).L3();
            to2.k2 k2Var = (to2.k2) uVar.e(dz0.w6.class).a(to2.k2.class);
            String strS = nt0.w1.s();
            kotlin.jvm.internal.o.f(strS, "getUsernameFromUserInfo(...)");
            k2Var.F3(1, iL3, strS);
        }
    }
}
