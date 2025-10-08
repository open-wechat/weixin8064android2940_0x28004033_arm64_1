package gh3;

import com.tencent.mm.plugin.readerapp.ui.ReaderAppUI;
import com.tencent.mm.ui.base.MMPullDownView;
import com.tencent.mm.ui.q9;

/* loaded from: classes7.dex */
public class v implements q9 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ReaderAppUI f247199a;

    public v(ReaderAppUI readerAppUI) {
        this.f247199a = readerAppUI;
    }

    @Override // com.tencent.mm.ui.q9
    public void a(Object obj) {
    }

    @Override // com.tencent.mm.ui.q9
    public void b(Object obj) {
        ReaderAppUI readerAppUI = this.f247199a;
        MMPullDownView mMPullDownView = readerAppUI.f145841f;
        d0 d0Var = (d0) readerAppUI.f145843h;
        mMPullDownView.setIsTopShowAll(d0Var.f247150p >= d0Var.f247151q);
    }
}
