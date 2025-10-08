package n22;

import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.FinderPoiFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.pigeon.finder.FlutterError;
import kotlin.Result;
import kotlin.ResultKt;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.y0;

/* loaded from: classes2.dex */
public final class g0 implements BaseFinderFeedLoader.IFetchDoneListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.l f308280a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f308281b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ FinderPoiFeedLoader f308282c;

    public g0(di5.l lVar, String str, FinderPoiFeedLoader finderPoiFeedLoader) {
        this.f308280a = lVar;
        this.f308281b = str;
        this.f308282c = finderPoiFeedLoader;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader.IFetchDoneListener
    public void onFetchDone(IResponse response) {
        kotlin.jvm.internal.o.g(response, "response");
        int errCode = response.getErrCode();
        di5.l lVar = this.f308280a;
        if (errCode != 0) {
            Result.Companion companion = Result.INSTANCE;
            lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(new FlutterError("POIRequest" + this.f308281b + "Error", "errorCode:" + response.getErrCode(), null, 4, null)))));
        } else {
            Result.Companion companion2 = Result.INSTANCE;
            lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(Boolean.TRUE)));
        }
        kotlinx.coroutines.o0 o0Var = p1.f293214a;
        kotlinx.coroutines.l.d(y0.a(kotlinx.coroutines.internal.b0.f293133a), null, null, new f0(this.f308282c, this, null), 3, null);
    }
}
