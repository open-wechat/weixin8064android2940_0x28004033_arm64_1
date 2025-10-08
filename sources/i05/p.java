package i05;

import android.view.ContextMenu;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class p implements View.OnCreateContextMenuListener {

    /* renamed from: d */
    public final /* synthetic */ int f266041d;

    public p(r rVar, int i16) {
        this.f266041d = i16;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        contextMenu.add(this.f266041d, 0, 0, R.string.bf9);
    }
}
