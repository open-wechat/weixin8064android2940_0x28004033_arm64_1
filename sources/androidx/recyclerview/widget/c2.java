package androidx.recyclerview.widget;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.reflect.Method;
import java.util.List;

/* loaded from: classes9.dex */
public abstract class c2 {
    private final d2 mObservable = new d2();
    private boolean mHasStableIds = false;

    public final void bindViewHolder(h3 h3Var, int i16) {
        h3Var.mPosition = i16;
        if (hasStableIds()) {
            h3Var.mItemId = getItemId(i16);
        }
        h3Var.setFlags(1, i61.e1.CTRL_INDEX);
        Method method = c4.v.f19481b;
        c4.t.a("RV OnBindView");
        onBindViewHolder(h3Var, i16, h3Var.getUnmodifiedPayloads());
        h3Var.clearPayload();
        ViewGroup.LayoutParams layoutParams = h3Var.itemView.getLayoutParams();
        if (layoutParams instanceof RecyclerView.LayoutParams) {
            ((RecyclerView.LayoutParams) layoutParams).f7599f = true;
        }
        c4.t.b();
    }

    public final h3 createViewHolder(ViewGroup viewGroup, int i16) {
        try {
            Method method = c4.v.f19481b;
            c4.t.a("RV CreateView");
            h3 h3VarOnCreateViewHolder = onCreateViewHolder(viewGroup, i16);
            if (h3VarOnCreateViewHolder.itemView.getParent() != null) {
                throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
            }
            h3VarOnCreateViewHolder.mItemViewType = i16;
            c4.t.b();
            return h3VarOnCreateViewHolder;
        } catch (Throwable th6) {
            Method method2 = c4.v.f19481b;
            c4.t.b();
            throw th6;
        }
    }

    public int getCount() {
        return getItemCount();
    }

    public abstract int getItemCount();

    public long getItemId(int i16) {
        return -1L;
    }

    public int getItemViewType(int i16) {
        return 0;
    }

    public final boolean hasObservers() {
        return this.mObservable.a();
    }

    public final boolean hasStableIds() {
        return this.mHasStableIds;
    }

    public final void notifyDataSetChanged() {
        this.mObservable.b();
    }

    public final void notifyItemChanged(int i16) {
        this.mObservable.d(i16, 1, null);
    }

    public final void notifyItemInserted(int i16) {
        this.mObservable.e(i16, 1);
    }

    public final void notifyItemMoved(int i16, int i17) {
        this.mObservable.c(i16, i17);
    }

    public final void notifyItemRangeChanged(int i16, int i17) {
        this.mObservable.d(i16, i17, null);
    }

    public final void notifyItemRangeInserted(int i16, int i17) {
        this.mObservable.e(i16, i17);
    }

    public final void notifyItemRangeRemoved(int i16, int i17) {
        this.mObservable.f(i16, i17);
    }

    public final void notifyItemRemoved(int i16) {
        this.mObservable.f(i16, 1);
    }

    public void o(int i16) {
        notifyItemChanged(i16);
    }

    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
    }

    public abstract void onBindViewHolder(h3 h3Var, int i16);

    public void onBindViewHolder(h3 h3Var, int i16, List<Object> list) {
        onBindViewHolder(h3Var, i16);
    }

    public abstract h3 onCreateViewHolder(ViewGroup viewGroup, int i16);

    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
    }

    public boolean onFailedToRecycleView(h3 h3Var) {
        return false;
    }

    public void onViewAttachedToWindow(h3 h3Var) {
    }

    public void onViewDetachedFromWindow(h3 h3Var) {
    }

    public void onViewRecycled(h3 h3Var) {
    }

    public void p(int i16) {
        notifyItemInserted(i16);
    }

    public void q(int i16, int i17) {
        notifyItemRangeInserted(i16, i17);
    }

    public void r(int i16) {
        notifyItemRemoved(i16);
    }

    public void registerAdapterDataObserver(e2 e2Var) {
        this.mObservable.registerObserver(e2Var);
    }

    public void setHasStableIds(boolean z16) {
        if (hasObservers()) {
            throw new IllegalStateException("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
        }
        this.mHasStableIds = z16;
    }

    public void unregisterAdapterDataObserver(e2 e2Var) {
        this.mObservable.unregisterObserver(e2Var);
    }

    public final void notifyItemChanged(int i16, Object obj) {
        this.mObservable.d(i16, 1, obj);
    }

    public final void notifyItemRangeChanged(int i16, int i17, Object obj) {
        this.mObservable.d(i16, i17, obj);
    }
}
