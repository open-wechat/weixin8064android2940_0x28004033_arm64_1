package kw1;

import com.tencent.mm.app.k2;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class b extends k2 {

    /* renamed from: d */
    public final /* synthetic */ f f294340d;

    public b(f fVar) {
        this.f294340d = fVar;
    }

    @Override // com.tencent.mm.app.l2
    public void onAppBackground(String str) {
        if (i.h()) {
            m2.e("EdgeComputingMgr", "[onAppBackground]", null);
            f fVar = this.f294340d;
            fVar.f294356o.removeMessages(1004);
            fVar.f294356o.sendEmptyMessageDelayed(1004, 1000L);
            fVar.f294356o.removeMessages(1001);
            fVar.f294356o.sendEmptyMessageDelayed(1001, 1000L);
        }
    }

    @Override // com.tencent.mm.app.l2
    public void onAppForeground(String str) {
        if (i.h()) {
            m2.e("EdgeComputingMgr", "[onAppForeground]", null);
            f fVar = this.f294340d;
            fVar.f294356o.removeMessages(1004);
            fVar.f294356o.removeMessages(1001);
        }
    }
}
