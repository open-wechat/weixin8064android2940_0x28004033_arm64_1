package ph1;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: classes7.dex */
public abstract class u extends c2 {
    public static final int $stable = 8;
    private View emptyView;
    private long estimatedSize;
    private di5.l onMoreIconClicked;
    private boolean showMore;
    private boolean showSize;
    private l sortAdapter;
    private final String TAG = "BaseContactAdapter";
    private final HashMap<String, Integer> convMap = new HashMap<>();
    private final List<m> convList = new ArrayList();
    private final ArrayList<String> selectedUsers = new ArrayList<>();
    private k selectedListAdapter = new t(this);

    public final boolean contains(String username) {
        kotlin.jvm.internal.o.g(username, "username");
        return this.convMap.containsKey(username);
    }

    public abstract l createSortTypeAdapter(Context context);

    public final long getEstimatedSize() {
        if (this.showSize) {
            return this.estimatedSize;
        }
        return -1L;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.convList.size() + 1;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        return i16 == this.convList.size() ? 1 : 0;
    }

    public final di5.l getOnMoreIconClicked() {
        return this.onMoreIconClicked;
    }

    public final List<String> getSelectedList() {
        return this.selectedUsers;
    }

    public final k getSelectedListAdapter() {
        return this.selectedListAdapter;
    }

    public final boolean getShowMore() {
        return this.showMore;
    }

    public final boolean getShowSize() {
        return this.showSize;
    }

    public final BaseAdapter getSortTypeAdapter() {
        l lVar = this.sortAdapter;
        if (lVar != null) {
            return lVar;
        }
        kotlin.jvm.internal.o.o("sortAdapter");
        throw null;
    }

    public final String getSortTypeDescription() {
        l lVar = this.sortAdapter;
        if (lVar != null) {
            return lVar.a()[lVar.f327232d];
        }
        kotlin.jvm.internal.o.o("sortAdapter");
        throw null;
    }

    public abstract CharSequence getSpannedName(Context context, String str);

    public final void initAdapter(Context ctx, Intent intent) {
        kotlin.jvm.internal.o.g(ctx, "ctx");
        kotlin.jvm.internal.o.g(intent, "intent");
        this.convList.clear();
        initAdapter(intent, this.convList);
        this.sortAdapter = createSortTypeAdapter(ctx);
        onSortTypeChanged(0);
    }

    public abstract void initAdapter(Intent intent, List list);

    public final boolean isSelectAll() {
        return this.convList.size() == this.selectedUsers.size();
    }

    public final boolean isSelected(String str) {
        Integer num = this.convMap.get(str);
        if (num != null) {
            int iIntValue = num.intValue();
            m mVar = (iIntValue < 0 || iIntValue > this.convList.size()) ? null : this.convList.get(iIntValue);
            if (mVar != null) {
                return mVar.f327239d;
            }
        }
        return false;
    }

    public final void notifyUserdataChanged(String username) {
        kotlin.jvm.internal.o.g(username, "username");
        Integer num = this.convMap.get(username);
        if (num != null) {
            notifyItemChanged(num.intValue());
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 holder, int i16) {
        kotlin.jvm.internal.o.g(holder, "holder");
        if (i16 == this.convList.size()) {
            return;
        }
        m mVar = this.convList.get(i16);
        a1 a1Var = (a1) holder;
        a1Var.f327155d.setChecked(mVar.f327239d);
        com.tencent.mm.feature.avatar.w wVar = (com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class));
        ImageView imageView = a1Var.f327156e;
        String str = mVar.f327236a;
        wVar.aa(imageView, str);
        TextView textView = a1Var.f327157f;
        Context context = textView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        textView.setText(getSpannedName(context, str));
        if (this.showSize) {
            a1Var.f327158g.setText(x8.S1(mVar.f327238c));
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        if (i16 != 0) {
            Resources resources = parent.getResources();
            float dimension = (2 * resources.getDimension(R.dimen.aky)) + resources.getDimension(R.dimen.akw);
            View view = new View(parent.getContext());
            view.setLayoutParams(new RecyclerView.LayoutParams(-1, (int) dimension));
            this.emptyView = view;
            View view2 = this.emptyView;
            kotlin.jvm.internal.o.d(view2);
            n nVar = new n(view2);
            View view3 = this.emptyView;
            kotlin.jvm.internal.o.d(view3);
            view3.setTag(nVar);
            return nVar;
        }
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.eb7, parent, false);
        kotlin.jvm.internal.o.d(viewInflate);
        a1 a1Var = new a1(viewInflate);
        viewInflate.setTag(a1Var);
        a1Var.itemView.setOnClickListener(new o(a1Var, this));
        a1Var.f327155d.setVisibility(0);
        a1Var.f327158g.setVisibility(this.showSize ? 0 : 8);
        boolean z16 = this.showMore;
        WeImageView weImageView = a1Var.f327159h;
        if (z16) {
            weImageView.setImageResource(R.raw.dot_3_circle_regular);
            weImageView.setVisibility(0);
        } else {
            weImageView.setVisibility(8);
        }
        weImageView.setOnClickListener(new p(a1Var, this));
        return a1Var;
    }

