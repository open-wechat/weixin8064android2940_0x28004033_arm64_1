package f93;

import bv4.n0;
import com.tencent.mars.smc.IDKey;
import com.tencent.mm.autogen.mmdata.rpt.MultiTaskEduStruct;
import com.tencent.mm.autogen.mmdata.rpt.MultiTaskItemActionStruct;
import com.tencent.mm.autogen.mmdata.rpt.MultiTaskItemAddStruct;
import com.tencent.mm.autogen.mmdata.rpt.MultiTaskItemPageBrowseStruct;
import com.tencent.mm.autogen.mmdata.rpt.MultiTaskPageActionStruct;
import com.tencent.mm.plugin.multitask.i1;
import com.tencent.mm.plugin.multitask.j0;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.plugin.report.service.g0;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.o;
import nt0.kc;
import wq4.ag4;
import wq4.bg4;
import wq4.cg4;
import wq4.dg4;
import wq4.zf4;

/* loaded from: classes9.dex */
public final class d {

    /* renamed from: a */
    public static final d f227531a = new d();

    /* renamed from: b */
    public static final HashMap f227532b = new HashMap();

    public final long a(int i16) {
        if (!((i1) ((j0) n0.c(j0.class))).ga()) {
            if (i16 == 1) {
                return 2L;
            }
            if (i16 == 2) {
                return 1L;
            }
            if (i16 == 3) {
                return 4L;
            }
            if (i16 == 4) {
                return 3L;
            }
            if (i16 != 5) {
                if (i16 != 8) {
                    if (i16 != 22) {
                        return i16 != 25 ? -1L : 5L;
                    }
                    return 8L;
                }
                return 6L;
            }
            return 0L;
        }
        if (i16 == 1) {
            return 15L;
        }
        if (i16 == 2) {
            return 14L;
        }
        if (i16 == 3) {
            return 11L;
        }
        if (i16 == 4) {
            return 12L;
        }
        if (i16 != 5) {
            if (i16 != 8) {
                switch (i16) {
                    case 22:
                        return 16L;
                    case 23:
                        return 19L;
                    case 24:
                        return 20L;
                    case 25:
                        return 17L;
                    case 26:
                        return 13L;
                    case 27:
                        return 18L;
                    default:
                        return -1L;
                }
            }
            return 6L;
        }
        return 0L;
    }

    public final void b(ag4 ag4Var) {
        if (ag4Var != null) {
            MultiTaskEduStruct multiTaskEduStruct = new MultiTaskEduStruct();
            multiTaskEduStruct.f56457d = ag4Var.getLong(1);
            multiTaskEduStruct.f56458e = ag4Var.getLong(2);
            multiTaskEduStruct.f56459f = ag4Var.getLong(3);
            multiTaskEduStruct.f56460g = ag4Var.getLong(4);
            multiTaskEduStruct.k();
        }
    }

    public final void c(MultiTaskInfo multiTaskInfo, long j16, long j17, String str, dg4 dg4Var) {
        bg4 bg4Var;
        if (multiTaskInfo != null) {
            MultiTaskItemActionStruct multiTaskItemActionStruct = new MultiTaskItemActionStruct();
            int i16 = 1;
            multiTaskItemActionStruct.f56463f = multiTaskItemActionStruct.b("ItemId", multiTaskInfo.field_id, true);
            multiTaskItemActionStruct.f56462e = f227531a.a(multiTaskInfo.field_type);
            multiTaskItemActionStruct.f56461d = multiTaskItemActionStruct.b("ContextId", dg4Var != null ? dg4Var.getString(0) : null, true);
            multiTaskItemActionStruct.f56464g = j16;
            multiTaskItemActionStruct.f56465h = kc.c();
            multiTaskItemActionStruct.f56466i = j17;
            multiTaskItemActionStruct.f56467j = multiTaskItemActionStruct.b("ItemSubId", str, true);
            String field_id = multiTaskInfo.field_id;
            o.f(field_id, "field_id");
            HashMap map = f227532b;
            Long lValueOf = !map.containsKey(field_id) ? Long.valueOf(kc.c()) : (Long) map.get(field_id);
            multiTaskItemActionStruct.f56468k = lValueOf != null ? lValueOf.longValue() : kc.c();
            multiTaskItemActionStruct.f56469l = multiTaskInfo.field_createTime;
            if (dg4Var != null && (bg4Var = (bg4) dg4Var.getCustom(7)) != null && ((int) bg4Var.getLong(0)) != 1 && ((int) bg4Var.getLong(0)) == 7) {
                i16 = 2;
            }
            multiTaskItemActionStruct.f56470m = i16;
            multiTaskItemActionStruct.k();
        }
    }

