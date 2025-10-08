package uu4;

import com.tencent.mm.storage.i4;
import ht4.i0;
import ht4.l0;
import java.util.Iterator;

/* loaded from: classes4.dex */
public class b extends l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f376111e = {l0.getCreateSQLs(a.f376110r, "EmojiDesignerProduct")};

    /* renamed from: d, reason: collision with root package name */
    public final i0 f376112d;

    public b(i0 i0Var) {
        super(i0Var, a.f376110r, "EmojiDesignerProduct", null);
        this.f376112d = i0Var;
    }

    public void x0(i4 i4Var) {
        String[] strArr = {i4Var.f183481a + ""};
        i0 i0Var = this.f376112d;
        i0Var.delete("EmojiDesignerProduct", "designerUin=? ", strArr);
        Iterator it = i4Var.f183482b.iterator();
        while (it.hasNext()) {
            i0Var.c("EmojiDesignerProduct", "", ((a) it.next()).convertTo());
        }
    }
}
