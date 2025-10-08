package c22;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.protobuf.f;
import com.tencent.mm.protobuf.g;
import com.tencent.mm.sdk.platformtools.m2;
import g32.i4;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import qp2.j;
import wq4.a51;
import wq4.al2;
import wq4.b51;
import wq4.rq0;
import wq4.ws3;

/* loaded from: classes2.dex */
public final class b extends j {

    /* renamed from: u, reason: collision with root package name */
    public static final a f19096u = new a(null);

    /* renamed from: t, reason: collision with root package name */
    public final a51 f19097t;

    /* JADX WARN: Illegal instructions before constructor call */
    public b(int i16, String topicName, Long l16, ws3 ws3Var, int i17, i iVar) {
        al2 al2Var = null;
        byte b16 = 0;
        byte b17 = 0;
        l16 = (i17 & 4) != 0 ? null : l16;
        ws3Var = (i17 & 8) != 0 ? null : ws3Var;
        o.g(topicName, "topicName");
        super(al2Var, b17 == true ? 1 : 0, 3, b16 == true ? 1 : 0);
        a51 a51Var = new a51();
        this.f19097t = a51Var;
        i4 i4Var = i4.f235504a;
        a51Var.set(1, i4Var.a(6277));
        a51Var.set(4, topicName);
        a51Var.set(5, Integer.valueOf(i16));
        a51Var.set(6, Long.valueOf(l16 != null ? l16.longValue() : 0L));
        i4Var.j((rq0) a51Var.getCustom(1), ws3Var);
        m2.j("Cgi.FinderGetTopicInfoCgi", "topicName: " + topicName + ", refObjectId: " + l16, null);
        k(f19096u.a(a51Var));
    }

    @Override // qp2.j, iq1.m
    /* renamed from: v */
    public String getKey() {
        y12.a aVar = y12.b.f428735e;
        a51 a51Var = this.f19097t;
        return aVar.b(a51Var.getLong(2), a51Var.getString(3), a51Var.getString(4));
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, f fVar, n1 n1Var) {
        b51 resp = (b51) fVar;
        o.g(resp, "resp");
        m2.j("Cgi.FinderGetTopicInfoCgi", "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread(), null);
        if (m2.k()) {
            m2.j("Cgi.FinderGetTopicInfoCgi", "onCgiEnd resp:" + resp.toJSON(), null);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public b(long j16, String encryptedTopicEventId, Long l16, int i16, ws3 ws3Var, int i17, i iVar) {
        al2 al2Var = null;
        byte b16 = 0;
        byte b17 = 0;
        l16 = (i17 & 4) != 0 ? null : l16;
        ws3Var = (i17 & 16) != 0 ? null : ws3Var;
        o.g(encryptedTopicEventId, "encryptedTopicEventId");
        super(al2Var, b17 == true ? 1 : 0, 3, b16 == true ? 1 : 0);
        a51 a51Var = new a51();
        this.f19097t = a51Var;
        i4 i4Var = i4.f235504a;
        a51Var.set(1, i4Var.a(6277));
        a51Var.set(2, Long.valueOf(j16));
        a51Var.set(6, Long.valueOf(l16 != null ? l16.longValue() : 0L));
        a51Var.set(3, encryptedTopicEventId);
        a51Var.set(9, Integer.valueOf(i16));
        i4Var.j((rq0) a51Var.getCustom(1), ws3Var);
        m2.j("Cgi.FinderGetTopicInfoCgi", "topicId: " + j16 + ", refObjectId: " + l16 + ", topicInfoFlag: " + i16, null);
        k(f19096u.a(a51Var));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public b(long j16, String encryptedTopicEventId, Long l16, g gVar, Integer num, ws3 ws3Var, int i16, i iVar) {
        al2 al2Var = null;
        byte b16 = 0;
        byte b17 = 0;
        l16 = (i16 & 4) != 0 ? null : l16;
        gVar = (i16 & 8) != 0 ? null : gVar;
        num = (i16 & 16) != 0 ? null : num;
        ws3Var = (i16 & 32) != 0 ? null : ws3Var;
        o.g(encryptedTopicEventId, "encryptedTopicEventId");
        super(al2Var, b17 == true ? 1 : 0, 3, b16 == true ? 1 : 0);
        a51 a51Var = new a51();
        this.f19097t = a51Var;
        i4 i4Var = i4.f235504a;
        a51Var.set(1, i4Var.a(6277));
        a51Var.set(2, Long.valueOf(j16));
        a51Var.set(6, Long.valueOf(l16 != null ? l16.longValue() : 0L));
        a51Var.set(3, encryptedTopicEventId);
        a51Var.set(8, gVar);
        a51Var.set(9, Integer.valueOf(num != null ? num.intValue() : 0));
        i4Var.j((rq0) a51Var.getCustom(1), ws3Var);
        m2.j("Cgi.FinderGetTopicInfoCgi", "topicId: " + j16 + ", refObjectId: " + l16 + ", topicInfoFlag: " + num, null);
        k(f19096u.a(a51Var));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(long j16, String encryptedTopicEventId, Long l16, ws3 ws3Var) {
        super(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        o.g(encryptedTopicEventId, "encryptedTopicEventId");
        a51 a51Var = new a51();
        this.f19097t = a51Var;
        i4 i4Var = i4.f235504a;
        a51Var.set(1, i4Var.a(6277));
        a51Var.set(2, Long.valueOf(j16));
        a51Var.set(6, Long.valueOf(l16 != null ? l16.longValue() : 0L));
        a51Var.set(3, encryptedTopicEventId);
        i4Var.j((rq0) a51Var.getCustom(1), ws3Var);
        m2.j("Cgi.FinderGetTopicInfoCgi", "topicId: " + j16 + ", refObjectId: " + l16, null);
        k(f19096u.a(a51Var));
    }
}
