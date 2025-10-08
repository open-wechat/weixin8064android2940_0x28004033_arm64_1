package tz2;

import com.tencent.mm.plugin.label.ui.widget.MMLabelPanel;
import java.util.HashMap;
import java.util.Map;
import tw4.b7;

/* loaded from: classes.dex */
public class w implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b7 f368309a;

    public w(MMLabelPanel mMLabelPanel, b7 b7Var) {
        this.f368309a = b7Var;
    }

    @Override // tq1.a
    public Map b(String str) {
        HashMap map = new HashMap();
        if (ym5.l.c(str, "view_clk")) {
            map.put("tag_clk_status", Integer.valueOf(((Integer) this.f368309a.f367584b.getTag()).intValue() == 1 ? 2 : 1));
        }
        return map;
    }
}
