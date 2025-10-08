package v14;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class b extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f377844d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar) {
        super(0);
        this.f377844d = cVar;
    }

    @Override // di5.a
    public Object invoke() {
        c cVar = this.f377844d;
        try {
            cVar.getClass();
            c.a(cVar, "pic/", 31457280, 100);
            c.a(cVar, "video/", 314572800, 100);
        } catch (Exception e16) {
            cVar.getClass();
            m2.n("MicroMsg.GalleryMgr", e16, "", new Object[0]);
        }
        return oh5.f0.f319900a;
    }
}
