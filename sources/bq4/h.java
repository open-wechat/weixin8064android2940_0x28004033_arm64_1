package bq4;

import android.os.Bundle;
import android.os.Parcelable;
import bv4.n0;
import java.util.ArrayList;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lbq4/h;", "Lcom/tencent/mm/ipcinvoker/j;", "Landroid/os/Bundle;", "<init>", "()V", "ui-appchooser_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class h implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        Bundle data = (Bundle) obj;
        kotlin.jvm.internal.o.g(data, "data");
        ArrayList<? extends Parcelable> arrayListAa = ((u60.i) ((jz.m) n0.c(jz.m.class))).aa(data.getLong("msgId"), data.getString("msgTalker"));
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("deviceList", arrayListAa);
        if (rVar != null) {
            rVar.a(bundle);
        }
    }
}
