package p14;

import bv4.n0;
import bv4.w;
import c24.l;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import iw1.d0;
import iw1.e0;
import j24.u1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.o;
import ph5.b0;
import rg0.j1;
import v14.v;
import v14.z;
import wq4.m26;

@cv4.b
/* loaded from: classes4.dex */
public final class e extends w implements q14.f {

    /* renamed from: d */
    public final String f323697d = "oneday/";

    /* renamed from: e */
    public final String f323698e = "oneday/temp/";

    public String aa() {
        return j1.u().e() + this.f323697d;
    }

    public m26 da() {
        v vVar = v14.w.f377876t;
        e24.f fVarX0 = vVar.g().x0(vVar.e());
        if (fVarX0.field_userInfo == null) {
            return new m26();
        }
        try {
            com.tencent.mm.protobuf.f from = new m26().parseFrom(fVarX0.field_userInfo);
            o.e(from, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.StoryUserInfo");
            return (m26) from;
        } catch (Exception unused) {
            m2.e("MicroMsg.StoryExtInfo", "error get storyUserInfo!", null);
            return new m26();
        }
    }

    public void fa(String str, boolean z16) {
        z14.f fVarC;
        if (str == null) {
            return;
        }
        int iSa = z16 ? ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_story_preload_with_enter_sns, 1) : ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_story_preload_with_change_sns, 0);
        StringBuilder sb6 = new StringBuilder("preloadForSnsUser: ");
        sb6.append(iSa);
        sb6.append(" isEnter: ");
        sb6.append(z16);
        sb6.append(" username ");
        sb6.append(str);
        sb6.append(' ');
        boolean z17 = x8.f182599a;
        sb6.append(new c4());
        m2.j("MicroMsg.PluginStory", sb6.toString(), null);
        if (iSa != 1 || (fVarC = l.f19189d.c(str, false)) == null) {
            return;
        }
        u1.b(u1.f276415a, b0.c(fVarC.f441069e), 0, 2, null);
    }

    public void ga(List userList, long j16) {
        o.g(userList, "userList");
        long j17 = d24.d.f207630d.f58003j;
        ArrayList arrayList = new ArrayList();
        synchronized (userList) {
            Iterator it = userList.iterator();
            while (it.hasNext()) {
                arrayList.add((String) it.next());
            }
        }
        ah0.v.K("reportWaitPlayList", true, new z(j17, j16, arrayList));
    }
}
