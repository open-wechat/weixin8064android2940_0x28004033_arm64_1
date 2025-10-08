package w14;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;
import u51.z;
import v14.d0;
import v14.e0;
import v14.w;
import wq4.d26;
import wq4.p16;
import wq4.q16;

/* loaded from: classes4.dex */
public final class c extends n1 implements l0 {

    /* renamed from: d */
    public final String f388410d;

    /* renamed from: e */
    public long f388411e;

    /* renamed from: f */
    public final String f388412f;

    /* renamed from: g */
    public final com.tencent.mm.modelbase.o f388413g;

    /* renamed from: h */
    public final int f388414h;

    /* renamed from: i */
    public u0 f388415i;

    public c(String userName, long j16, String date) {
        kotlin.jvm.internal.o.g(userName, "userName");
        kotlin.jvm.internal.o.g(date, "date");
        this.f388410d = userName;
        this.f388411e = j16;
        this.f388412f = date;
        if (j16 == 0) {
            m2.j("MicroMsg.StoryCgi.NetSceneStoryDateDetail", "fp mUserName " + userName, null);
        } else {
            m2.j("MicroMsg.StoryCgi.NetSceneStoryDateDetail", "np mUserName " + userName, null);
        }
        this.f388414h = 4;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new p16();
        lVar.f66575b = new q16();
        lVar.f66576c = "/cgi-bin/micromsg-bin/mmstorydatedetail";
        lVar.f66577d = z.CTRL_INDEX;
        int i16 = 0;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f388413g = oVarA;
        com.tencent.mm.protobuf.f fVar = oVarA.f66620a.f66594a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.StoryDateDetailRequest");
        p16 p16Var = (p16) fVar;
        p16Var.f406976d = userName;
        p16Var.f406979g = this.f388411e;
        try {
            String strJ0 = x8.j0();
            kotlin.jvm.internal.o.f(strJ0, "getTimeZoneOffset(...)");
            i16 = (int) Float.parseFloat(strJ0);
        } catch (Exception unused) {
        }
        p16Var.f406977e = i16;
        p16Var.f406978f = this.f388412f;
        m2.j("MicroMsg.StoryCgi.NetSceneStoryDateDetail", "req.mUserName:" + p16Var.f406976d + " req.MaxId:" + p16Var.f406979g + " req.TimeZone:" + p16Var.f406977e + " req.Date:" + p16Var.f406978f, null);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f388415i = callback;
        return dispatch(sVar, this.f388413g, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return z.CTRL_INDEX;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        e24.l lVar;
        int i19;
        com.tencent.mm.protobuf.f fVar = this.f388413g.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.StoryDateDetailResponse");
        q16 q16Var = (q16) fVar;
        m2.j("MicroMsg.StoryCgi.NetSceneStoryDateDetail", "objCount: " + q16Var.f407922d + ", expiredTime: " + q16Var.f407926h, null);
        LinkedList linkedList = q16Var.f407923e;
        if (linkedList.isEmpty()) {
            u0 u0Var = this.f388415i;
            if (u0Var != null) {
                u0Var.onSceneEnd(i17, i18, str, this);
                return;
            } else {
                kotlin.jvm.internal.o.o("callback");
                throw null;
            }
        }
        d0 d0Var = e0.f377849a;
        String userName = this.f388410d;
        kotlin.jvm.internal.o.g(userName, "userName");
        if (linkedList == null || linkedList.isEmpty()) {
            new LinkedList();
        } else {
            LinkedList linkedList2 = new LinkedList();
            e24.l lVarI = w.f377876t.i();
            int size = linkedList.size();
            int i26 = 0;
            while (i26 < size) {
                d26 d26Var = (d26) linkedList.get(i26);
                e24.j jVarO0 = lVarI.O0(d26Var.f396987d);
                if (jVarO0 == null) {
                    jVarO0 = new e24.j();
                }
                if (d0Var.c(jVarO0, d26Var, this.f388414h) == 0) {
                    lVar = lVarI;
                    i19 = size;
                } else {
                    lVar = lVarI;
                    i19 = size;
                    if (jVarO0.field_storyID != 0) {
                        linkedList2.add(jVarO0);
                    }
                }
                i26++;
                lVarI = lVar;
                size = i19;
            }
        }
        if (this.f388411e == 0) {
            this.f388411e = ((d26) linkedList.getFirst()).f396987d;
        }
        m2.j("MicroMsg.StoryCgi.NetSceneStoryDateDetail", "insertList mUserName %s maxId %s minId %s", userName, Long.valueOf(this.f388411e), 0L);
        u0 u0Var2 = this.f388415i;
        if (u0Var2 != null) {
            u0Var2.onSceneEnd(i17, i18, str, this);
        } else {
            kotlin.jvm.internal.o.o("callback");
            throw null;
        }
    }
}
