package com.tencent.kinda.framework.widget.base;

import android.app.Activity;
import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import androidx.recyclerview.widget.t2;
import com.tencent.kinda.framework.widget.tools.KindaContext;
import com.tencent.kinda.gen.KTableView;
import com.tencent.kinda.gen.KTableViewCellEditAction;
import com.tencent.kinda.gen.KTableViewCellManager;
import com.tencent.kinda.gen.VoidCallback;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.widget.dialog.i1;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import je0.c;
import tw4.g4;
import tw4.o4;
import tw4.t4;

/* loaded from: classes12.dex */
public class KindaTableViewImpl extends MMKView<RecyclerView> implements KTableView {
    private static final String TAG = "MicroMsg.KindaTableViewImplV2";
    private byte _hellAccFlag_;
    private RecyclerAdapter mAdapter;
    private ArrayList<KTableViewCellManager> mDataList = new ArrayList<>();
    private boolean mEnableRefresh = false;
    private boolean mIsScrolling = false;
    private VoidCallback mLoadMoreCallback;
    private VoidCallback mOnScrollBeginCallback;
    private View refreshFooterView;

    public class RecyclerAdapter extends c2 {
        private static final int TYPE_ITEM = 0;

        public class ItemViewHolder extends h3 {
            FrameLayout container;

            public ItemViewHolder(View view) {
                super(view);
                this.container = (FrameLayout) view;
            }
        }

        private RecyclerAdapter() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ boolean lambda$onBindViewHolder$0(int i16, View view) {
            KindaTableViewImpl.this.showEditActions(i16);
            return false;
        }

        @Override // androidx.recyclerview.widget.c2
        public int getItemCount() {
            return KindaTableViewImpl.this.mDataList.size();
        }

