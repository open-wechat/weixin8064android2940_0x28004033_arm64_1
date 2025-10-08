package nx4;

import android.os.Handler;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;
import ph5.b0;
import ph5.c0;

/* loaded from: classes.dex */
public final class d extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final d f315279d = new d();

    public d() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        List listK = c0.k(new oh5.l(Handler.class, b0.c("handleMessage")), new oh5.l(IListener.class, b0.c("callback")), new oh5.l(u0.class, b0.c("onSceneEnd")), new oh5.l(Runnable.class, b0.c("run")));
        try {
            listK.add(new oh5.l(kotlin.jvm.internal.q.class, b0.c("invoke")));
        } catch (Throwable th6) {
            m2.n("ChatCheck.checker", th6, "parse kt lambda err", new Object[0]);
        }
        try {
            listK.add(new oh5.l(vh5.l.class, b0.c("invokeSuspend")));
        } catch (Throwable th7) {
            m2.n("ChatCheck.checker", th7, "parse kt suspend lambda err", new Object[0]);
        }
        return listK;
    }
}
