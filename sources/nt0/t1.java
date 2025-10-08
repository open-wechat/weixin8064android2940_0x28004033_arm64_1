package nt0;

import java.util.LinkedList;
import java.util.List;

@cv4.b
/* loaded from: classes4.dex */
public class t1 extends bv4.w implements ao1.e {
    public boolean aa(String str) {
        List listM = s1.m(str);
        LinkedList linkedList = new LinkedList();
        if (listM != null) {
            linkedList.addAll(listM);
        }
        linkedList.remove(rg0.j1.u().d().l(2, null));
        com.tencent.mm.storage.f2 f2VarA = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a();
        com.tencent.mm.storage.e2 e2VarG1 = f2VarA.g1(str);
        LinkedList linkedList2 = new LinkedList();
        for (int i16 = 0; i16 < linkedList.size(); i16++) {
            linkedList2.add((String) linkedList.get(i16));
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0("")) {
            e2VarG1.field_roomowner = "";
        }
        e2VarG1.Z0(linkedList2);
        e2VarG1.field_displayname = s1.j(linkedList2, str);
        e2VarG1.field_memberCount = linkedList2.size();
        return f2VarA.replace(e2VarG1);
    }
}
