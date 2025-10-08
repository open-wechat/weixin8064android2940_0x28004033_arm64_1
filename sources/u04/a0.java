package u04;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pointers.PInt;
import java.util.LinkedList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.f3;
import kotlinx.coroutines.p1;
import wq4.i24;

/* loaded from: classes4.dex */
public final class a0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f368789d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c0 f368790e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f368791f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f368792g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ nn5.i f368793h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f368794i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ List f368795m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ i24 f368796n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ LinkedList f368797o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ int f368798p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ boolean f368799q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ List f368800r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ PInt f368801s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ String f368802t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ int f368803u;

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ int f368804v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(c0 c0Var, int i16, int i17, nn5.i iVar, String str, List list, i24 i24Var, LinkedList linkedList, int i18, boolean z16, List list2, PInt pInt, String str2, int i19, int i26, Continuation continuation) {
        super(2, continuation);
        this.f368790e = c0Var;
        this.f368791f = i16;
        this.f368792g = i17;
        this.f368793h = iVar;
        this.f368794i = str;
        this.f368795m = list;
        this.f368796n = i24Var;
        this.f368797o = linkedList;
        this.f368798p = i18;
        this.f368799q = z16;
        this.f368800r = list2;
        this.f368801s = pInt;
        this.f368802t = str2;
        this.f368803u = i19;
        this.f368804v = i26;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicCommitPc$commit$1");
        a0 a0Var = new a0(this.f368790e, this.f368791f, this.f368792g, this.f368793h, this.f368794i, this.f368795m, this.f368796n, this.f368797o, this.f368798p, this.f368799q, this.f368800r, this.f368801s, this.f368802t, this.f368803u, this.f368804v, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicCommitPc$commit$1");
        return a0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicCommitPc$commit$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicCommitPc$commit$1");
        Object objInvokeSuspend = ((a0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicCommitPc$commit$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicCommitPc$commit$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objA;
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicCommitPc$commit$1");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f368789d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        boolean z16 = true;
        c0 c0Var = this.f368790e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            c0Var.f("commit start >> threadName: " + Thread.currentThread().getName());
            r0 r0VarL = c0Var.l();
            this.f368789d = 1;
            r0VarL.getClass();
            SnsMethodCalculate.markStartTimeMs("suspendCheckLivePhotoWork", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicLivePhotoWorkPc");
            th5.n nVar = new th5.n(uh5.f.b(this));
            SnsMethodCalculate.markStartTimeMs("checkLivePhotoWorkFinish", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicLivePhotoWorkPc");
            w04.e eVar = r0VarL.f368853n;
            if (eVar != null) {
                SnsMethodCalculate.markStartTimeMs("runningJobIsEmpty", "com.tencent.mm.plugin.sns.ui.widget.multi_image.livephoto.SnsPublishLivePhotoWorkMgr");
                boolean zIsEmpty = eVar.f388268b.isEmpty();
                SnsMethodCalculate.markEndTimeMs("runningJobIsEmpty", "com.tencent.mm.plugin.sns.ui.widget.multi_image.livephoto.SnsPublishLivePhotoWorkMgr");
                z16 = zIsEmpty;
            }
            r0VarL.f("checkLivePhotoWorkFinish >> isFinish: " + z16);
            SnsMethodCalculate.markEndTimeMs("checkLivePhotoWorkFinish", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicLivePhotoWorkPc");
            if (z16) {
                nVar.resumeWith(Result.m311constructorimpl(new f1(false, false)));
            } else {
                r0VarL.f368855p = nVar;
                r0VarL.j().q();
            }
            objA = nVar.a();
            SnsMethodCalculate.markEndTimeMs("suspendCheckLivePhotoWork", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicLivePhotoWorkPc");
            if (objA == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicCommitPc$commit$1");
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 == 2) {
                    ResultKt.throwOnFailure(obj);
                    SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicCommitPc$commit$1");
                    return f0Var;
                }
                if (i16 == 3) {
                    ResultKt.throwOnFailure(obj);
                    SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicCommitPc$commit$1");
                    return f0Var;
                }
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicCommitPc$commit$1");
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
            objA = obj;
        }
        f1 f1Var = (f1) objA;
        StringBuilder sb6 = new StringBuilder("get livePhoto job result finish >> threadName: ");
        sb6.append(Thread.currentThread().getName());
        sb6.append(" needToCancel: ");
        f1Var.getClass();
        SnsMethodCalculate.markStartTimeMs("isNeedToCancelPublish", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.SnsLivePhotoCheckWorkJobResult");
        SnsMethodCalculate.markEndTimeMs("isNeedToCancelPublish", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.SnsLivePhotoCheckWorkJobResult");
        sb6.append(f1Var.f368825a);
        sb6.append(" isShowLoading: ");
        SnsMethodCalculate.markStartTimeMs("isBlockPublishToShowLoading", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.SnsLivePhotoCheckWorkJobResult");
        SnsMethodCalculate.markEndTimeMs("isBlockPublishToShowLoading", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.SnsLivePhotoCheckWorkJobResult");
        sb6.append(f1Var.f368826b);
        c0Var.f(sb6.toString());
        SnsMethodCalculate.markStartTimeMs("isNeedToCancelPublish", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.SnsLivePhotoCheckWorkJobResult");
        SnsMethodCalculate.markEndTimeMs("isNeedToCancelPublish", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.SnsLivePhotoCheckWorkJobResult");
        if (!f1Var.f368825a) {
            kotlinx.coroutines.o0 o0Var = p1.f293214a;
            f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
            z zVar = new z(this.f368790e, this.f368791f, this.f368792g, this.f368793h, this.f368794i, this.f368795m, this.f368796n, this.f368797o, this.f368798p, this.f368799q, this.f368800r, this.f368801s, this.f368802t, this.f368803u, this.f368804v, f1Var, null);
            this.f368789d = 3;
            if (kotlinx.coroutines.l.g(f3Var, zVar, this) == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicCommitPc$commit$1");
                return aVar;
            }
            SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicCommitPc$commit$1");
            return f0Var;
        }
        c0Var.g("when commit live photo job is find error >> cancel commit");
        kotlinx.coroutines.o0 o0Var2 = p1.f293214a;
        f3 f3Var2 = kotlinx.coroutines.internal.b0.f293133a;
        y yVar = new y(c0Var, null);
        this.f368789d = 2;
        if (kotlinx.coroutines.l.g(f3Var2, yVar, this) == aVar) {
            SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicCommitPc$commit$1");
            return aVar;
        }
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicCommitPc$commit$1");
        return f0Var;
    }
}
