package com.tencent.mm.plugin.finder.view.manager;

import ah0.z;
import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.w2;
import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import io2.t;
import io2.x;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Objects;
import kotlin.Metadata;
import np2.b;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B-\b\u0016\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u00a2\u0006\u0004\b\n\u0010\u000b\u00a8\u0006\f"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/manager/FinderStaggeredGridLayoutManager;", "Landroidx/recyclerview/widget/StaggeredGridLayoutManager;", "Lio2/x;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "plugin-finder-base_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public class FinderStaggeredGridLayoutManager extends StaggeredGridLayoutManager implements x {
    public p E;

    public FinderStaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i16, int i17) {
        super(context, attributeSet, i16, i17);
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager
    public void O(int i16, int i17) {
        m2.g();
        super.O(i16, i17);
    }

    @Override // io2.x
    public void h(p pVar) {
        this.E = pVar;
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(w2 w2Var, e3 e3Var) {
        try {
            G(w2Var, e3Var, true);
        } catch (IllegalStateException e16) {
            m2.n("Finder.StaggeredGridLayoutManager", e16, "", new Object[0]);
            z.a(b.f313277b, "onLayoutChildren_error", false, null, null, false, false, t.f271741d, 60, null);
        } catch (IndexOutOfBoundsException e17) {
            m2.n("Finder.StaggeredGridLayoutManager", e17, "", new Object[0]);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void requestSimpleAnimationsInNextLayout() throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        super.requestSimpleAnimationsInNextLayout();
        try {
            Method declaredMethod = RecyclerView.class.getDeclaredMethod("F0", new Class[0]);
            declaredMethod.setAccessible(true);
            Field declaredField = RecyclerView.LayoutManager.class.getDeclaredField("mRecyclerView");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(this);
            if (obj != null) {
                declaredMethod.invoke(obj, new Object[0]);
                m2.j("Finder.StaggeredGridLayoutManager", "markItemDecorInsetsDirty", null);
            }
        } catch (Exception e16) {
            m2.n("Finder.StaggeredGridLayoutManager", e16, "", new Object[0]);
        }
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void scrollToPosition(int i16) {
        m2.g();
        super.scrollToPosition(i16);
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollVerticallyBy(int i16, w2 w2Var, e3 e3Var) {
        long jCurrentTimeMillis = this.E == null ? 0L : System.currentTimeMillis();
        try {
            if (m2.g() <= 1) {
                Objects.toString(e3Var);
            }
            return N(i16, w2Var, e3Var);
        } finally {
            p pVar = this.E;
            if (pVar != null && jCurrentTimeMillis > 0) {
                pVar.invoke(Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), e3Var);
            }
        }
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void smoothScrollToPosition(RecyclerView recyclerView, e3 e3Var, int i16) {
        if (m2.g() <= 1) {
            Objects.toString(e3Var);
        }
        super.smoothScrollToPosition(recyclerView, e3Var, i16);
    }
}
