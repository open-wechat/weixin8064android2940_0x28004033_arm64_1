package rv2;

import com.tencent.mm.vfs.w6;
import java.util.Map;

/* loaded from: classes9.dex */
public class c0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Map f349769d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.modelbase.l f349770e;

    /* renamed from: f */
    public final /* synthetic */ String f349771f;

    /* renamed from: g */
    public final /* synthetic */ vt2.m1 f349772g;

    /* renamed from: h */
    public final /* synthetic */ int f349773h;

    /* renamed from: i */
    public final /* synthetic */ int f349774i;

    /* renamed from: m */
    public final /* synthetic */ d0 f349775m;

    public c0(d0 d0Var, Map map, com.tencent.mm.modelbase.l lVar, String str, vt2.m1 m1Var, int i16, int i17) {
        this.f349775m = d0Var;
        this.f349769d = map;
        this.f349770e = lVar;
        this.f349771f = str;
        this.f349772g = m1Var;
        this.f349773h = i16;
        this.f349774i = i17;
    }

    @Override // java.lang.Runnable
    public void run() {
        Map map = this.f349769d;
        if (map.containsKey("videoid")) {
            map.put("videoid", w6.q((String) map.get("videoid")));
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ((z30.i) ((com.tencent.mm.ipcinvoker.wx_extension.x) bv4.n0.c(com.tencent.mm.ipcinvoker.wx_extension.x.class))).aa(this.f349770e.a(), new b0(this, jCurrentTimeMillis));
    }
}
