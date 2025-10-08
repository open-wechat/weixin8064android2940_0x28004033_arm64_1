package u04;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pointers.PInt;
import java.util.LinkedList;
import java.util.List;
import kotlin.coroutines.Continuation;
import wq4.i24;

/* loaded from: classes4.dex */
public final class z extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f368886d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f368887e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f368888f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ nn5.i f368889g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f368890h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ List f368891i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ i24 f368892m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ LinkedList f368893n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f368894o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ boolean f368895p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ List f368896q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ PInt f368897r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ String f368898s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ int f368899t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ int f368900u;

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ f1 f368901v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(c0 c0Var, int i16, int i17, nn5.i iVar, String str, List list, i24 i24Var, LinkedList linkedList, int i18, boolean z16, List list2, PInt pInt, String str2, int i19, int i26, f1 f1Var, Continuation continuation) {
        super(2, continuation);
        this.f368886d = c0Var;
        this.f368887e = i16;
        this.f368888f = i17;
        this.f368889g = iVar;
        this.f368890h = str;
        this.f368891i = list;
        this.f368892m = i24Var;
        this.f368893n = linkedList;
        this.f368894o = i18;
        this.f368895p = z16;
        this.f368896q = list2;
        this.f368897r = pInt;
        this.f368898s = str2;
        this.f368899t = i19;
        this.f368900u = i26;
        this.f368901v = f1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicCommitPc$commit$1$2");
        z zVar = new z(this.f368886d, this.f368887e, this.f368888f, this.f368889g, this.f368890h, this.f368891i, this.f368892m, this.f368893n, this.f368894o, this.f368895p, this.f368896q, this.f368897r, this.f368898s, this.f368899t, this.f368900u, this.f368901v, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicCommitPc$commit$1$2");
        return zVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Throwable {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicCommitPc$commit$1$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicCommitPc$commit$1$2");
        z zVar = (z) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        zVar.invokeSuspend(f0Var);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicCommitPc$commit$1$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicCommitPc$commit$1$2");
        return f0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:136:0x06bd  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01e5  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r36) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1940
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: u04.z.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
