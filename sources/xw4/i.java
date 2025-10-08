package xw4;

import android.content.Context;
import com.tencent.mm.R;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes7.dex */
public class i extends com.tencent.mm.ui.contact.item.a {
    public static final Map F = new HashMap();
    public String B;
    public long C;
    public final h D;
    public final g E;

    public i(int i16) {
        super(4, i16);
        this.C = -1L;
        this.D = new h(this);
        this.E = new g(this);
    }

    @Override // com.tencent.mm.ui.contact.item.d
    public void a(Context context, com.tencent.mm.ui.contact.item.b bVar) {
        this.f193895x = ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).Ia(context, this.f193895x, is4.a.h(context, R.dimen.f36708ia));
    }

    @Override // com.tencent.mm.ui.contact.item.d
    public com.tencent.mm.ui.contact.item.c b() {
        return this.D;
    }
}
