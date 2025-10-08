package gx4;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.ui.HomeUI;

/* loaded from: classes9.dex */
public class j implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int[] f256961d;

    /* renamed from: e */
    public final /* synthetic */ HomeUI.FitSystemWindowLayoutView f256962e;

    /* renamed from: f */
    public final /* synthetic */ ViewGroup f256963f;

    /* renamed from: g */
    public final /* synthetic */ l f256964g;

    public j(l lVar, int[] iArr, HomeUI.FitSystemWindowLayoutView fitSystemWindowLayoutView, ViewGroup viewGroup) {
        this.f256964g = lVar;
        this.f256961d = iArr;
        this.f256962e = fitSystemWindowLayoutView;
        this.f256963f = viewGroup;
    }

    @Override // java.lang.Runnable
    public void run() {
        View viewJ = this.f256964g.f256970e.j();
        int[] iArr = this.f256961d;
        viewJ.getLocationInWindow(iArr);
        int i16 = iArr[1];
        HomeUI.FitSystemWindowLayoutView fitSystemWindowLayoutView = this.f256962e;
        if (i16 <= 0) {
            fitSystemWindowLayoutView.setOnApplyWindowInsetsListener(new i(this));
            return;
        }
        Rect rect = new Rect(0, i16, 0, 0);
        fitSystemWindowLayoutView.setActionBarContainer(this.f256963f);
        fitSystemWindowLayoutView.fitSystemWindows(rect);
    }
}
