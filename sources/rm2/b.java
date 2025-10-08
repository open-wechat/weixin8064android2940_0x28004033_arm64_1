package rm2;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderFeedReportObject;
import hk2.c;
import kotlin.jvm.internal.o;
import lm2.d;
import lm2.g;
import lm2.j;
import lm2.n;
import pm2.f;
import pm2.k;
import pm2.u;
import sm2.m;

/* loaded from: classes2.dex */
public final class b implements j {
    @Override // lm2.j
    public void a(String taskId, g from, g to5) {
        FinderFeedReportObject finderFeedReportObject;
        FinderFeedReportObject finderFeedReportObject2;
        FinderFeedReportObject finderFeedReportObject3;
        FinderFeedReportObject finderFeedReportObject4;
        FinderFeedReportObject finderFeedReportObject5;
        FinderFeedReportObject finderFeedReportObject6;
        FinderFeedReportObject finderFeedReportObject7;
        FinderFeedReportObject finderFeedReportObject8;
        o.g(taskId, "taskId");
        o.g(from, "from");
        o.g(to5, "to");
        int cgiErrorCode = 0;
        boolean z16 = ((to5 instanceof d) || (to5 instanceof n)) ? false : true;
        boolean z17 = from instanceof f;
        hk2.b bVar = hk2.b.f262407a;
        if (z17) {
            hk2.d dVar = c.f262408a;
            hk2.d dVar2 = z16 ? c.f262420m : c.f262419l;
            FinderItem finderItem = ((f) from).f328838h;
            bVar.a(dVar2, finderItem, 0, (z16 || (finderFeedReportObject8 = finderItem.field_reportObject) == null) ? 0 : finderFeedReportObject8.getMpError());
        } else if (from instanceof sm2.c) {
            hk2.d dVar3 = c.f262408a;
            hk2.d dVar4 = z16 ? c.f262420m : c.f262419l;
            FinderItem finderItem2 = ((sm2.c) from).f357450h;
            bVar.a(dVar4, finderItem2, 0, (z16 || (finderFeedReportObject7 = finderItem2.field_reportObject) == null) ? 0 : finderFeedReportObject7.getMpError());
        } else if (from instanceof u) {
            hk2.d dVar5 = c.f262408a;
            hk2.d dVar6 = z16 ? c.f262423p : c.f262422o;
            FinderItem finderItem3 = ((u) from).f328866h;
            bVar.a(dVar6, finderItem3, 0, (z16 || (finderFeedReportObject6 = finderItem3.field_reportObject) == null) ? 0 : finderFeedReportObject6.getUploadLogicError());
        } else if (from instanceof m) {
            hk2.d dVar7 = c.f262408a;
            hk2.d dVar8 = z16 ? c.f262423p : c.f262422o;
            FinderItem finderItem4 = ((m) from).f357468h;
            bVar.a(dVar8, finderItem4, 0, (z16 || (finderFeedReportObject5 = finderItem4.field_reportObject) == null) ? 0 : finderFeedReportObject5.getUploadLogicError());
        } else if (from instanceof k) {
            hk2.d dVar9 = c.f262408a;
            hk2.d dVar10 = z16 ? c.f262426s : c.f262425r;
            FinderItem finderItem5 = ((k) from).f328849h;
            int cgiErrorType = (z16 || (finderFeedReportObject3 = finderItem5.field_reportObject) == null) ? 0 : finderFeedReportObject3.getCgiErrorType();
            if (!z16 && (finderFeedReportObject4 = finderItem5.field_reportObject) != null) {
                cgiErrorCode = finderFeedReportObject4.getCgiErrorCode();
            }
            bVar.a(dVar10, finderItem5, cgiErrorType, cgiErrorCode);
        } else if (from instanceof sm2.f) {
            hk2.d dVar11 = c.f262408a;
            hk2.d dVar12 = z16 ? c.f262426s : c.f262425r;
            FinderItem finderItem6 = ((sm2.f) from).f357455h;
            int cgiErrorType2 = (z16 || (finderFeedReportObject = finderItem6.field_reportObject) == null) ? 0 : finderFeedReportObject.getCgiErrorType();
            if (!z16 && (finderFeedReportObject2 = finderItem6.field_reportObject) != null) {
                cgiErrorCode = finderFeedReportObject2.getCgiErrorCode();
            }
            bVar.a(dVar12, finderItem6, cgiErrorType2, cgiErrorCode);
        }
        if (to5 instanceof f) {
            hk2.d dVar13 = c.f262408a;
            hk2.b.d(bVar, c.f262418k, ((f) to5).f328838h, 0, 0, 12, null);
            return;
        }
        if (to5 instanceof sm2.c) {
            hk2.d dVar14 = c.f262408a;
            hk2.b.d(bVar, c.f262418k, ((sm2.c) to5).f357450h, 0, 0, 12, null);
            return;
        }
        if (to5 instanceof u) {
            hk2.d dVar15 = c.f262408a;
            hk2.b.d(bVar, c.f262421n, ((u) to5).f328866h, 0, 0, 12, null);
            return;
        }
        if (to5 instanceof m) {
            hk2.d dVar16 = c.f262408a;
            hk2.b.d(bVar, c.f262421n, ((m) to5).f357468h, 0, 0, 12, null);
        } else if (to5 instanceof k) {
            hk2.d dVar17 = c.f262408a;
            hk2.b.d(bVar, c.f262424q, ((k) to5).f328849h, 0, 0, 12, null);
        } else if (to5 instanceof sm2.f) {
            hk2.d dVar18 = c.f262408a;
            hk2.b.d(bVar, c.f262424q, ((sm2.f) to5).f357455h, 0, 0, 12, null);
        }
    }

    @Override // lm2.j
    public void b(String taskId, g beginStage) {
        o.g(taskId, "taskId");
        o.g(beginStage, "beginStage");
        boolean z16 = beginStage instanceof pm2.n;
        hk2.b bVar = hk2.b.f262407a;
        if (z16) {
            hk2.d dVar = c.f262408a;
            hk2.b.d(bVar, c.f262416i, ((pm2.n) beginStage).f328859h, 0, 0, 12, null);
        } else if (beginStage instanceof sm2.g) {
            hk2.d dVar2 = c.f262408a;
            hk2.b.d(bVar, c.f262416i, ((sm2.g) beginStage).f357462h, 0, 0, 12, null);
        }
    }

    @Override // lm2.j
    public void c(String taskId, g endStage) {
        o.g(taskId, "taskId");
        o.g(endStage, "endStage");
    }
}
