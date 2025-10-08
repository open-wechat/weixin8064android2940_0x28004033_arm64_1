package tw4;

import android.database.DataSetObserver;
import com.tencent.mm.ui.base.MMListPopupWindow;

/* loaded from: classes6.dex */
public class a4 extends DataSetObserver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MMListPopupWindow f367564a;

    public a4(MMListPopupWindow mMListPopupWindow, w3 w3Var) {
        this.f367564a = mMListPopupWindow;
    }

    @Override // android.database.DataSetObserver
    public void onChanged() {
        MMListPopupWindow mMListPopupWindow = this.f367564a;
        if (mMListPopupWindow.f185879g.isShowing()) {
            mMListPopupWindow.d();
        }
    }

    @Override // android.database.DataSetObserver
    public void onInvalidated() {
        this.f367564a.a();
    }
}
