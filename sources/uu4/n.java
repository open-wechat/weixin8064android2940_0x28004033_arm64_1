package uu4;

import ht4.i0;
import ht4.l0;

/* loaded from: classes4.dex */
public final class n extends l0 {

    /* renamed from: f, reason: collision with root package name */
    public static final String[] f376139f = {l0.getCreateSQLs(eq.e.f223044r, "EmojiSuggestCacheInfo")};

    /* renamed from: g, reason: collision with root package name */
    public static final String f376140g = "MicroMsg.EmojiSuggestCacheStorage";

    /* renamed from: d, reason: collision with root package name */
    public final i0 f376141d;

    /* renamed from: e, reason: collision with root package name */
    public final mn0.i f376142e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(i0 db6) {
        super(db6, eq.e.f223044r, "EmojiSuggestCacheInfo", null);
        kotlin.jvm.internal.o.g(db6, "db");
        ht4.e0 e0Var = eq.e.f223044r;
        this.f376141d = db6;
        this.f376142e = new mn0.i(100);
    }

    public final void G0(eq.e info) {
        kotlin.jvm.internal.o.g(info, "info");
        this.f376142e.put(info.field_desc, info);
        super.replace(info);
    }

    public final eq.e x0(String desc) {
        kotlin.jvm.internal.o.g(desc, "desc");
        mn0.i iVar = this.f376142e;
        eq.e eVar = (eq.e) iVar.get(desc);
        if (eVar != null) {
            return eVar;
        }
        eq.e eVar2 = new eq.e();
        eVar2.field_desc = desc;
        super.get(eVar2, getPrimaryKey());
        byte[] bArr = eVar2.field_content;
        if (bArr != null) {
            z = !(bArr.length == 0);
        }
        if (!z) {
            eVar2 = null;
        }
        if (eVar2 != null) {
            iVar.put(eVar2.field_desc, eVar2);
        }
        return eVar2;
    }
}
