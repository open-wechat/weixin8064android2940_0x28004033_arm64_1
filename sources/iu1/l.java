package iu1;

import android.content.res.Resources;

/* loaded from: classes12.dex */
public final class l extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f272491d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f272492e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(di5.a aVar, int i16) {
        super(2);
        this.f272491d = aVar;
        this.f272492e = i16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        ((Number) obj2).intValue();
        int i16 = this.f272492e | 1;
        i0.b(this.f272491d, (j1.o) obj, i16);
        return oh5.f0.f319900a;
    }
}
