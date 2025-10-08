package gh3;

import android.view.View;
import com.tencent.mm.plugin.readerapp.ui.ReaderAppUI;
import com.tencent.mm.pluginsdk.ui.tools.m3;
import tw4.j5;

/* loaded from: classes7.dex */
public class t implements j5 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ReaderAppUI f247197d;

    public t(ReaderAppUI readerAppUI) {
        this.f247197d = readerAppUI;
    }

    @Override // tw4.j5
    public boolean x5() {
        ReaderAppUI readerAppUI = this.f247197d;
        m3 m3Var = readerAppUI.f145840e;
        View childAt = m3Var.getChildAt(m3Var.getChildCount() - 1);
        return childAt != null && childAt.getBottom() <= readerAppUI.f145840e.getHeight() && readerAppUI.f145840e.getLastVisiblePosition() == readerAppUI.f145840e.q().getCount() - 1;
    }
}
