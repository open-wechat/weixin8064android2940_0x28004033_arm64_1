package bg2;

import android.os.SystemClock;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.nearby.live.NearbyLiveFeedLoader;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.LinkedList;
import java.util.List;
import s65.q3;

/* loaded from: classes2.dex */
public final class p extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NearbyLiveFeedLoader f15581d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f15582e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f15583f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ LinkedList f15584g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ IResponse f15585h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f15586i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f15587m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f15588n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f15589o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ q3 f15590p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(NearbyLiveFeedLoader nearbyLiveFeedLoader, kotlin.jvm.internal.h0 h0Var, long j16, LinkedList linkedList, IResponse iResponse, kotlin.jvm.internal.f0 f0Var, kotlin.jvm.internal.f0 f0Var2, kotlin.jvm.internal.f0 f0Var3, kotlin.jvm.internal.f0 f0Var4, q3 q3Var) {
        super(0);
        this.f15581d = nearbyLiveFeedLoader;
        this.f15582e = h0Var;
        this.f15583f = j16;
        this.f15584g = linkedList;
        this.f15585h = iResponse;
        this.f15586i = f0Var;
        this.f15587m = f0Var2;
        this.f15588n = f0Var3;
        this.f15589o = f0Var4;
        this.f15590p = q3Var;
    }

    @Override // di5.a
    public Object invoke() {
        NearbyLiveFeedLoader nearbyLiveFeedLoader = this.f15581d;
        nearbyLiveFeedLoader.getDataList().clear();
        AbstractCollection dataList = nearbyLiveFeedLoader.getDataList();
        kotlin.jvm.internal.h0 h0Var = this.f15582e;
        dataList.addAll((Collection) h0Var.f292782d);
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f15583f;
        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        String strO = j42.i0.o((List) h0Var.f292782d);
        String strO2 = j42.i0.o(this.f15584g);
        long jElapsedRealtime3 = SystemClock.elapsedRealtime() - jElapsedRealtime2;
        String b16 = nearbyLiveFeedLoader.getB();
        StringBuilder sb6 = new StringBuilder("mergeRefresh() mergeTime:");
        sb6.append(jElapsedRealtime);
        sb6.append(" collectInfoTime:");
        sb6.append(jElapsedRealtime3);
        sb6.append(" hasMore:");
        sb6.append(this.f15585h.getHasMore());
        sb6.append(" removeIndex:");
        kotlin.jvm.internal.f0 f0Var = this.f15586i;
        sb6.append(f0Var.f292775d);
        sb6.append("  removeSize:");
        kotlin.jvm.internal.f0 f0Var2 = this.f15587m;
        sb6.append(f0Var2.f292775d);
        sb6.append(" insertIndex:");
        kotlin.jvm.internal.f0 f0Var3 = this.f15588n;
        sb6.append(f0Var3.f292775d);
        sb6.append("  insertSize:");
        kotlin.jvm.internal.f0 f0Var4 = this.f15589o;
        sb6.append(f0Var4.f292775d);
        sb6.append(" newList:");
        sb6.append(strO);
        sb6.append(" oldList:");
        sb6.append(strO2);
        m2.j(b16, sb6.toString(), null);
        if (f0Var.f292775d >= 0 && f0Var2.f292775d > 0) {
            nearbyLiveFeedLoader.getDispatcher().e(f0Var.f292775d, f0Var2.f292775d);
        }
        if (f0Var3.f292775d >= 0 && f0Var4.f292775d > 0) {
            nearbyLiveFeedLoader.getDispatcher().d(f0Var3.f292775d, f0Var4.f292775d);
        }
        int i16 = f0Var4.f292775d;
        q3 q3Var = this.f15590p;
        q3Var.f352595h = i16;
        nearbyLiveFeedLoader.getDispatcher().g(q3Var);
        return oh5.f0.f319900a;
    }
}
