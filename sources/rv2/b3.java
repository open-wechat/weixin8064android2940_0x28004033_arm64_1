package rv2;

import com.tencent.mm.vfs.w6;
import java.util.HashMap;

/* loaded from: classes9.dex */
public class b3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f349766d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d3 f349767e;

    public b3(d3 d3Var, String str) {
        this.f349767e = d3Var;
        this.f349766d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16;
        int i17;
        HashMap map = new HashMap();
        u uVarG0 = ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).aa().G0(this.f349766d);
        d3 d3Var = this.f349767e;
        if (uVarG0 != null) {
            map.put("type", Integer.valueOf(d3.a(d3Var, uVarG0.field_mediaType)));
            if (d3.a(d3Var, uVarG0.field_mediaType) == 2) {
                map.put("videoid", w6.q(uVarG0.field_filePath));
            }
        }
        x xVarO0 = ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).da().O0(d3Var.f349788a);
        if (xVarO0 != null) {
            map.put("pushid", xVarO0.field_taskId);
            i16 = xVarO0.field_publishSource;
            i17 = xVarO0.field_sourceSceneId;
        } else {
            i16 = 0;
            i17 = 0;
        }
        com.tencent.mm.game.report.l.c(com.tencent.mm.sdk.platformtools.a3.f181960a, 87, 8764, 0, 20, i17, vd0.a.a(i16, map));
    }
}
