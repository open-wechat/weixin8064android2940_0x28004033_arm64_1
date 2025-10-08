package androidx.recyclerview.widget;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;

/* loaded from: classes12.dex */
public class j3 extends g4.c {

    /* renamed from: e */
    public final RecyclerView f7797e;

    /* renamed from: f */
    public final g4.c f7798f = new i3(this);

    public j3(RecyclerView recyclerView) {
        this.f7797e = recyclerView;
    }

    public g4.c b() {
        return this.f7798f;
    }

    @Override // g4.c
    public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(view, accessibilityEvent);
        accessibilityEvent.setClassName(RecyclerView.class.getName());
        if (view instanceof RecyclerView) {
            RecyclerView recyclerView = this.f7797e;
            if (!recyclerView.f7595z || recyclerView.I || recyclerView.f7565g.g()) {
                return;
            }
            RecyclerView recyclerView2 = (RecyclerView) view;
            if (recyclerView2.getLayoutManager() != null) {
                recyclerView2.getLayoutManager().onInitializeAccessibilityEvent(accessibilityEvent);
            }
        }
    }

    @Override // g4.c
    public void onInitializeAccessibilityNodeInfo(View view, h4.l lVar) {
        super.onInitializeAccessibilityNodeInfo(view, lVar);
        lVar.n(RecyclerView.class.getName());
        RecyclerView recyclerView = this.f7797e;
        if ((!recyclerView.f7595z || recyclerView.I || recyclerView.f7565g.g()) || recyclerView.getLayoutManager() == null) {
            return;
        }
        recyclerView.getLayoutManager().onInitializeAccessibilityNodeInfo(lVar);
    }

    @Override // g4.c
    public boolean performAccessibilityAction(View view, int i16, Bundle bundle) {
        boolean z16 = true;
        if (super.performAccessibilityAction(view, i16, bundle)) {
            return true;
        }
        RecyclerView recyclerView = this.f7797e;
        if (recyclerView.f7595z && !recyclerView.I && !recyclerView.f7565g.g()) {
            z16 = false;
        }
        if (z16 || recyclerView.getLayoutManager() == null) {
            return false;
        }
        return recyclerView.getLayoutManager().performAccessibilityAction(i16, bundle);
    }
}
