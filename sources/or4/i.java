package or4;

import android.os.Bundle;
import com.tencent.mm.remoteservice.RemoteService;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.lang.reflect.Constructor;

/* loaded from: classes8.dex */
public class i extends g {

    /* renamed from: e */
    public final /* synthetic */ RemoteService f321519e;

    public i(RemoteService remoteService) {
        this.f321519e = remoteService;
    }

    @Override // or4.h
    public void X3(String str, String str2, Bundle bundle, e eVar) throws ClassNotFoundException, SecurityException {
        b bVar;
        try {
            Class<?> clsLoadClass = this.f321519e.getClassLoader().loadClass(str);
            Constructor<?>[] constructors = clsLoadClass.getConstructors();
            if (constructors.length > 0) {
                Object[] objArr = new Object[constructors[0].getParameterTypes().length];
                objArr[0] = null;
                bVar = (b) constructors[0].newInstance(objArr);
            } else {
                bVar = (b) clsLoadClass.newInstance();
            }
            bVar.f321515e = eVar;
            bVar.onCallback(str2, bundle, false);
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            m2.e("MicroMsg.RemoveService", "exception:%s", c4.c(e16));
        }
    }
}
