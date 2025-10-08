package gl0;

import java.util.Map;

/* loaded from: classes10.dex */
public final class o2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f254155d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f254156e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Map f254157f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o2(String str, String str2, Map map) {
        super(1);
        this.f254155d = str;
        this.f254156e = str2;
        this.f254157f = map;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        u0 reportStage = (u0) obj;
        kotlin.jvm.internal.o.g(reportStage, "$this$reportStage");
        reportStage.f254230a = ph5.c0.i("no", this.f254155d, this.f254156e);
        Map map = this.f254157f;
        kotlin.jvm.internal.o.g(map, "<set-?>");
        reportStage.f254232c = map;
        return oh5.f0.f319900a;
    }
}
