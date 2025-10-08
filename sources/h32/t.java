package h32;

import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.List;
import rg0.j1;
import wq4.al2;

/* loaded from: classes2.dex */
public final class t extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f258820d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ al2 f258821e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderObject f258822f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ List f258823g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ List f258824h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f258825i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f258826m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ long f258827n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ zk5.w f258828o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(int i16, al2 al2Var, FinderObject finderObject, List list, List list2, int i17, int i18, long j16, zk5.w wVar) {
        super(1);
        this.f258820d = i16;
        this.f258821e = al2Var;
        this.f258822f = finderObject;
        this.f258823g = list;
        this.f258824h = list2;
        this.f258825i = i17;
        this.f258826m = i18;
        this.f258827n = j16;
        this.f258828o = wVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        pj0.r task = (pj0.r) obj;
        kotlin.jvm.internal.o.g(task, "task");
        Object objM = j1.u().d().m(j42.y.c(this.f258820d), "");
        kotlin.jvm.internal.o.e(objM, "null cannot be cast to non-null type kotlin.String");
        new g32.b0(this.f258821e, this.f258822f, com.tencent.mm.protobuf.g.b(x8.h((String) objM)), this.f258823g, this.f258824h, this.f258820d, this.f258825i, this.f258826m, this.f258827n).j().H(new s(task, this.f258828o));
        return oh5.f0.f319900a;
    }
}
