package pb3;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.view.recyclerview.WxLinearLayoutManager;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes.dex */
public abstract class u0 {
    public static final MvvmList a(WxRecyclerView wxRecyclerView) {
        kotlin.jvm.internal.o.g(wxRecyclerView, "<this>");
        t0 t0VarB = b(wxRecyclerView);
        if (t0VarB != null) {
            return t0VarB.H;
        }
        return null;
    }

    public static final t0 b(WxRecyclerView wxRecyclerView) {
        kotlin.jvm.internal.o.g(wxRecyclerView, "<this>");
        c2 adapter = wxRecyclerView.getAdapter();
        if (adapter instanceof t0) {
            return (t0) adapter;
        }
        return null;
    }

    public static final WxLinearLayoutManager c(WxRecyclerView wxRecyclerView) {
        kotlin.jvm.internal.o.g(wxRecyclerView, "<this>");
        RecyclerView.LayoutManager layoutManager = wxRecyclerView.getLayoutManager();
        if (layoutManager instanceof WxLinearLayoutManager) {
            return (WxLinearLayoutManager) layoutManager;
        }
        return null;
    }
}
