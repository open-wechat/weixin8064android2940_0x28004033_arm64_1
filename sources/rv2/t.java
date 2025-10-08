package rv2;

import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class t {

    /* renamed from: n */
    public static final String f349948n;

    /* renamed from: o */
    public static final String f349949o;

    /* renamed from: p */
    public static t f349950p;

    /* renamed from: c */
    public yt2.q f349953c;

    /* renamed from: j */
    public int f349960j;

    /* renamed from: k */
    public boolean f349961k;

    /* renamed from: a */
    public final Object f349951a = new Object();

    /* renamed from: b */
    public final HashMap f349952b = new HashMap();

    /* renamed from: d */
    public LinkedList f349954d = new LinkedList();

    /* renamed from: e */
    public final LinkedList f349955e = new LinkedList();

    /* renamed from: f */
    public LinkedList f349956f = new LinkedList();

    /* renamed from: g */
    public boolean f349957g = false;

    /* renamed from: l */
    public s f349962l = null;

    /* renamed from: m */
    public int f349963m = 0;

    /* renamed from: h */
    public String f349958h = r4.H(b("game_haowan_mmkv_key")).getString("game_remote_ticket", null);

    /* renamed from: i */
    public long f349959i = r4.H(b("game_haowan_mmkv_key")).getLong("game_local_ticket", 0);

    static {
        String str = com.tencent.mm.plugin.game.commlib.util.m.e(com.tencent.mm.plugin.game.commlib.util.l.PERMANENT) + "haowan/";
        f349948n = str;
        f349949o = str + "haowan_gallery_cache";
    }

    public t() {
        r6 r6Var = new r6(f349948n);
        if (r6Var.m() && r6Var.w()) {
            return;
        }
        r6Var.H();
    }

    public static String b(String str) {
        int i16 = rg0.m.i();
        if (i16 == 0) {
            return str;
        }
        return str + "_" + new rj.v(i16).toString();
    }

    public static void g(int i16) {
        r4.H(b("game_haowan_mmkv_key")).putInt("game_last_choose_gallery", i16);
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0074 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a() throws java.io.IOException {
        /*
            r5 = this;
            yt2.m r0 = new yt2.m
            r0.<init>()
            java.util.LinkedList r1 = r5.f349954d
            java.util.Iterator r1 = r1.iterator()
        Lb:
            boolean r2 = r1.hasNext()
            r3 = -1
            if (r2 == 0) goto L26
            java.lang.Object r2 = r1.next()
            yt2.l r2 = (yt2.l) r2
            boolean r2 = r2.f439442f
            if (r2 == 0) goto Lb
            java.util.LinkedList r1 = r5.f349954d
            java.lang.Integer r2 = java.lang.Integer.valueOf(r3)
            int r3 = r1.indexOf(r2)
        L26:
            if (r3 <= 0) goto L2d
            java.util.LinkedList r1 = r5.f349954d
            r1.remove(r3)
        L2d:
            java.util.LinkedList r1 = r5.f349954d
            r0.f439460d = r1
            com.tencent.mm.vfs.r6 r1 = new com.tencent.mm.vfs.r6
            java.lang.String r2 = rv2.t.f349948n
            r1.<init>(r2)
            boolean r2 = r1.m()
            if (r2 == 0) goto L44
            boolean r2 = r1.w()
            if (r2 != 0) goto L47
        L44:
            r1.H()
        L47:
            r1 = 0
            byte[] r0 = r0.toByteArray()     // Catch: java.io.IOException -> L59
            java.lang.String r2 = rv2.t.f349949o     // Catch: java.io.IOException -> L59
            r3 = 0
            java.io.OutputStream r2 = com.tencent.mm.vfs.w6.L(r2, r3)     // Catch: java.io.IOException -> L59
            r2.write(r0)     // Catch: java.io.IOException -> L57
            goto L72
        L57:
            r0 = move-exception
            goto L5b
        L59:
            r0 = move-exception
            r2 = r1
        L5b:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "cacheData: "
            r3.<init>(r4)
            java.lang.String r0 = r0.getMessage()
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            java.lang.String r3 = "MicroMsg.GameHaowanDataCenter"
            com.tencent.mm.sdk.platformtools.m2.e(r3, r0, r1)
        L72:
            if (r2 == 0) goto L77
            r2.close()     // Catch: java.io.IOException -> L77
        L77:
            rv2.t.f349950p = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: rv2.t.a():void");
    }

    public LinkedList c() throws IOException {
        Exception e16;
        InputStream inputStreamF;
        z7 z7VarA;
        com.tencent.mm.vfs.x1 x1VarM;
        try {
            String str = f349949o;
            z7VarA = z7.a(str);
            String str2 = z7VarA.f199965f;
            if (str2 != null) {
                String strK = e8.k(str2, false, false);
                if (!str2.equals(strK)) {
                    z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            inputStreamF = w6.F(str);
        } catch (Exception e17) {
            e16 = e17;
            inputStreamF = null;
        }
        try {
            com.tencent.mm.vfs.z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
            byte[] bArr = new byte[(int) ((z2VarO.a() && (x1VarM = z2VarO.f199952a.m(z2VarO.f199953b)) != null) ? x1VarM.f199919c : 0L)];
            inputStreamF.read(bArr);
            yt2.m mVar = new yt2.m();
            mVar.parseFrom(bArr);
            try {
                inputStreamF.close();
            } catch (IOException unused) {
            }
            LinkedList linkedList = mVar.f439460d;
            this.f349954d = linkedList;
            if (!x8.L0(linkedList)) {
                Iterator it = this.f349954d.iterator();
                while (it.hasNext()) {
                    yt2.l lVar = (yt2.l) it.next();
                    if (!lVar.f439441e && !lVar.f439442f) {
                        this.f349955e.add(lVar);
                    }
                }
            }
            return mVar.f439460d;
        } catch (Exception e18) {
            e16 = e18;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GameHaowanDataCenter", "parseGlobalConfig: " + e16.getMessage(), null);
            if (inputStreamF != null) {
                try {
                    inputStreamF.close();
                } catch (IOException unused2) {
                }
            }
            return null;
        }
    }

    public void d(q qVar) {
        if (this.f349957g) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameHaowanDataCenter", "gettingDataFromNet, return", null);
            return;
        }
        this.f349957g = true;
        yt2.p pVar = new yt2.p();
        yt2.q qVar2 = this.f349953c;
        long j16 = qVar2 != null ? qVar2.f439473h : 0L;
        pVar.f439466d = j16;
        if (j16 == 0) {
            pVar.f439468f = this.f349958h;
        }
        WeakReference weakReference = new WeakReference(qVar);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66576c = "/cgi-bin/mmgame-bin/getuservideolist";
        lVar.f66577d = 3549;
        lVar.f66574a = pVar;
        lVar.f66575b = new yt2.q();
        ((z30.i) ((com.tencent.mm.ipcinvoker.wx_extension.x) bv4.n0.c(com.tencent.mm.ipcinvoker.wx_extension.x.class))).aa(lVar.a(), new n(this, pVar, weakReference));
    }

    public final LinkedList e() {
        LinkedList linkedList = new LinkedList();
        Iterator it = this.f349952b.values().iterator();
        while (it.hasNext()) {
            linkedList.add(((r) it.next()).f349936c);
        }
        return linkedList;
    }

    public final int f() {
        if (this.f349959i == 0) {
            return 0;
        }
        return k1.b().a(e(), System.currentTimeMillis(), this.f349959i + 1);
    }

    public void h(JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.length() == 0) {
            return;
        }
        for (int i16 = 0; i16 < jSONArray.length(); i16++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i16);
            r rVar = new r(null);
            rVar.f349934a = jSONObjectOptJSONObject.optString("appId");
            rVar.f349935b = jSONObjectOptJSONObject.optString("gameName");
            rVar.f349936c = jSONObjectOptJSONObject.optString("albumName");
            rVar.f349937d = jSONObjectOptJSONObject.optString("defaultTitle");
            this.f349952b.put(rVar.f349936c, rVar);
        }
    }
}
