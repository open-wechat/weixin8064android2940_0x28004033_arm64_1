package com.tencent.mm.plugin.ringtone.uic;

import android.graphics.Rect;
import android.view.TouchDelegate;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class c0 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f149042d;

    public c0(v0 v0Var) {
        this.f149042d = v0Var;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        View view;
        List data;
        h3 h3VarV;
        List<vl3.a> data2;
        WxRecyclerAdapter wxRecyclerAdapter;
        List data3;
        vl3.a aVar;
        List data4;
        List data5;
        Object next;
        List data6;
        wl3.b bVar = (wl3.b) obj;
        if (bVar instanceof wl3.a) {
            wl3.a aVar2 = (wl3.a) bVar;
            int i16 = aVar2.f393460b;
            v0 v0Var = this.f149042d;
            if (i16 != 1) {
                List<vl3.a> list = aVar2.f393459a;
                if (i16 != 4) {
                    if (i16 != 5) {
                        WxRecyclerAdapter wxRecyclerAdapter2 = v0Var.f149185m;
                        int size = (wxRecyclerAdapter2 == null || (data6 = wxRecyclerAdapter2.getData()) == null) ? 0 : data6.size();
                        if (list != null) {
                            for (vl3.a aVar3 : list) {
                                WxRecyclerAdapter wxRecyclerAdapter3 = v0Var.f149185m;
                                if (wxRecyclerAdapter3 == null || (data5 = wxRecyclerAdapter3.getData()) == null) {
                                    aVar = null;
                                } else {
                                    Iterator it = data5.iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            next = null;
                                            break;
                                        }
                                        next = it.next();
                                        if (((vl3.a) next).getItemId() == aVar3.getItemId()) {
                                            break;
                                        }
                                    }
                                    aVar = (vl3.a) next;
                                }
                                if (aVar == null) {
                                    WxRecyclerAdapter wxRecyclerAdapter4 = v0Var.f149185m;
                                    if (wxRecyclerAdapter4 != null && (data4 = wxRecyclerAdapter4.getData()) != null) {
                                        data4.add(aVar3);
                                    }
                                } else {
                                    aVar.f384298e = false;
                                    WxRecyclerAdapter wxRecyclerAdapter5 = v0Var.f149185m;
                                    if (wxRecyclerAdapter5 != null) {
                                        wxRecyclerAdapter5.a0(aVar.getItemId(), Boolean.FALSE);
                                    }
                                }
                            }
                        }
                        WxRecyclerAdapter wxRecyclerAdapter6 = v0Var.f149185m;
                        if (((wxRecyclerAdapter6 == null || (data3 = wxRecyclerAdapter6.getData()) == null || !(data3.isEmpty() ^ true)) ? false : true) && (wxRecyclerAdapter = v0Var.f149185m) != null) {
                            wxRecyclerAdapter.notifyItemRangeChanged(size, list != null ? list.size() : 0);
                        }
                    } else if (list != null) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.addAll(list);
                        v0Var.C3(arrayList);
                        Iterator it5 = arrayList.iterator();
                        while (it5.hasNext()) {
                            vl3.a aVar4 = (vl3.a) it5.next();
                            com.tencent.mm.sdk.platformtools.m2.j(d05.o.TAG, "current member  data must be init from cache " + aVar4.f384297d.f438757d + " and " + aVar4.f384297d, null);
                        }
                        WxRecyclerAdapter wxRecyclerAdapter7 = v0Var.f149185m;
                        if (wxRecyclerAdapter7 != null) {
                            wxRecyclerAdapter7.notifyDataSetChanged();
                        }
                    }
                } else if (list != null) {
                    for (vl3.a aVar5 : list) {
                        com.tencent.mm.sdk.platformtools.m2.j(d05.o.TAG, "current member  data must be delete " + aVar5.f384297d.f438757d + " and " + aVar5.f384297d, null);
                        ArrayList arrayList2 = new ArrayList();
                        WxRecyclerAdapter wxRecyclerAdapter8 = v0Var.f149185m;
                        if (wxRecyclerAdapter8 != null && (data2 = wxRecyclerAdapter8.getData()) != null) {
                            for (vl3.a aVar6 : data2) {
                                if (aVar6.getItemId() != aVar5.getItemId()) {
                                    arrayList2.add(aVar6);
                                } else if (aVar6.f384298e) {
                                    AppCompatActivity activity = v0Var.getActivity();
                                    kotlin.jvm.internal.o.g(activity, "activity");
                                    ((z1) d05.z.f207384a.a(activity).a(z1.class)).B3();
                                }
                            }
                        }
                        v0Var.C3(arrayList2);
                        WxRecyclerAdapter wxRecyclerAdapter9 = v0Var.f149185m;
                        if (wxRecyclerAdapter9 != null && (h3VarV = c75.n0.V(wxRecyclerAdapter9, aVar5.getItemId(), false, 2, null)) != null) {
                            wxRecyclerAdapter9.notifyItemRemoved(h3VarV.getAdapterPosition());
                        }
                    }
                }
            } else {
                v0Var.C3(new ArrayList());
            }
            WxRecyclerAdapter wxRecyclerAdapter10 = v0Var.f149185m;
            boolean z16 = (wxRecyclerAdapter10 == null || (data = wxRecyclerAdapter10.getData()) == null || !data.isEmpty()) ? false : true;
            oh5.g gVar = v0Var.f149184i;
            oh5.g gVar2 = v0Var.f149181f;
            oh5.g gVar3 = v0Var.f149182g;
            if (z16) {
                view = (View) ((oh5.n) gVar2).getValue();
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList3.add(0);
                Collections.reverse(arrayList3);
                ie0.a.d(view, arrayList3.toArray(), "com/tencent/mm/plugin/ringtone/uic/RingtoneExclusiveMainUIC", "refreshAddUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/ringtone/uic/RingtoneExclusiveMainUIC", "refreshAddUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view2 = (View) ((oh5.n) gVar3).getValue();
                if (view2 != null) {
                    ArrayList arrayList4 = new ArrayList();
                    arrayList4.add(8);
                    Collections.reverse(arrayList4);
                    ie0.a.d(view2, arrayList4.toArray(), "com/tencent/mm/plugin/ringtone/uic/RingtoneExclusiveMainUIC", "refreshAddUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view2.setVisibility(((Integer) arrayList4.get(0)).intValue());
                    ie0.a.f(view2, "com/tencent/mm/plugin/ringtone/uic/RingtoneExclusiveMainUIC", "refreshAddUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                View view3 = (View) ((oh5.n) gVar).getValue();
                ArrayList arrayList5 = new ArrayList();
                arrayList5.add(8);
                Collections.reverse(arrayList5);
                ie0.a.d(view3, arrayList5.toArray(), "com/tencent/mm/plugin/ringtone/uic/RingtoneExclusiveMainUIC", "refreshAddUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList5.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/ringtone/uic/RingtoneExclusiveMainUIC", "refreshAddUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else {
                view = (View) ((oh5.n) gVar3).getValue();
                ArrayList arrayList6 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList6.add(0);
                Collections.reverse(arrayList6);
                ie0.a.d(view, arrayList6.toArray(), "com/tencent/mm/plugin/ringtone/uic/RingtoneExclusiveMainUIC", "refreshAddUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList6.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/ringtone/uic/RingtoneExclusiveMainUIC", "refreshAddUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view4 = (View) ((oh5.n) gVar2).getValue();
                if (view4 != null) {
                    ArrayList arrayList7 = new ArrayList();
                    arrayList7.add(8);
                    Collections.reverse(arrayList7);
                    ie0.a.d(view4, arrayList7.toArray(), "com/tencent/mm/plugin/ringtone/uic/RingtoneExclusiveMainUIC", "refreshAddUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view4.setVisibility(((Integer) arrayList7.get(0)).intValue());
                    ie0.a.f(view4, "com/tencent/mm/plugin/ringtone/uic/RingtoneExclusiveMainUIC", "refreshAddUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                View view5 = (View) ((oh5.n) gVar).getValue();
                ArrayList arrayList8 = new ArrayList();
                arrayList8.add(0);
                Collections.reverse(arrayList8);
                ie0.a.d(view5, arrayList8.toArray(), "com/tencent/mm/plugin/ringtone/uic/RingtoneExclusiveMainUIC", "refreshAddUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view5.setVisibility(((Integer) arrayList8.get(0)).intValue());
                ie0.a.f(view5, "com/tencent/mm/plugin/ringtone/uic/RingtoneExclusiveMainUIC", "refreshAddUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            view.setOnClickListener(new s0(v0Var));
            Rect rect = new Rect();
            view.getHitRect(rect);
            rect.right += 100;
            rect.bottom += 100;
            Object parent = view.getParent();
            kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.view.View");
            ((View) parent).setTouchDelegate(new TouchDelegate(rect, view));
        }
        return oh5.f0.f319900a;
    }
}
