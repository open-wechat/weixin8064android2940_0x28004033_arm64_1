package d61;

import android.nfc.Tag;
import android.nfc.tech.TagTechnology;
import android.util.ArrayMap;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Arrays;
import oh5.f0;

/* loaded from: classes8.dex */
public final class r implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f208332d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f208333e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f208334f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f208335g;

    public r(w wVar, di5.l lVar, String str, int i16) {
        this.f208332d = wVar;
        this.f208333e = lVar;
        this.f208334f = str;
        this.f208335g = i16;
    }

    @Override // java.lang.Runnable
    public final void run() throws NoSuchMethodException, SecurityException {
        boolean z16;
        TagTechnology tagTechnology;
        Object obj;
        w wVar = this.f208332d;
        Tag tagA = w.a(wVar);
        di5.l lVar = this.f208333e;
        if (tagA == null) {
            lVar.invoke(new x(13013, "NFC tag has not been discovered"));
        }
        if (tagA == null) {
            return;
        }
        e61.d.f218963h.getClass();
        e61.d dVar = (e61.d) e61.d.f218964i.get(this.f208334f);
        if (dVar == null) {
            lVar.invoke(new x(13014, "invalid tech"));
        }
        if (dVar == null) {
            return;
        }
        Class[] clsArr = {Integer.TYPE};
        e61.c cVar = new e61.c("setTimeout", clsArr);
        ArrayMap arrayMap = dVar.f218976g;
        Boolean boolValueOf = (Boolean) arrayMap.get(cVar);
        String str = dVar.f218974e;
        if (boolValueOf == null) {
            try {
                Class.forName(str).getDeclaredMethod("setTimeout", (Class[]) Arrays.copyOf(clsArr, 1));
                z16 = true;
            } catch (Exception e16) {
                StringBuilder sb6 = new StringBuilder("get ");
                sb6.append(str);
                sb6.append(".setTimeout(");
                String string = Arrays.toString(clsArr);
                kotlin.jvm.internal.o.f(string, "toString(...)");
                sb6.append(string);
                sb6.append(") failed since ");
                sb6.append(e16);
                m2.j("MicroMsg.AppBrand.NFCTech", sb6.toString(), null);
                z16 = false;
            }
            boolValueOf = Boolean.valueOf(z16);
            arrayMap.put(cVar, Boolean.valueOf(boolValueOf.booleanValue()));
        }
        if (!boolValueOf.booleanValue()) {
            m2.j("MicroMsg.AppBrand.NFCReadWriteManager", "setTimeout, " + dVar.f218973d + ".setTimeout is not supported", null);
            lVar.invoke(new x(13024, "function not support"));
            return;
        }
        try {
            obj = hn5.b.i(str).b("get", tagA).f263458b;
        } catch (Exception unused) {
            lVar.invoke(new x(13015, "unavailable tech"));
            tagTechnology = null;
        }
        if (obj == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        tagTechnology = (TagTechnology) obj;
        if (tagTechnology == null) {
            return;
        }
        try {
            hn5.b.h(tagTechnology).b("setTimeout", Integer.valueOf(this.f208335g));
            lVar.invoke(new y(f0.f319900a));
        } catch (Exception e17) {
            Throwable thB = w.b(wVar, e17);
            m2.s("MicroMsg.AppBrand.NFCReadWriteManager", "setTimeout failed since " + thB, null);
            StringBuilder sb7 = new StringBuilder("system internal error: ");
            sb7.append(thB != null ? thB.getMessage() : null);
            lVar.invoke(new x(13017, sb7.toString()));
        }
    }
}
