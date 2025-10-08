package tt4;

import android.content.Context;
import android.view.View;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.storage.r4;
import dq.g;
import dq.u0;
import gq.p;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class d extends p {
    public d(int i16) {
        super(i16, null, null, 6, null);
    }

    @Override // gq.p, gq.j0
    public void a(View view, Context context, int i16, u0 u0Var) {
        o.g(context, "context");
        if (u0Var == null) {
            return;
        }
        StringBuilder sb6 = new StringBuilder("onClick: ");
        sb6.append(i16);
        sb6.append(", ");
        g gVar = (g) u0Var;
        IEmojiInfo iEmojiInfo = gVar.f215331b;
        sb6.append(iEmojiInfo.getMd5());
        m2.j("MicroMsg.SimilarEmoji", sb6.toString(), null);
        if (gVar.f215332c == 103) {
            g0.INSTANCE.z(1257L, 5L);
            if (r4.f().c().X1(iEmojiInfo.getMd5()) == null) {
                r4.f().c().insert((EmojiInfo) iEmojiInfo);
            }
        }
    }
}
