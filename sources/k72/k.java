package k72;

import com.tencent.mm.plugin.finder.live.widget.h7;
import com.tencent.mm.sdk.platformtools.m2;
import md2.k4;
import wq4.f12;
import zd2.v0;

/* loaded from: classes3.dex */
public final class k extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f286808d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f286809e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f286810f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ f12 f286811g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(int i16, m mVar, String str, f12 f12Var) {
        super(0);
        this.f286808d = i16;
        this.f286809e = mVar;
        this.f286810f = str;
        this.f286811g = f12Var;
    }

    @Override // di5.a
    public Object invoke() {
        m mVar = this.f286809e;
        int i16 = this.f286808d;
        if (i16 == -1001) {
            k4.f304092a.e3(mVar.B3(), "(DEBUG)\u641c\u7d22\u5931\u8d25" + i16);
        }
        String str = mVar.f286824p;
        String str2 = this.f286810f;
        if (kotlin.jvm.internal.o.b(str2, str)) {
            m2.j("FinderLiveAnchorSearchMusicController", "Search for:" + str2 + " result accepted and shown", null);
            h7 h7Var = mVar.f286821m;
            if (h7Var != null) {
                h7Var.V(false);
            }
            ((v0) mVar.business(v0.class)).N3().n(str2, this.f286811g);
            mVar.P3();
        } else {
            m2.j("FinderLiveAnchorSearchMusicController", "Search for:" + str2 + " has outdated. Drop search result and wait for " + mVar.f286824p + "'s result back", null);
        }
        return oh5.f0.f319900a;
    }
}
