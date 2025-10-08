package px2;

import android.os.Bundle;
import com.tencent.mapsdk.internal.er;
import gl.d4;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lpx2/l1;", "Lcom/tencent/mm/ipcinvoker/j;", "Landroid/os/Bundle;", "Lcom/tencent/mm/ipcinvoker/type/IPCVoid;", "<init>", "()V", "plugin-handoff_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class l1 implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        Bundle data = (Bundle) obj;
        kotlin.jvm.internal.o.g(data, "data");
        String string = data.getString(d4.COL_ID);
        kotlin.jvm.internal.o.d(string);
        String string2 = data.getString("appId");
        kotlin.jvm.internal.o.d(string2);
        int i16 = data.getInt(er.f30824e);
        String string3 = data.getString("mediaId");
        kotlin.jvm.internal.o.d(string3);
        l0.f331752d.x6(string, string2, i16, string3);
    }
}
