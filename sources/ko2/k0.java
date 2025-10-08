package ko2;

import com.tencent.mm.plugin.finder.view.notice.NoticeStatusView;
import kotlin.coroutines.Continuation;

/* loaded from: classes14.dex */
public final class k0 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f292661d;

    /* renamed from: e, reason: collision with root package name */
    public Object f292662e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f292663f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ NoticeStatusView f292664g;

    /* renamed from: h, reason: collision with root package name */
    public int f292665h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(NoticeStatusView noticeStatusView, Continuation continuation) {
        super(continuation);
        this.f292664g = noticeStatusView;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f292663f = obj;
        this.f292665h |= Integer.MIN_VALUE;
        int i16 = NoticeStatusView.f124694w;
        return this.f292664g.e(null, null, this);
    }
}
