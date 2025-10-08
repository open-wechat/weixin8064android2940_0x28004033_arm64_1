package vo4;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.base.preference.r;

/* loaded from: classes7.dex */
public interface a {
    boolean R(r rVar, d3 d3Var, boolean z16, int i16);

    boolean b(String str);

    default View c() {
        return null;
    }

    void onActivityResult(int i16, int i17, Intent intent);

    boolean onDetach();
}
