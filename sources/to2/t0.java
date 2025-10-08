package to2;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;

/* loaded from: classes.dex */
public final class t0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f366380d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(long j16) {
        super(1);
        this.f366380d = j16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        return Boolean.valueOf(((BaseFinderFeed) obj).getItemId() == this.f366380d);
    }
}
