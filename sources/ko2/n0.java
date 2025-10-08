package ko2;

import com.tencent.mm.plugin.finder.view.notice.NoticeStatusView;
import kotlin.coroutines.Continuation;

/* loaded from: classes14.dex */
public final class n0 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f292675d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ NoticeStatusView f292676e;

    /* renamed from: f, reason: collision with root package name */
    public int f292677f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(NoticeStatusView noticeStatusView, Continuation continuation) {
        super(continuation);
        this.f292676e = noticeStatusView;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f292675d = obj;
        this.f292677f |= Integer.MIN_VALUE;
        int i16 = NoticeStatusView.f124694w;
        return this.f292676e.h(null, this);
    }
}
