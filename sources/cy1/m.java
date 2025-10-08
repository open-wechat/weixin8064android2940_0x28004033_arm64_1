package cy1;

import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import java.util.LinkedList;
import wq4.zo5;

/* loaded from: classes14.dex */
public abstract class m {

    /* renamed from: a */
    public static final l f206832a = new l(null);

    public static final void a(String str) {
        l lVar = f206832a;
        if (str == null) {
            return;
        }
        zo5 zo5VarA = lVar.a();
        if (zo5VarA == null) {
            zo5VarA = new zo5();
        }
        int size = zo5VarA.f416278d.size();
        LinkedList linkedList = zo5VarA.f416278d;
        if (size > 100) {
            linkedList.removeFirst();
            linkedList.addLast(str);
        } else {
            linkedList.addLast(str);
        }
        if (linkedList.isEmpty()) {
            return;
        }
        try {
            byte[] byteArray = zo5VarA.toByteArray();
            if (byteArray == null) {
                return;
            }
            gx1.c.d("mmkv_sionId_table_hell", byteArray);
        } catch (IOException e16) {
            m2.n("HABBYGE-MALI.FuzzyMatchedBackup", e16, "SessionTable, _write: %s", e16.getMessage());
        }
    }

    public static final String b() {
        zo5 zo5VarA = f206832a.a();
        if (zo5VarA == null) {
            return null;
        }
        LinkedList linkedList = zo5VarA.f416278d;
        if (linkedList.isEmpty()) {
            return null;
        }
        return (String) linkedList.getLast();
    }
}
