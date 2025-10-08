package com.tencent.mm.plugin.record.ui;

import android.view.View;
import android.widget.AbsListView;
import com.tencent.mm.autogen.events.UIStatusChangedEvent;
import dl.jz;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class h0 implements AbsListView.OnScrollListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RecordMsgBaseUI f146189d;

    public h0(RecordMsgBaseUI recordMsgBaseUI) {
        this.f146189d = recordMsgBaseUI;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i16, int i17, int i18) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(absListView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        arrayList.add(Integer.valueOf(i18));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/record/ui/RecordMsgBaseUI$2", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V", this, array);
        RecordMsgBaseUI recordMsgBaseUI = this.f146189d;
        if (i16 == 0) {
            View childAt = recordMsgBaseUI.f146047n.getChildAt(0);
            if ((childAt != null ? childAt.getTop() : 0) == 0) {
                recordMsgBaseUI.hideActionbarLine();
                ie0.a.h(this, "com/tencent/mm/plugin/record/ui/RecordMsgBaseUI$2", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V");
                return;
            }
        }
        recordMsgBaseUI.showActionbarLine();
        ie0.a.h(this, "com/tencent/mm/plugin/record/ui/RecordMsgBaseUI$2", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V");
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(absListView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/record/ui/RecordMsgBaseUI$2", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V", this, array);
        if (i16 == 0) {
            UIStatusChangedEvent uIStatusChangedEvent = new UIStatusChangedEvent();
            jz jzVar = uIStatusChangedEvent.f52246g;
            jzVar.f213363a = 5;
            RecordMsgBaseUI recordMsgBaseUI = this.f146189d;
            jzVar.f213364b = recordMsgBaseUI.f146047n.getFirstVisiblePosition();
            jzVar.f213365c = recordMsgBaseUI.f146047n.getLastVisiblePosition();
            jzVar.f213366d = recordMsgBaseUI.f146047n.getHeaderViewsCount();
            uIStatusChangedEvent.e();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/record/ui/RecordMsgBaseUI$2", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V");
    }
}
