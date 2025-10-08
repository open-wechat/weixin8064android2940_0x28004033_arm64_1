package pl3;

import android.view.ContextMenu;
import android.view.View;
import android.widget.AdapterView;

/* loaded from: classes10.dex */
public final class e3 implements View.OnCreateContextMenuListener {

    /* renamed from: d, reason: collision with root package name */
    public final ll3.d f328186d;

    /* renamed from: e, reason: collision with root package name */
    public final int f328187e;

    public e3(i3 i3Var, ll3.d dataItem, int i16) {
        kotlin.jvm.internal.o.g(dataItem, "dataItem");
        this.f328186d = dataItem;
        this.f328187e = i16;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        if (contextMenuInfo instanceof AdapterView.AdapterContextMenuInfo) {
            int i16 = this.f328186d.f298701e;
            int i17 = this.f328187e;
            if (i16 == 1) {
                if (contextMenu != null) {
                    contextMenu.add(i17, 0, 0, "\u7f6e\u9876");
                }
            } else if (contextMenu != null) {
                contextMenu.add(i17, 1, 0, "\u53d6\u6d88\u7f6e\u9876");
            }
        }
    }
}
