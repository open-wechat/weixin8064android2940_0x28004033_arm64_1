package com.tencent.mm.plugin.exdevice.ui;

import android.content.res.Resources;
import android.widget.AbsListView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.c06;

/* loaded from: classes7.dex */
public class v5 implements AbsListView.OnScrollListener {

    /* renamed from: d */
    public final /* synthetic */ ExdeviceRankInfoUI f94161d;

    public v5(ExdeviceRankInfoUI exdeviceRankInfoUI) {
        this.f94161d = exdeviceRankInfoUI;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i16, int i17, int i18) throws Resources.NotFoundException {
        List list;
        vv1.d dVar;
        c06 c06Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(absListView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        arrayList.add(Integer.valueOf(i18));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/exdevice/ui/ExdeviceRankInfoUI$14", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V", this, array);
        int i19 = ExdeviceRankInfoUI.W;
        ExdeviceRankInfoUI exdeviceRankInfoUI = this.f94161d;
        exdeviceRankInfoUI.V6();
        if (x8.L0(exdeviceRankInfoUI.E)) {
            ie0.a.h(this, "com/tencent/mm/plugin/exdevice/ui/ExdeviceRankInfoUI$14", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V");
            return;
        }
        AppCompatActivity activity = exdeviceRankInfoUI.getContext();
        kotlin.jvm.internal.o.g(activity, "activity");
        dw1.e0 e0Var = (dw1.e0) d05.z.f207384a.a(activity).a(dw1.e0.class);
        List list2 = exdeviceRankInfoUI.f93790f.f93968p;
        e0Var.getClass();
        if (list2 != null) {
            int i26 = 0;
            while (i26 < i17) {
                int i27 = i16 + i26;
                AppCompatActivity activity2 = e0Var.getActivity();
                kotlin.jvm.internal.o.g(activity2, "activity");
                androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a(activity2).a(pz4.r0.class);
                kotlin.jvm.internal.o.f(c1VarA, "get(...)");
                pz4.r0 r0Var = (pz4.r0) c1VarA;
                if (r0Var.C3().contains(String.valueOf(i27))) {
                    list = list2;
                } else {
                    ArrayList arrayList2 = (ArrayList) list2;
                    if (i27 > arrayList2.size() - 1 || (dVar = ((e7) arrayList2.get(i27)).f93902a) == null || (c06Var = dVar.field_sportRecord) == null) {
                        list = list2;
                        r0Var.C3().add(String.valueOf(i27));
                    } else {
                        int i28 = c06Var.f396044o;
                        ew1.c cVar = ew1.c.f224352a;
                        if (i28 != 0) {
                            list = list2;
                            if (i28 == 1) {
                                try {
                                    int i29 = !x8.K0(new JSONObject(c06Var.f396042m).optString("finder_username")) ? 1 : 2;
                                    String appName = c06Var.f396037e;
                                    kotlin.jvm.internal.o.f(appName, "appName");
                                    String field_username = dVar.field_username;
                                    kotlin.jvm.internal.o.f(field_username, "field_username");
                                    cVar.a(1, 2, appName, i29, 2, field_username);
                                } catch (JSONException unused) {
                                }
                            }
                        } else if (kotlin.jvm.internal.o.b("21f9d636b41b25be", c06Var.f396036d)) {
                            String string = e0Var.getString(R.string.jjh);
                            String field_username2 = dVar.field_username;
                            kotlin.jvm.internal.o.f(field_username2, "field_username");
                            cVar.a(1, 1, string, 2, 2, field_username2);
                            list = list2;
                        } else {
                            list = list2;
                            ((h21.m3) ((com.tencent.mm.plugin.appbrand.service.z4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.z4.class))).ga(dVar.field_sportRecord.f396036d, new dw1.d0(1, dVar));
                        }
                        r0Var.C3().add(String.valueOf(i27));
                    }
                }
                i26++;
                list2 = list;
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/exdevice/ui/ExdeviceRankInfoUI$14", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V");
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(absListView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/exdevice/ui/ExdeviceRankInfoUI$14", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V", this, array);
        int i17 = ExdeviceRankInfoUI.W;
        this.f94161d.V6();
        ie0.a.h(this, "com/tencent/mm/plugin/exdevice/ui/ExdeviceRankInfoUI$14", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V");
    }
}
