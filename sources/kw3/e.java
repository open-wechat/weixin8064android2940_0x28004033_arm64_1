package kw3;

import android.content.Context;
import cj3.f;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mediabasic.data.MediaResultInfo;
import com.tencent.mm.plugin.sns.cover.edit.SnsCoverVideoEditPluginLayout;
import com.tencent.mm.plugin.sns.statistics.l0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.x0;
import lw3.r;
import lw3.t;
import oh5.f0;
import vh5.l;

/* loaded from: classes4.dex */
public final class e extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public Object f294399d;

    /* renamed from: e, reason: collision with root package name */
    public int f294400e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ SnsCoverVideoEditPluginLayout f294401f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(SnsCoverVideoEditPluginLayout snsCoverVideoEditPluginLayout, Continuation continuation) {
        super(2, continuation);
        this.f294401f = snsCoverVideoEditPluginLayout;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.cover.edit.SnsCoverVideoEditPluginLayout$statusChange$2");
        e eVar = new e(this.f294401f, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.cover.edit.SnsCoverVideoEditPluginLayout$statusChange$2");
        return eVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.cover.edit.SnsCoverVideoEditPluginLayout$statusChange$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.cover.edit.SnsCoverVideoEditPluginLayout$statusChange$2");
        Object objInvokeSuspend = ((e) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.cover.edit.SnsCoverVideoEditPluginLayout$statusChange$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.cover.edit.SnsCoverVideoEditPluginLayout$statusChange$2");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        f fVar;
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.cover.edit.SnsCoverVideoEditPluginLayout$statusChange$2");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f294400e;
        SnsCoverVideoEditPluginLayout snsCoverVideoEditPluginLayout = this.f294401f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            int i17 = SnsCoverVideoEditPluginLayout.f154186o;
            SnsMethodCalculate.markStartTimeMs("access$getPreviewPlugin$p", "com.tencent.mm.plugin.sns.cover.edit.SnsCoverVideoEditPluginLayout");
            r rVar = snsCoverVideoEditPluginLayout.f154188m;
            SnsMethodCalculate.markEndTimeMs("access$getPreviewPlugin$p", "com.tencent.mm.plugin.sns.cover.edit.SnsCoverVideoEditPluginLayout");
            rVar.onPause();
            f fVar2 = new f();
            Context context = snsCoverVideoEditPluginLayout.getContext();
            o.f(context, "getContext(...)");
            fVar2.b(context, false, R.string.i1q, d.f294398d);
            SnsMethodCalculate.markStartTimeMs("access$getExportPlugin$p", "com.tencent.mm.plugin.sns.cover.edit.SnsCoverVideoEditPluginLayout");
            t tVar = snsCoverVideoEditPluginLayout.f154189n;
            SnsMethodCalculate.markEndTimeMs("access$getExportPlugin$p", "com.tencent.mm.plugin.sns.cover.edit.SnsCoverVideoEditPluginLayout");
            this.f294399d = fVar2;
            this.f294400e = 1;
            Object objZ = tVar.z(this);
            if (objZ == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.cover.edit.SnsCoverVideoEditPluginLayout$statusChange$2");
                return aVar;
            }
            fVar = fVar2;
            obj = objZ;
        } else {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.cover.edit.SnsCoverVideoEditPluginLayout$statusChange$2");
                throw illegalStateException;
            }
            fVar = (f) this.f294399d;
            ResultKt.throwOnFailure(obj);
        }
        MediaResultInfo mediaResultInfo = (MediaResultInfo) obj;
        m2.j("MicroMsg.SnsCoverVideoEditPluginLayout", "Export Result:" + mediaResultInfo, null);
        fVar.a();
        gi3.e.f247261c.b(snsCoverVideoEditPluginLayout.getContext(), -1, mediaResultInfo);
        l0 l0Var = l0.f155111l0;
        l0Var.D().f57596e = 2;
        l0Var.C().f57591e = 2;
        f0 f0Var = f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.cover.edit.SnsCoverVideoEditPluginLayout$statusChange$2");
        return f0Var;
    }
}
