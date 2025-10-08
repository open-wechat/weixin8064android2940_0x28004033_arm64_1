package k03;

import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import zc1.k0;

/* loaded from: classes13.dex */
public class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f285398d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.lite.api.g f285399e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b f285400f;

    public d(b bVar, String str, com.tencent.mm.plugin.lite.api.g gVar) {
        this.f285400f = bVar;
        this.f285398d = str;
        this.f285399e = gVar;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        String strB;
        try {
            strB = t.b(this.f285398d);
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            m2.e("MicroMsg.LiteAppCameraManager", "stopRecord, remux failed, callback with origin videoexp = %s", c4.c(e16));
            strB = null;
        }
        k0.b(new c(this, strB));
    }
}
