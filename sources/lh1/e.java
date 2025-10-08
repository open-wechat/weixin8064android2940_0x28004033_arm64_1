package lh1;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes7.dex */
public final class e extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ih1.d f298100d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f298101e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kh1.h f298102f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(ih1.d dVar, boolean z16, kh1.h hVar) {
        super(0);
        this.f298100d = dVar;
        this.f298101e = z16;
        this.f298102f = hVar;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("[addUDiskDevice] device=");
        ih1.d dVar = this.f298100d;
        sb6.append(dVar);
        sb6.append(", isSuccess=");
        boolean z16 = this.f298101e;
        sb6.append(z16);
        m2.j("DirectDiskDeviceDelegate", sb6.toString(), null);
        kh1.h hVar = this.f298102f;
        if (z16) {
            hVar.a(dVar.f270021a);
        } else {
            hVar.onFailed(-1);
        }
        return f0.f319900a;
    }
}
