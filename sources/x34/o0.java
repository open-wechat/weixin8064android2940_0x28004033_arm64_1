package x34;

import android.database.Cursor;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.eg4;

/* loaded from: classes9.dex */
public final class o0 extends ht4.l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f419885e = {ht4.l0.getCreateSQLs(MultiTaskInfo.A, "TaskBarInfo")};

    /* renamed from: d, reason: collision with root package name */
    public final ht4.i0 f419886d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(ht4.i0 db6) {
        super(db6, MultiTaskInfo.A, "TaskBarInfo", null);
        kotlin.jvm.internal.o.g(db6, "db");
        this.f419886d = db6;
    }

    @Override // ht4.l0, ht4.g0
    /* renamed from: G0, reason: merged with bridge method [inline-methods] */
    public boolean insert(MultiTaskInfo item) {
        kotlin.jvm.internal.o.g(item, "item");
        m2.j("MicroMsg.TaskBarStorage", "insert:" + item.field_type + ' ' + item.field_id + ' ' + item.E0().getString(1), null);
        byte[] bArr = item.field_data;
        if ((bArr != null ? bArr.length : 0) <= 0) {
            m2.s("MicroMsg.TaskBarStorage", "empty data!", null);
        }
        boolean zInsertNotify = insertNotify(item, false);
        doNotify("single", 2, item);
        return zInsertNotify;
    }

    @Override // ht4.l0, ht4.g0
    /* renamed from: O0, reason: merged with bridge method [inline-methods] */
    public boolean update(MultiTaskInfo multiTaskInfo, String... keys) {
        byte[] bArr;
        eg4 eg4VarE0;
        kotlin.jvm.internal.o.g(keys, "keys");
        StringBuilder sb6 = new StringBuilder("update:");
        sb6.append(multiTaskInfo != null ? Integer.valueOf(multiTaskInfo.field_type) : null);
        sb6.append(' ');
        sb6.append(multiTaskInfo != null ? multiTaskInfo.field_id : null);
        sb6.append(' ');
        sb6.append((multiTaskInfo == null || (eg4VarE0 = multiTaskInfo.E0()) == null) ? null : eg4VarE0.getString(1));
        m2.j("MicroMsg.TaskBarStorage", sb6.toString(), null);
        if (((multiTaskInfo == null || (bArr = multiTaskInfo.field_data) == null) ? 0 : bArr.length) <= 0) {
            m2.s("MicroMsg.TaskBarStorage", "empty data!", null);
        }
        if (multiTaskInfo == null) {
            return false;
        }
        boolean zUpdateNotify = updateNotify(multiTaskInfo, false, new String[0]);
        doNotify("single", 3, multiTaskInfo);
        return zUpdateNotify;
    }

    public final MultiTaskInfo x0(String id6) {
        MultiTaskInfo multiTaskInfo;
        kotlin.jvm.internal.o.g(id6, "id");
        Cursor cursorJ = this.f419886d.j("SELECT * FROM TaskBarInfo WHERE id = ?;", new String[]{id6});
        if (cursorJ.moveToNext()) {
            multiTaskInfo = new MultiTaskInfo();
            multiTaskInfo.convertFrom(cursorJ);
        } else {
            multiTaskInfo = null;
        }
        cursorJ.close();
        return multiTaskInfo;
    }
}
