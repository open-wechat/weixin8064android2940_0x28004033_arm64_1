package y44;

import android.content.Context;
import b54.x;
import b64.r;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.span.a0;
import com.tencent.mm.sdk.platformtools.a3;
import ht4.e0;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class a extends g64.c {

    /* renamed from: q1 */
    public static final e0 f429745q1 = g64.c.initAutoDBInfo(a.class);

    /* renamed from: l1 */
    public String f429746l1;

    /* renamed from: p1 */
    public String f429747p1;

    /* renamed from: y0 */
    public CharSequence f429748y0;

    public boolean equals(Object obj) {
        return (obj instanceof a) && ((a) obj).systemRowid == this.systemRowid;
    }

    @Override // g64.c, ht4.f0
    public e0 getDBInfo() {
        e0 info = f429745q1;
        o.f(info, "info");
        return info;
    }

    public int hashCode() {
        return (int) this.systemRowid;
    }

    public final void y0() {
        if (o.b(this.field_sessionId, "textstatussayhisessionholder")) {
            String string = a3.f181960a.getString(R.string.jw9);
            this.f429746l1 = string;
            this.f429748y0 = string;
            return;
        }
        r rVarDa = ((x) n0.c(x.class)).da(this.field_sessionId);
        this.f429746l1 = rVarDa != null ? rVarDa.field_nickname : null;
        x90.x xVar = (x90.x) n0.c(x90.x.class);
        Context context = a3.f181960a;
        String str = this.f429746l1;
        ((w90.e) xVar).getClass();
        this.f429748y0 = a0.i(context, str);
    }
}
