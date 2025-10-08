package o35;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes12.dex */
public final class d implements View.OnAttachStateChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f316379d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r f316380e;

    public d(View view, r rVar) {
        this.f316379d = view;
        this.f316380e = rVar;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        this.f316379d.removeOnAttachStateChangeListener(this);
        r rVar = this.f316380e;
        String str = rVar.f316420b;
        StringBuilder sb6 = new StringBuilder("[doOnAttach] ");
        RecyclerView recyclerView = rVar.f316419a;
        sb6.append(recyclerView.getContext());
        m2.j(str, sb6.toString(), null);
        recyclerView.setRecycledViewPool(rVar.f316424f);
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager == null) {
            return;
        }
        layoutManager.setItemPrefetchEnabled(false);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
    }
}
