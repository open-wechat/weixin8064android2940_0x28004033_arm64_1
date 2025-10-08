package i44;

import android.content.Context;
import androidx.recyclerview.widget.GridLayoutManager;
import com.tencent.mm.plugin.taskbar.ui.section.weapp.TaskBarSectionWeAppRecyclerView;

/* loaded from: classes9.dex */
public class d0 extends GridLayoutManager {
    public d0(TaskBarSectionWeAppRecyclerView taskBarSectionWeAppRecyclerView, Context context, int i16, int i17, boolean z16) {
        super(context, i16, i17, z16);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: canScrollVertically */
    public boolean getF116385r() {
        return false;
    }
}
