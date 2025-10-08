package sf2;

import com.tencent.mm.plugin.finder.viewmodel.component.kv;

/* loaded from: classes2.dex */
public final class k4 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kv f355442d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f355443e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k4(kv kvVar, int i16) {
        super(2);
        this.f355442d = kvVar;
        this.f355443e = i16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Boolean) obj).booleanValue();
        if (((Boolean) obj2).booleanValue()) {
            this.f355442d.C3("fastScroll", this.f355443e);
        }
        return oh5.f0.f319900a;
    }
}