    public final void d(MultiTaskInfo multiTaskInfo, long j16, long j17, String str, String str2) {
        if (multiTaskInfo != null) {
            MultiTaskItemAddStruct multiTaskItemAddStruct = new MultiTaskItemAddStruct();
            multiTaskItemAddStruct.f56471d = multiTaskItemAddStruct.b("ItemId", multiTaskInfo.field_id, true);
            multiTaskItemAddStruct.f56472e = f227531a.a(multiTaskInfo.field_type);
            multiTaskItemAddStruct.f56473f = j16;
            multiTaskItemAddStruct.f56474g = j17;
            multiTaskItemAddStruct.f56475h = multiTaskItemAddStruct.b("ContextId", str, true);
            multiTaskItemAddStruct.f56476i = multiTaskItemAddStruct.b("ItemSubId", str2, true);
            multiTaskItemAddStruct.k();
        }
    }

    public final void e(dg4 dg4Var) {
        bg4 bg4Var;
        if (dg4Var == null || (bg4Var = (bg4) dg4Var.getCustom(7)) == null) {
            return;
        }
        MultiTaskPageActionStruct multiTaskPageActionStruct = new MultiTaskPageActionStruct();
        multiTaskPageActionStruct.f56483e = multiTaskPageActionStruct.b("ContextId", dg4Var.getString(0), true);
        multiTaskPageActionStruct.f56482d = bg4Var.getLong(0);
        multiTaskPageActionStruct.f56484f = bg4Var.getLong(1);
        multiTaskPageActionStruct.f56485g = bg4Var.getLong(2);
        multiTaskPageActionStruct.f56486h = bg4Var.getLong(3);
        multiTaskPageActionStruct.f56487i = bg4Var.getLong(4);
        multiTaskPageActionStruct.f56488j = bg4Var.getLong(5);
        multiTaskPageActionStruct.f56489k = bg4Var.getLong(6);
        multiTaskPageActionStruct.k();
    }

    public final void f(dg4 dg4Var) {
        zf4 zf4Var;
        if (dg4Var == null || (zf4Var = (zf4) dg4Var.getCustom(5)) == null) {
            return;
        }
        MultiTaskItemPageBrowseStruct multiTaskItemPageBrowseStruct = new MultiTaskItemPageBrowseStruct();
        multiTaskItemPageBrowseStruct.f56478e = multiTaskItemPageBrowseStruct.b("ItemId", dg4Var.getString(2), true);
        multiTaskItemPageBrowseStruct.f56479f = f227531a.a(dg4Var.getInteger(3));
        multiTaskItemPageBrowseStruct.f56477d = multiTaskItemPageBrowseStruct.b("ContextId", dg4Var.getString(0), true);
        multiTaskItemPageBrowseStruct.f56480g = multiTaskItemPageBrowseStruct.b("ItemSubId", dg4Var.getString(4), true);
        multiTaskItemPageBrowseStruct.f56481h = zf4Var.getLong(1);
        multiTaskItemPageBrowseStruct.k();
    }

    public final void g(int i16, cg4 cg4Var) {
        if (cg4Var != null) {
            d dVar = f227531a;
            if (i16 == 1) {
                dVar.h(10, cg4Var.getLong(0), cg4Var.getBoolean(1));
                return;
            }
            if (i16 != 2) {
                if (i16 == 3) {
                    dVar.h(20, cg4Var.getLong(0), cg4Var.getBoolean(1));
                    return;
                }
                if (i16 == 4) {
                    dVar.h(15, cg4Var.getLong(0), cg4Var.getBoolean(1));
                    return;
                }
                if (i16 == 5) {
                    dVar.h(0, cg4Var.getLong(0), cg4Var.getBoolean(1));
                    return;
                }
                if (i16 == 8) {
                    dVar.h(30, cg4Var.getLong(0), cg4Var.getBoolean(1));
                    return;
                } else if (i16 == 22 || i16 == 25) {
                    dVar.h(25, cg4Var.getLong(0), cg4Var.getBoolean(1));
                    return;
                } else if (i16 != 26) {
                    return;
                }
            }
            dVar.h(5, cg4Var.getLong(0), cg4Var.getBoolean(1));
        }
    }

    public final void h(int i16, long j16, boolean z16) {
        if (j16 <= 0 || j16 > 30000) {
            return;
        }
        if (i16 == -1 || i16 == 0 || i16 == 5 || i16 == 10 || i16 == 15 || i16 == 20 || i16 == 25 || i16 == 30) {
            IDKey iDKey = new IDKey();
            iDKey.SetID(1627);
            iDKey.SetKey(i16 + 1);
            iDKey.SetValue(j16);
            IDKey iDKey2 = new IDKey();
            iDKey2.SetID(1627);
            iDKey2.SetKey(i16 + 2);
            iDKey2.SetValue(1L);
            ArrayList arrayList = new ArrayList();
            arrayList.add(iDKey);
            arrayList.add(iDKey2);
            if (!z16) {
                IDKey iDKey3 = new IDKey();
                iDKey3.SetID(1627);
                iDKey3.SetKey(i16 + 3);
                iDKey3.SetValue(1L);
                arrayList.add(iDKey3);
            }
            g0.INSTANCE.j(arrayList, false, false);
        }
    }
}
