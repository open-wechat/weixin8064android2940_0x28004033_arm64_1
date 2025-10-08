package x34;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public final class d0 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public static final d0 f419858d = new d0();

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        Bundle bundle = (Bundle) obj;
        StringBuilder sb6 = new StringBuilder("invoker callback result:");
        sb6.append(bundle != null ? bundle.getBoolean("result") : false);
        m2.j("MicroMsg.TaskBar.PluginTaskBar", sb6.toString(), null);
    }
}
