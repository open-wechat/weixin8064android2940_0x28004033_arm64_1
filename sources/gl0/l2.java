package gl0;

import java.util.Map;

/* loaded from: classes10.dex */
public final class l2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f254132d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f254133e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f254134f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Map f254135g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l2(long j16, long j17, long j18, Map map) {
        super(1);
        this.f254132d = j16;
        this.f254133e = j17;
        this.f254134f = j18;
        this.f254135g = map;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        u0 reportStage = (u0) obj;
        kotlin.jvm.internal.o.g(reportStage, "$this$reportStage");
        reportStage.f254230a = ph5.c0.i(String.valueOf(this.f254132d), String.valueOf(this.f254133e), String.valueOf(this.f254134f));
        Map map = this.f254135g;
        kotlin.jvm.internal.o.g(map, "<set-?>");
        reportStage.f254232c = map;
        return oh5.f0.f319900a;
    }
}
