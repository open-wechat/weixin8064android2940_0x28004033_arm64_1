package vz1;

import com.tencent.mm.autogen.events.FavoriteOperationEvent;
import dl.ba;
import java.util.HashMap;
import java.util.Map;
import wq4.bm0;

/* loaded from: classes13.dex */
public abstract class f2 {

    /* renamed from: a */
    public static final Map f387329a = new HashMap();

    /* renamed from: b */
    public static final Map f387330b = new HashMap();

    public static long a(long j16) {
        Long l16 = (Long) ((HashMap) f387329a).get(Long.valueOf(j16));
        if (l16 == null) {
            return -1L;
        }
        return System.currentTimeMillis() - l16.longValue();
    }

    public static final void b(int i16) {
        ql3.f.INSTANCE.idkeyStat(802L, i16, 1L, false);
    }

    public static final void c(int i16, int i17) {
        ql3.f.INSTANCE.idkeyStat(802L, i16, i17, false);
    }

    public static void d(long j16, int i16, int i17, int i18) {
        d2 d2VarV = ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta().v(j16);
        if (d2VarV != null) {
            bm0 bm0Var = d2VarV.field_favProto.f410836d;
            int i19 = bm0Var.f395703d;
            String str = bm0Var.f395705f;
            int i26 = 1;
            if (i16 != 1) {
                i26 = 0;
            } else if (com.tencent.mm.storage.d3.E4(str)) {
                i26 = 2;
            }
            FavoriteOperationEvent favoriteOperationEvent = new FavoriteOperationEvent();
            ba baVar = favoriteOperationEvent.f51591g;
            baVar.f212390a = 40;
            baVar.f212393d = d2VarV.field_favProto;
            favoriteOperationEvent.e();
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(10651, Integer.valueOf(d2VarV.field_type), Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(d2VarV.field_id), o1.J(d2VarV), Long.valueOf(d2VarV.field_updateTime / 1000), Integer.valueOf(i19), str, Integer.valueOf(i26), "", favoriteOperationEvent.f51592h.f212481j, Integer.valueOf(i18));
        }
    }

    public static void e(long j16, int i16, int i17) {
        d2 d2VarZ7 = ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta().z7(j16);
        if (d2VarZ7 != null) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11122, Long.valueOf(j16), Integer.valueOf(i16), Integer.valueOf(((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).sb().c()), Integer.valueOf(i17), Integer.valueOf(d2VarZ7.field_type), o1.J(d2VarZ7), Long.valueOf(d2VarZ7.field_updateTime), Integer.valueOf(d2VarZ7.field_favProto.f410836d.f395703d), d2VarZ7.field_favProto.f410836d.f395705f);
        }
    }
}
