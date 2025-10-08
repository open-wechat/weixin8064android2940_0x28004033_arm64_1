package n53;

import com.tencent.mm.modelbase.c3;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.w6;
import g32.i4;
import wq4.al2;
import wq4.c51;
import wq4.d51;
import wq4.ss0;
import wq4.zd2;

/* loaded from: classes2.dex */
public final class v0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f309013d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ byte[] f309014e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ byte[] f309015f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f309016g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f309017h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ di5.l f309018i;

    public v0(int i16, byte[] bArr, byte[] bArr2, int i17, int i18, di5.l lVar) {
        this.f309013d = i16;
        this.f309014e = bArr;
        this.f309015f = bArr2;
        this.f309016g = i17;
        this.f309017h = i18;
        this.f309018i = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ss0 ss0Var;
        byte[] finderObjectBytes = this.f309014e;
        kotlin.jvm.internal.o.g(finderObjectBytes, "finderObjectBytes");
        byte[] lastBuffer = this.f309015f;
        kotlin.jvm.internal.o.g(lastBuffer, "lastBuffer");
        di5.l callback = this.f309018i;
        kotlin.jvm.internal.o.g(callback, "callback");
        StringBuilder sb6 = new StringBuilder("fetchTopicList start topicType:");
        int i16 = this.f309013d;
        sb6.append(i16);
        m2.j("MicroMsg.NativeCgiJavaStatic", sb6.toString(), null);
        al2 al2Var = new al2();
        al2Var.set(5, Integer.valueOf(this.f309017h));
        FinderObject finderObject = new FinderObject();
        finderObject.parseFrom(finderObjectBytes);
        long id6 = finderObject.getId();
        c51 c51Var = new c51();
        c51Var.set(7, Long.valueOf(id6));
        c51Var.set(3, Integer.valueOf(i16));
        zd2 object_extend = finderObject.getObject_extend();
        c51Var.set(13, Long.valueOf((object_extend == null || (ss0Var = (ss0) object_extend.getCustom(0)) == null) ? 0L : ss0Var.getLong(0)));
        c51Var.set(18, Integer.valueOf(this.f309016g));
        c51Var.set(2, new com.tencent.mm.protobuf.g(lastBuffer, 0, lastBuffer.length));
        c51Var.set(1, i4.f235504a.b(817, al2Var));
        oh5.l lVarC3 = ((to2.c0) d05.u.f207372a.e(w6.class).a(to2.c0.class)).C3();
        c51Var.set(5, Float.valueOf(((Number) lVarC3.f319907d).floatValue()));
        c51Var.set(6, Float.valueOf(((Number) lVarC3.f319908e).floatValue()));
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = c51Var;
        lVar.f66577d = 817;
        lVar.f66575b = new d51();
        lVar.f66576c = "/cgi-bin/micromsg-bin/findergettopiclist";
        c3.d(lVar.a(), new w0(callback), false);
    }
}
