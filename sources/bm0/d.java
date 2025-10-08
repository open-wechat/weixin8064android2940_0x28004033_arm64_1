package bm0;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f16976a = new HashMap();

    public final e a(String str, f fVar) {
        m2.j("MicroMsg.Camera.Preload", b() + " getPreload key:" + str + " status:" + fVar, null);
        boolean zIsEmpty = TextUtils.isEmpty(str);
        HashMap map = this.f16976a;
        if (!zIsEmpty) {
            return (e) map.get(str);
        }
        if (fVar != null) {
            Iterator it = map.entrySet().iterator();
            while (it.hasNext()) {
                e eVar = (e) ((Map.Entry) it.next()).getValue();
                if (eVar.f16978b == fVar) {
                    m2.j("MicroMsg.Camera.Preload", b() + "finder select status", null);
                    return eVar;
                }
            }
        } else {
            Iterator it5 = map.entrySet().iterator();
            if (it5.hasNext()) {
                return (e) ((Map.Entry) it5.next()).getValue();
            }
        }
        return null;
    }

    public abstract String b();

    public final void c(String key) {
        o.g(key, "key");
        HashMap map = this.f16976a;
        e eVar = (e) map.remove(key);
        StringBuilder sb6 = new StringBuilder();
        sb6.append(b());
        sb6.append(" remove size:");
        sb6.append(map.size());
        sb6.append(" key:");
        sb6.append(key);
        sb6.append(" status:");
        sb6.append(eVar != null ? eVar.f16978b : null);
        m2.o("MicroMsg.Camera.Preload", sb6.toString(), new Object[0]);
    }
}
