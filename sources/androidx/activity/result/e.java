package androidx.activity.result;

import java.util.HashMap;
import s3.m;

/* loaded from: classes12.dex */
public class e extends c {

    /* renamed from: a */
    public final /* synthetic */ String f4907a;

    /* renamed from: b */
    public final /* synthetic */ e0.b f4908b;

    /* renamed from: c */
    public final /* synthetic */ h f4909c;

    public e(h hVar, String str, e0.b bVar) {
        this.f4909c = hVar;
        this.f4907a = str;
        this.f4908b = bVar;
    }

    @Override // androidx.activity.result.c
    public void a(Object obj, m mVar) {
        h hVar = this.f4909c;
        HashMap map = (HashMap) hVar.f4916c;
        String str = this.f4907a;
        Integer num = (Integer) map.get(str);
        e0.b bVar = this.f4908b;
        if (num != null) {
            hVar.f4918e.add(str);
            hVar.b(num.intValue(), bVar, obj, mVar);
            return;
        }
        throw new IllegalStateException("Attempting to launch an unregistered ActivityResultLauncher with contract " + bVar + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().");
    }

    @Override // androidx.activity.result.c
    public void b() {
        this.f4909c.g(this.f4907a);
    }
}
