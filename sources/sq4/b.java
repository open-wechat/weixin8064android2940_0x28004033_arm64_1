package sq4;

import ah0.v;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import oh5.l;
import vj.l6;

/* loaded from: classes13.dex */
public final class b extends zs2.a {

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f357982d = new ArrayList();

    @Override // zs2.a
    public void a(int i16) {
        m2.j("FinderLiveNoticeMsgItemProcessor", "[reportFetchResult] errCode = " + i16, null);
        if (i16 == 0) {
            g0.INSTANCE.c(21158, "", "", "", 7);
        } else {
            g0.INSTANCE.c(21158, "", "", "", 8);
        }
    }

    @Override // zs2.a, zs2.k
    public void b(l item) {
        o.g(item, "item");
        synchronized (this.f357982d) {
            Object obj = item.f319907d;
            int i16 = ((l6) ((xs2.a) obj)).field_cmdid;
            String str = ((l6) ((xs2.a) obj)).field_functionmsgid;
            if (this.f357982d.isEmpty()) {
                v.O("FinderLiveNoticeMsgItemProcessor", false, new a(this), 1000L);
            }
            this.f357982d.add(item);
        }
    }
}
