package k10;

import kotlin.jvm.internal.q;

/* loaded from: classes3.dex */
public final class a extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ g f285543d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(g gVar) {
        super(0);
        this.f285543d = gVar;
    }

    @Override // di5.a
    public Object invoke() {
        return Boolean.valueOf(this.f285543d.getIntent().getBooleanExtra("ForwardParams_EnableContentClick", true));
    }
}
