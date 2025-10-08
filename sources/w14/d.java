package w14;

import android.database.Cursor;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.LinkedList;
import v14.e0;
import v14.h0;
import v14.v;
import v14.w;
import wq4.d26;
import wq4.l26;
import wq4.nh5;
import wq4.t16;
import wq4.u16;
import wq4.v16;

/* loaded from: classes4.dex */
public final class d extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public final String f388416d;

    /* renamed from: e, reason: collision with root package name */
    public long f388417e;

    /* renamed from: f, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f388418f;

    /* renamed from: g, reason: collision with root package name */
    public final int f388419g;

    /* renamed from: h, reason: collision with root package name */
    public u0 f388420h;

    /* renamed from: i, reason: collision with root package name */
    public final String f388421i;

    /* renamed from: m, reason: collision with root package name */
    public long f388422m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean f388423n;

    /* renamed from: o, reason: collision with root package name */
    public long f388424o;

    public d(String userName, long j16, boolean z16) {
        kotlin.jvm.internal.o.g(userName, "userName");
        this.f388416d = userName;
        this.f388417e = j16;
        this.f388421i = "";
        if (j16 == 0) {
            m2.j("MicroMsg.StoryCgi.NetSceneStoryHistoryPage", "fp mUserName ".concat(userName), null);
        } else {
            m2.j("MicroMsg.StoryCgi.NetSceneStoryHistoryPage", "np mUserName ".concat(userName), null);
        }
        this.f388419g = 20;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new u16();
        lVar.f66575b = new v16();
        lVar.f66576c = "/cgi-bin/micromsg-bin/mmstoryhistorypage";
        lVar.f66577d = 191;
        int i16 = 0;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f388418f = oVarA;
        com.tencent.mm.protobuf.f fVar = oVarA.f66620a.f66594a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.StoryHistoryPageRequest");
        u16 u16Var = (u16) fVar;
        u16Var.f411228e = userName;
        long j17 = this.f388417e;
        u16Var.f411230g = j17;
        boolean z17 = j17 == 0;
        this.f388423n = z17;
        v vVar = w.f377876t;
        vVar.j();
        long jG1 = vVar.i().g1(z17 ? 0L : this.f388417e, 30);
        this.f388424o = jG1;
        u16Var.f411231h = jG1;
        u16Var.f411232i = 0;
        try {
            String strJ0 = x8.j0();
            kotlin.jvm.internal.o.f(strJ0, "getTimeZoneOffset(...)");
            i16 = (int) Float.parseFloat(strJ0);
        } catch (Exception unused) {
        }
        u16Var.f411229f = i16;
        if (this.f388423n) {
            String str = w.f377876t.g().S0("@__weixinhistory").field_md5;
            this.f388421i = str;
            if (str == null) {
                this.f388421i = "";
            }
            u16Var.f411227d = this.f388421i;
        }
        m2.j("MicroMsg.StoryCgi.NetSceneStoryHistoryPage", "req.mUserName:" + u16Var.f411228e + " req.MaxId:" + u16Var.f411230g + " req.MinFilterId:" + u16Var.f411231h + " req.LastRequestTime:" + u16Var.f411232i + " req.FirstPageMd5:" + u16Var.f411227d + " req.TimeZone:" + u16Var.f411229f, null);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f388420h = callback;
        return dispatch(sVar, this.f388418f, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 191;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        Iterator it;
        t16 t16Var;
        com.tencent.mm.protobuf.g gVar;
        com.tencent.mm.protobuf.f fVar = this.f388418f.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.StoryHistoryPageResponse");
        v16 v16Var = (v16) fVar;
        this.f388422m = v16Var.f412160h;
        String str2 = v16Var.f412156d;
        if (str2 == null) {
            str2 = "";
        }
        m2.j("MicroMsg.StoryCgi.NetSceneStoryHistoryPage", "objCount:" + v16Var.f412157e + " firstPageMd5:" + str2 + ", expiredTime:" + v16Var.f412161i, null);
        LinkedList linkedList = v16Var.f412158f;
        String str3 = "callback";
        if (linkedList.isEmpty()) {
            m2.j("MicroMsg.StoryCgi.NetSceneStoryHistoryPage", "server give size zero", null);
            u0 u0Var = this.f388420h;
            if (u0Var != null) {
                u0Var.onSceneEnd(i17, i18, str, this);
                return;
            } else {
                kotlin.jvm.internal.o.o("callback");
                throw null;
            }
        }
        v vVar = w.f377876t;
        vVar.g().e1("@__weixinhistory", str2);
        boolean z16 = this.f388423n;
        String userName = this.f388416d;
        if (z16) {
            if (((t16) linkedList.get(linkedList.size() - 1)).f410403d > e0.f377849a.b(userName).field_storyID) {
                long j16 = ((t16) linkedList.get(linkedList.size() - 1)).f410403d;
                if (x8.D0(userName, vVar.e())) {
                    vVar.i().f218065h.i("MMStoryInfo", "UPDATE MMStoryInfo SET sourceType = 4 Where userName = '" + userName + "' AND storyID < " + j16);
                }
            }
        }
        Iterator it5 = linkedList.iterator();
        while (it5.hasNext()) {
            t16 t16Var2 = (t16) it5.next();
            String str4 = t16Var2.f410404e;
            d26 StoryObject = t16Var2.f410405f;
            kotlin.jvm.internal.o.f(StoryObject, "StoryObject");
            kotlin.jvm.internal.o.g(userName, "userName");
            v vVar2 = w.f377876t;
            String str5 = str3;
            e24.j jVarO0 = vVar2.i().O0(StoryObject.f396987d);
            if (jVarO0 == null) {
                jVarO0 = new e24.j();
            }
            nh5 nh5Var = StoryObject.f396992i;
            if (nh5Var == null || (gVar = nh5Var.f405660f) == null) {
                it = it5;
                t16Var = t16Var2;
                m2.j("MicroMsg.StoryInfoStorageLogic", "object desc is null", null);
            } else {
                it = it5;
                String str6 = new String(gVar.g(), wk5.c.f393260a);
                l26 l26VarA = h0.f377853a.a(str6);
                if (x8.K0(str6) || l26VarA == null || !jVarO0.K0(l26VarA)) {
                    t16Var = t16Var2;
                } else {
                    StoryObject.f396992i.d(new byte[0]);
                    jVarO0.field_userName = StoryObject.f396988e;
                    jVarO0.field_createTime = StoryObject.f396990g;
                    jVarO0.field_storyID = StoryObject.f396987d;
                    LinkedList linkedList2 = StoryObject.f396994n;
                    if (!linkedList2.isEmpty()) {
                        jVarO0.field_attrBuf = StoryObject.toByteArray();
                    }
                    m2.j("MicroMsg.StoryInfoStorageLogic", "id:" + jVarO0.field_storyID + " createTime:" + jVarO0.field_createTime + " CommentListSize:" + linkedList2.size() + " BubbleListSize:" + StoryObject.f396996p.size(), null);
                    jVarO0.field_sourceType = jVarO0.field_sourceType | this.f388419g;
                    l26 l26VarG0 = jVarO0.G0();
                    l26VarG0.f403693e = StoryObject.f396988e;
                    jVarO0.O0(l26VarG0);
                    t16Var = t16Var2;
                    Cursor cursorJ = vVar2.i().f218065h.j("select *,rowid from MMStoryInfo  where MMStoryInfo.storyID = " + StoryObject.f396987d, null);
                    int count = cursorJ.getCount();
                    cursorJ.close();
                    if (count > 0) {
                        vVar2.i().update(StoryObject.f396987d, jVarO0);
                        vVar2.i().S0(StoryObject.f396987d);
                    } else {
                        vVar2.i().f218065h.c("MMStoryInfo", "", jVarO0.convertTo());
                    }
                }
            }
            e24.h hVar = new e24.h();
            t16 t16Var3 = t16Var;
            String str7 = t16Var3.f410404e;
            if (str7 == null) {
                str7 = "";
            }
            hVar.field_date = str7;
            hVar.field_count = t16Var3.f410406g;
            vVar2.h().G0(hVar);
            str3 = str5;
            it5 = it;
        }
        String str8 = str3;
        if (this.f388417e == 0) {
            this.f388417e = ((t16) linkedList.getFirst()).f410403d;
        }
        this.f388424o = ((t16) linkedList.getLast()).f410403d;
        m2.j("MicroMsg.StoryCgi.NetSceneStoryHistoryPage", "insertList mUserName %s maxId %s minId %s NewRequestTime %s", userName, Long.valueOf(this.f388417e), Long.valueOf(this.f388424o), Integer.valueOf(v16Var.f412159g));
        u0 u0Var2 = this.f388420h;
        if (u0Var2 != null) {
            u0Var2.onSceneEnd(i17, i18, str, this);
        } else {
            kotlin.jvm.internal.o.o(str8);
            throw null;
        }
    }
}
