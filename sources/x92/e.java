package x92;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.q;
import oh5.f0;
import qb2.u8;
import zd2.d4;

/* loaded from: classes3.dex */
public final class e extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f421585d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f421586e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(h hVar, int i16) {
        super(0);
        this.f421585d = hVar;
        this.f421586e = i16;
    }

    @Override // di5.a
    public Object invoke() {
        h hVar = this.f421585d;
        String str = hVar.f421591m;
        StringBuilder sb6 = new StringBuilder("set mic setting success micSettingFlag:");
        int i16 = this.f421586e;
        sb6.append(i16);
        m2.j(str, sb6.toString(), null);
        n92.c cVar = hVar.f421589h;
        long j16 = i16;
        if (((d4) cVar.m().a(d4.class)).T.f405535d != j16) {
            ((d4) cVar.m().a(d4.class)).T.f405535d = j16;
            u8.f334992a.e(cVar.m());
        }
        return f0.f319900a;
    }
}
