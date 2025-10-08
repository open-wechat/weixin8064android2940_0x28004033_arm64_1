package tg;

import com.tencent.matrix.battery.accumulate.persist.FlattParcelable;

/* loaded from: classes11.dex */
public final class a extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f364290d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FlattParcelable f364291e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(di5.l lVar, FlattParcelable flattParcelable) {
        super(0);
        this.f364290d = lVar;
        this.f364291e = flattParcelable;
    }

    @Override // di5.a
    public final Object invoke() {
        return this.f364290d.invoke(this.f364291e);
    }
}
