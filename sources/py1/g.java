package py1;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Objects;
import wk5.n0;

/* loaded from: classes11.dex */
public final class g implements ie0.b {

    /* renamed from: a, reason: collision with root package name */
    public long f331823a = -1;

    /* renamed from: b, reason: collision with root package name */
    public String f331824b = "";

    @Override // ie0.b
    public void a(String str, String str2, String str3, String str4, String str5, Object obj, Object obj2) {
        String resName = this.f331824b;
        long jNanoTime = this.f331823a != -1 ? System.nanoTime() - this.f331823a : -1L;
        this.f331823a = -1L;
        this.f331824b = "";
        if (jNanoTime != -1) {
            if (resName == null || n0.K(resName)) {
                return;
            }
            m2.g();
            o oVar = o.f331843a;
            kotlin.jvm.internal.o.g(resName, "resName");
            o.f331845c.add(new j(resName, jNanoTime, 4, -1));
        }
    }

    @Override // ie0.b
    public void b(String str, String str2, String str3, String str4, String str5, Object obj, Object[] objArr) {
        if (m2.g() <= 1) {
            Objects.toString(obj);
            i.f331828a.a(objArr, "args");
        }
        if (!kotlin.jvm.internal.o.b(str4, "open") || objArr == null) {
            return;
        }
        if (!(objArr.length == 0)) {
            Object obj2 = objArr[0];
            String str6 = obj2 instanceof String ? (String) obj2 : null;
            if (str6 == null) {
                return;
            }
            this.f331823a = System.nanoTime();
            this.f331824b = str6;
        }
    }
}
