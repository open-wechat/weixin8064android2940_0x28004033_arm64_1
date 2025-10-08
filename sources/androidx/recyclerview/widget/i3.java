package androidx.recyclerview.widget;

import android.os.Bundle;
import android.view.View;

/* loaded from: classes12.dex */
public class i3 extends g4.c {

    /* renamed from: e, reason: collision with root package name */
    public final j3 f7779e;

    public i3(j3 j3Var) {
        this.f7779e = j3Var;
    }

    @Override // g4.c
    public void onInitializeAccessibilityNodeInfo(View view, h4.l lVar) {
        super.onInitializeAccessibilityNodeInfo(view, lVar);
        j3 j3Var = this.f7779e;
        RecyclerView recyclerView = j3Var.f7797e;
        if (!recyclerView.f7595z || recyclerView.I || recyclerView.f7565g.g()) {
            return;
        }
        RecyclerView recyclerView2 = j3Var.f7797e;
        if (recyclerView2.getLayoutManager() != null) {
            recyclerView2.getLayoutManager().onInitializeAccessibilityNodeInfoForItem(view, lVar);
        }
    }

    @Override // g4.c
    public boolean performAccessibilityAction(View view, int i16, Bundle bundle) {
        boolean z16 = true;
        if (super.performAccessibilityAction(view, i16, bundle)) {
            return true;
        }
        j3 j3Var = this.f7779e;
        RecyclerView recyclerView = j3Var.f7797e;
        if (recyclerView.f7595z && !recyclerView.I && !recyclerView.f7565g.g()) {
            z16 = false;
        }
        if (!z16) {
            RecyclerView recyclerView2 = j3Var.f7797e;
            if (recyclerView2.getLayoutManager() != null) {
                return recyclerView2.getLayoutManager().performAccessibilityActionForItem(view, i16, bundle);
            }
        }
        return false;
    }
}
