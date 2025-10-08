package hw2;

import android.database.Cursor;
import bv4.n0;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import cw2.m0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import nt0.kc;
import ph5.q0;
import r53.i3;
import rg0.j1;

@cv4.b
/* loaded from: classes7.dex */
public final class x extends bv4.w implements dw2.y {

    /* renamed from: d */
    public final ConcurrentHashMap f265443d = new ConcurrentHashMap();

    public void aa(String str) {
        if (str == null || str.length() == 0) {
            m2.e("GameLife.ContactService", "checkContactExpired userName empty", null);
            return;
        }
        m mVarGa = ga(str);
        if (mVarGa == null) {
            m2.e("GameLife.ContactService", "checkContactExpired contact null username:%s", str);
            return;
        }
        long jC = kc.c() - mVarGa.field_updateTime;
        if (jC >= 86400000) {
            m2.j("GameLife.ContactService", "[checkContactExpired] diff:" + jC + " limit:86400000 username:" + str, null);
            List listC = ph5.b0.c(str);
            new fw2.d(new LinkedList(listC)).j().H(new u(listC, q.f265428a, new HashMap(), this));
        }
    }

    public void da(String username, dw2.x callback) {
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(callback, "callback");
        fa(ph5.c0.k(username), callback);
    }

    public void fa(List list, dw2.x callback) {
        ConcurrentHashMap concurrentHashMap;
        String string;
        kotlin.jvm.internal.o.g(callback, "callback");
        if (list == null || list.isEmpty()) {
            callback.a(q0.f327432d);
            return;
        }
        t tVar = new t(list, callback);
        HashMap map = new HashMap();
        LinkedList linkedList = new LinkedList();
        Iterator it = list.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            concurrentHashMap = this.f265443d;
            if (!zHasNext) {
                break;
            }
            String str = (String) it.next();
            if (str.length() == 0) {
                map.put("", new m());
            } else {
                m mVar = (m) concurrentHashMap.get(str);
                if (mVar != null) {
                    map.put(str, mVar);
                } else {
                    linkedList.add(str);
                }
            }
        }
        if (linkedList.isEmpty()) {
            tVar.a(map);
            return;
        }
        s sVar = new s(map, this, tVar);
        a0 a0VarSa = ((m0) n0.c(m0.class)).sa();
        StringBuilder sb6 = new StringBuilder("SELECT *, rowid FROM GameLifeContact WHERE username IN ");
        if (linkedList.isEmpty()) {
            string = "()";
        } else {
            StringBuilder sb7 = new StringBuilder("(");
            int size = linkedList.size() - 1;
            for (int i16 = 0; i16 < size; i16++) {
                sb7.append("'");
                sb7.append((String) linkedList.get(i16));
                sb7.append("',");
            }
            sb7.append("'");
            sb7.append((String) linkedList.get(linkedList.size() - 1));
            sb7.append("')");
            string = sb7.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
        }
        sb6.append(string);
        String string2 = sb6.toString();
        HashMap map2 = new HashMap();
        Cursor cursorA = a0VarSa.f265401d.a(string2, null, 2);
        try {
            if (cursorA.moveToFirst()) {
                while (!cursorA.isAfterLast()) {
                    m mVar2 = new m();
                    mVar2.convertFrom(cursorA);
                    String field_username = mVar2.field_username;
                    kotlin.jvm.internal.o.f(field_username, "field_username");
                    map2.put(field_username, mVar2);
                    cursorA.moveToNext();
                }
            }
            ai5.b.a(cursorA, null);
            for (m mVar3 : map2.values()) {
                String strY0 = mVar3.y0();
                concurrentHashMap.put(strY0, mVar3);
                ((u1) ((i3) j1.s(i3.class))).fa().k0(strY0);
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : linkedList) {
                if (!map2.containsKey((String) obj)) {
                    arrayList.add(obj);
                }
            }
            sVar.invoke(map2, arrayList);
        } finally {
        }
    }

    public m ga(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        ConcurrentHashMap concurrentHashMap = this.f265443d;
        m mVar = (m) concurrentHashMap.get(str);
        if (mVar != null) {
            return mVar;
        }
        m mVarX0 = ((m0) n0.c(m0.class)).sa().x0(str);
        if (mVarX0 == null) {
            return null;
        }
        String strY0 = mVarX0.y0();
        concurrentHashMap.put(strY0, mVarX0);
        ((u1) ((i3) j1.s(i3.class))).fa().k0(strY0);
        return mVarX0;
    }

    public void ma(String username, dw2.v callback) {
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(callback, "callback");
        if (username.length() == 0) {
            m2.e("GameLife.ContactService", "isBlackListAssociateWithWAGame username null!", null);
            callback.a(false, false);
        }
        m2.j("GameLife.ContactService", "isBlackListAssociateWithWAGame username:%s", username);
        new fw2.a(username).j().H(new v(username, callback));
    }

    public void sa(String str, boolean z16, boolean z17, dw2.w wVar) {
        if (!(str == null || str.length() == 0)) {
            m2.j("GameLife.ContactService", "setBlackListAssociateWithWAGame username:%s,setBlack:%b,isAssociate:%b", str, Boolean.valueOf(z16), Boolean.valueOf(z17));
            new fw2.e(str, z16, z17).j().H(new w(wVar));
        } else {
            m2.e("GameLife.ContactService", "setBlackListAssociateWithWAGame username null!", null);
            if (wVar != null) {
                wVar.a(false);
            }
        }
    }
}
