package lp3;

import com.tencent.mm.autogen.events.UpdateSnsTagListEvent;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.setting.ui.setting.gp;
import com.tencent.mm.sdk.platformtools.m2;
import dl.d00;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes4.dex */
public class w0 implements de5.h, com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public final gp f299167d;

    /* renamed from: e, reason: collision with root package name */
    public final CountDownLatch f299168e;

    /* renamed from: f, reason: collision with root package name */
    public n1 f299169f;

    /* renamed from: g, reason: collision with root package name */
    public long f299170g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ x0 f299171h;

    public w0(x0 x0Var, gp gpVar, CountDownLatch countDownLatch) {
        this.f299171h = x0Var;
        this.f299167d = gpVar;
        this.f299168e = countDownLatch;
    }

    @Override // de5.h, de5.g
    public String getKey() {
        return "load_unfamiliar_contact";
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (i16 != 0 || i17 != 0) {
            m2.e("MicroMsg.UnfamiliarContactEngine", "[onSceneEnd] errType:%s errCode:%s errMsg:%s", Integer.valueOf(i16), Integer.valueOf(i17), str);
            this.f299168e.countDown();
        } else if (n1Var.getType() == 292) {
            this.f299169f = n1Var;
            ((rd5.t0) rd5.t0.f344539d).g(this);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        UpdateSnsTagListEvent updateSnsTagListEvent = new UpdateSnsTagListEvent();
        updateSnsTagListEvent.f52265g.f212456a = this.f299169f;
        updateSnsTagListEvent.e();
        d00 d00Var = updateSnsTagListEvent.f52266h;
        int i16 = d00Var.f212533a;
        List list = d00Var.f212534b;
        Object[] objArr = new Object[3];
        objArr[0] = Integer.valueOf(i16);
        objArr[1] = Boolean.valueOf(list == null);
        objArr[2] = Integer.valueOf(list != null ? ((LinkedList) list).size() : 0);
        m2.j("MicroMsg.UnfamiliarContactEngine", "[callback] state:%s,tagList is null?%s,tagList size:%s", objArr);
        x0 x0Var = this.f299171h;
        if (i16 == 1) {
            if (this.f299167d != null) {
                x0Var.f299178e.postUI(new u0(this));
            }
            x0Var.f299178e.postDelayed(new v0(this), 30000L);
        } else {
            if (list != null) {
                x0Var.f299183j.addAll(list);
            }
            m2.j("MicroMsg.UnfamiliarContactEngine", "[AsyncGetSnsTagInfo] %sms", Long.valueOf(System.currentTimeMillis() - this.f299170g));
            this.f299168e.countDown();
        }
    }
}
