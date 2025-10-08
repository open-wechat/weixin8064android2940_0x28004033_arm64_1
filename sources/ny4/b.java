package ny4;

import com.tencent.mm.repairer.config.chatting.asyncbind.RepairerConfigChatListAsyncBind_ReportUICostNLine;
import com.tencent.mm.sdk.platformtools.z;
import java.security.SecureRandom;
import tq4.lf;
import v55.c1;

/* loaded from: classes6.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final boolean f315500a;

    static {
        String str = z.f182616a;
        boolean z16 = true;
        if (!lf.f366630k) {
            int i16 = qy1.d.g().i("clicfg_mvvm_chat_frame_rpt", 0, true, true);
            if (!(i16 > 0 && (i16 >= 100 || Math.abs(z.f182623h ^ new SecureRandom().nextInt()) % 100 < i16))) {
                z16 = false;
            }
        }
        f315500a = z16;
    }

    public static final boolean a() {
        return c1.f378898a.g(new RepairerConfigChatListAsyncBind_ReportUICostNLine()) == 1;
    }
}
