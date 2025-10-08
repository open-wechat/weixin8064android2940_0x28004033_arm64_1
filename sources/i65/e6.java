package i65;

import com.tencent.tinker.loader.shareutil.ShareConstants;

/* loaded from: classes5.dex */
public final class e6 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final e6 f267442d = new e6();

    public e6() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.mm.vfs.q category = (com.tencent.mm.vfs.q) obj;
        kotlin.jvm.internal.o.g(category, "$this$category");
        category.b(ShareConstants.PATCH_DIRECTORY_NAME, new int[0], k5.f267501d);
        com.tencent.mm.vfs.p pVar = com.tencent.mm.vfs.p.f199805d;
        category.b("CheckResUpdate", new int[]{0, 4}, pVar);
        category.b("PublicResource", new int[0], l5.f267511d);
        category.b("XNetLib", new int[]{0}, m5.f267521d);
        category.b("face_detect", new int[0], n5.f267531d);
        category.b("pay_palm_print_resource", new int[0], pVar);
        category.b("scan_passport_model", new int[0], pVar);
        category.b("compressed_shared_object", new int[0], o5.f267541d);
        category.b("NewMsgRingtone", new int[]{16}, p5.f267551d);
        category.b("regioncode", new int[0], pVar);
        category.b("DefaultRingtone", new int[]{16}, q5.f267561d);
        category.b("EmojiFont", new int[0], r5.f267570d);
        category.b("QBarXNet", new int[0], s5.f267579d);
        category.b("WordDetect", new int[0], i5.f267481d);
        category.b("uncompressed_strings", new int[0], j5.f267491d);
        return oh5.f0.f319900a;
    }
}
