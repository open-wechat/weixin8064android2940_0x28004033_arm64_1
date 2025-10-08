package u34;

import android.os.Looper;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.b3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import rg0.j1;

/* loaded from: classes9.dex */
public class t implements wv0.b {

    /* renamed from: a, reason: collision with root package name */
    public final String f369665a;

    /* renamed from: b, reason: collision with root package name */
    public s34.b f369666b;

    /* renamed from: c, reason: collision with root package name */
    public final q3 f369667c;

    /* renamed from: d, reason: collision with root package name */
    public final HashSet f369668d = new HashSet();

    public t() {
        z7 z7VarA = z7.a(j1.u().h() + "talkroom/");
        String str = z7VarA.f199965f;
        if (str != null) {
            String strK = e8.k(str, false, false);
            if (!str.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        b3 b3Var = a3.f199467a;
        z2 z2VarO = b3Var.o(z7VarA, null);
        if (!(!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b))) {
            z2 z2VarO2 = b3Var.o(z7VarA, z2VarO);
            if (z2VarO2.a()) {
                z2VarO2.f199952a.t(z2VarO2.f199953b);
            }
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(j1.u().h() + "talkroom/");
        sb6.append("talkroomMemberList.info");
        String string = sb6.toString();
        this.f369665a = string;
        this.f369667c = new q3(Looper.getMainLooper());
        if (this.f369666b != null) {
            return;
        }
        if (!w6.k(string)) {
            this.f369666b = new s34.b();
            return;
        }
        try {
            this.f369666b = (s34.b) new s34.b().parseFrom(w6.O(string, 0, -1));
        } catch (Exception e16) {
            m2.n("MicroMsg.TalkRoomInfoListMgr", e16, "", new Object[0]);
            this.f369666b = new s34.b();
        }
    }

    public synchronized void a(wv0.a aVar) {
        this.f369668d.add(aVar);
    }

    public final void b(String str, String str2, String str3) {
        Iterator it = this.f369668d.iterator();
        while (it.hasNext()) {
            this.f369667c.post(new s(this, (wv0.a) it.next(), str, str2, str3));
        }
    }

    public synchronized boolean c(String str) {
        Iterator it = this.f369666b.f351687d.iterator();
        while (it.hasNext()) {
            s34.a aVar = (s34.a) it.next();
            if (aVar.f351684d.equals(str) && aVar.f351686f == 0) {
                return true;
            }
        }
        return false;
    }

    public synchronized LinkedList d(String str) {
        Iterator it = this.f369666b.f351687d.iterator();
        while (it.hasNext()) {
            s34.a aVar = (s34.a) it.next();
            if (aVar.f351684d.equals(str)) {
                return (LinkedList) aVar.f351685e.clone();
            }
        }
        return new LinkedList();
    }

    public final boolean e(s34.b bVar) {
        boolean zIsEmpty = bVar.f351687d.isEmpty();
        String str = this.f369665a;
        if (zIsEmpty) {
            w6.h(str);
            return true;
        }
        try {
            byte[] byteArray = bVar.toByteArray();
            w6.T(str, byteArray, 0, byteArray.length);
            return true;
        } catch (Exception e16) {
            m2.n("MicroMsg.TalkRoomInfoListMgr", e16, "", new Object[0]);
            return false;
        }
    }

    public synchronized void f(wv0.a aVar) {
        this.f369668d.remove(aVar);
    }

    public synchronized void g(String str, LinkedList linkedList, String str2, String str3, int i16) {
        if (linkedList == null) {
            linkedList = new LinkedList();
        }
        m2.j("MicroMsg.TalkRoomInfoListMgr", "updateList talk: %s,  size: %d", str, Integer.valueOf(linkedList.size()));
        LinkedList linkedList2 = (LinkedList) linkedList.clone();
        boolean zIsEmpty = linkedList2.isEmpty();
        Iterator it = this.f369666b.f351687d.iterator();
        while (it.hasNext()) {
            s34.a aVar = (s34.a) it.next();
            if (aVar.f351684d.equals(str)) {
                if (zIsEmpty) {
                    this.f369666b.f351687d.remove(aVar);
                } else {
                    aVar.f351685e = linkedList2;
                    aVar.f351686f = i16;
                }
                e(this.f369666b);
                b(str, str2, str3);
                return;
            }
        }
        if (!zIsEmpty) {
            s34.a aVar2 = new s34.a();
            aVar2.f351684d = str;
            aVar2.f351685e = linkedList2;
            aVar2.f351686f = i16;
            this.f369666b.f351687d.add(aVar2);
        }
        e(this.f369666b);
        b(str, str2, str3);
    }
}
