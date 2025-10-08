package bw;

import android.os.Bundle;
import gl.d4;
import java.util.ArrayList;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lbw/b;", "Lcom/tencent/mm/ipcinvoker/j;", "Landroid/os/Bundle;", "Lcom/tencent/mm/ipcinvoker/type/IPCVoid;", "<init>", "()V", "feature-chatbot_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class b implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        Bundle data = (Bundle) obj;
        kotlin.jvm.internal.o.g(data, "data");
        data.setClassLoader(b.class.getClassLoader());
        String string = data.getString(d4.COL_USERNAME);
        kotlin.jvm.internal.o.d(string);
        ArrayList parcelableArrayList = data.getParcelableArrayList("agreements");
        kotlin.jvm.internal.o.d(parcelableArrayList);
        ((g) ((f1) bv4.n0.c(f1.class))).da(string, parcelableArrayList, data.getBoolean("agreed"));
    }
}
