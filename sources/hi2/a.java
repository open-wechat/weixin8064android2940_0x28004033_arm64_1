package hi2;

import java.util.ArrayList;
import java.util.List;
import s65.q3;

/* loaded from: classes2.dex */
public class a extends e1 {

    /* renamed from: d, reason: collision with root package name */
    public final boolean f261746d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.protobuf.g f261747e;

    /* renamed from: f, reason: collision with root package name */
    public int f261748f;

    /* renamed from: g, reason: collision with root package name */
    public int f261749g;

    /* renamed from: h, reason: collision with root package name */
    public String f261750h;

    /* renamed from: i, reason: collision with root package name */
    public int f261751i;

    /* renamed from: j, reason: collision with root package name */
    public q3 f261752j;

    /* JADX WARN: Illegal instructions before constructor call */
    public a(List feeds, boolean z16, com.tencent.mm.protobuf.g gVar, boolean z17, int i16, kotlin.jvm.internal.i iVar) {
        feeds = (i16 & 1) != 0 ? new ArrayList() : feeds;
        z16 = (i16 & 2) != 0 ? true : z16;
        gVar = (i16 & 4) != 0 ? null : gVar;
        z17 = (i16 & 8) != 0 ? false : z17;
        kotlin.jvm.internal.o.g(feeds, "feeds");
        super(feeds, z17);
        this.f261746d = z16;
        this.f261747e = gVar;
        this.f261750h = "";
    }

    @Override // hi2.e1
    public q3 a() {
        q3 q3Var = this.f261752j;
        kotlin.jvm.internal.o.d(q3Var);
        return q3Var;
    }

    @Override // hi2.e1
    public void b(List dataList) {
        kotlin.jvm.internal.o.g(dataList, "dataList");
        d dVar = (d) ((oh5.n) this.f261795c).getValue();
        List list = this.f261793a;
        dVar.a(dataList, list);
        boolean z16 = this.f261746d;
        q3 q3Var = new q3(!z16 ? 1 : 0);
        q3Var.f352593f = this.f261751i > 0;
        if (!z16) {
            q3Var.f352594g = list.isEmpty();
            q3Var.f352595h = list.size();
        }
        this.f261752j = q3Var;
    }
}
