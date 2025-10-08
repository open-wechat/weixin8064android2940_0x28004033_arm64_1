package com.tencent.mm.plugin.remittance.mobile.ui;

import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.s2;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class n implements s2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MobileRemitHistoryRecodUI f147385d;

    public n(MobileRemitHistoryRecodUI mobileRemitHistoryRecodUI) {
        this.f147385d = mobileRemitHistoryRecodUI;
    }

    @Override // androidx.recyclerview.widget.s2
    public void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/remittance/mobile/ui/MobileRemitHistoryRecodUI$4", "androidx/recyclerview/widget/RecyclerView$OnItemTouchListener", "onTouchEvent", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/MotionEvent;)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/remittance/mobile/ui/MobileRemitHistoryRecodUI$4", "androidx/recyclerview/widget/RecyclerView$OnItemTouchListener", "onTouchEvent", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/MotionEvent;)V");
    }

    @Override // androidx.recyclerview.widget.s2
    public boolean b(RecyclerView recyclerView, MotionEvent motionEvent) {
        MobileRemitHistoryRecodUI mobileRemitHistoryRecodUI = this.f147385d;
        mobileRemitHistoryRecodUI.f147264q[0] = (int) motionEvent.getRawX();
        mobileRemitHistoryRecodUI.f147264q[1] = (int) motionEvent.getRawY();
        int i16 = mobileRemitHistoryRecodUI.f147264q[0];
        int i17 = mobileRemitHistoryRecodUI.f147264q[1];
        return false;
    }

    @Override // androidx.recyclerview.widget.s2
    public void c(boolean z16) {
    }
}
