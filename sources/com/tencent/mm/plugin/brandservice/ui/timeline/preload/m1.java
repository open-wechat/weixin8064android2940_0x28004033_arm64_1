package com.tencent.mm.plugin.brandservice.ui.timeline.preload;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.r4;
import gl.d4;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentLinkedDeque;
import wq4.ce;
import wq4.ti5;

/* loaded from: classes6.dex */
public final class m1 implements com.tencent.mm.modelbase.h3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f88999d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f89000e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f89001f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ArrayList f89002g;

    public m1(long j16, long j17, di5.l lVar, ArrayList arrayList) {
        this.f88999d = j16;
        this.f89000e = j17;
        this.f89001f = lVar;
        this.f89002g = arrayList;
    }

    @Override // com.tencent.mm.modelbase.h3
    public final int callback(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.protobuf.f fVar;
        p1 p1Var = p1.f89025a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PreloadLogic", "callback, errType = %d, errCode = %d, errMsg = %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        Bundle bundle = new Bundle();
        if (i16 == 0 && i17 == 0 && (fVar = oVar.f66621b.f66604a) != null && (fVar instanceof ce)) {
            kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.BatchGetAppMsgResp");
            ce ceVar = (ce) fVar;
            bundle.putBoolean(oa.b.SUCCESS, true);
            bundle.putByteArray("response", ceVar.toByteArray());
            LinkedList SceneControlList = ceVar.f396346e;
            kotlin.jvm.internal.o.f(SceneControlList, "SceneControlList");
            if (!SceneControlList.isEmpty()) {
                r4 r4VarG = v1.g();
                ti5 ti5Var = new ti5();
                ti5Var.f410790d = SceneControlList;
                r4VarG.D("_msg_scene_strip", ti5Var.toByteArray());
            }
        } else {
            bundle.putBoolean(oa.b.SUCCESS, false);
        }
        long j16 = this.f88999d;
        bundle.putLong("start", j16);
        long jCurrentTimeMillis = System.currentTimeMillis();
        bundle.putLong("end", jCurrentTimeMillis);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PreloadLogic", "terry performance runCGI #" + this.f89000e + ": " + j16 + ',' + jCurrentTimeMillis, null);
        this.f89001f.invoke(bundle);
        bundle.putBoolean("mount", true);
        ArrayList<String> arrayList = this.f89002g;
        if (arrayList != null) {
            for (String str2 : arrayList) {
                kotlin.jvm.internal.o.d(str2);
                String strD = d.d(str2);
                p1 p1Var2 = p1.f89025a;
                ConcurrentLinkedDeque<di5.l> concurrentLinkedDeque = (ConcurrentLinkedDeque) p1Var2.i().get(strD);
                p1Var2.i().remove(strD);
                if (concurrentLinkedDeque != null) {
                    for (di5.l lVar : concurrentLinkedDeque) {
                        bundle.putString(d4.COL_ID, strD);
                        lVar.invoke(bundle);
                    }
                }
            }
        }
        return 0;
    }
}
