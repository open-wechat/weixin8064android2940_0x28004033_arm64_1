package ko2;

import com.tencent.mm.plugin.finder.view.notice.NoticeStatusView;
import kotlin.coroutines.Continuation;

/* loaded from: classes14.dex */
public final class i0 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f292645d;

    /* renamed from: e, reason: collision with root package name */
    public Object f292646e;

    /* renamed from: f, reason: collision with root package name */
    public Object f292647f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f292648g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ NoticeStatusView f292649h;

    /* renamed from: i, reason: collision with root package name */
    public int f292650i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(NoticeStatusView noticeStatusView, Continuation continuation) {
        super(continuation);
        this.f292649h = noticeStatusView;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f292648g = obj;
        this.f292650i |= Integer.MIN_VALUE;
        int i16 = NoticeStatusView.f124694w;
        return this.f292649h.c(null, null, this);
    }
}
