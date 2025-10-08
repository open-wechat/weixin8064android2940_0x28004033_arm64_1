package nr3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class f extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final f f313614d = new f();

    public f() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.helper.AdCleanStorageManager$cleanPullAdRecords$2");
        com.tencent.mm.plugin.sns.storage.r0 item = (com.tencent.mm.plugin.sns.storage.r0) obj;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.helper.AdCleanStorageManager$cleanPullAdRecords$2");
        kotlin.jvm.internal.o.g(item, "item");
        com.tencent.mm.plugin.sns.storage.s0 s0VarYa = com.tencent.mm.plugin.sns.model.l4.ya();
        s0VarYa.getClass();
        SnsMethodCalculate.markStartTimeMs("deleteByItem", "com.tencent.mm.plugin.sns.storage.AdPullRecordsInfoStorage");
        String str = "DELETE FROM AdPullRecordsInfo  where rowid = " + item.systemRowid + "  and snsid = '" + item.field_snsid + "' ";
        ht4.i0 i0Var = s0VarYa.f156387d;
        com.tencent.mm.sdk.platformtools.m2.j("AdPullRecordsInfoStorage", "deleteByItem " + (i0Var != null ? i0Var.i("AdPullRecordsInfo", str) : false) + ' ' + str, null);
        SnsMethodCalculate.markEndTimeMs("deleteByItem", "com.tencent.mm.plugin.sns.storage.AdPullRecordsInfoStorage");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.helper.AdCleanStorageManager$cleanPullAdRecords$2");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.helper.AdCleanStorageManager$cleanPullAdRecords$2");
        return f0Var;
    }
}
