package defpackage;

import di5.a;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.q;

/* loaded from: classes6.dex */
public final class n extends q implements a {

    /* renamed from: d */
    public final /* synthetic */ p f307869d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(p pVar) {
        super(0);
        this.f307869d = pVar;
    }

    @Override // di5.a
    public Object invoke() {
        return new l(new WeakReference(this.f307869d));
    }
}
