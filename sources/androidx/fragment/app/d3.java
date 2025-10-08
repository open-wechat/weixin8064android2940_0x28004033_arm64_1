package androidx.fragment.app;

import android.widget.ListView;

/* loaded from: classes12.dex */
public class d3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ListFragment f6983d;

    public d3(ListFragment listFragment) {
        this.f6983d = listFragment;
    }

    @Override // java.lang.Runnable
    public void run() {
        ListView listView = this.f6983d.f6920h;
        listView.focusableViewAvailable(listView);
    }
}
