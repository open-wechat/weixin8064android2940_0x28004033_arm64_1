package ue1;

import android.view.ViewManager;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes3.dex */
public final class f extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ m f372565d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(m mVar) {
        super(0);
        this.f372565d = mVar;
    }

    @Override // di5.a
    public Object invoke() {
        m mVar = this.f372565d;
        ViewManager viewManager = mVar.f372577b;
        if (viewManager != null) {
            viewManager.removeView(mVar.f372578c);
        }
        mVar.f372577b = null;
        mVar.f372580e = null;
        mVar.f372578c = null;
        return f0.f319900a;
    }
}
