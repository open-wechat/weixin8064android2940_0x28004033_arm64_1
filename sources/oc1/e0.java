package oc1;

import android.view.ContextMenu;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes4.dex */
public final class e0 implements View.OnCreateContextMenuListener {
    public e0(String str) {
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        contextMenu.add(0, 0, 0, "\u6253\u5f00\u5c0f\u7a0b\u5e8f\u4e14path=?wechat_appbrand_test=1");
        contextMenu.add(0, 1, 0, R.string.f46306s3);
    }
}
