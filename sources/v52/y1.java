package v52;

import android.content.Context;
import com.tencent.mm.plugin.finder.live.FinderLiveRelatedLoader;
import com.tencent.mm.plugin.finder.live.model.FinderLiveRelatedBaseLoader;
import wq4.a02;
import x52.nl;

/* loaded from: classes3.dex */
public final class y1 {

    /* renamed from: k, reason: collision with root package name */
    public static a02 f378744k;

    /* renamed from: a, reason: collision with root package name */
    public final Context f378746a;

    /* renamed from: b, reason: collision with root package name */
    public t1 f378747b;

    /* renamed from: c, reason: collision with root package name */
    public final com.tencent.mm.plugin.finder.feed.model.internal.z0 f378748c;

    /* renamed from: d, reason: collision with root package name */
    public int f378749d;

    /* renamed from: e, reason: collision with root package name */
    public int f378750e;

    /* renamed from: f, reason: collision with root package name */
    public FinderLiveRelatedBaseLoader f378751f;

    /* renamed from: g, reason: collision with root package name */
    public final FinderLiveRelatedLoader f378752g;

    /* renamed from: h, reason: collision with root package name */
    public static final int f378741h = ((Number) ((o32.g) ((oh5.n) nl.f420405a2).getValue()).p()).intValue();

    /* renamed from: i, reason: collision with root package name */
    public static long f378742i = -1;

    /* renamed from: j, reason: collision with root package name */
    public static long f378743j = -1;

    /* renamed from: l, reason: collision with root package name */
    public static Long f378745l = 0L;

    public y1(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f378746a = context;
        this.f378748c = new com.tencent.mm.plugin.finder.feed.model.internal.z0(0L, 1, null);
        this.f378749d = 2;
        FinderLiveRelatedLoader finderLiveRelatedLoader = new FinderLiveRelatedLoader();
        finderLiveRelatedLoader.f105640o = context;
        finderLiveRelatedLoader.f105845d = new v1(this);
        this.f378752g = finderLiveRelatedLoader;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:380:0x0a4a  */
    /* JADX WARN: Removed duplicated region for block: B:399:0x0ac2  */
    /* JADX WARN: Removed duplicated region for block: B:410:0x0b0e  */
    /* JADX WARN: Removed duplicated region for block: B:411:0x0b15  */
    /* JADX WARN: Type inference failed for: r6v9, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void a(v52.y1 r30, com.tencent.mm.plugin.finder.feed.model.internal.IResponse r31, boolean r32) {
        /*
            Method dump skipped, instructions count: 2917
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: v52.y1.a(v52.y1, com.tencent.mm.plugin.finder.feed.model.internal.IResponse, boolean):void");
    }

    public FinderLiveRelatedBaseLoader b() {
        FinderLiveRelatedBaseLoader finderLiveRelatedBaseLoader;
        if (this.f378750e != 0 || (finderLiveRelatedBaseLoader = this.f378751f) == null) {
            return this.f378752g;
        }
        kotlin.jvm.internal.o.d(finderLiveRelatedBaseLoader);
        return finderLiveRelatedBaseLoader;
    }

    public boolean c() {
        return b().f105850i;
    }
}
