package pb3;

import com.tencent.mm.plugin.mvvmlist.MvvmList;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class l0 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f326447d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f326448e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MvvmList f326449f;

    /* renamed from: g, reason: collision with root package name */
    public int f326450g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(MvvmList mvvmList, Continuation continuation) {
        super(continuation);
        this.f326449f = mvvmList;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f326448e = obj;
        this.f326450g |= Integer.MIN_VALUE;
        return MvvmList.B(this.f326449f, null, this);
    }
}
