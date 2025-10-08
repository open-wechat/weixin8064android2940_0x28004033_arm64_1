package com.tencent.mm.plugin.sns.ui;

import android.os.Process;
import android.view.View;
import android.view.animation.Animation;
import android.widget.AbsListView;
import android.widget.ListView;
import com.tencent.mm.R;
import com.tencent.mm.hardcoder.WXHardCoderJNI;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.base.MMOverScrollView;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes4.dex */
public class lv implements xt {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SnsUserUI f159881a;

    public lv(SnsUserUI snsUserUI) {
        this.f159881a = snsUserUI;
    }

    @Override // com.tencent.mm.plugin.sns.ui.xt
    public void a() {
        Animation animation;
        SnsMethodCalculate.markStartTimeMs("onListScolling", "com.tencent.mm.plugin.sns.ui.SnsUserUI$4");
        SnsUserUI snsUserUI = this.f159881a;
        int firstVisiblePosition = SnsUserUI.T6(snsUserUI).f157757d.getFirstVisiblePosition();
        View childAt = SnsUserUI.T6(snsUserUI).f157757d.getChildAt(0);
        SnsUserUI.U6(snsUserUI);
        SnsUserUI.T6(snsUserUI).p();
        if (childAt != null) {
            String.valueOf(childAt.getTop());
        }
        if (childAt != null && firstVisiblePosition == 0 && childAt.getTop() == 0 && SnsUserUI.T6(snsUserUI).p()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUserUI", "will do up fetch, %s", Boolean.valueOf(SnsUserUI.U6(snsUserUI)));
            if (SnsUserUI.U6(snsUserUI)) {
                SnsMethodCalculate.markEndTimeMs("onListScolling", "com.tencent.mm.plugin.sns.ui.SnsUserUI$4");
                return;
            }
            SnsUIAction snsUIActionT6 = SnsUserUI.T6(snsUserUI);
            snsUIActionT6.getClass();
            SnsMethodCalculate.markStartTimeMs("startUpLoadingAnimation", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
            SnsHeader snsHeader = snsUIActionT6.f157766p;
            if (snsHeader != null) {
                SnsMethodCalculate.markStartTimeMs("startLoadingAnimation", "com.tencent.mm.plugin.sns.ui.SnsHeader");
                gh ghVar = snsHeader.f157400d;
                if (ghVar != null && ghVar.f158635i != null && (animation = snsHeader.f157415v) != null) {
                    animation.cancel();
                    animation.reset();
                    snsHeader.f157400d.f158635i.startAnimation(animation);
                }
                SnsMethodCalculate.markEndTimeMs("startLoadingAnimation", "com.tencent.mm.plugin.sns.ui.SnsHeader");
            }
            SnsMethodCalculate.markEndTimeMs("startUpLoadingAnimation", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
            SnsMethodCalculate.markStartTimeMs("access$902", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
            snsUserUI.H = true;
            SnsMethodCalculate.markEndTimeMs("access$902", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
            com.tencent.mm.plugin.sns.model.d6 d6VarR6 = SnsUserUI.R6(snsUserUI);
            getType();
            d6VarR6.g(2, SnsUserUI.L6(snsUserUI), 1, SnsUserUI.O6(snsUserUI), 0L, SnsUserUI.Q6(snsUserUI));
            SnsUserUI.S6(snsUserUI, 1);
        } else if (!SnsUserUI.U6(snsUserUI)) {
            SnsUIAction snsUIActionT62 = SnsUserUI.T6(snsUserUI);
            snsUIActionT62.getClass();
            SnsMethodCalculate.markStartTimeMs("isListLoadingState", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
            LoadingMoreView loadingMoreView = snsUIActionT62.f157765o;
            loadingMoreView.getClass();
            SnsMethodCalculate.markStartTimeMs("isLoading", "com.tencent.mm.plugin.sns.ui.LoadingMoreView");
            boolean z16 = loadingMoreView.f156593f.getVisibility() == 0;
            SnsMethodCalculate.markEndTimeMs("isLoading", "com.tencent.mm.plugin.sns.ui.LoadingMoreView");
            SnsMethodCalculate.markEndTimeMs("isListLoadingState", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
            if (z16 && SnsUserUI.T6(snsUserUI).p() && !SnsUserUI.T6(snsUserUI).f157769s && SnsUserUI.T6(snsUserUI).n()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUserUI", "onListScolling: bottom load data", null);
                SnsMethodCalculate.markStartTimeMs("access$902", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
                snsUserUI.H = true;
                SnsMethodCalculate.markEndTimeMs("access$902", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
                SnsUserUI.T6(snsUserUI).h();
            }
        }
        SnsMethodCalculate.markEndTimeMs("onListScolling", "com.tencent.mm.plugin.sns.ui.SnsUserUI$4");
    }

    @Override // com.tencent.mm.plugin.sns.ui.xt
    public void b(pw3.p0 p0Var) {
        SnsMethodCalculate.markStartTimeMs("onSnsUserDateUpdate", "com.tencent.mm.plugin.sns.ui.SnsUserUI$4");
        int i16 = SnsUserUI.U;
        SnsMethodCalculate.markStartTimeMs("access$1302", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
        SnsUserUI snsUserUI = this.f159881a;
        snsUserUI.I = p0Var;
        SnsMethodCalculate.markEndTimeMs("access$1302", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
        SnsMethodCalculate.markStartTimeMs("access$1400", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
        SnsMethodCalculate.markStartTimeMs("updateDatePickerEnable", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        SnsMethodCalculate.markStartTimeMs("isDatePickerEnable", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
        pw3.p0 p0Var2 = snsUserUI.I;
        boolean z16 = (p0Var2 == null || com.tencent.mm.sdk.platformtools.x8.L0(p0Var2.f331541a) || com.tencent.mm.sdk.platformtools.x8.L0(snsUserUI.I.f331542b)) ? false : true;
        SnsMethodCalculate.markEndTimeMs("isDatePickerEnable", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUserUI", "username:%s, datePickerEnable:%s", snsUserUI.f157874i, Boolean.valueOf(z16));
        if (com.tencent.mm.sdk.platformtools.x8.D0(snsUserUI.f157875m, snsUserUI.f157874i) && z16) {
            snsUserUI.f157887y.setVisibility(0);
            snsUserUI.f157885w.setOnClickListener(new yu(snsUserUI));
        } else {
            snsUserUI.f157887y.setVisibility(8);
            snsUserUI.f157885w.setOnClickListener(null);
        }
        SnsMethodCalculate.markEndTimeMs("updateDatePickerEnable", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
        SnsMethodCalculate.markEndTimeMs("access$1400", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
        SnsMethodCalculate.markEndTimeMs("onSnsUserDateUpdate", "com.tencent.mm.plugin.sns.ui.SnsUserUI$4");
    }

    @Override // com.tencent.mm.plugin.sns.ui.xt
    public void c(int i16, int i17) {
        Object item;
        SnsMethodCalculate.markStartTimeMs("onActionBarChange", "com.tencent.mm.plugin.sns.ui.SnsUserUI$4");
        SnsUserUI snsUserUI = this.f159881a;
        if (i17 <= 0) {
            int i18 = SnsUserUI.U;
            SnsMethodCalculate.markStartTimeMs("access$1100", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
            snsUserUI.getClass();
            SnsMethodCalculate.markStartTimeMs("hideYearTip", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
            snsUserUI.f157884v.setVisibility(8);
            SnsMethodCalculate.markEndTimeMs("hideYearTip", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
            SnsMethodCalculate.markEndTimeMs("access$1100", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
        } else {
            int i19 = SnsUserUI.U;
            SnsMethodCalculate.markStartTimeMs("access$1200", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
            snsUserUI.getClass();
            SnsMethodCalculate.markStartTimeMs("displayYearTip", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
            mm mmVar = snsUserUI.f157870e;
            mmVar.getClass();
            SnsMethodCalculate.markStartTimeMs("getRealPosition", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
            HashMap map = (HashMap) mmVar.f234106h;
            int iIntValue = map.get(Integer.valueOf(i16)) == null ? -1 : ((Integer) map.get(Integer.valueOf(i16))).intValue();
            SnsMethodCalculate.markEndTimeMs("getRealPosition", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
            if (iIntValue != -1 && (item = snsUserUI.f157870e.getItem(iIntValue)) != null && (item instanceof SnsInfo)) {
                SnsInfo snsInfo = (SnsInfo) item;
                if (snsInfo.field_head != 0) {
                    float f16 = i17 / 100.0f;
                    if (f16 != snsUserUI.f157884v.getAlpha()) {
                        snsUserUI.f157884v.setAlpha(f16);
                    }
                    snsUserUI.f157884v.setVisibility(0);
                    if (snsUserUI.D != snsInfo.getHead() / 10000) {
                        snsUserUI.D = snsInfo.getHead() / 10000;
                        snsUserUI.f157886x.setText(String.format(snsUserUI.getResources().getString(R.string.jh6), Integer.valueOf(snsUserUI.D)));
                    }
                    snsUserUI.E = (snsInfo.getHead() / 100) % snsUserUI.D;
                }
            }
            SnsMethodCalculate.markEndTimeMs("displayYearTip", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
            SnsMethodCalculate.markEndTimeMs("access$1200", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
        }
        SnsMethodCalculate.markEndTimeMs("onActionBarChange", "com.tencent.mm.plugin.sns.ui.SnsUserUI$4");
    }

    @Override // com.tencent.mm.plugin.sns.ui.xt
    public void d(AbsListView absListView, int i16) {
        SnsMethodCalculate.markStartTimeMs("onListViewScoll", "com.tencent.mm.plugin.sns.ui.SnsUserUI$4");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUserUI", "onListViewScoll %s", Integer.valueOf(i16));
        if (i16 == 2) {
            WXHardCoderJNI wXHardCoderJNI = WXHardCoderJNI.getInstance();
            boolean hcSNSUserScrollEnable = WXHardCoderJNI.getInstance().getHcSNSUserScrollEnable();
            int i17 = SnsUserUI.U;
            SnsMethodCalculate.markStartTimeMs("access$1000", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
            SnsUserUI snsUserUI = this.f159881a;
            int i18 = snsUserUI.f157880r;
            SnsMethodCalculate.markEndTimeMs("access$1000", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
            wXHardCoderJNI.stopPerformance(hcSNSUserScrollEnable, i18);
            int iStartPerformance = WXHardCoderJNI.getInstance().startPerformance(WXHardCoderJNI.getInstance().getHcSNSUserScrollEnable(), WXHardCoderJNI.getInstance().getHcSNSUserScrollDelay(), WXHardCoderJNI.getInstance().getHcSNSUserScrollCPU(), WXHardCoderJNI.getInstance().getHcSNSUserScrollIO(), WXHardCoderJNI.getInstance().getHcSNSUserScrollThr() ? Process.myTid() : 0, WXHardCoderJNI.getInstance().getHcSNSUserScrollTimeout(), 704, WXHardCoderJNI.getInstance().getHcSNSUserScrollAction(), "MicroMsg.SnsUserUI");
            SnsMethodCalculate.markStartTimeMs("access$1002", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
            snsUserUI.f157880r = iStartPerformance;
            SnsMethodCalculate.markEndTimeMs("access$1002", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
            SnsMethodCalculate.markStartTimeMs("access$1000", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
            int i19 = snsUserUI.f157880r;
            SnsMethodCalculate.markEndTimeMs("access$1000", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUserUI", "summer hardcoder sns startPerformance [%s]", Integer.valueOf(i19));
        }
        SnsMethodCalculate.markEndTimeMs("onListViewScoll", "com.tencent.mm.plugin.sns.ui.SnsUserUI$4");
    }

    @Override // com.tencent.mm.plugin.sns.ui.xt
    public void e(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onFling", "com.tencent.mm.plugin.sns.ui.SnsUserUI$4");
        SnsMethodCalculate.markEndTimeMs("onFling", "com.tencent.mm.plugin.sns.ui.SnsUserUI$4");
    }

    @Override // com.tencent.mm.plugin.sns.ui.xt
    public void f(boolean z16, int i16, List list, List list2) {
        SnsMethodCalculate.markStartTimeMs("notifyList", "com.tencent.mm.plugin.sns.ui.SnsUserUI$4");
        SnsUserUI snsUserUI = this.f159881a;
        if (i16 != -1 && SnsUserUI.K6(snsUserUI) != null) {
            mm mmVarK6 = SnsUserUI.K6(snsUserUI);
            mmVarK6.getClass();
            SnsMethodCalculate.markStartTimeMs("addFristItem", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
            pm pmVar = mmVarK6.F;
            if (pmVar != null) {
                SnsMethodCalculate.markStartTimeMs("addHeaderItem", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapterHelper");
                SnsInfo snsInfoG1 = com.tencent.mm.plugin.sns.model.l4.ic().G1(i16);
                if (snsInfoG1 == null || snsInfoG1.getTimeLine().ContentObj == null || pmVar.f160229d.size() <= 0) {
                    SnsMethodCalculate.markEndTimeMs("addHeaderItem", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapterHelper");
                } else {
                    if (qy3.b.f340926a.a()) {
                        pmVar.f160229d.add(2, snsInfoG1);
                    } else {
                        pmVar.f160229d.add(1, snsInfoG1);
                    }
                    pmVar.f();
                    pmVar.e();
                    SnsMethodCalculate.markEndTimeMs("addHeaderItem", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapterHelper");
                }
            }
            SnsMethodCalculate.markEndTimeMs("addFristItem", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
        }
        if (SnsUserUI.K6(snsUserUI) != null && list != null && list2 != null) {
            mm mmVarK62 = SnsUserUI.K6(snsUserUI);
            mmVarK62.getClass();
            SnsMethodCalculate.markStartTimeMs("updateItems", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
            if (mmVarK62.I) {
                rm rmVar = mmVarK62.G;
                if (rmVar == null || list.size() + list2.size() == 0) {
                    SnsMethodCalculate.markEndTimeMs("updateItems", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
                } else {
                    SnsMethodCalculate.markStartTimeMs("updateItems", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapterSearchHelper");
                    SnsMethodCalculate.markStartTimeMs("removeItems", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapterSearchHelper");
                    if (list.size() == 0) {
                        SnsMethodCalculate.markEndTimeMs("removeItems", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapterSearchHelper");
                    } else {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            int iIntValue = ((Integer) it.next()).intValue();
                            int size = rmVar.f160466d.size();
                            int i17 = 1;
                            while (true) {
                                if (i17 >= size) {
                                    break;
                                }
                                SnsInfo snsInfo = (SnsInfo) rmVar.f160466d.get(i17);
                                if (snsInfo != null && snsInfo.localid == iIntValue) {
                                    rmVar.f160466d.remove(i17);
                                    break;
                                }
                                i17++;
                            }
                        }
                        SnsMethodCalculate.markEndTimeMs("removeItems", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapterSearchHelper");
                    }
                    SnsMethodCalculate.markStartTimeMs("changeItems", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapterSearchHelper");
                    if (list2.size() == 0) {
                        SnsMethodCalculate.markEndTimeMs("changeItems", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapterSearchHelper");
                    } else {
                        LinkedList linkedList = new LinkedList();
                        int i18 = 1;
                        while (i18 < rmVar.f160466d.size()) {
                            SnsInfo snsInfo2 = (SnsInfo) rmVar.f160466d.get(i18);
                            if (snsInfo2 != null) {
                                Iterator it5 = list2.iterator();
                                while (true) {
                                    if (!it5.hasNext()) {
                                        break;
                                    }
                                    int iIntValue2 = ((Integer) it5.next()).intValue();
                                    if (snsInfo2.localid == iIntValue2) {
                                        rmVar.f160466d.remove(i18);
                                        linkedList.add(com.tencent.mm.plugin.sns.model.l4.ic().G1(iIntValue2));
                                        i18--;
                                        break;
                                    }
                                }
                            }
                            i18++;
                        }
                        Iterator it6 = linkedList.iterator();
                        while (it6.hasNext()) {
                            rmVar.f160466d.add((SnsInfo) it6.next());
                        }
                        SnsMethodCalculate.markEndTimeMs("changeItems", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapterSearchHelper");
                    }
                    SnsMethodCalculate.markStartTimeMs("sortInMemery", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapterSearchHelper");
                    Collections.sort(rmVar.f160466d, rmVar.f160472j);
                    SnsMethodCalculate.markEndTimeMs("sortInMemery", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapterSearchHelper");
                    SnsMethodCalculate.markStartTimeMs("refreshInMemery", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapterSearchHelper");
                    rmVar.d(rmVar.f160470h, rmVar.f160466d);
                    SnsMethodCalculate.markEndTimeMs("refreshInMemery", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapterSearchHelper");
                    SnsMethodCalculate.markEndTimeMs("updateItems", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapterSearchHelper");
                    SnsMethodCalculate.markEndTimeMs("updateItems", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
                }
            } else {
                pm pmVar2 = mmVarK62.F;
                if (pmVar2 == null || list.size() + list2.size() == 0) {
                    SnsMethodCalculate.markEndTimeMs("updateItems", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
                } else {
                    SnsMethodCalculate.markStartTimeMs("updateItems", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapterHelper");
                    SnsMethodCalculate.markStartTimeMs("removeItems", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapterHelper");
                    if (list.size() == 0) {
                        SnsMethodCalculate.markEndTimeMs("removeItems", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapterHelper");
                    } else {
                        Iterator it7 = list.iterator();
                        while (it7.hasNext()) {
                            int iIntValue3 = ((Integer) it7.next()).intValue();
                            int size2 = pmVar2.f160229d.size();
                            int i19 = 1;
                            while (true) {
                                if (i19 >= size2) {
                                    break;
                                }
                                SnsInfo snsInfo3 = (SnsInfo) pmVar2.f160229d.get(i19);
                                if (snsInfo3 != null && snsInfo3.localid == iIntValue3) {
                                    pmVar2.f160229d.remove(i19);
                                    break;
                                }
                                i19++;
                            }
                        }
                        SnsMethodCalculate.markEndTimeMs("removeItems", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapterHelper");
                    }
                    SnsMethodCalculate.markStartTimeMs("changeItems", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapterHelper");
                    if (list2.size() == 0) {
                        SnsMethodCalculate.markEndTimeMs("changeItems", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapterHelper");
                    } else {
                        LinkedList linkedList2 = new LinkedList();
                        int i26 = 1;
                        while (i26 < pmVar2.f160229d.size()) {
                            SnsInfo snsInfo4 = (SnsInfo) pmVar2.f160229d.get(i26);
                            if (snsInfo4 != null) {
                                Iterator it8 = list2.iterator();
                                while (true) {
                                    if (!it8.hasNext()) {
                                        break;
                                    }
                                    int iIntValue4 = ((Integer) it8.next()).intValue();
                                    if (snsInfo4.localid == iIntValue4) {
                                        pmVar2.f160229d.remove(i26);
                                        linkedList2.add(com.tencent.mm.plugin.sns.model.l4.ic().G1(iIntValue4));
                                        i26--;
                                        break;
                                    }
                                }
                            }
                            i26++;
                        }
                        Iterator it9 = linkedList2.iterator();
                        while (it9.hasNext()) {
                            pmVar2.f160229d.add((SnsInfo) it9.next());
                        }
                        SnsMethodCalculate.markEndTimeMs("changeItems", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapterHelper");
                    }
                    pmVar2.f();
                    pmVar2.e();
                    SnsMethodCalculate.markEndTimeMs("updateItems", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapterHelper");
                    SnsMethodCalculate.markEndTimeMs("updateItems", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
                }
            }
        }
        if (z16 && SnsUserUI.K6(snsUserUI) != null) {
            mm mmVarK63 = SnsUserUI.K6(snsUserUI);
            mmVarK63.getClass();
            SnsMethodCalculate.markStartTimeMs("resetCursor", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
            mmVarK63.P(true);
            SnsMethodCalculate.markEndTimeMs("resetCursor", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
        }
        SnsMethodCalculate.markEndTimeMs("notifyList", "com.tencent.mm.plugin.sns.ui.SnsUserUI$4");
    }

    @Override // com.tencent.mm.plugin.sns.ui.xt
    public void g() {
        SnsMethodCalculate.markStartTimeMs("onLoadingMore", "com.tencent.mm.plugin.sns.ui.SnsUserUI$4");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUserUI", "onLoadingMore: ", null);
        SnsUserUI snsUserUI = this.f159881a;
        if (SnsUserUI.K6(snsUserUI) == null || !SnsUserUI.K6(snsUserUI).M()) {
            if (SnsUserUI.R6(snsUserUI) == null) {
                com.tencent.mm.plugin.sns.model.d6 d6VarJc = com.tencent.mm.plugin.sns.model.l4.Jc();
                SnsMethodCalculate.markStartTimeMs("access$402", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
                snsUserUI.f157873h = d6VarJc;
                SnsMethodCalculate.markEndTimeMs("access$402", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUserUI", "onLoadingMore: doNpList", null);
            getType();
            com.tencent.mm.plugin.sns.model.d6 d6VarR6 = SnsUserUI.R6(snsUserUI);
            getType();
            String strL6 = SnsUserUI.L6(snsUserUI);
            SnsMethodCalculate.markStartTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
            boolean z16 = snsUserUI.f157876n;
            SnsMethodCalculate.markEndTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
            d6VarR6.f(2, strL6, z16, SnsUserUI.O6(snsUserUI), SnsUserUI.Q6(snsUserUI));
            com.tencent.mm.sdk.platformtools.q3 q3VarSd = com.tencent.mm.plugin.sns.model.l4.sd();
            SnsMethodCalculate.markStartTimeMs("access$700", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
            Runnable runnable = snsUserUI.L;
            SnsMethodCalculate.markEndTimeMs("access$700", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
            q3VarSd.postDelayed(runnable, 3000L);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUserUI", "onLoadingMore: doOtherList", null);
            com.tencent.mm.plugin.sns.model.d6 d6VarR62 = SnsUserUI.R6(snsUserUI);
            getType();
            d6VarR62.g(2, SnsUserUI.L6(snsUserUI), 2, SnsUserUI.O6(snsUserUI), 0L, SnsUserUI.Q6(snsUserUI));
            SnsUserUI.S6(snsUserUI, 2);
        }
        if (SnsUserUI.T6(snsUserUI) != null) {
            SnsUIAction snsUIActionT6 = SnsUserUI.T6(snsUserUI);
            snsUIActionT6.getClass();
            SnsMethodCalculate.markStartTimeMs("startDownLoadingAnimation", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
            LoadingMoreView loadingMoreView = snsUIActionT6.f157765o;
            if (loadingMoreView != null) {
                loadingMoreView.c();
            }
            SnsMethodCalculate.markEndTimeMs("startDownLoadingAnimation", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
        }
        SnsMethodCalculate.markEndTimeMs("onLoadingMore", "com.tencent.mm.plugin.sns.ui.SnsUserUI$4");
    }

    @Override // com.tencent.mm.plugin.sns.ui.xt
    public View getActionBar() {
        SnsMethodCalculate.markStartTimeMs("getActionBar", "com.tencent.mm.plugin.sns.ui.SnsUserUI$4");
        View viewFindViewById = this.f159881a.findViewById(R.id.f39176ei);
        SnsMethodCalculate.markEndTimeMs("getActionBar", "com.tencent.mm.plugin.sns.ui.SnsUserUI$4");
        return viewFindViewById;
    }

    @Override // com.tencent.mm.plugin.sns.ui.xt
    public View getMaskView() {
        SnsMethodCalculate.markStartTimeMs("getMaskView", "com.tencent.mm.plugin.sns.ui.SnsUserUI$4");
        View viewFindViewById = this.f159881a.findViewById(R.id.n7r);
        SnsMethodCalculate.markEndTimeMs("getMaskView", "com.tencent.mm.plugin.sns.ui.SnsUserUI$4");
        return viewFindViewById;
    }

    @Override // com.tencent.mm.plugin.sns.ui.xt
    public int getType() {
        SnsMethodCalculate.markStartTimeMs("getType", "com.tencent.mm.plugin.sns.ui.SnsUserUI$4");
        SnsMethodCalculate.markEndTimeMs("getType", "com.tencent.mm.plugin.sns.ui.SnsUserUI$4");
        return 2;
    }

    @Override // com.tencent.mm.plugin.sns.ui.xt
    public void h() {
        SnsMethodCalculate.markStartTimeMs("onLoadingTap", "com.tencent.mm.plugin.sns.ui.SnsUserUI$4");
        SnsUserUI snsUserUI = this.f159881a;
        if (SnsUserUI.K6(snsUserUI) == null || !SnsUserUI.K6(snsUserUI).M()) {
            com.tencent.mm.plugin.sns.model.d6 d6VarR6 = SnsUserUI.R6(snsUserUI);
            getType();
            String strL6 = SnsUserUI.L6(snsUserUI);
            SnsMethodCalculate.markStartTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
            boolean z16 = snsUserUI.f157876n;
            SnsMethodCalculate.markEndTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
            d6VarR6.e(2, strL6, z16, SnsUserUI.O6(snsUserUI), SnsUserUI.Q6(snsUserUI));
            com.tencent.mm.plugin.sns.statistics.l0 l0Var = com.tencent.mm.plugin.sns.statistics.l0.f155111l0;
            l0Var.getClass();
            SnsMethodCalculate.markStartTimeMs("increaseAlbumDragCount", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
            l0Var.f155140r.f57857k++;
            SnsMethodCalculate.markEndTimeMs("increaseAlbumDragCount", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        }
        SnsMethodCalculate.markEndTimeMs("onLoadingTap", "com.tencent.mm.plugin.sns.ui.SnsUserUI$4");
    }

    @Override // com.tencent.mm.plugin.sns.ui.xt
    public ListView i() {
        SnsMethodCalculate.markStartTimeMs("getSnsListView", "com.tencent.mm.plugin.sns.ui.SnsUserUI$4");
        ListView listView = (ListView) this.f159881a.findViewById(R.id.f43253na4);
        SnsMethodCalculate.markEndTimeMs("getSnsListView", "com.tencent.mm.plugin.sns.ui.SnsUserUI$4");
        return listView;
    }

    @Override // com.tencent.mm.plugin.sns.ui.xt
    public MMOverScrollView j() {
        SnsMethodCalculate.markStartTimeMs("getSnsPushDownView", "com.tencent.mm.plugin.sns.ui.SnsUserUI$4");
        MMOverScrollView mMOverScrollView = (MMOverScrollView) this.f159881a.findViewById(R.id.nah);
        SnsMethodCalculate.markEndTimeMs("getSnsPushDownView", "com.tencent.mm.plugin.sns.ui.SnsUserUI$4");
        return mMOverScrollView;
    }

    @Override // com.tencent.mm.plugin.sns.ui.xt
    public View k() {
        SnsMethodCalculate.markStartTimeMs("getRootBgView", "com.tencent.mm.plugin.sns.ui.SnsUserUI$4");
        View viewFindViewById = this.f159881a.findViewById(R.id.chq);
        SnsMethodCalculate.markEndTimeMs("getRootBgView", "com.tencent.mm.plugin.sns.ui.SnsUserUI$4");
        return viewFindViewById;
    }

    @Override // com.tencent.mm.plugin.sns.ui.xt
    public void onPostEnd(int i16, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onPostEnd", "com.tencent.mm.plugin.sns.ui.SnsUserUI$4");
        SnsUserUI snsUserUI = this.f159881a;
        if (SnsUserUI.K6(snsUserUI) != null) {
            mm mmVarK6 = SnsUserUI.K6(snsUserUI);
            mmVarK6.getClass();
            SnsMethodCalculate.markStartTimeMs("updateItem", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
            pm pmVar = mmVarK6.F;
            if (pmVar != null) {
                SnsMethodCalculate.markStartTimeMs("updateItem", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapterHelper");
                SnsInfo snsInfoG1 = com.tencent.mm.plugin.sns.model.l4.ic().G1(i16);
                if (snsInfoG1 == null || snsInfoG1.getTimeLine().ContentObj == null || pmVar.f160229d.size() <= 0) {
                    SnsMethodCalculate.markEndTimeMs("updateItem", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapterHelper");
                } else {
                    boolean z17 = false;
                    int i17 = 0;
                    while (true) {
                        if (i17 >= pmVar.f160229d.size()) {
                            break;
                        }
                        if (((SnsInfo) pmVar.f160229d.get(i17)).getLocalid() == snsInfoG1.getLocalid()) {
                            pmVar.f160229d.remove(i17);
                            z17 = true;
                            break;
                        }
                        i17++;
                    }
                    if (z17) {
                        pmVar.f160229d.add(snsInfoG1);
                        pmVar.f();
                        pmVar.e();
                        SnsMethodCalculate.markEndTimeMs("updateItem", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapterHelper");
                    } else {
                        SnsMethodCalculate.markEndTimeMs("updateItem", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapterHelper");
                    }
                }
            }
            SnsMethodCalculate.markEndTimeMs("updateItem", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
        }
        SnsMethodCalculate.markEndTimeMs("onPostEnd", "com.tencent.mm.plugin.sns.ui.SnsUserUI$4");
    }
}
