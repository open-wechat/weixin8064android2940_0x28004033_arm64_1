package v14;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import ph5.n0;
import rg0.j1;
import wq4.d26;
import wq4.l26;
import wq4.nh5;
import wq4.o16;
import wq4.x16;

/* loaded from: classes4.dex */
public final class d0 {
    public d0(kotlin.jvm.internal.i iVar) {
    }

    public final void a(int i16) {
        LinkedList linkedList;
        x16 x16Var;
        LinkedList linkedList2;
        x16 x16Var2;
        LinkedList linkedList3;
        x16 x16Var3;
        v vVar = w.f377876t;
        e24.j jVarR0 = vVar.i().R0(i16);
        String str = new SimpleDateFormat("yyyy-MM-dd").format(new Date(((jVarR0 != null ? Integer.valueOf(jVarR0.field_createTime) : null) != null ? r4.intValue() : 0L) * 1000));
        kotlin.jvm.internal.o.f(str, "format(...)");
        e24.l lVarI = vVar.i();
        lVarI.f218065h.delete("MMStoryInfo", e24.j.N + "=?", new String[]{"" + i16});
        e24.j jVarB = e0.f377849a.b(vVar.e());
        l26 l26VarG0 = jVarB.G0();
        o16 o16Var = l26VarG0.f403696h;
        String str2 = (o16Var == null || (linkedList3 = o16Var.f406187e) == null || (x16Var3 = (x16) n0.Y(linkedList3, 0)) == null) ? null : x16Var3.f413921h;
        o16 o16Var2 = l26VarG0.f403696h;
        String str3 = (o16Var2 == null || (linkedList2 = o16Var2.f406187e) == null || (x16Var2 = (x16) n0.Y(linkedList2, 0)) == null) ? null : x16Var2.f413919f;
        o16 o16Var3 = l26VarG0.f403696h;
        a0.f377843a.a(vVar.e(), jVarB.field_storyID, jVarB.field_createTime, str2, str3, (long) (((o16Var3 == null || (linkedList = o16Var3.f406187e) == null || (x16Var = (x16) n0.Y(linkedList, 0)) == null) ? 0.0f : x16Var.f413936z) * 1000));
        e24.h hVarX0 = vVar.h().x0(str);
        if (hVarX0 != null) {
            int i17 = hVarX0.field_count - 1;
            hVarX0.field_count = i17;
            if (i17 <= 0) {
                vVar.h().f218050d.delete("MMStoryHistoryItem", "date=?", new String[]{str});
                return;
            }
            String str4 = jVarR0 != null ? jVarR0.field_userName : null;
            if (str4 != null) {
                ArrayList arrayList = (ArrayList) vVar.i().m1(str4, (int) (new SimpleDateFormat("yyyy-MM-dd").parse(str).getTime() / 1000));
                if (!arrayList.isEmpty()) {
                    ((e24.j) arrayList.get(0)).field_sourceType |= 16;
                    vVar.i().v1((int) ((e24.j) arrayList.get(0)).systemRowid, (e24.j) arrayList.get(0));
                    long j16 = ((e24.j) arrayList.get(0)).systemRowid;
                    int i18 = ((e24.j) arrayList.get(0)).field_sourceType;
                }
            }
            vVar.h().G0(hVarX0);
        }
    }

    public final e24.j b(String username) {
        kotlin.jvm.internal.o.g(username, "username");
        v vVar = w.f377876t;
        e24.l lVarI = vVar.i();
        boolean zD0 = x8.D0(vVar.e(), username);
        e24.j jVar = new e24.j();
        String str = "select *,rowid from MMStoryInfo " + lVarI.x0(username, zD0);
        StringBuilder sb6 = new StringBuilder();
        sb6.append(str);
        String str2 = e24.l.f218052n;
        if (!zD0) {
            str2 = " AND " + e24.l.f218053o + str2;
        }
        sb6.append(str2);
        Cursor cursorA = lVarI.f218065h.a(sb6.toString() + " limit 1", null, 2);
        if (cursorA.moveToFirst()) {
            jVar.convertFrom(cursorA);
        }
        cursorA.close();
        return jVar;
    }

