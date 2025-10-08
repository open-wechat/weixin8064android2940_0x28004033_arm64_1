package androidx.appcompat.widget;

import android.database.DataSetObserver;

/* loaded from: classes12.dex */
public class i1 extends DataSetObserver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ListPopupWindow f5465a;

    public i1(ListPopupWindow listPopupWindow) {
        this.f5465a = listPopupWindow;
    }

    @Override // android.database.DataSetObserver
    public void onChanged() {
        ListPopupWindow listPopupWindow = this.f5465a;
        if (listPopupWindow.isShowing()) {
            listPopupWindow.show();
        }
    }

    @Override // android.database.DataSetObserver
    public void onInvalidated() {
        this.f5465a.dismiss();
    }
}
