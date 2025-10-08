package t65;

import com.tencent.mm.sdk.platformtools.m2;
import tw4.e8;

/* loaded from: classes3.dex */
public final class k implements e8 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f361864a;

    public k(l lVar) {
        this.f361864a = lVar;
    }

    @Override // tw4.e8
    public void a() {
        m2.j("MicroMsg.ImageGalleryPageUIC", "SingClickOver", null);
        l lVar = this.f361864a;
        if (lVar.f361874n) {
            lVar.getActivity().finish();
        }
    }

    @Override // tw4.e8
    public void b() {
    }
}
