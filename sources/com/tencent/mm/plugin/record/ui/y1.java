package com.tencent.mm.plugin.record.ui;

import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fav.ui.widget.FavVideoView;
import com.tencent.mm.ui.nk;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.Objects;

/* loaded from: classes13.dex */
public class y1 implements AdapterView.OnItemSelectedListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RecordMsgImageUI f146392d;

    public y1(RecordMsgImageUI recordMsgImageUI) {
        this.f146392d = recordMsgImageUI;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onItemSelected(AdapterView adapterView, View view, int i16, long j16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/record/ui/RecordMsgImageUI$5", "android/widget/AdapterView$OnItemSelectedListener", "onItemSelected", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        RecordMsgImageUI recordMsgImageUI = this.f146392d;
        recordMsgImageUI.B++;
        Objects.toString(adapterView);
        Objects.toString(view);
        com.tencent.mm.plugin.fav.ui.gallery.c item = recordMsgImageUI.f146094m.getItem(i16);
        FavVideoView favVideoView = recordMsgImageUI.C;
        if (favVideoView != null) {
            favVideoView.e();
        }
        if (item.k() == 2) {
            if (oh3.g2.K(item.n(), recordMsgImageUI.f146097p, recordMsgImageUI.f146096o)) {
                recordMsgImageUI.setMMTitle(String.format("%d/%d", Integer.valueOf(i16 + 1), Integer.valueOf(((LinkedList) recordMsgImageUI.f146089e).size())));
                recordMsgImageUI.enableOptionMenu(true);
            } else {
                recordMsgImageUI.enableOptionMenu(false);
            }
        } else if (view instanceof FavVideoView) {
            FavVideoView favVideoView2 = (FavVideoView) view;
            if ((recordMsgImageUI.f146094m.getItemViewType(i16) == 15 || recordMsgImageUI.f146094m.getItemViewType(i16) == 4) && !favVideoView2.d()) {
                if (i16 != recordMsgImageUI.f146095n || recordMsgImageUI.A) {
                    favVideoView2.setStartAfterPrepared(false);
                } else {
                    favVideoView2.setStartAfterPrepared(true);
                    recordMsgImageUI.A = true;
                }
                favVideoView2.f();
                recordMsgImageUI.C = favVideoView2;
            }
        }
        View viewFindViewById = recordMsgImageUI.findViewById(R.id.t_8);
        if (viewFindViewById != null && ((sb0.e) ((tb0.p0) bv4.n0.c(tb0.p0.class))).ma(6, 1)) {
            viewFindViewById.setPadding(viewFindViewById.getPaddingLeft(), viewFindViewById.getPaddingTop(), viewFindViewById.getPaddingRight(), is4.a.b(recordMsgImageUI.getContext(), 16) + nk.c(recordMsgImageUI.getContext()));
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/record/ui/RecordMsgImageUI", "setSearchBtnVisible", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/record/ui/RecordMsgImageUI", "setSearchBtnVisible", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (recordMsgImageUI.f146088J != i16) {
                recordMsgImageUI.f146088J = i16;
                ((sb0.e) ((tb0.p0) bv4.n0.c(tb0.p0.class))).sa(6, 1, tb0.o0.f362981d);
            }
            viewFindViewById.findViewById(R.id.gib).setOnClickListener(new t1(recordMsgImageUI));
        } else if (viewFindViewById != null) {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(viewFindViewById, arrayList3.toArray(), "com/tencent/mm/plugin/record/ui/RecordMsgImageUI", "setSearchBtnVisible", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/record/ui/RecordMsgImageUI", "setSearchBtnVisible", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        ie0.a.h(this, "com/tencent/mm/plugin/record/ui/RecordMsgImageUI$5", "android/widget/AdapterView$OnItemSelectedListener", "onItemSelected", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onNothingSelected(AdapterView adapterView) {
    }
}
