package fz4;

import com.tencent.mm.storage.i8;
import java.util.Comparator;

/* loaded from: classes.dex */
public final /* synthetic */ class h$$a implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        i8 i8Var = (i8) obj;
        i8 i8Var2 = (i8) obj2;
        return (int) ((i8Var != null ? i8Var.getCreateTime() : 0L) - (i8Var2 != null ? i8Var2.getCreateTime() : 0L));
    }
}
