package lh4;

import java.util.List;
import oh5.f0;

/* loaded from: classes6.dex */
public final class s extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f298229d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f298230e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f298231f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ List f298232g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.l f298233h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(y yVar, String str, String str2, List list, di5.l lVar) {
        super(1);
        this.f298229d = yVar;
        this.f298230e = str;
        this.f298231f = str2;
        this.f298232g = list;
        this.f298233h = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.mm.plugin.appbrand.jsruntime.r cxt = (com.tencent.mm.plugin.appbrand.jsruntime.r) obj;
        kotlin.jvm.internal.o.g(cxt, "cxt");
        this.f298229d.O0(this.f298230e, this.f298231f, this.f298232g, this.f298233h);
        return f0.f319900a;
    }
}
