package bw1;

import com.tencent.mm.plugin.exdevice.jni.Java2CExDevice;
import eo.b0;
import eo.d0;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: classes10.dex */
public abstract class g {

    /* renamed from: a, reason: collision with root package name */
    public static final Map f18580a = new HashMap();

    public static void a(String str, String str2, String str3, f fVar) {
        Set set = d0.f222277a;
        b0 b0Var = b0.f222274a;
        System.load(str3);
        ((HashMap) f18580a).put(str + "#" + str2, Boolean.TRUE);
        ov1.a aVar = (ov1.a) fVar;
        aVar.getClass();
        Java2CExDevice.onCreate();
        Java2CExDevice.initBluetoothAccessoryLib();
        aVar.f322612a.countDown();
    }
}
