package x34;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import gl.d4;
import kotlin.Metadata;
import rg0.j1;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lx34/b;", "Lcom/tencent/mm/ipcinvoker/j;", "Landroid/os/Bundle;", "<init>", "()V", "plugin-taskbar_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class b implements com.tencent.mm.ipcinvoker.j {
    public b() {
        m2.j("MicroMsg.TaskBar.DeleteTaskInfoTask", "create delete task info", null);
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        String string;
        Bundle bundle = (Bundle) obj;
        if (!j1.a() || bundle == null || (string = bundle.getString(d4.COL_ID)) == null) {
            return;
        }
        ((e0) bv4.n0.c(e0.class)).ya(string, true, bundle.getInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE));
    }
}
