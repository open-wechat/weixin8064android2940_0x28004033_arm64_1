package po2;

import android.database.DataSetObserver;
import com.tencent.mm.plugin.finder.view.tabcomp.FinderTabLayout;

/* loaded from: classes12.dex */
public class p extends DataSetObserver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderTabLayout f329225a;

    public p(FinderTabLayout finderTabLayout) {
        this.f329225a = finderTabLayout;
    }

    @Override // android.database.DataSetObserver
    public void onChanged() {
        this.f329225a.j();
    }

    @Override // android.database.DataSetObserver
    public void onInvalidated() {
        this.f329225a.j();
    }
}
