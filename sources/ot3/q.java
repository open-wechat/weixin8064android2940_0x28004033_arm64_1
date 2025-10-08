package ot3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.List;

/* loaded from: classes4.dex */
public class q implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ iu3.h f322351d;

    /* renamed from: e */
    public final /* synthetic */ int f322352e;

    /* renamed from: f */
    public final /* synthetic */ String f322353f;

    /* renamed from: g */
    public final /* synthetic */ List f322354g;

    public q(r rVar, iu3.h hVar, int i16, String str, List list) {
        this.f322351d = hVar;
        this.f322352e = i16;
        this.f322353f = str;
        this.f322354g = list;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.netscene.NetSceneAdDynamicUpdate$1");
        iu3.h hVar = this.f322351d;
        if (hVar != null) {
            hVar.a(this.f322352e, this.f322353f, this.f322354g);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.netscene.NetSceneAdDynamicUpdate$1");
    }
}
