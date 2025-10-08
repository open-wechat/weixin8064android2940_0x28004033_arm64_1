package kf5;

import android.view.View;
import android.widget.AbsListView;
import com.tencent.weui.base.preference.WeUIPreference;

/* loaded from: classes8.dex */
public class f implements AbsListView.OnScrollListener {

    /* renamed from: d */
    public final /* synthetic */ WeUIPreference f289129d;

    public f(WeUIPreference weUIPreference) {
        this.f289129d = weUIPreference;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i16, int i17, int i18) {
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i16) {
        View currentFocus;
        if (1 != i16 || (currentFocus = this.f289129d.getCurrentFocus()) == null) {
            return;
        }
        currentFocus.clearFocus();
    }
}
