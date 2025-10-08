package hs0;

import di5.p;
import java.util.List;
import kotlin.jvm.internal.q;
import oh5.f0;
import v1.t;

/* loaded from: classes12.dex */
public final class k extends q implements p {

    /* renamed from: d */
    public final /* synthetic */ List f264675d;

    /* renamed from: e */
    public final /* synthetic */ t f264676e;

    /* renamed from: f */
    public final /* synthetic */ int f264677f;

    /* renamed from: g */
    public final /* synthetic */ int f264678g;

    /* renamed from: h */
    public final /* synthetic */ int f264679h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(List list, t tVar, int i16, int i17, int i18) {
        super(2);
        this.f264675d = list;
        this.f264676e = tVar;
        this.f264677f = i16;
        this.f264678g = i17;
        this.f264679h = i18;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        m.a(this.f264675d, this.f264676e, this.f264677f, (j1.o) obj, this.f264678g | 1, this.f264679h);
        return f0.f319900a;
    }
}
