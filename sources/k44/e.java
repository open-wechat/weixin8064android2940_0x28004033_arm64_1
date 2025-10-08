package k44;

import android.content.Context;
import com.tencent.mm.modelsimple.r1;
import com.tencent.mm.sdk.event.q;
import l44.y;
import ug0.o;

@cv4.b
/* loaded from: classes7.dex */
public class e extends o implements y {
    @Override // ug0.o, bv4.w
    public void onCreate(Context context) {
        super.onCreate(context);
        r1 r1Var = (r1) q.f181913a.a(r1.class);
        r1Var.f181879d.observe(this, new e$$a());
    }

    public String toString() {
        return "plugin-teenmode";
    }
}
