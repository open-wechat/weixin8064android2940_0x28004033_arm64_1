package com.tencent.mm.plugin.exdevice.ui;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public final class b0 extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f93860d;

    public b0(ArrayList arrayList) {
        this.f93860d = arrayList;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        ArrayList arrayList = this.f93860d;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        ArrayList arrayList = this.f93860d;
        if (arrayList == null || arrayList.size() <= 0) {
            return null;
        }
        return (String) arrayList.get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        a0 a0Var;
        View viewInflate = null;
        ArrayList arrayList = this.f93860d;
        if (arrayList != null && arrayList.size() > 0) {
            String str = (arrayList == null || arrayList.size() <= 0) ? null : (String) arrayList.get(i16);
            if (view == null) {
                a0Var = new a0(null);
                viewInflate = View.inflate(viewGroup.getContext(), R.layout.a9h, null);
                a0Var.f93849b = (TextView) viewInflate.findViewById(R.id.cgo);
                a0Var.f93848a = (TextView) viewInflate.findViewById(R.id.ni9);
                a0Var.f93850c = viewInflate.findViewById(R.id.of8);
                a0Var.f93851d = viewInflate.findViewById(R.id.atf);
                viewInflate.setTag(a0Var);
            } else {
                a0Var = (a0) view.getTag();
                viewInflate = view;
            }
            a0Var.f93848a.setText(Integer.toString(i16 + 1));
            a0Var.f93849b.setText(str);
            if (i16 == 0 && arrayList.size() == 1) {
                View view2 = a0Var.f93850c;
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList2.add(4);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/exdevice/ui/ExdeviceBindDeviceGuideUI$GuideListAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/exdevice/ui/ExdeviceBindDeviceGuideUI$GuideListAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view3 = a0Var.f93851d;
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(4);
                Collections.reverse(arrayList3);
                ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/exdevice/ui/ExdeviceBindDeviceGuideUI$GuideListAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/exdevice/ui/ExdeviceBindDeviceGuideUI$GuideListAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else if (i16 == 0) {
                View view4 = a0Var.f93850c;
                ArrayList arrayList4 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList4.add(4);
                Collections.reverse(arrayList4);
                ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/exdevice/ui/ExdeviceBindDeviceGuideUI$GuideListAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(view4, "com/tencent/mm/plugin/exdevice/ui/ExdeviceBindDeviceGuideUI$GuideListAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view5 = a0Var.f93851d;
                ArrayList arrayList5 = new ArrayList();
                arrayList5.add(0);
                Collections.reverse(arrayList5);
                ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/plugin/exdevice/ui/ExdeviceBindDeviceGuideUI$GuideListAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
                ie0.a.f(view5, "com/tencent/mm/plugin/exdevice/ui/ExdeviceBindDeviceGuideUI$GuideListAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else if (i16 == arrayList.size() - 1) {
                View view6 = a0Var.f93851d;
                ArrayList arrayList6 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList6.add(4);
                Collections.reverse(arrayList6);
                ie0.a.d(view6, arrayList6.toArray(), "com/tencent/mm/plugin/exdevice/ui/ExdeviceBindDeviceGuideUI$GuideListAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view6.setVisibility(((Integer) arrayList6.get(0)).intValue());
                ie0.a.f(view6, "com/tencent/mm/plugin/exdevice/ui/ExdeviceBindDeviceGuideUI$GuideListAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view7 = a0Var.f93850c;
                ArrayList arrayList7 = new ArrayList();
                arrayList7.add(0);
                Collections.reverse(arrayList7);
                ie0.a.d(view7, arrayList7.toArray(), "com/tencent/mm/plugin/exdevice/ui/ExdeviceBindDeviceGuideUI$GuideListAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view7.setVisibility(((Integer) arrayList7.get(0)).intValue());
                ie0.a.f(view7, "com/tencent/mm/plugin/exdevice/ui/ExdeviceBindDeviceGuideUI$GuideListAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        return viewInflate;
    }
}
