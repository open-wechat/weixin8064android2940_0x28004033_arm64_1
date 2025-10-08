package androidx.activity.result;

import java.util.HashMap;
import s3.m;

/* loaded from: classes12.dex */
public class d extends c {

    /* renamed from: a */
    public final /* synthetic */ String f4904a;

    /* renamed from: b */
    public final /* synthetic */ e0.b f4905b;

    /* renamed from: c */
    public final /* synthetic */ h f4906c;

    public d(h hVar, String str, e0.b bVar) {
        this.f4906c = hVar;
        this.f4904a = str;
        this.f4905b = bVar;
    }

    @Override // androidx.activity.result.c
    public void a(Object obj, m mVar) throws Exception {
        h hVar = this.f4906c;
        HashMap map = (HashMap) hVar.f4916c;
        String str = this.f4904a;
        Integer num = (Integer) map.get(str);
        e0.b bVar = this.f4905b;
        if (num != null) {
            hVar.f4918e.add(str);
            try {
                hVar.b(num.intValue(), bVar, obj, mVar);
                return;
            } catch (Exception e16) {
                hVar.f4918e.remove(str);
                throw e16;
            }
        }
        throw new IllegalStateException("Attempting to launch an unregistered ActivityResultLauncher with contract " + bVar + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().");
    }

    @Override // androidx.activity.result.c
    public void b() {
        this.f4906c.g(this.f4904a);
    }
}
