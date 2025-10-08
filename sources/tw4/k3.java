package tw4;

import android.database.DataSetObserver;
import com.tencent.mm.ui.base.MMHorList;

/* loaded from: classes12.dex */
public class k3 extends DataSetObserver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MMHorList f367707a;

    public k3(MMHorList mMHorList) {
        this.f367707a = mMHorList;
    }

    @Override // android.database.DataSetObserver
    public void onChanged() {
        MMHorList mMHorList = this.f367707a;
        mMHorList.f185838o = true;
        mMHorList.invalidate();
        mMHorList.requestLayout();
    }

    @Override // android.database.DataSetObserver
    public void onInvalidated() {
        int i16 = MMHorList.E;
        MMHorList mMHorList = this.f367707a;
        mMHorList.b();
        mMHorList.removeAllViewsInLayout();
        mMHorList.requestLayout();
        mMHorList.invalidate();
        mMHorList.requestLayout();
    }
}
