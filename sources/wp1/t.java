package wp1;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.component.editor.model.nativenote.manager.WXRTEditText;

/* loaded from: classes13.dex */
public abstract class t {
    public static d a(View view) {
        if (view == null) {
            return null;
        }
        WXRTEditText wXRTEditText = (WXRTEditText) view.findViewById(R.id.m8b);
        WXRTEditText wXRTEditText2 = (WXRTEditText) view.findViewById(R.id.azt);
        WXRTEditText wXRTEditText3 = (WXRTEditText) view.findViewById(R.id.azq);
        if (wXRTEditText != null) {
            return new d(wXRTEditText);
        }
        if (wXRTEditText2 == null || wXRTEditText3 == null) {
            return null;
        }
        return new d(wXRTEditText2, wXRTEditText3);
    }

    public static View b(RecyclerView recyclerView, int i16) {
        if (recyclerView == null) {
            return null;
        }
        try {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if (!(layoutManager instanceof LinearLayoutManager)) {
                return null;
            }
            ((np1.b) recyclerView.getAdapter()).getClass();
            return ((LinearLayoutManager) layoutManager).findViewByPosition(i16 + 0);
        } catch (Exception unused) {
            return null;
        }
    }
}
