package kw3;

import android.content.Context;
import com.tencent.mm.plugin.mediabasic.data.MediaResultInfo;
import com.tencent.mm.plugin.mediabasic.data.MediaSingleInfo;
import com.tencent.mm.plugin.sns.cover.edit.SnsCoverImageEditPluginLayout;
import com.tencent.mm.plugin.sns.statistics.l0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import di5.p;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import lw3.j;
import lw3.m;
import oh5.f0;
import rg0.j1;
import vh5.l;

/* loaded from: classes4.dex */
public final class c extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public Object f294393d;

    /* renamed from: e, reason: collision with root package name */
    public Object f294394e;

    /* renamed from: f, reason: collision with root package name */
    public int f294395f;

    /* renamed from: g, reason: collision with root package name */
    public int f294396g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ SnsCoverImageEditPluginLayout f294397h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(SnsCoverImageEditPluginLayout snsCoverImageEditPluginLayout, Continuation continuation) {
        super(2, continuation);
        this.f294397h = snsCoverImageEditPluginLayout;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.cover.edit.SnsCoverImageEditPluginLayout$statusChange$1");
        c cVar = new c(this.f294397h, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.cover.edit.SnsCoverImageEditPluginLayout$statusChange$1");
        return cVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.cover.edit.SnsCoverImageEditPluginLayout$statusChange$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.cover.edit.SnsCoverImageEditPluginLayout$statusChange$1");
        Object objInvokeSuspend = ((c) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.cover.edit.SnsCoverImageEditPluginLayout$statusChange$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.cover.edit.SnsCoverImageEditPluginLayout$statusChange$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objG;
        gi3.e eVar;
        Context context;
        int i16;
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.cover.edit.SnsCoverImageEditPluginLayout$statusChange$1");
        uh5.a aVar = uh5.a.f373049d;
        int i17 = this.f294396g;
        if (i17 == 0) {
            ResultKt.throwOnFailure(obj);
            int iR = j1.u().d().r(y2.USERINFO_SNS_COVER_UPLOAD_SOURCE_INT_SYNC, 0);
            SnsCoverImageEditPluginLayout snsCoverImageEditPluginLayout = this.f294397h;
            if (iR == 1) {
                m2.j("MicroMsg.SnsCoverImageEditPluginLayout", "debug info,post source image", null);
                ArrayList arrayList = new ArrayList();
                l53.a aVar2 = l53.a.f296027e;
                int i18 = SnsCoverImageEditPluginLayout.f154183n;
                SnsMethodCalculate.markStartTimeMs("access$getPath$p", "com.tencent.mm.plugin.sns.cover.edit.SnsCoverImageEditPluginLayout");
                String str = snsCoverImageEditPluginLayout.f154185m;
                SnsMethodCalculate.markEndTimeMs("access$getPath$p", "com.tencent.mm.plugin.sns.cover.edit.SnsCoverImageEditPluginLayout");
                o.d(str);
                arrayList.add(new MediaSingleInfo(aVar2, str, null, 4, null));
                gi3.e.f247261c.b(snsCoverImageEditPluginLayout.getContext(), -1, new MediaResultInfo(arrayList.size() > 0, arrayList, null));
                f0 f0Var = f0.f319900a;
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.cover.edit.SnsCoverImageEditPluginLayout$statusChange$1");
                return f0Var;
            }
            gi3.e eVar2 = gi3.e.f247261c;
            Context context2 = snsCoverImageEditPluginLayout.getContext();
            SnsMethodCalculate.markStartTimeMs("access$getPreviewPlugin$p", "com.tencent.mm.plugin.sns.cover.edit.SnsCoverImageEditPluginLayout");
            m mVar = snsCoverImageEditPluginLayout.f154184i;
            SnsMethodCalculate.markEndTimeMs("access$getPreviewPlugin$p", "com.tencent.mm.plugin.sns.cover.edit.SnsCoverImageEditPluginLayout");
            this.f294393d = eVar2;
            this.f294394e = context2;
            this.f294395f = -1;
            this.f294396g = 1;
            mVar.getClass();
            SnsMethodCalculate.markStartTimeMs("exportCoverImage", "com.tencent.mm.plugin.sns.cover.edit.plugin.SnsCoverEffectImagePlugin");
            objG = kotlinx.coroutines.l.g(p1.f293216c, new j(mVar, null), this);
            SnsMethodCalculate.markEndTimeMs("exportCoverImage", "com.tencent.mm.plugin.sns.cover.edit.plugin.SnsCoverEffectImagePlugin");
            if (objG == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.cover.edit.SnsCoverImageEditPluginLayout$statusChange$1");
                return aVar;
            }
            eVar = eVar2;
            context = context2;
            i16 = -1;
        } else {
            if (i17 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.cover.edit.SnsCoverImageEditPluginLayout$statusChange$1");
                throw illegalStateException;
            }
            i16 = this.f294395f;
            context = (Context) this.f294394e;
            eVar = (gi3.e) this.f294393d;
            ResultKt.throwOnFailure(obj);
            objG = obj;
        }
        eVar.b(context, i16, (MediaResultInfo) objG);
        l0 l0Var = l0.f155111l0;
        l0Var.D().f57596e = 1;
        l0Var.C().f57591e = 1;
        f0 f0Var2 = f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.cover.edit.SnsCoverImageEditPluginLayout$statusChange$1");
        return f0Var2;
    }
}
