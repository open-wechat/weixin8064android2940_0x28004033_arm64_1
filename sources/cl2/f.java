package cl2;

import android.util.Base64;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import rg0.j1;
import wq4.nq2;
import wq4.z41;

/* loaded from: classes.dex */
public final class f extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ h f24672d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(h hVar) {
        super(1);
        this.f24672d = hVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String username;
        z41 it = (z41) obj;
        kotlin.jvm.internal.o.g(it, "it");
        LinkedList list = it.getList(1);
        h hVar = this.f24672d;
        if (list != null) {
            hVar.getClass();
            list.size();
        }
        ArrayList arrayList = hVar.f24683a;
        arrayList.clear();
        if (list != null) {
            Iterator it5 = list.iterator();
            while (it5.hasNext()) {
                FinderContact finderContact = (FinderContact) ((nq2) it5.next()).getCustom(0);
                if (finderContact == null || (username = finderContact.getUsername()) == null) {
                    username = "";
                }
                arrayList.add(username);
            }
        }
        ArrayList arrayList2 = hVar.f24683a;
        arrayList2.size();
        String strC1 = x8.c1(arrayList2, ",");
        String strM0 = k12.b.f285577e.m0();
        Charset charset = wk5.c.f393260a;
        byte[] bytes = strM0.getBytes(charset);
        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        String strEncodeToString = Base64.encodeToString(bytes, 0);
        kotlin.jvm.internal.o.f(strEncodeToString, "encodeToString(...)");
        StringBuilder sb6 = new StringBuilder();
        sb6.append(j1.u().h() + "finder/black_list/");
        sb6.append(strEncodeToString);
        String string = sb6.toString();
        kotlin.jvm.internal.o.d(strC1);
        byte[] bytes2 = strC1.getBytes(charset);
        kotlin.jvm.internal.o.f(bytes2, "getBytes(...)");
        w6.T(string, bytes2, 0, bytes2.length);
        return oh5.f0.f319900a;
    }
}
