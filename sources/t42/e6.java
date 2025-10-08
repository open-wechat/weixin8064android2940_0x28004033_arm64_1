package t42;

import android.content.Context;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;

/* loaded from: classes2.dex */
public final class e6 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final c75.s0 f360878d;

    /* renamed from: e, reason: collision with root package name */
    public final BaseFinderFeed f360879e;

    /* renamed from: f, reason: collision with root package name */
    public final String f360880f;

    /* renamed from: g, reason: collision with root package name */
    public final long f360881g;

    /* renamed from: h, reason: collision with root package name */
    public y42.y0 f360882h;

    /* renamed from: i, reason: collision with root package name */
    public final Context f360883i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ a7 f360884m;

    public e6(a7 a7Var, c75.s0 holder, BaseFinderFeed feed, String source, long j16, y42.y0 y0Var, int i16, kotlin.jvm.internal.i iVar) {
        j16 = (i16 & 8) != 0 ? 0L : j16;
        y0Var = (i16 & 16) != 0 ? null : y0Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(source, "source");
        this.f360884m = a7Var;
        this.f360878d = holder;
        this.f360879e = feed;
        this.f360880f = source;
        this.f360881g = j16;
        this.f360882h = y0Var;
        this.f360883i = holder.itemView.getContext();
    }

    public final void a(String str, String str2, String str3) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.BaseAdFeedJumperUIC", "[" + str + "] feedId=" + str2 + ' ' + str3, null);
    }

    public boolean equals(Object obj) {
        if (obj instanceof e6) {
            return kotlin.jvm.internal.o.b(this.f360878d.itemView, ((e6) obj).f360878d.itemView);
        }
        return false;
    }

    public int hashCode() {
        return this.f360878d.itemView.hashCode();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:281:0x081f  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x0886  */
    /* JADX WARN: Removed duplicated region for block: B:403:0x0bf3  */
    /* JADX WARN: Removed duplicated region for block: B:406:0x0bf9  */
    /* JADX WARN: Removed duplicated region for block: B:421:0x0c2b  */
    /* JADX WARN: Removed duplicated region for block: B:429:0x0c5b  */
    /* JADX WARN: Type inference failed for: r1v42 */
    /* JADX WARN: Type inference failed for: r1v43 */
    /* JADX WARN: Type inference failed for: r1v63, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v68, types: [java.lang.Object] */
    @Override // androidx.lifecycle.k0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onChanged(java.lang.Object r56) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 3363
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: t42.e6.onChanged(java.lang.Object):void");
    }

    public String toString() {
        return e6.class.getSimpleName() + '#' + ah0.v.t(this.f360879e.getItemId());
    }
}
