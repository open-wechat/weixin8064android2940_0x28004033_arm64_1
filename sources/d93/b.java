package d93;

import android.database.Cursor;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.sdk.storage.mvvm.MvvmStorage;
import gl.a8;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kt4.e;
import lt4.d0;
import lt4.i;
import lt4.i0;
import ph5.p0;
import rg0.j1;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007"}, d2 = {"Ld93/b;", "Lcom/tencent/mm/sdk/storage/mvvm/MvvmStorage;", "Lcom/tencent/mm/plugin/multitask/model/MultiTaskInfo;", "Ljt4/b;", "dbProvider", "<init>", "(Ljt4/b;)V", "plugin-multitask_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class b extends MvvmStorage<MultiTaskInfo> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(jt4.b dbProvider) {
        super(dbProvider);
        o.g(dbProvider, "dbProvider");
    }

    @Override // ht4.a1
    public e A3() {
        return new e();
    }

    public final boolean L3(MultiTaskInfo item) {
        o.g(item, "item");
        if (!j1.a()) {
            return false;
        }
        if (O3(item.field_type)) {
            return true;
        }
        if (!(MvvmStorage.F3(this, item, false, false, 4, null) > 0)) {
            return MvvmStorage.I3(this, item, false, false, false, 14, null);
        }
        boolean zI3 = MvvmStorage.I3(this, item, false, false, false, 12, null);
        if (!zI3) {
            return zI3;
        }
        c cVar = c.f209241g;
        c cVar2 = c.f209241g;
        String field_id = item.field_id;
        o.f(field_id, "field_id");
        kt4.c cVar3 = new kt4.c(cVar2, field_id, "MicroMsg.MultiTask.MultiTaskLiveStorage");
        cVar3.f294028d = item;
        C3().notify(cVar3);
        return zI3;
    }

    public final MultiTaskInfo M3(String id6, int i16) {
        o.g(id6, "id");
        if (!j1.a()) {
            return null;
        }
        i0 i0Var = a8.f248247m;
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        LinkedList linkedList3 = new LinkedList();
        i iVarD = a8.f248248n.j(id6).d(a8.f248249o.i(Integer.valueOf(i16)));
        d0 d0VarG = a8.f248247m.g(linkedList);
        d0VarG.f300465d = iVarD;
        d0VarG.d(linkedList2);
        d0VarG.b(linkedList3);
        return (MultiTaskInfo) d0VarG.a().o(this.f182664g.L2(), MultiTaskInfo.class);
    }

    public final List N3(c93.b bVar) {
        Cursor cursorJ;
        if (!j1.a()) {
            List list = p0.f327427d;
            if (bVar != null) {
                bVar.a(list);
            }
            return list;
        }
        ArrayList arrayList = new ArrayList();
        ht4.i0 i0VarL2 = this.f182664g.L2();
        if (i0VarL2 != null && (cursorJ = i0VarL2.j("SELECT * FROM MultiTaskInfo ORDER BY createTime DESC;", null)) != null) {
            while (cursorJ.moveToNext()) {
                try {
                    MultiTaskInfo multiTaskInfo = new MultiTaskInfo();
                    multiTaskInfo.convertFrom(cursorJ);
                    arrayList.add(multiTaskInfo);
                } finally {
                }
            }
            ai5.b.a(cursorJ, null);
        }
        if (bVar != null) {
            bVar.a(arrayList);
        }
        return arrayList;
    }

    public final boolean O3(int i16) {
        return i16 == 24 || i16 == 23 || i16 == 25 || i16 == 27;
    }
}
