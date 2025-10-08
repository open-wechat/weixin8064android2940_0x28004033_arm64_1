package y22;

import kotlin.jvm.internal.q;

/* loaded from: classes2.dex */
public final class d extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ f f428787d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(f fVar) {
        super(0);
        this.f428787d = fVar;
    }

    @Override // di5.a
    public Object invoke() {
        return Boolean.valueOf(this.f428787d.getIntent().getBooleanExtra("KEY_IS_HIGH_LIGHT_TOPIC", false));
    }
}
