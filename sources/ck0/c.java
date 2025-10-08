package ck0;

import android.view.View;
import com.tencent.mm.view.MMPAGView;
import kotlin.jvm.internal.o;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class c extends bk0.g {
    @Override // l23.c0
    public String f() {
        return "removePagView";
    }

    @Override // bk0.g
    public void y(Object obj, JSONObject data) {
        View view = (View) obj;
        o.g(view, "view");
        o.g(data, "data");
        super.y(view, data);
        ((MMPAGView) view).n();
    }
}
