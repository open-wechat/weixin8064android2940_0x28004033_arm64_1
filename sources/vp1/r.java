package vp1;

import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import com.tencent.mm.plugin.component.editor.model.nativenote.manager.WXRTEditText;

/* loaded from: classes12.dex */
public class r implements ActionMode.Callback {
    public r(WXRTEditText wXRTEditText) {
    }

    @Override // android.view.ActionMode.Callback
    public boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
        return false;
    }

    @Override // android.view.ActionMode.Callback
    public boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
        return false;
    }

    @Override // android.view.ActionMode.Callback
    public void onDestroyActionMode(ActionMode actionMode) {
    }

    @Override // android.view.ActionMode.Callback
    public boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
        return false;
    }
}
