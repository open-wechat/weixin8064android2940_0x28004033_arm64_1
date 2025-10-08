package nx0;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes7.dex */
public final class b1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f315007d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f315008e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ mx0.w f315009f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.a f315010g;

    public b1(String str, boolean z16, mx0.w wVar, di5.a aVar) {
        this.f315007d = str;
        this.f315008e = z16;
        this.f315009f = wVar;
        this.f315010g = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList;
        rj.j jVar = g1.f315039e;
        Integer num = (Integer) ((on0.f) jVar).i(this.f315007d);
        int iIntValue = num == null ? 0 : num.intValue();
        if (this.f315008e && iIntValue >= 3) {
            m2.e("MicroMsg.OpenIMKefuGetContactService", "checkAddTask getContact exceed limit: %s", this.f315007d);
            mx0.w wVar = this.f315009f;
            if (wVar != null) {
                wVar.a(null);
                return;
            }
            return;
        }
        ((rd5.t0) rd5.t0.f344539d).B(new a1(this.f315009f, this.f315007d));
        g1 g1Var = g1.f315038d;
        String str = this.f315007d;
        mx0.w wVar2 = this.f315009f;
        HashMap map = g1.f315041g;
        if (((ArrayList) map.get(str)) == null) {
            map.put(str, new ArrayList());
        }
        if (wVar2 != null && (arrayList = (ArrayList) map.get(str)) != null) {
            arrayList.add(wVar2);
        }
        if (g1.f315040f.contains(this.f315007d)) {
            return;
        }
        ((on0.f) jVar).j(this.f315007d, Integer.valueOf(iIntValue + 1));
        this.f315010g.invoke();
    }
}
