package sb2;

import android.content.Context;
import com.tencent.mm.R;
import java.util.Iterator;
import java.util.LinkedList;
import md2.k4;
import qb2.fd;
import qb2.tc;
import wq4.eb1;
import wq4.g06;
import wq4.ry1;
import wq4.xa1;

/* loaded from: classes3.dex */
public final class b extends p2 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(r62.a commentItemDependency) {
        super(commentItemDependency);
        kotlin.jvm.internal.o.g(commentItemDependency, "commentItemDependency");
    }

    @Override // sb2.p2, r62.h
    public void c(Context context, od2.b2 holder, fd msg, int i16) throws Exception {
        String string;
        String string2;
        String str;
        String string3;
        LinkedList list;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(msg, "msg");
        Object objB = msg.B();
        eb1 eb1Var = objB instanceof eb1 ? (eb1) objB : null;
        if (eb1Var != null) {
            Context context2 = holder.itemView.getContext();
            int integer = eb1Var.getInteger(0);
            String str2 = "";
            if (integer == 1) {
                Object[] objArr = new Object[1];
                ry1 ry1Var = (ry1) eb1Var.getCustom(1);
                if (ry1Var != null && (string2 = ry1Var.getString(10)) != null) {
                    str2 = string2;
                }
                objArr[0] = str2;
                string = context2.getString(R.string.mp8, objArr);
            } else if (integer != 2) {
                str = "";
                kotlin.jvm.internal.o.d(str);
                kotlin.jvm.internal.o.d(context2);
                p2.r(this, msg, context2, holder, str, null, 16, null);
            } else {
                LinkedList linkedList = new LinkedList();
                ry1 ry1Var2 = (ry1) eb1Var.getCustom(1);
                if (ry1Var2 != null && (list = ry1Var2.getList(5)) != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        linkedList.addAll(((g06) it.next()).getList(7));
                    }
                }
                Object[] objArr2 = new Object[2];
                ry1 ry1Var3 = (ry1) eb1Var.getCustom(1);
                if (ry1Var3 != null && (string3 = ry1Var3.getString(10)) != null) {
                    str2 = string3;
                }
                objArr2[0] = str2;
                k4 k4Var = k4.f304092a;
                kotlin.jvm.internal.o.d(context2);
                objArr2[1] = k4Var.M0(context2, linkedList);
                string = context2.getString(R.string.mpe, objArr2);
            }
            str = string;
            kotlin.jvm.internal.o.d(str);
            kotlin.jvm.internal.o.d(context2);
            p2.r(this, msg, context2, holder, str, null, 16, null);
        }
        holder.f318003f.setBackground(context.getResources().getDrawable(R.drawable.cu_));
    }

    @Override // r62.h
    public fd d(xa1 msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        return new tc(msg);
    }

    @Override // r62.h
    public int m() {
        return 20120;
    }
}
