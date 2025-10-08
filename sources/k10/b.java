package k10;

import kotlin.jvm.internal.q;

/* loaded from: classes3.dex */
public final class b extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ g f285544d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(g gVar) {
        super(0);
        this.f285544d = gVar;
    }

    @Override // di5.a
    public Object invoke() {
        Object objA = m45.d.a(this.f285544d.getIntent(), "ForwardParams_ContentClick");
        if (objA instanceof com.tencent.mm.ui.widget.dialog.f) {
            return (com.tencent.mm.ui.widget.dialog.f) objA;
        }
        return null;
    }
}
