package gh3;

import android.view.View;
import com.tencent.mm.plugin.readerapp.ui.ReaderAppUI;
import com.tencent.mm.pluginsdk.ui.tools.m3;
import tw4.k5;

/* loaded from: classes7.dex */
public class u implements k5 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ReaderAppUI f247198d;

    public u(ReaderAppUI readerAppUI) {
        this.f247198d = readerAppUI;
    }

    @Override // tw4.k5
    public boolean E0() {
        m3 m3Var = this.f247198d.f145840e;
        View childAt = m3Var.getChildAt(m3Var.getFirstVisiblePosition());
        return childAt != null && childAt.getTop() == 0;
    }
}
