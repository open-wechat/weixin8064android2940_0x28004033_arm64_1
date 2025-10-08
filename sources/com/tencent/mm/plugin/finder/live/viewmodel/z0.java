package com.tencent.mm.plugin.finder.live.viewmodel;

import android.graphics.Point;
import com.tencent.mm.protocal.protobuf.FinderMedia;

/* loaded from: classes3.dex */
public final class z0 implements pj0.p {

    /* renamed from: a */
    public final /* synthetic */ a1 f111082a;

    public z0(a1 a1Var) {
        this.f111082a = a1Var;
    }

    @Override // pj0.p
    public void a(pj0.d task, pj0.u status) throws Throwable {
        Point point;
        String str;
        kotlin.jvm.internal.o.g(task, "task");
        kotlin.jvm.internal.o.g(status, "status");
        im2.l0 l0Var = (im2.l0) task;
        if (status != pj0.u.f327774f || com.tencent.mm.sdk.platformtools.x8.K0(l0Var.f271001h)) {
            return;
        }
        FinderMedia finderMedia = new FinderMedia();
        finderMedia.setUrl(l0Var.f271001h);
        finderMedia.setMediaType(9);
        finderMedia.setThumbUrl(l0Var.f271002i);
        finderMedia.setVideoDuration(0);
        a1 a1Var = this.f111082a;
        if (com.tencent.mm.sdk.platformtools.x8.K0(a1Var.F3().f112037i)) {
            a1Var.F3();
            point = new Point(300, 400);
        } else {
            w00.e eVar = (w00.e) bv4.n0.c(w00.e.class);
            String filePath = a1Var.F3().f112037i;
            ((rj2.p) eVar).getClass();
            kotlin.jvm.internal.o.g(filePath, "filePath");
            point = im2.e0.f270956a.h(filePath);
        }
        finderMedia.setWidth(point.x);
        finderMedia.setHeight(point.y);
        dm.g gVar = l0Var.f271003m;
        if (gVar == null || (str = gVar.field_filemd5) == null) {
            str = "";
        }
        finderMedia.setMd5sum(str);
        finderMedia.setCoverUrl(l0Var.f271001h);
        a1Var.E3(finderMedia);
    }
}
