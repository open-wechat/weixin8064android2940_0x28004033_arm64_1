package sh1;

import java.lang.ref.WeakReference;
import java.util.List;

/* loaded from: classes.dex */
public final class d1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.r3 f356194d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WeakReference f356195e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f356196f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(com.tencent.mm.ui.widget.dialog.r3 r3Var, WeakReference weakReference, List list) {
        super(0);
        this.f356194d = r3Var;
        this.f356195e = weakReference;
        this.f356196f = list;
    }

    @Override // di5.a
    public Object invoke() {
        this.f356194d.dismiss();
        di5.l lVar = (di5.l) this.f356195e.get();
        if (lVar != null) {
            lVar.invoke(this.f356196f);
        }
        return oh5.f0.f319900a;
    }
}
