package nk0;

import android.view.ViewGroup;
import android.view.ViewParent;
import com.tencent.mm.magicbrush.plugin.scl.view.MagicSclViewContainer;
import oh5.f0;

/* loaded from: classes3.dex */
public final class s extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ x f312482d;

    /* renamed from: e */
    public final /* synthetic */ boolean f312483e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(x xVar, boolean z16) {
        super(0);
        this.f312482d = xVar;
        this.f312483e = z16;
    }

    @Override // di5.a
    public Object invoke() {
        MagicSclViewContainer magicSclViewContainer = this.f312482d.f312505l;
        ViewParent parent = magicSclViewContainer != null ? magicSclViewContainer.getParent() : null;
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.setClipChildren(this.f312483e);
        }
        return f0.f319900a;
    }
}
