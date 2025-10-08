package j43;

import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.masssend.ui.MassSendMsgUI;
import com.tencent.mm.sdk.platformtools.x3;
import wq4.e74;

/* loaded from: classes10.dex */
public class m1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f276727d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f276728e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MassSendMsgUI f276729f;

    public m1(MassSendMsgUI massSendMsgUI, String str, int i16) {
        this.f276729f = massSendMsgUI;
        this.f276727d = str;
        this.f276728e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        ((gb0.z0) ((hb0.m0) bv4.n0.c(hb0.m0.class))).getClass();
        VideoTransPara videoTransParaIa = mu0.r.Ka().Ia();
        e74 e74Var = new e74();
        e74Var.f397992e = true;
        j1 j1Var = new j1(this);
        String str = this.f276727d;
        if (v63.y.a(str, videoTransParaIa, e74Var, j1Var)) {
            v63.y.b(str, videoTransParaIa, e74Var, new k1(this));
        }
        x3.h(new l1(this));
    }
}
