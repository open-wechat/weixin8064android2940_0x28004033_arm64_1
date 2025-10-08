package x52;

import com.tencent.wcdb.core.Table;

/* loaded from: classes3.dex */
public final class j5 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final j5 f420293d = new j5();

    public j5() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Table table;
        rf2.e eVarJd = ((com.tencent.mm.feature.finder.live.v4) ((s00.x0) bv4.n0.c(s00.x0.class))).Jd();
        eVarJd.getClass();
        try {
            table = eVarJd.f344922d;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.j(eVarJd.f344920b, "[clearTable] e:" + e16.getMessage(), null);
        }
        if (table == null) {
            kotlin.jvm.internal.o.o("msgTable");
            throw null;
        }
        table.deleteObjects();
        Table table2 = eVarJd.f344921c;
        if (table2 != null) {
            table2.deleteObjects();
            return oh5.f0.f319900a;
        }
        kotlin.jvm.internal.o.o("sessionTable");
        throw null;
    }
}
