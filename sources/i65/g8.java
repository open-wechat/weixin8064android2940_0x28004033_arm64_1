package i65;

/* loaded from: classes5.dex */
public final class g8 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final g8 f267464d = new g8();

    public g8() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.mm.vfs.q category = (com.tencent.mm.vfs.q) obj;
        kotlin.jvm.internal.o.g(category, "$this$category");
        category.b("image2", new int[]{1, 16, 4, 32, 128, 1024}, j7.f267493d);
        category.b("video", new int[]{1, 4, 32, 128, 16, 1024}, l7.f267513d);
        com.tencent.mm.vfs.p pVar = com.tencent.mm.vfs.p.f199805d;
        category.b("voice", new int[]{1, 8, 4}, pVar);
        category.b("voice2", new int[]{1, 4, 32, 128, 1024}, n7.f267533d);
        category.b("attachment", new int[]{1, 4, 32, 128, 16, 1024}, p7.f267553d);
        category.b("Download", new int[]{8, 4, 16, 1024}, pVar);
        category.b("record", new int[]{1, 4, 32, 128, 16, 1024}, r7.f267572d);
        category.b("selectrecord", new int[]{1, 8, 4, 1024}, pVar);
        category.b("chatroom_notice", new int[]{0, 4, 16, 1024}, pVar);
        category.b("c2c", new int[]{1, 16, 32, 1024}, s7.f267581d);
        category.b("c2c_temp", new int[]{1, 16, 32, 1024}, t7.f267590d);
        category.b("multitask", new int[]{1, 16, 32, 1024}, pVar);
        category.b("MassSendImg", new int[]{1, 8}, v7.f267608d);
        return oh5.f0.f319900a;
    }
}
