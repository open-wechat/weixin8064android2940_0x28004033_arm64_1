package mg;

import di5.l;
import fg.a0;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes8.dex */
public final class b extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f304849d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f304850e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f304851f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(String str, String str2, int i16) {
        super(1);
        this.f304849d = str;
        this.f304850e = str2;
        this.f304851f = i16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        a0 it = (a0) obj;
        o.g(it, "it");
        it.a(this.f304849d, this.f304850e, this.f304851f);
        return f0.f319900a;
    }
}
