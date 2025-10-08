package rv2;

import com.tencent.mm.plugin.game.commlib.view.CycleProgressView;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.vfs.w6;

/* loaded from: classes10.dex */
public class m3 implements i4 {

    /* renamed from: f */
    public static final String f349898f = com.tencent.mm.plugin.game.commlib.util.m.b(com.tencent.mm.plugin.game.commlib.util.l.ONE_WEEK) + "video/";

    /* renamed from: a */
    public final MMActivity f349899a;

    /* renamed from: b */
    public String f349900b;

    /* renamed from: c */
    public String f349901c;

    /* renamed from: d */
    public CycleProgressView f349902d;

    /* renamed from: e */
    public l3 f349903e;

    public m3(MMActivity mMActivity) {
        this.f349899a = mMActivity;
    }

    public final void a() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameVideoDownloadPerform", "cancel video download!", null);
        MMActivity mMActivity = this.f349899a;
        mMActivity.setResult(0);
        mMActivity.finish();
    }

    public final void b(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        dm.n nVar = new dm.n();
        nVar.f214947d = "task_GameVideoDownloadUI";
        nVar.field_mediaId = this.f349900b;
        nVar.D1 = str;
        nVar.f214980y1 = 0;
        nVar.W = 3;
        nVar.Z = 4;
        w6.v(w6.s(this.f349901c));
        nVar.field_fullpath = this.f349901c;
        nVar.T1 = new k3(this, jCurrentTimeMillis, str);
        l3 l3Var = new l3(this, nVar);
        this.f349903e = l3Var;
        com.tencent.mm.sdk.platformtools.x3.i(l3Var, 500L);
    }
}
