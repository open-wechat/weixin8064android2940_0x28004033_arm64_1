package kb3;

import com.tencent.mm.plugin.mv.ui.widget.MvFrameListView;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.coroutines.Continuation;

/* loaded from: classes10.dex */
public final class a implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ cc4.a f288157d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MvFrameListView f288158e;

    public a(cc4.a aVar, MvFrameListView mvFrameListView) {
        this.f288157d = aVar;
        this.f288158e = mvFrameListView;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        m2.j("MicroMsg.MvFrameListView", this.f288157d + " receives " + ((Number) obj).longValue(), null);
        this.f288158e.postInvalidate();
        return oh5.f0.f319900a;
    }
}
