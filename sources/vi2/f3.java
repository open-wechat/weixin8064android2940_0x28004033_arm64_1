package vi2;

import android.app.Activity;
import com.tencent.mm.plugin.finder.post.PostMainUIC;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import gf5.nd0;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.a72;
import wq4.uu0;

/* loaded from: classes2.dex */
public final class f3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f382238d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ PostMainUIC f382239e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderItem f382240f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f382241g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f382242h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ uu0 f382243i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f382244m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ String f382245n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ uu0 f382246o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ int f382247p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f3(PostMainUIC postMainUIC, FinderItem finderItem, String str, String str2, uu0 uu0Var, int i16, String str3, uu0 uu0Var2, int i17, Continuation continuation) {
        super(2, continuation);
        this.f382239e = postMainUIC;
        this.f382240f = finderItem;
        this.f382241g = str;
        this.f382242h = str2;
        this.f382243i = uu0Var;
        this.f382244m = i16;
        this.f382245n = str3;
        this.f382246o = uu0Var2;
        this.f382247p = i17;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f3(this.f382239e, this.f382240f, this.f382241g, this.f382242h, this.f382243i, this.f382244m, this.f382245n, this.f382246o, this.f382247p, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objA;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f382238d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            PostMainUIC postMainUIC = this.f382239e;
            q52.v vVar = (q52.v) postMainUIC.S.getValue();
            Activity context = postMainUIC.getContext();
            FinderItem finderItem = this.f382240f;
            String strG3 = postMainUIC.f4().G3();
            String strN3 = postMainUIC.f4().N3();
            String str = this.f382241g;
            String str2 = this.f382242h;
            uu0 uu0Var = this.f382243i;
            LinkedList list = uu0Var != null ? uu0Var.getList(0) : null;
            int i17 = this.f382244m;
            String str3 = this.f382245n;
            uu0 uu0Var2 = this.f382246o;
            LinkedList list2 = uu0Var2 != null ? uu0Var2.getList(0) : null;
            int i18 = this.f382247p;
            b32.j1 j1Var = postMainUIC.h4().f382335d;
            if (j1Var == null) {
                kotlin.jvm.internal.o.o("locationWidget");
                throw null;
            }
            a72 a72Var = ((um2.b) j1Var).f374331g;
            this.f382238d = 1;
            objA = vVar.a(context, finderItem, nd0.emMMFinderModFeedScene_DescAndCoverUrl, strG3, strN3, str, str2, list, i17, str3, list2, i18, a72Var, this);
            if (objA == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objA = obj;
        }
        PostMainUIC postMainUIC2 = this.f382239e;
        d05.e.launchUI$default(postMainUIC2, null, null, new e3(postMainUIC2, (oh5.l) objA, null), 3, null);
        return oh5.f0.f319900a;
    }
}
