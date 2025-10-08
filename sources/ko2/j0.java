package ko2;

import com.tencent.mm.plugin.finder.view.notice.NoticeStatusView;
import kotlin.coroutines.Continuation;

/* loaded from: classes14.dex */
public final class j0 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f292654d;

    /* renamed from: e, reason: collision with root package name */
    public Object f292655e;

    /* renamed from: f, reason: collision with root package name */
    public Object f292656f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f292657g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ NoticeStatusView f292658h;

    /* renamed from: i, reason: collision with root package name */
    public int f292659i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(NoticeStatusView noticeStatusView, Continuation continuation) {
        super(continuation);
        this.f292658h = noticeStatusView;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f292657g = obj;
        this.f292659i |= Integer.MIN_VALUE;
        int i16 = NoticeStatusView.f124694w;
        return this.f292658h.d(null, null, this);
    }
}
