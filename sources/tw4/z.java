package tw4;

import com.tencent.mm.ui.base.HorizontalListViewV2;

/* loaded from: classes3.dex */
public class z implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HorizontalListViewV2 f367882d;

    public z(HorizontalListViewV2 horizontalListViewV2) {
        this.f367882d = horizontalListViewV2;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f367882d.requestLayout();
    }
}
