package c45;

import android.content.Intent;
import java.io.Serializable;
import java.util.LinkedList;
import java.util.List;
import n10.j0;

/* loaded from: classes7.dex */
public final class x extends c {
    @Override // c45.b
    public cn.a d(Intent intent, j10.i param) {
        kotlin.jvm.internal.o.g(intent, "intent");
        kotlin.jvm.internal.o.g(param, "param");
        ky4.a aVar = new ky4.a();
        boolean z16 = true;
        aVar.set(aVar.f25376d + 1, (String) ((oh5.n) param.f275918e).getValue());
        Serializable serializableExtra = intent.getSerializableExtra("Retr_Msg_Id_List");
        List list = serializableExtra instanceof List ? (List) serializableExtra : null;
        aVar.o(list != null ? new LinkedList(list) : null);
        LinkedList linkedListK = aVar.k();
        if (linkedListK != null && !linkedListK.isEmpty()) {
            z16 = false;
        }
        if (z16) {
            LinkedList linkedList = new LinkedList();
            linkedList.add(Long.valueOf(param.b()));
            aVar.o(linkedList);
        }
        return aVar;
    }

    @Override // c45.b
    public Class e() {
        return e45.v.class;
    }

    @Override // c45.b
    public Class f() {
        return j0.class;
    }

    @Override // c45.b
    public int g() {
        return 49;
    }

    @Override // c45.b
    public Class h() {
        return ky4.a.class;
    }

    @Override // c45.b
    public List j() {
        return ph5.b0.c(13);
    }
}
