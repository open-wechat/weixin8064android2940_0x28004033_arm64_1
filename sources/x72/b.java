package x72;

import android.view.ViewGroup;
import oh5.f0;

/* loaded from: classes3.dex */
public final class b extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f421191d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(h hVar) {
        super(0);
        this.f421191d = hVar;
    }

    @Override // di5.a
    public Object invoke() {
        h hVar = this.f421191d;
        hVar.f421210q.d();
        ViewGroup viewGroup = hVar.f421207n;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        return f0.f319900a;
    }
}
