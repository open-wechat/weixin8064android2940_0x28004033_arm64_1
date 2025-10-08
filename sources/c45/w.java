package c45;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import n10.k0;

/* loaded from: classes7.dex */
public final class w extends c {
    @Override // c45.b
    public cn.a d(Intent intent, j10.i param) {
        kotlin.jvm.internal.o.g(intent, "intent");
        kotlin.jvm.internal.o.g(param, "param");
        ky4.b bVar = new ky4.b();
        param.a(bVar);
        Serializable serializableExtra = intent.getSerializableExtra("Retr_Msg_Id_List");
        List list = serializableExtra instanceof List ? (List) serializableExtra : null;
        bVar.r(list != null ? new LinkedList(list) : null);
        ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("Retr_File_Path_List");
        bVar.s(stringArrayListExtra != null ? new LinkedList(stringArrayListExtra) : null);
        return bVar;
    }

    @Override // c45.b
    public Class e() {
        return e45.w.class;
    }

    @Override // c45.b
    public Class f() {
        return k0.class;
    }

    @Override // c45.b
    public Class h() {
        return ky4.b.class;
    }

    @Override // c45.b
    public List j() {
        return ph5.b0.c(12);
    }

    @Override // c45.b
    public void k(Intent retransmitIntent) {
        kotlin.jvm.internal.o.g(retransmitIntent, "retransmitIntent");
        int intExtra = retransmitIntent.getIntExtra("Retr_Msg_Type", -1);
        int intExtra2 = retransmitIntent.getIntExtra("Retr_Scene", 0);
        if (intExtra == 0 && intExtra2 == 1) {
            ArrayList<String> stringArrayListExtra = retransmitIntent.getStringArrayListExtra("Retr_File_Path_List");
            m2.j("MicroMsg.ForwardMultiConfig", "preProcessRetransmitIntent filePaths:" + stringArrayListExtra, null);
            if (stringArrayListExtra == null || stringArrayListExtra.size() <= 1) {
                return;
            }
            retransmitIntent.putExtra("Retr_Msg_Type", 12);
        }
    }
}