    public final long c(e24.j storyInfo, d26 storyObj, int i16) {
        com.tencent.mm.protobuf.g gVar;
        kotlin.jvm.internal.o.g(storyInfo, "storyInfo");
        kotlin.jvm.internal.o.g(storyObj, "storyObj");
        nh5 nh5Var = storyObj.f396992i;
        if (nh5Var == null || (gVar = nh5Var.f405660f) == null) {
            m2.j("MicroMsg.StoryInfoStorageLogic", "object desc is null", null);
            return storyObj.f396987d;
        }
        String str = new String(gVar.g(), wk5.c.f393260a);
        l26 l26VarA = h0.f377853a.a(str);
        if (x8.K0(str) || l26VarA == null) {
            return storyObj.f396987d;
        }
        if (!storyInfo.K0(l26VarA)) {
            return storyObj.f396987d;
        }
        storyObj.f396992i.d(new byte[0]);
        storyInfo.field_userName = storyObj.f396988e;
        storyInfo.field_createTime = storyObj.f396990g;
        storyInfo.field_storyID = storyObj.f396987d;
        storyInfo.field_attrBuf = storyObj.toByteArray();
        if (storyObj.f396998r == 1) {
            storyInfo.y0(4);
        } else {
            storyInfo.J0(4);
        }
        if (storyObj.f396999s == 1) {
            storyInfo.y0(8);
        } else {
            storyInfo.J0(8);
        }
        storyInfo.field_favoriteTime = storyObj.f397000t;
        storyInfo.field_sourceType = i16 | storyInfo.field_sourceType;
        l26 l26VarG0 = storyInfo.G0();
        l26VarG0.f403693e = storyObj.f396988e;
        storyInfo.O0(l26VarG0);
        w.f377876t.i().update(storyObj.f396987d, storyInfo);
        return storyObj.f396987d;
    }

    public final void d(List idList, List localIdList, boolean z16) {
        kotlin.jvm.internal.o.g(idList, "idList");
        kotlin.jvm.internal.o.g(localIdList, "localIdList");
        m2.j("MicroMsg.StoryInfoStorageLogic", "setStoryFavRemote story count: " + idList.size() + " to " + z16, null);
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(localIdList);
        ArrayList arrayList2 = new ArrayList();
        Iterator it = idList.iterator();
        while (it.hasNext()) {
            arrayList2.add(new w14.o(((Number) it.next()).longValue(), 5, z16 ? 1 : 0));
        }
        j1.n().f345592b.g(new w14.e(arrayList2, arrayList));
    }

    public final e24.j e(String username, long j16, int i16, d26 d26Var, boolean z16) {
        kotlin.jvm.internal.o.g(username, "username");
        if (z16) {
            e24.l lVarI = w.f377876t.i();
            lVarI.f218065h.delete("MMStoryInfo", "storyID=?", new String[]{"" + j16});
            e24.j jVar = new e24.j();
            jVar.field_userName = username;
            jVar.field_storyID = j16;
            lVarI.doNotify("notify_story_info_delete", 1, jVar);
            return null;
        }
        v vVar = w.f377876t;
        e24.j jVarO0 = vVar.i().O0(j16);
        if (jVarO0 == null) {
            jVarO0 = new e24.j();
        }
        jVarO0.field_storyID = j16;
        jVarO0.field_createTime = i16;
        jVarO0.field_userName = username;
        int i17 = (x8.D0(username, vVar.e()) ? 4 : 8) | jVarO0.field_sourceType;
        jVarO0.field_sourceType = i17;
        if (d26Var != null) {
            c(jVarO0, d26Var, i17);
        } else {
            vVar.i().f218065h.c("MMStoryInfo", "", jVarO0.convertTo());
        }
        return jVarO0;
    }
}