        @Override // androidx.recyclerview.widget.c2
        public int getItemViewType(int i16) {
            return 0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.recyclerview.widget.c2
        public void onBindViewHolder(h3 h3Var, final int i16) {
            m2.j(KindaTableViewImpl.TAG, "bind view holder: %d", Integer.valueOf(i16));
            ViewGroup viewGroup = (ViewGroup) ((MMKViewLayout) ((KTableViewCellManager) KindaTableViewImpl.this.mDataList.get(i16)).getView()).getView();
            if (viewGroup.getParent() != null) {
                ((ViewGroup) viewGroup.getParent()).removeView(viewGroup);
            }
            ItemViewHolder itemViewHolder = (ItemViewHolder) h3Var;
            itemViewHolder.container.removeAllViews();
            itemViewHolder.container.addView(viewGroup);
            if (((KTableViewCellManager) KindaTableViewImpl.this.mDataList.get(i16)).getEditActions().isEmpty()) {
                viewGroup.setOnLongClickListener(null);
            } else {
                viewGroup.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.tencent.kinda.framework.widget.base.KindaTableViewImpl$RecyclerAdapter$$a
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view) {
                        return this.f27486d.lambda$onBindViewHolder$0(i16, view);
                    }
                });
            }
        }

        @Override // androidx.recyclerview.widget.c2
        public h3 onCreateViewHolder(ViewGroup viewGroup, int i16) {
            FrameLayout frameLayout = new FrameLayout(viewGroup.getContext());
            frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
            return new ItemViewHolder(frameLayout);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$smoothScrollToPosition$0(int i16) {
        RecyclerView recyclerView = (RecyclerView) this.view;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        a.d(recyclerView, arrayList.toArray(), "com/tencent/kinda/framework/widget/base/KindaTableViewImpl", "lambda$smoothScrollToPosition$0", "(I)V", "Undefined", "smoothScrollToPosition", "(I)V");
        recyclerView.b1(((Integer) arrayList.get(0)).intValue());
        a.f(recyclerView, "com/tencent/kinda/framework/widget/base/KindaTableViewImpl", "lambda$smoothScrollToPosition$0", "(I)V", "Undefined", "smoothScrollToPosition", "(I)V");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showEditActions(int i16) {
        final Activity topOrUIPageFragmentActivity = KindaContext.getTopOrUIPageFragmentActivity();
        if (topOrUIPageFragmentActivity == null) {
            return;
        }
        final ArrayList<KTableViewCellEditAction> editActions = this.mDataList.get(i16).getEditActions();
        i1 i1Var = new i1((Context) topOrUIPageFragmentActivity, 1, false);
        i1Var.f198461i = new o4() { // from class: com.tencent.kinda.framework.widget.base.KindaTableViewImpl.2
            @Override // tw4.o4
            public void onCreateMMMenu(g4 g4Var) {
                Iterator it = editActions.iterator();
                int i17 = 0;
                while (it.hasNext()) {
                    KTableViewCellEditAction kTableViewCellEditAction = (KTableViewCellEditAction) it.next();
                    if (kTableViewCellEditAction.getIsDestructive()) {
                        g4Var.d(i17, topOrUIPageFragmentActivity.getResources().getColor(R.color.f35373ac), kTableViewCellEditAction.getTitle());
                    } else {
                        g4Var.add(0, i17, 0, kTableViewCellEditAction.getTitle());
                    }
                    i17++;
                }
            }
        };
        i1Var.f198469q = new t4() { // from class: com.tencent.kinda.framework.widget.base.KindaTableViewImpl.3
            @Override // tw4.t4
            public void onMMMenuItemSelected(MenuItem menuItem, int i17) {
                if (i17 < editActions.size()) {
                    ((KTableViewCellEditAction) editActions.get(i17)).triggered();
                }
            }
        };
        i1Var.u();
    }

    @Override // com.tencent.kinda.gen.KTableView
    public void setCells(ArrayList<KTableViewCellManager> arrayList) {
        m2.j(TAG, "set cells: %s", Integer.valueOf(arrayList.size()));
        this.mDataList.clear();
        this.mDataList.addAll(arrayList);
        RecyclerAdapter recyclerAdapter = this.mAdapter;
        if (recyclerAdapter != null) {
            recyclerAdapter.notifyDataSetChanged();
        }
    }

    @Override // com.tencent.kinda.gen.KTableView
    public void setEnableFooterRefreshView(boolean z16) {
        this.mEnableRefresh = z16;
        if (z16) {
            View view = this.refreshFooterView;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            a.d(view, arrayList.toArray(), "com/tencent/kinda/framework/widget/base/KindaTableViewImpl", "setEnableFooterRefreshView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            a.f(view, "com/tencent/kinda/framework/widget/base/KindaTableViewImpl", "setEnableFooterRefreshView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view2 = this.refreshFooterView;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        a.d(view2, arrayList2.toArray(), "com/tencent/kinda/framework/widget/base/KindaTableViewImpl", "setEnableFooterRefreshView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        a.f(view2, "com/tencent/kinda/framework/widget/base/KindaTableViewImpl", "setEnableFooterRefreshView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.kinda.gen.KTableView
    public void setFooterRefreshViewLoadMoreCallbackImpl(VoidCallback voidCallback) {
        m2.j(TAG, "set footer refresh callback", null);
        this.mLoadMoreCallback = voidCallback;
    }

    @Override // com.tencent.kinda.gen.KTableView
    public void setOnBeginScrollCallbackImpl(VoidCallback voidCallback) {
        this.mOnScrollBeginCallback = voidCallback;
    }

    @Override // com.tencent.kinda.gen.KTableView
    public void setSelection(int i16) {
        if (this.view == 0 || i16 < 0 || i16 >= this.mDataList.size()) {
            return;
        }
        RecyclerView recyclerView = (RecyclerView) this.view;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        a.d(recyclerView, arrayList.toArray(), "com/tencent/kinda/framework/widget/base/KindaTableViewImpl", "setSelection", "(I)V", "Undefined", "scrollToPosition", "(I)V");
        recyclerView.Z0(((Integer) arrayList.get(0)).intValue());
        a.f(recyclerView, "com/tencent/kinda/framework/widget/base/KindaTableViewImpl", "setSelection", "(I)V", "Undefined", "scrollToPosition", "(I)V");
    }

    @Override // com.tencent.kinda.gen.KTableView
    public void setSelectionFromTop(int i16, int i17) {
        if (this.view == 0 || i16 < 0 || i16 >= this.mDataList.size()) {
            return;
        }
        Context context = this.mContext;
        if (context != null && context.getResources() != null && this.mContext.getResources().getDisplayMetrics() != null) {
            i17 = (int) (i17 * this.mContext.getResources().getDisplayMetrics().density);
        }
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) ((RecyclerView) this.view).getLayoutManager();
        if (linearLayoutManager != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(Integer.valueOf(i17));
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            a.d(linearLayoutManager, arrayList.toArray(), "com/tencent/kinda/framework/widget/base/KindaTableViewImpl", "setSelectionFromTop", "(II)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
            linearLayoutManager.P(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue());
            a.f(linearLayoutManager, "com/tencent/kinda/framework/widget/base/KindaTableViewImpl", "setSelectionFromTop", "(II)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
            return;
        }
        m2.s(TAG, "layoutManager is null", null);
        RecyclerView recyclerView = (RecyclerView) this.view;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = c.f279565a;
        arrayList2.add(Integer.valueOf(i16));
        Collections.reverse(arrayList2);
        a.d(recyclerView, arrayList2.toArray(), "com/tencent/kinda/framework/widget/base/KindaTableViewImpl", "setSelectionFromTop", "(II)V", "Undefined", "scrollToPosition", "(I)V");
        recyclerView.Z0(((Integer) arrayList2.get(0)).intValue());
        a.f(recyclerView, "com/tencent/kinda/framework/widget/base/KindaTableViewImpl", "setSelectionFromTop", "(II)V", "Undefined", "scrollToPosition", "(I)V");
    }

    @Override // com.tencent.kinda.gen.KTableView
    public void smoothScrollToPosition(final int i16) {
        if (this.view == 0 || i16 < 0 || i16 >= this.mDataList.size()) {
            return;
        }
        ((RecyclerView) this.view).post(new Runnable() { // from class: com.tencent.kinda.framework.widget.base.KindaTableViewImpl$$a
            @Override // java.lang.Runnable
            public final void run() {
                this.f27484d.lambda$smoothScrollToPosition$0(i16);
            }
        });
    }

    @Override // com.tencent.kinda.framework.widget.base.MMKView
    public RecyclerView createView(Context context) {
        RecyclerView recyclerView = new RecyclerView(context, null);
        this.view = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(context));
        View viewInflate = ad.b(context).inflate(R.layout.a_, (ViewGroup) null);
        this.refreshFooterView = viewInflate;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        a.d(viewInflate, arrayList.toArray(), "com/tencent/kinda/framework/widget/base/KindaTableViewImpl", "createView", "(Landroid/content/Context;)Landroidx/recyclerview/widget/RecyclerView;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewInflate.setVisibility(((Integer) arrayList.get(0)).intValue());
        a.f(viewInflate, "com/tencent/kinda/framework/widget/base/KindaTableViewImpl", "createView", "(Landroid/content/Context;)Landroidx/recyclerview/widget/RecyclerView;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        RecyclerAdapter recyclerAdapter = new RecyclerAdapter();
        this.mAdapter = recyclerAdapter;
        ((RecyclerView) this.view).setAdapter(recyclerAdapter);
        ((RecyclerView) this.view).f(new t2() { // from class: com.tencent.kinda.framework.widget.base.KindaTableViewImpl.1
            @Override // androidx.recyclerview.widget.t2
            public void onScrollStateChanged(RecyclerView recyclerView2, int i16) {
                if (i16 != 1) {
                    if (i16 == 0) {
                        KindaTableViewImpl.this.mIsScrolling = false;
                    }
                } else {
                    KindaTableViewImpl.this.mIsScrolling = true;
                    if (KindaTableViewImpl.this.mOnScrollBeginCallback != null) {
                        KindaTableViewImpl.this.mOnScrollBeginCallback.call();
                    }
                }
            }

            @Override // androidx.recyclerview.widget.t2
            public void onScrolled(RecyclerView recyclerView2, int i16, int i17) {
                if (!KindaTableViewImpl.this.mEnableRefresh || KindaTableViewImpl.this.mIsScrolling || ((LinearLayoutManager) recyclerView2.getLayoutManager()).y() != KindaTableViewImpl.this.mAdapter.getItemCount() - 1 || KindaTableViewImpl.this.mLoadMoreCallback == null) {
                    return;
                }
                KindaTableViewImpl.this.mLoadMoreCallback.call();
            }
        });
        return (RecyclerView) this.view;
    }
}
