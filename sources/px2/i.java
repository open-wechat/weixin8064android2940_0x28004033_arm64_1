package px2;

import android.os.Bundle;
import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.plugin.ball.model.BallInfo;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lpx2/i;", "Lcom/tencent/mm/ipcinvoker/k0;", "Landroid/os/Bundle;", "Lcom/tencent/mm/ipcinvoker/type/IPCBoolean;", "<init>", "()V", "plugin-handoff_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class i implements com.tencent.mm.ipcinvoker.k0 {
    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        Bundle data = (Bundle) obj;
        kotlin.jvm.internal.o.g(data, "data");
        BallInfo ballInfo = (BallInfo) data.getParcelable("ballInfo");
        return ballInfo != null ? new IPCBoolean(((mx2.i) bv4.n0.c(mx2.i.class)).B1(ballInfo, data.getBoolean("enterFloatBall"))) : new IPCBoolean(false);
    }
}
