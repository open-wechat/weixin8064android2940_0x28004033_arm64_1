package tw4;

import com.tencent.mm.ui.base.HorizontalListView;

/* loaded from: classes12.dex */
public class u implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HorizontalListView f367808d;

    public u(HorizontalListView horizontalListView) {
        this.f367808d = horizontalListView;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f367808d.requestLayout();
    }
}
