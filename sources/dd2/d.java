package dd2;

import com.tencent.mm.sdk.platformtools.m2;
import gl.g4;
import ht4.e0;
import ht4.f0;
import ht4.i0;

/* loaded from: classes4.dex */
public final class d extends y52.c {

    /* renamed from: e, reason: collision with root package name */
    public final i0 f210246e;

    /* renamed from: f, reason: collision with root package name */
    public final String f210247f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(i0 db6) {
        super(db6, z52.l.f441981p, "FinderLiveConfig", g4.f249622g);
        kotlin.jvm.internal.o.g(db6, "db");
        e0 e0Var = z52.l.f441981p;
        this.f210246e = db6;
        this.f210247f = "select * from FinderLiveConfig ";
    }

    @Override // ht4.l0
    public boolean replace(f0 f0Var) {
        z52.l item = (z52.l) f0Var;
        kotlin.jvm.internal.o.g(item, "item");
        boolean zReplace = super.replace(item);
        m2.j("Finder.FinderLiveConfigStorage", "insert " + item.field_key + ", ret:" + zReplace, null);
        return zReplace;
    }
}
