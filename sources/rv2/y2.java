package rv2;

import com.tencent.mm.vfs.w6;
import java.util.HashMap;
import java.util.HashSet;

/* loaded from: classes9.dex */
public class y2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f350024d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f350025e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f350026f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f350027g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f350028h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f350029i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ z2 f350030m;

    public y2(z2 z2Var, String str, long j16, boolean z16, String str2, String str3, int i16) {
        this.f350030m = z2Var;
        this.f350024d = str;
        this.f350025e = j16;
        this.f350026f = z16;
        this.f350027g = str2;
        this.f350028h = str3;
        this.f350029i = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16;
        int i17;
        u uVarG0 = ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).aa().G0(this.f350024d);
        HashMap map = new HashMap();
        if (uVarG0 != null) {
            map.put("type", Integer.valueOf(d3.a(this.f350030m.f350040a, uVarG0.field_mediaType)));
            if (d3.a(this.f350030m.f350040a, uVarG0.field_mediaType) == 2) {
                map.put("videoid", w6.q(uVarG0.field_filePath));
            }
        }
        map.put("costtime", Long.valueOf(this.f350025e));
        map.put("origtime", Integer.valueOf(uVarG0.field_duration));
        map.put("origsize", Long.valueOf(uVarG0.field_size));
        x xVarO0 = ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).da().O0(this.f350030m.f350040a.f349788a);
        if (xVarO0 != null) {
            map.put("pushid", xVarO0.field_taskId);
            i16 = xVarO0.field_publishSource;
            i17 = xVarO0.field_sourceSceneId;
        } else {
            i16 = 0;
            i17 = 0;
        }
        if (this.f350026f) {
            ((HashSet) this.f350030m.f350040a.f349794g).remove(this.f350024d);
            w wVarAa = ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).aa();
            String str = this.f350024d;
            String str2 = this.f350027g;
            String str3 = this.f350028h;
            wVarAa.getClass();
            String str4 = String.format("update %s set %s=\"%s\", %s=\"%s\", %s=%d where %s=\"%s\"", "GameHaowanMedia", "mediaUrl", str2, "thumbPicUrl", str3, "uploadState", 2, gl.d4.COL_LOCALID, str);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Haowan.GameHaowanPublishStorage", "updateMediaUrl, sql: " + str4, null);
            wVarAa.execSQL("GameHaowanMedia", str4);
            com.tencent.mm.game.report.l.c(com.tencent.mm.sdk.platformtools.a3.f181960a, 87, 8764, 0, 48, i17, vd0.a.a(i16, map));
        } else if (this.f350029i != -21006) {
            ((HashSet) this.f350030m.f350040a.f349794g).add(this.f350024d);
            map.put("failid", Integer.valueOf(this.f350029i));
            com.tencent.mm.game.report.l.c(com.tencent.mm.sdk.platformtools.a3.f181960a, 87, 8764, 0, 56, i17, vd0.a.a(i16, map));
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Haowan.GameUploadMediaEngine", "upload list size : %d, hasPushAllUpload: %b", Integer.valueOf(((HashSet) this.f350030m.f350040a.f349793f).size()), Boolean.valueOf(this.f350030m.f350040a.f349796i));
        if (((HashSet) this.f350030m.f350040a.f349793f).isEmpty()) {
            d3 d3Var = this.f350030m.f350040a;
            if (d3Var.f349796i) {
                if (!((HashSet) d3Var.f349794g).isEmpty()) {
                    ((rd5.t0) rd5.t0.f344539d).j(this.f350030m.f350040a.f349799l, 60000L);
                } else {
                    c3 c3Var = this.f350030m.f350040a.f349791d;
                    if (c3Var != null) {
                        ((y) c3Var).a(true);
                    }
                }
            }
        }
    }
}
