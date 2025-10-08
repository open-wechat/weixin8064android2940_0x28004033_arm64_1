package i65;

import com.tencent.tinker.loader.shareutil.SharePatchFileUtil;

/* loaded from: classes5.dex */
public final class k5 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final k5 f267501d = new k5();

    public k5() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.mm.vfs.f6 storage = (com.tencent.mm.vfs.f6) obj;
        kotlin.jvm.internal.o.g(storage, "$this$storage");
        String name = SharePatchFileUtil.getPatchDirectory(com.tencent.mm.sdk.platformtools.a3.f181960a).getName();
        kotlin.jvm.internal.o.f(name, "getName(...)");
        storage.f199612b = name;
        storage.j("${data}/${dir}");
        return oh5.f0.f319900a;
    }
}
