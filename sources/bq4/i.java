package bq4;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.feature.exdevice.NetworkDeviceInfo;
import com.tencent.mm.sdk.platformtools.a3;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lbq4/i;", "Lcom/tencent/mm/ipcinvoker/j;", "Landroid/os/Bundle;", "Lcom/tencent/mm/ipcinvoker/type/IPCVoid;", "<init>", "()V", "ui-appchooser_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class i implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        Bundle data = (Bundle) obj;
        kotlin.jvm.internal.o.g(data, "data");
        long j16 = data.getLong("msgId");
        String string = data.getString("msgTalker");
        NetworkDeviceInfo networkDeviceInfo = Build.VERSION.SDK_INT >= 33 ? (NetworkDeviceInfo) data.getParcelable("deviceInfo", NetworkDeviceInfo.class) : (NetworkDeviceInfo) data.getParcelable("deviceInfo");
        jz.m mVar = (jz.m) n0.c(jz.m.class);
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        ((u60.i) mVar).fa(context, j16, string, networkDeviceInfo);
    }
}
