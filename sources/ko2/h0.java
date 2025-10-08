package ko2;

import com.tencent.mm.plugin.finder.view.notice.NoticeStatusView;
import kotlin.coroutines.Continuation;

/* loaded from: classes14.dex */
public final class h0 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f292634d;

    /* renamed from: e, reason: collision with root package name */
    public Object f292635e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f292636f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ NoticeStatusView f292637g;

    /* renamed from: h, reason: collision with root package name */
    public int f292638h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(NoticeStatusView noticeStatusView, Continuation continuation) {
        super(continuation);
        this.f292637g = noticeStatusView;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f292636f = obj;
        this.f292638h |= Integer.MIN_VALUE;
        int i16 = NoticeStatusView.f124694w;
        return this.f292637g.b(null, this);
    }
}
