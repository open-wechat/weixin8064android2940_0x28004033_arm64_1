package lm2;

import kotlin.jvm.internal.o;
import om2.r;
import pm2.u;
import pm2.w;

/* loaded from: classes2.dex */
public abstract class i {
    public static final String a(g gVar) {
        o.g(gVar, "<this>");
        return "stageName:" + (gVar instanceof pm2.n ? "FinderPostPrepareStage" : gVar instanceof pm2.f ? "FinderMediaProcessStage" : gVar instanceof u ? "FinderUploadStage" : gVar instanceof pm2.k ? "FinderPostCgiStage" : gVar instanceof pm2.m ? "FinderPostConfirmStage" : gVar instanceof nm2.b ? "PostFileClearStage" : gVar instanceof pm2.o ? "FinderSuccessStage" : gVar instanceof pm2.a ? "FinderFailedStage" : gVar instanceof w ? "FinderWaitStage" : gVar instanceof om2.m ? "FinderDraftPrepareStage" : gVar instanceof om2.h ? "FinderDraftMediaProcessStage" : gVar instanceof r ? "FinderDraftUploadStage" : gVar instanceof om2.l ? "FinderDraftPostCgiStage" : gVar instanceof om2.b ? "DraftSuccessStage" : gVar instanceof om2.a ? "DraftFailedStage" : gVar instanceof om2.c ? "DraftWaitStage" : gVar instanceof sm2.g ? "MvPostPrepareStage" : gVar instanceof sm2.c ? "MvMediaProcessStage" : gVar instanceof sm2.m ? "MvUploadStage" : gVar instanceof sm2.f ? "MvPostCgiStage" : gVar.getClass().getSimpleName()) + ", taskId:" + gVar.b() + ", taskType:" + gVar.a();
    }
}
