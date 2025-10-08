package androidx.activity;

import java.util.HashMap;

/* loaded from: classes12.dex */
public class c implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f4881d;

    /* renamed from: e */
    public final /* synthetic */ e0.a f4882e;

    /* renamed from: f */
    public final /* synthetic */ e f4883f;

    public c(e eVar, int i16, e0.a aVar) {
        this.f4883f = eVar;
        this.f4881d = i16;
        this.f4882e = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        androidx.activity.result.b bVar;
        Object obj = this.f4882e.f217640a;
        e eVar = this.f4883f;
        String str = (String) ((HashMap) eVar.f4915b).get(Integer.valueOf(this.f4881d));
        if (str == null) {
            return;
        }
        androidx.activity.result.f fVar = (androidx.activity.result.f) ((HashMap) eVar.f4919f).get(str);
        if (fVar == null || (bVar = fVar.f4910a) == null) {
            eVar.f4921h.remove(str);
            ((HashMap) eVar.f4920g).put(str, obj);
        } else if (eVar.f4918e.remove(str)) {
            bVar.a(obj);
        }
    }
}
