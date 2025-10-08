package bu2;

import android.database.Cursor;
import bv4.n0;
import com.tencent.mm.plugin.game.autogen.chatroom.ChatroomUserData;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@cv4.b
/* loaded from: classes9.dex */
public class d extends bv4.w implements du2.g {

    /* renamed from: d, reason: collision with root package name */
    public final Map f18029d = new ConcurrentHashMap();

    public void aa(String str, du2.f fVar) {
        da(Arrays.asList(str), fVar);
    }

    public void da(List list, du2.f fVar) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        Map map;
        a aVar = new a(this, fVar);
        HashMap map2 = new HashMap();
        if (x8.L0(list)) {
            aVar.a(map2);
            return;
        }
        LinkedList linkedList = new LinkedList();
        Iterator it = list.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            map = this.f18029d;
            if (!zHasNext) {
                break;
            }
            String str = (String) it.next();
            du2.h hVar = (du2.h) ((ConcurrentHashMap) map).get(str);
            if (hVar != null) {
                map2.put(str, hVar);
            } else {
                linkedList.add(str);
            }
        }
        if (x8.L0(linkedList)) {
            aVar.a(map2);
            return;
        }
        hu2.f fVarAa = ((j0) n0.c(j0.class)).aa();
        fVarAa.getClass();
        String str2 = "SELECT * FROM GameChatRoomContact WHERE userName IN " + y.d(linkedList);
        HashMap map3 = new HashMap();
        Cursor cursorA = fVarAa.f265241d.a(str2, null, 2);
        try {
            if (cursorA.moveToFirst()) {
                while (!cursorA.isAfterLast()) {
                    hu2.e eVar = new hu2.e();
                    eVar.convertFrom(cursorA);
                    String field_userName = eVar.field_userName;
                    kotlin.jvm.internal.o.f(field_userName, "field_userName");
                    map3.put(field_userName, eVar);
                    cursorA.moveToNext();
                }
            }
            ai5.b.a(cursorA, null);
            map2.putAll(map3);
            for (Map.Entry entry : map3.entrySet()) {
                String str3 = (String) entry.getKey();
                if (linkedList.contains(str3)) {
                    linkedList.remove(str3);
                    ((ConcurrentHashMap) map).put(str3, (du2.h) entry.getValue());
                }
            }
            if (x8.L0(linkedList)) {
                aVar.a(map2);
            } else {
                ga(linkedList, new b(this, map2, aVar));
            }
        } finally {
        }
    }

    public du2.h fa(String str) {
        if (x8.K0(str)) {
            return null;
        }
        Map map = this.f18029d;
        du2.h hVar = (du2.h) ((ConcurrentHashMap) map).get(str);
        if (hVar != null) {
            return hVar;
        }
        du2.h hVarX0 = ((j0) n0.c(j0.class)).aa().x0(str);
        if (hVarX0 != null) {
            ((ConcurrentHashMap) map).put(str, hVarX0);
        }
        return hVarX0;
    }

    public final void ga(List list, du2.f fVar) {
        if (!x8.L0(list)) {
            new eu2.d(new LinkedList(list)).j().H(new c(this, new HashMap(), list, fVar));
        } else if (fVar != null) {
            fVar.a(null);
        }
    }

    public void ma(ChatroomUserData chatroomUserData) {
        if (((j0) n0.c(j0.class)).aa().G0(w.a(chatroomUserData))) {
            ((ConcurrentHashMap) this.f18029d).put(chatroomUserData.username, ((j0) n0.c(j0.class)).aa().x0(chatroomUserData.username));
        }
    }
}
