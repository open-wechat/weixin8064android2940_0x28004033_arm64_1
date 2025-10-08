package com.tencent.mm.pluginsdk.model.app;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.thumbplayer.api.TPOptionalID;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import nt0.n8;

/* loaded from: classes7.dex */
public class j5 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: s, reason: collision with root package name */
    public static int f178704s;

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f178705d = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    public final Map f178706e = new ConcurrentHashMap();

    /* renamed from: f, reason: collision with root package name */
    public final Queue f178707f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public final Queue f178708g = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public final Map f178709h = new HashMap();

    /* renamed from: i, reason: collision with root package name */
    public boolean f178710i = false;

    /* renamed from: m, reason: collision with root package name */
    public boolean f178711m = false;

    /* renamed from: n, reason: collision with root package name */
    public boolean f178712n = false;

    /* renamed from: o, reason: collision with root package name */
    public int f178713o = 0;

    /* renamed from: p, reason: collision with root package name */
    public long f178714p = 0;

    /* renamed from: q, reason: collision with root package name */
    public final eo.j f178715q = new eo.j();

    /* renamed from: r, reason: collision with root package name */
    public final com.tencent.mm.sdk.platformtools.e4 f178716r = new com.tencent.mm.sdk.platformtools.e4(rg0.j1.e().a(), (com.tencent.mm.sdk.platformtools.d4) new i5(this), false);

    public j5() {
        n8.e().a(220, this);
        n8.e().a(TPOptionalID.OPTION_ID_BEFORE_BOOL_VIDEO_ENABLE_MEDIA_CODEC_RELEASE_OUTPUT_BUFFER_WITH_TIMESTAMP, this);
        n8.e().a(222, this);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00c0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void a(com.tencent.mm.pluginsdk.model.app.j5 r18) {
        /*
            Method dump skipped, instructions count: 990
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.pluginsdk.model.app.j5.a(com.tencent.mm.pluginsdk.model.app.j5):void");
    }

    public hs.d0 b(String str, long j16) {
        x3 x3Var = new x3(str, j16, null, null);
        n8.e().g(x3Var);
        return x3Var;
    }

    public final void c() {
        ((HashMap) this.f178709h).clear();
        ((LinkedList) this.f178707f).clear();
        ((LinkedList) this.f178708g).clear();
        this.f178711m = false;
        this.f178710i = false;
        this.f178712n = false;
        this.f178715q.a();
    }

    public void d() {
        rg0.j1.e().j(new h5(this));
    }

    public final void e(d dVar, i8 i8Var, long j16, String str, String str2) {
        if (dVar.field_totalLen <= 26214400) {
            n8.e().g(new p4(j16, str2, str));
        } else {
            String strJ = i8Var.j();
            boolean z16 = x8.f182599a;
            n8.e().g(new mp4.e(rn0.q.u(strJ), dVar.field_fileFullPath, i8Var.V0(), new f5(this, i8Var, dVar, j16, str)));
        }
    }

    public void finalize() throws Throwable {
        n8.e().s(220, this);
        n8.e().s(TPOptionalID.OPTION_ID_BEFORE_BOOL_VIDEO_ENABLE_MEDIA_CODEC_RELEASE_OUTPUT_BUFFER_WITH_TIMESTAMP, this);
        n8.e().s(222, this);
        this.f178705d.clear();
        super.finalize();
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        if (n1Var.getType() == 222) {
            if (!((ConcurrentHashMap) this.f178706e).containsKey(Integer.valueOf(n1Var.hashCode()))) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SceneAppMsg", "onSceneEnd skip %s", Integer.valueOf(n1Var.hashCode()));
                return;
            }
        }
        n1Var.getType();
        rg0.j1.e().j(new g5(this, n1Var, i16, i17));
    }
}
