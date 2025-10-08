package s65;

import android.view.View;
import android.widget.ListAdapter;
import com.tencent.mm.view.SmileySubGrid;

/* loaded from: classes10.dex */
public class d5 extends e5 implements Runnable {

    /* renamed from: f, reason: collision with root package name */
    public View f352388f;

    /* renamed from: g, reason: collision with root package name */
    public int f352389g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ SmileySubGrid f352390h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d5(SmileySubGrid smileySubGrid, a5 a5Var) {
        super(smileySubGrid, null);
        this.f352390h = smileySubGrid;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.SmileyPanel.SmileySubGrid", "Click run", null);
        SmileySubGrid smileySubGrid = this.f352390h;
        ListAdapter adapter = smileySubGrid.getAdapter();
        int i16 = this.f352389g;
        if (adapter == null || smileySubGrid.getCount() <= 0 || i16 == -1 || i16 >= adapter.getCount()) {
            return;
        }
        SmileySubGrid smileySubGrid2 = this.f352404e;
        if (smileySubGrid2.hasWindowFocus() && smileySubGrid2.getWindowAttachCount() == this.f352403d) {
            adapter.getItemId(i16);
            smileySubGrid.performItemClick(this.f352388f, i16, adapter.getItemId(i16));
        }
    }
}
