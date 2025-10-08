package fz4;

import com.tencent.mm.storage.i8;
import java.util.Comparator;

/* loaded from: classes7.dex */
public class a implements Comparator {
    public a(b bVar) {
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        i8 i8Var = (i8) obj;
        i8 i8Var2 = (i8) obj2;
        if (i8Var.getCreateTime() > i8Var2.getCreateTime()) {
            return 1;
        }
        return i8Var.getCreateTime() < i8Var2.getCreateTime() ? -1 : 0;
    }
}
