package gc5;

import com.tencent.qbar.QbarNative$QBarPoint;
import java.util.LinkedList;

/* loaded from: classes13.dex */
public final class a {
    public a(kotlin.jvm.internal.i iVar) {
    }

    public final QbarNative$QBarPoint a(com.tencent.wechat.aff.iam_scan.x item) {
        kotlin.jvm.internal.o.g(item, "item");
        LinkedList points = item.f202931i;
        QbarNative$QBarPoint qbarNative$QBarPoint = new QbarNative$QBarPoint();
        int size = points.size();
        qbarNative$QBarPoint.point_cnt = size;
        if (size != 4) {
            if (size != 2) {
                return null;
            }
            kotlin.jvm.internal.o.f(points, "points");
            com.tencent.wechat.aff.iam_scan.l lVar = (com.tencent.wechat.aff.iam_scan.l) ph5.n0.Y(points, 0);
            qbarNative$QBarPoint.f201847x0 = lVar != null ? lVar.f202877d : 0.0f;
            kotlin.jvm.internal.o.f(points, "points");
            com.tencent.wechat.aff.iam_scan.l lVar2 = (com.tencent.wechat.aff.iam_scan.l) ph5.n0.Y(points, 0);
            qbarNative$QBarPoint.f201851y0 = lVar2 != null ? lVar2.f202878e : 0.0f;
            kotlin.jvm.internal.o.f(points, "points");
            com.tencent.wechat.aff.iam_scan.l lVar3 = (com.tencent.wechat.aff.iam_scan.l) ph5.n0.Y(points, 1);
            qbarNative$QBarPoint.f201848x1 = lVar3 != null ? lVar3.f202877d : 0.0f;
            kotlin.jvm.internal.o.f(points, "points");
            com.tencent.wechat.aff.iam_scan.l lVar4 = (com.tencent.wechat.aff.iam_scan.l) ph5.n0.Y(points, 1);
            qbarNative$QBarPoint.f201852y1 = lVar4 != null ? lVar4.f202878e : 0.0f;
            return qbarNative$QBarPoint;
        }
        kotlin.jvm.internal.o.f(points, "points");
        com.tencent.wechat.aff.iam_scan.l lVar5 = (com.tencent.wechat.aff.iam_scan.l) ph5.n0.Y(points, 0);
        qbarNative$QBarPoint.f201847x0 = lVar5 != null ? lVar5.f202877d : 0.0f;
        kotlin.jvm.internal.o.f(points, "points");
        com.tencent.wechat.aff.iam_scan.l lVar6 = (com.tencent.wechat.aff.iam_scan.l) ph5.n0.Y(points, 0);
        qbarNative$QBarPoint.f201851y0 = lVar6 != null ? lVar6.f202878e : 0.0f;
        kotlin.jvm.internal.o.f(points, "points");
        com.tencent.wechat.aff.iam_scan.l lVar7 = (com.tencent.wechat.aff.iam_scan.l) ph5.n0.Y(points, 1);
        qbarNative$QBarPoint.f201848x1 = lVar7 != null ? lVar7.f202877d : 0.0f;
        kotlin.jvm.internal.o.f(points, "points");
        com.tencent.wechat.aff.iam_scan.l lVar8 = (com.tencent.wechat.aff.iam_scan.l) ph5.n0.Y(points, 1);
        qbarNative$QBarPoint.f201852y1 = lVar8 != null ? lVar8.f202878e : 0.0f;
        kotlin.jvm.internal.o.f(points, "points");
        com.tencent.wechat.aff.iam_scan.l lVar9 = (com.tencent.wechat.aff.iam_scan.l) ph5.n0.Y(points, 2);
        qbarNative$QBarPoint.f201849x2 = lVar9 != null ? lVar9.f202877d : 0.0f;
        kotlin.jvm.internal.o.f(points, "points");
        com.tencent.wechat.aff.iam_scan.l lVar10 = (com.tencent.wechat.aff.iam_scan.l) ph5.n0.Y(points, 2);
        qbarNative$QBarPoint.f201853y2 = lVar10 != null ? lVar10.f202878e : 0.0f;
        kotlin.jvm.internal.o.f(points, "points");
        com.tencent.wechat.aff.iam_scan.l lVar11 = (com.tencent.wechat.aff.iam_scan.l) ph5.n0.Y(points, 3);
        qbarNative$QBarPoint.f201850x3 = lVar11 != null ? lVar11.f202877d : 0.0f;
        kotlin.jvm.internal.o.f(points, "points");
        com.tencent.wechat.aff.iam_scan.l lVar12 = (com.tencent.wechat.aff.iam_scan.l) ph5.n0.Y(points, 3);
        qbarNative$QBarPoint.f201854y3 = lVar12 != null ? lVar12.f202878e : 0.0f;
        return qbarNative$QBarPoint;
    }
}
