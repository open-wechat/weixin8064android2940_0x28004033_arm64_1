package fy3;

import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.sns.model.s5;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.SnsObject;
import java.util.HashSet;
import r53.i3;
import rg0.j1;

/* loaded from: classes4.dex */
public class b0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsInfo f234090d;

    public b0(SnsInfo snsInfo) {
        this.f234090d = snsInfo;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.adapter.SnsTimeLineVendingAdapter$4");
        SnsInfo snsInfo = this.f234090d;
        if (snsInfo != null) {
            long j16 = snsInfo.field_snsId;
            if (!z.a().containsKey(Long.valueOf(j16))) {
                f0 f0Var = new f0();
                if (snsInfo.getTimeLine() != null && snsInfo.getTimeLine().ContentObj != null && snsInfo.isPhoto() && snsInfo.getTimeLine().ContentObj.f408750h != null && snsInfo.getTimeLine().ContentObj.f408750h.size() > 0) {
                    f0Var.f234131a = snsInfo.getTimeLine().ContentObj.f408750h.size();
                    f0Var.f234132b = new HashSet();
                    f0Var.f234133c = new HashSet();
                    f0Var.f234134d = new HashSet();
                    f0Var.f234135e = new HashSet();
                    f0Var.f234138h = snsInfo.getTimeLine().Id;
                    f0Var.f234143m = snsInfo.getTimeLine().showFlag;
                    try {
                        SnsObject snsObjectE = s5.e(snsInfo);
                        f0Var.f234141k = snsObjectE.LikeCount;
                        f0Var.f234142l = snsObjectE.CommentCount;
                    } catch (Exception unused) {
                        f0Var.f234141k = 0;
                        f0Var.f234142l = 0;
                    }
                    try {
                        j1.i();
                        f0Var.f234140j = ((u1) ((i3) j1.s(i3.class))).Ka().V8(snsInfo.getUserName());
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        j1.i();
                        f0Var.f234139i = (jCurrentTimeMillis - ((u1) ((i3) j1.s(i3.class))).Ka().A5(snsInfo.getUserName())) / 1000;
                    } catch (Exception unused2) {
                        f0Var.f234140j = 0;
                        f0Var.f234139i = 0L;
                    }
                    z.a().put(Long.valueOf(j16), f0Var);
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.adapter.SnsTimeLineVendingAdapter$4");
    }
}
