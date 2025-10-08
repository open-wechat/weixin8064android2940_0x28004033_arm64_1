package fk2;

import com.tencent.mm.plugin.finder.storage.e30;
import java.util.Vector;

/* loaded from: classes2.dex */
public final class y {

    /* renamed from: a, reason: collision with root package name */
    public static final y f230689a = new y();

    /* renamed from: b, reason: collision with root package name */
    public static final Vector f230690b = new Vector();

    /* renamed from: c, reason: collision with root package name */
    public static final im2.t0 f230691c = new x();

    public final void a(e30 draftItem) {
        kotlin.jvm.internal.o.g(draftItem, "draftItem");
        try {
            draftItem.F0();
            e30 e30Var = new e30();
            e30Var.field_localId = draftItem.field_localId;
            e30Var.field_createTime = draftItem.field_createTime;
            e30Var.field_localFlag = draftItem.field_localFlag;
            e30Var.field_finderItem = draftItem.field_finderItem;
            e30Var.field_objectType = draftItem.field_objectType;
            e30Var.field_postIntent = draftItem.field_postIntent;
            e30Var.field_originMvInfo = draftItem.field_originMvInfo;
            e30Var.field_objectId = draftItem.field_objectId;
            e30Var.field_markDeleted = draftItem.field_markDeleted;
            e30Var.field_version = draftItem.field_version;
            e30Var.field_dbversion = draftItem.field_dbversion;
            Vector vector = f230690b;
            ph5.h0.A(vector, new w(e30Var));
            vector.add(e30Var);
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x03e0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(com.tencent.mm.plugin.finder.storage.FinderItem r40, boolean r41) throws org.json.JSONException, java.lang.IllegalAccessException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 1619
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fk2.y.b(com.tencent.mm.plugin.finder.storage.FinderItem, boolean):void");
    }
}