    public final void onSortTypeChanged(int i16) {
        l lVar = this.sortAdapter;
        if (lVar == null) {
            kotlin.jvm.internal.o.o("sortAdapter");
            throw null;
        }
        lVar.c(i16, this.convList);
        this.convMap.clear();
        int i17 = 0;
        for (Object obj : this.convList) {
            int i18 = i17 + 1;
            if (i17 < 0) {
                ph5.c0.p();
                throw null;
            }
            this.convMap.put(((m) obj).f327236a, Integer.valueOf(i17));
            i17 = i18;
        }
        notifyDataSetChanged();
    }

    public final void selectAll() {
        Set<String> setKeySet = this.convMap.keySet();
        kotlin.jvm.internal.o.f(setKeySet, "<get-keys>(...)");
        v(setKeySet);
    }

    public final void setInitialSelection(List<String> initSelection) {
        kotlin.jvm.internal.o.g(initSelection, "initSelection");
        v(initSelection);
    }

    public final void setOnMoreIconClicked(di5.l lVar) {
        this.onMoreIconClicked = lVar;
    }

    public final void setShowMore(boolean z16) {
        this.showMore = z16;
    }

    public final void setShowSize(boolean z16) {
        this.showSize = z16;
    }

    public final void toggleSelected(String str) {
        if (str == null) {
            m2.s(this.TAG, "username is null", null);
            return;
        }
        Integer num = this.convMap.get(str);
        m mVar = (num == null || num.intValue() < 0 || num.intValue() >= this.convList.size()) ? null : this.convList.get(num.intValue());
        if (num != null && mVar != null) {
            w(num.intValue());
            return;
        }
        m2.s(this.TAG, "Fail to find the item by username=" + str + ", index=" + num, null);
    }

    public final void unselectAll() {
        this.estimatedSize = 0L;
        Iterator<T> it = this.convList.iterator();
        while (it.hasNext()) {
            ((m) it.next()).f327239d = false;
        }
        notifyDataSetChanged();
        this.selectedUsers.clear();
        this.selectedListAdapter.notifyDataSetChanged();
        di5.q qVar = this.selectedListAdapter.f327225e;
        if (qVar != null) {
            qVar.invoke(this.selectedUsers, "", Boolean.FALSE);
        }
    }

    public final void v(Collection collection) {
        Set setV0 = ph5.n0.V0(collection);
        this.estimatedSize = 0L;
        for (m mVar : this.convList) {
            if (setV0.contains(mVar.f327236a)) {
                mVar.f327239d = true;
                this.estimatedSize += mVar.f327238c;
            }
        }
        notifyDataSetChanged();
        this.selectedUsers.clear();
        this.selectedUsers.addAll(collection);
        this.selectedListAdapter.notifyDataSetChanged();
        di5.q qVar = this.selectedListAdapter.f327225e;
        if (qVar != null) {
            qVar.invoke(this.selectedUsers, "", Boolean.TRUE);
        }
    }

    public final void w(int i16) {
        m mVar = this.convList.get(i16);
        boolean z16 = !mVar.f327239d;
        mVar.f327239d = z16;
        this.estimatedSize += z16 ? mVar.f327238c : -mVar.f327238c;
        notifyItemChanged(i16);
        boolean z17 = mVar.f327239d;
        String str = mVar.f327236a;
        if (z17) {
            this.selectedUsers.add(str);
            this.selectedListAdapter.notifyItemInserted(this.selectedUsers.size() + 1);
            di5.q qVar = this.selectedListAdapter.f327225e;
            if (qVar != null) {
                qVar.invoke(this.selectedUsers, str, Boolean.TRUE);
                return;
            }
            return;
        }
        int iIndexOf = this.selectedUsers.indexOf(str);
        if (iIndexOf >= 0) {
            this.selectedUsers.remove(iIndexOf);
            this.selectedListAdapter.notifyItemRemoved(iIndexOf + 1);
            di5.q qVar2 = this.selectedListAdapter.f327225e;
            if (qVar2 != null) {
                qVar2.invoke(this.selectedUsers, str, Boolean.FALSE);
            }
        }
    }
}
