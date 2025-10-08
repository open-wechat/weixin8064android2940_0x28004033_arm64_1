package j25;

import android.content.res.Resources;
import android.database.DataSetObserver;
import com.tencent.mm.ui.mogic.WxViewPager;

/* loaded from: classes12.dex */
public class j extends DataSetObserver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WxViewPager f276493a;

    public j(WxViewPager wxViewPager, d dVar) {
        this.f276493a = wxViewPager;
    }

    @Override // android.database.DataSetObserver
    public void onChanged() throws Resources.NotFoundException {
        this.f276493a.dataSetChanged();
    }

    @Override // android.database.DataSetObserver
    public void onInvalidated() throws Resources.NotFoundException {
        this.f276493a.dataSetChanged();
    }
}
