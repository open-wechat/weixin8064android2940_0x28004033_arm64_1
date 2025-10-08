package mn0;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class d implements rj.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f305938a;

    public d(h hVar) {
        this.f305938a = hVar;
    }

    @Override // rj.h
    public void a(Object obj, Object obj2, Object obj3) {
        String str = (String) obj;
        if (obj2 == null || obj3 == null || obj2 != obj3) {
            on0.a aVar = on0.a.f321069c;
            h hVar = this.f305938a;
            if (hVar.f321077e != null && obj2 != null && obj3 == null) {
                m2.j("MicroMsg.BitmapResource", "let me see see", null);
                hVar.f321077e.a(str, obj2, obj3);
            }
            on0.c cVar = hVar.f321075c;
            if (cVar != null) {
                on0.i iVar = (on0.i) cVar;
            }
        }
    }
}
