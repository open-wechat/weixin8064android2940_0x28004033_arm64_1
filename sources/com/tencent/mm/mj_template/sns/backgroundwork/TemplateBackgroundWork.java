package com.tencent.mm.mj_template.sns.backgroundwork;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import com.tencent.mm.sdk.platformtools.m2;
import gl.ab;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.l;
import ts0.d;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001\bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007\u00a8\u0006\t"}, d2 = {"Lcom/tencent/mm/mj_template/sns/backgroundwork/TemplateBackgroundWork;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "workerParameters", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "ss0/d", "plugin-mj-template_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class TemplateBackgroundWork extends CoroutineWorker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateBackgroundWork(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        o.g(context, "context");
        o.g(workerParameters, "workerParameters");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x022b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final boolean i(com.tencent.mm.mj_template.sns.backgroundwork.TemplateBackgroundWork r29, int r30, int r31, java.lang.String r32, com.tencent.maas.export.MJExportManager r33) {
        /*
            Method dump skipped, instructions count: 680
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.mj_template.sns.backgroundwork.TemplateBackgroundWork.i(com.tencent.mm.mj_template.sns.backgroundwork.TemplateBackgroundWork, int, int, java.lang.String, com.tencent.maas.export.MJExportManager):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.work.CoroutineWorker
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object h(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof ss0.g
            if (r0 == 0) goto L13
            r0 = r6
            ss0.g r0 = (ss0.g) r0
            int r1 = r0.f358562f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f358562f = r1
            goto L18
        L13:
            ss0.g r0 = new ss0.g
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.f358560d
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f358562f
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            kotlin.ResultKt.throwOnFailure(r6)
            goto L43
        L27:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L2f:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlinx.coroutines.o0 r6 = kotlinx.coroutines.p1.f293216c
            ss0.i r2 = new ss0.i
            r4 = 0
            r2.<init>(r5, r4)
            r0.f358562f = r3
            java.lang.Object r6 = kotlinx.coroutines.l.g(r6, r2, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            java.lang.String r0 = "withContext(...)"
            kotlin.jvm.internal.o.f(r6, r0)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.mj_template.sns.backgroundwork.TemplateBackgroundWork.h(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final l j(String str) {
        if (str == null || str.length() == 0) {
            m2.e("MicroMsg.TemplateBackgroundWork", "before start work, workTagId is 0", null);
            return new l(Boolean.FALSE, null);
        }
        ab abVarD = d.f366763a.d(str);
        if (abVarD != null) {
            return new l(Boolean.TRUE, abVarD);
        }
        m2.e("MicroMsg.TemplateBackgroundWork", "no find work in db >> ".concat(str), null);
        return new l(Boolean.FALSE, null);
    }
}
