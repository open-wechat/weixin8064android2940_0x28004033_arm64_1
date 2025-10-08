package gn2;

import android.view.MotionEvent;
import com.tencent.mm.plugin.finder.view.oq;

/* loaded from: classes2.dex */
public final class f implements oq {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f254677a;

    public f(m mVar) {
        this.f254677a = mVar;
    }

    @Override // com.tencent.mm.plugin.finder.view.oq
    public boolean a(MotionEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        m mVar = this.f254677a;
        return mVar.f254687c && mVar.f254685a.H() && event.getAction() == 0;
    }
}
