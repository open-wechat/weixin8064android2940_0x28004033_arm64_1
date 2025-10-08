package com.tencent.mm.plugin.mall.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.MMSwitchBtn;
import java.util.ArrayList;
import java.util.Collections;
import wq4.fu4;

/* loaded from: classes4.dex */
public class r extends BaseAdapter {

    /* renamed from: d */
    public final /* synthetic */ MallFunctionSettingsUI f139695d;

    public r(MallFunctionSettingsUI mallFunctionSettingsUI, p pVar) {
        this.f139695d = mallFunctionSettingsUI;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return ((ArrayList) this.f139695d.f139466n).size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return (s) ((ArrayList) this.f139695d.f139466n).get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int i16) {
        return ((s) ((ArrayList) this.f139695d.f139466n).get(i16)).f139701a;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        View viewInflate;
        MallFunctionSettingsUI mallFunctionSettingsUI = this.f139695d;
        if (view == null) {
            int itemViewType = getItemViewType(i16);
            u uVar = new u(mallFunctionSettingsUI, null);
            if (itemViewType == 1) {
                viewInflate = LayoutInflater.from(mallFunctionSettingsUI.getContext()).inflate(R.layout.bvv, viewGroup, false);
                ((ViewGroup) viewInflate).getChildAt(0).setId(R.id.m7j);
                uVar.f139717a = (CdnImageView) viewInflate.findViewById(R.id.jil);
                uVar.f139718b = (TextView) viewInflate.findViewById(R.id.jin);
                uVar.f139719c = (TextView) viewInflate.findViewById(R.id.jij);
                uVar.f139720d = (MMSwitchBtn) viewInflate.findViewById(R.id.jim);
                uVar.f139721e = viewInflate.findViewById(R.id.jik);
                uVar.f139723g = viewInflate.findViewById(R.id.jii);
                uVar.f139722f = (ViewGroup) viewInflate;
                uVar.f139717a.setUseSdcardCache(true);
            } else {
                viewInflate = LayoutInflater.from(mallFunctionSettingsUI.getContext()).inflate(R.layout.bvw, viewGroup, false);
                uVar.f139718b = (TextView) viewInflate.findViewById(R.id.jio);
                uVar.f139722f = (ViewGroup) viewInflate;
            }
            viewInflate.setTag(uVar);
        } else {
            viewInflate = view;
        }
        s sVar = (s) ((ArrayList) mallFunctionSettingsUI.f139466n).get(i16);
        u uVar2 = (u) viewInflate.getTag();
        uVar2.getClass();
        int i17 = sVar.f139701a;
        if (i17 == 1) {
            fu4 fu4Var = sVar.f139702b;
            if (oj.C()) {
                String str = fu4Var.f399391n;
                if (str != null) {
                    uVar2.f139717a.setUrl(str);
                } else {
                    String str2 = fu4Var.f399387g;
                    if (str2 != null) {
                        uVar2.f139717a.setUrl(str2);
                    }
                }
            } else {
                String str3 = fu4Var.f399387g;
                if (str3 != null) {
                    uVar2.f139717a.setUrl(str3);
                }
            }
            String str4 = fu4Var.f399386f;
            if (str4 != null) {
                uVar2.f139718b.setText(str4);
            }
            String str5 = fu4Var.f399388h;
            if (str5 == null || x8.K0(str5)) {
                uVar2.f139719c.setVisibility(8);
            } else {
                uVar2.f139719c.setText(fu4Var.f399388h);
                uVar2.f139719c.setVisibility(0);
            }
            int i18 = fu4Var.f399385e;
            MallFunctionSettingsUI mallFunctionSettingsUI2 = uVar2.f139724h;
            if (i18 == 0) {
                uVar2.f139720d.setCheck(true);
                uVar2.f139720d.setEnabled(true);
                uVar2.f139718b.setTextColor(mallFunctionSettingsUI2.getContext().getResources().getColor(R.color.f_));
                View view2 = uVar2.f139723g;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/mall/ui/MallFunctionSettingsUI$VH", "setData", "(Lcom/tencent/mm/plugin/mall/ui/MallFunctionSettingsUI$FunctionModel;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/mall/ui/MallFunctionSettingsUI$VH", "setData", "(Lcom/tencent/mm/plugin/mall/ui/MallFunctionSettingsUI$FunctionModel;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else if (i18 == 1) {
                uVar2.f139720d.setCheck(false);
                uVar2.f139720d.setEnabled(true);
                uVar2.f139718b.setTextColor(mallFunctionSettingsUI2.getContext().getResources().getColor(R.color.f_));
                View view3 = uVar2.f139723g;
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/mall/ui/MallFunctionSettingsUI$VH", "setData", "(Lcom/tencent/mm/plugin/mall/ui/MallFunctionSettingsUI$FunctionModel;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/mall/ui/MallFunctionSettingsUI$VH", "setData", "(Lcom/tencent/mm/plugin/mall/ui/MallFunctionSettingsUI$FunctionModel;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else if (i18 == 2) {
                uVar2.f139720d.setCheck(false);
                uVar2.f139720d.setEnabled(false);
                View view4 = uVar2.f139723g;
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList3.add(0);
                Collections.reverse(arrayList3);
                ie0.a.d(view4, arrayList3.toArray(), "com/tencent/mm/plugin/mall/ui/MallFunctionSettingsUI$VH", "setData", "(Lcom/tencent/mm/plugin/mall/ui/MallFunctionSettingsUI$FunctionModel;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view4.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view4, "com/tencent/mm/plugin/mall/ui/MallFunctionSettingsUI$VH", "setData", "(Lcom/tencent/mm/plugin/mall/ui/MallFunctionSettingsUI$FunctionModel;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            uVar2.f139720d.setSwitchListener(new t(uVar2, fu4Var));
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) uVar2.f139721e.getLayoutParams();
            if (sVar.f139704d) {
                layoutParams.leftMargin = 0;
            } else {
                layoutParams.leftMargin = mallFunctionSettingsUI2.f139461f;
            }
            uVar2.f139721e.setLayoutParams(layoutParams);
        } else if (i17 == 0) {
            uVar2.f139718b.setText(sVar.f139703c);
        }
        return viewInflate;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return 2;
    }
}
