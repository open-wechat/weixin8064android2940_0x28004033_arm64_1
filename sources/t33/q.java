package t33;

import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes8.dex */
public abstract class q {

    /* renamed from: a, reason: collision with root package name */
    public static final AtomicInteger f360618a = new AtomicInteger(1);

    /* renamed from: b, reason: collision with root package name */
    public static final AtomicInteger f360619b = new AtomicInteger(1);

    /* renamed from: c, reason: collision with root package name */
    public static final HashMap f360620c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public static final HashMap f360621d = new HashMap();

    static {
        m2.j("MicroMsg.MagicBrushNetworkFactory", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, null);
    }
}
