package dl2;

import android.content.Context;
import android.database.Cursor;
import ap.m0;
import b32.s1;
import bv4.n0;
import cl2.k0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.m30;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r3;
import dz0.w6;
import fk2.f3;
import gl.d4;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import sf2.j5;
import sf2.m1;
import tw4.e1;
import wq4.al2;

/* loaded from: classes2.dex */
public final class s {
    public s(kotlin.jvm.internal.i iVar) {
    }

    public final void a(List list, al2 al2Var) {
        if (list == null || al2Var == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            FinderItem finderItem = (FinderItem) it.next();
            if (finderItem.getFeedObject().getSessionBuffer() != null) {
                bv4.m mVarC = n0.c(f3.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                ((f3) mVarC).se(finderItem.getFeedObject(), al2Var.getInteger(5), null);
            }
        }
        cl2.k kVar = cl2.k.f24702a;
        int integer = al2Var.getInteger(5);
        ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
        Iterator it5 = list.iterator();
        while (it5.hasNext()) {
            arrayList.add(((FinderItem) it5.next()).getFeedObject());
        }
        kVar.a(integer, arrayList);
    }

    public final boolean b(long j16) {
        m30 m30VarJd = ((w6) n0.c(w6.class)).jd();
        m30VarJd.getClass();
        cl2.k.f24702a.l(j16);
        for (Integer num : cl2.e0.f24669c) {
            cl2.e0.f24667a.e(j16, num.intValue());
        }
        m30VarJd.f120019f.delete(d4.TABLE_NAME, "id=?", new String[]{"" + j16});
        s sVar = t.f214868a;
        m2.j("Finder.FinderFeedLogic", "delete feed " + j16 + " success true", null);
        return true;
    }

    public final boolean c(long j16) {
        m30 m30VarJd = ((w6) n0.c(w6.class)).jd();
        String[] strArr = m30.f120015h;
        boolean zX0 = m30VarJd.x0(j16, true);
        s sVar = t.f214868a;
        m2.j("Finder.FinderFeedLogic", "Finder.PostLog delete feed localId " + j16 + " success " + zX0, null);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:221:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x03fc  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0400  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0440  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0482  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x04a8  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x04ab  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x04fa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d(com.tencent.mm.plugin.finder.model.BaseFinderFeed r33, boolean r34) throws org.json.JSONException, java.lang.IllegalAccessException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 1504
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: dl2.s.d(com.tencent.mm.plugin.finder.model.BaseFinderFeed, boolean):void");
    }

    public final void e(Context context, BaseFinderFeed feed, di5.l lVar) {
        String strP;
        int i16;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(feed, "feed");
        if (feed.w0()) {
            strP = feed.p();
            i16 = 1;
        } else {
            strP = "";
            i16 = 0;
        }
        String str = strP;
        int i17 = i16;
        r3 r3VarP = e1.P(context, context.getString(R.string.yv), context.getString(R.string.zq), true, false, r.f214867d);
        r3VarP.show();
        bv4.m mVarC = n0.c(ap.i.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        m0.a((ap.i) mVarC, np2.c.e(context), feed.getItemId(), feed.getFeedObject().getObjectNonceId(), false, str, i17, new p(r3VarP, feed, lVar), new q(r3VarP, lVar, context), 8, null);
    }

    public final FinderItem f(long j16) {
        s sVar = t.f214868a;
        return ((w6) n0.c(w6.class)).jd().G0(j16);
    }

    public final ConcurrentHashMap g() {
        return t.f214871d;
    }

    public final LinkedList h(String username, int i16, int i17) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        kotlin.jvm.internal.o.g(username, "username");
        m30 m30VarJd = ((w6) n0.c(w6.class)).jd();
        m30VarJd.getClass();
        ah0.c cVar = new ah0.c("getLocalSenderFeedBeforeTime");
        Cursor cursorA = m30VarJd.f120019f.a("SELECT * FROM FinderFeedItem   WHERE createTime >= " + i16 + " AND createTime < " + i17 + " AND username IN ('', '" + username + "') ORDER BY createTime DESC", null, 2);
        StringBuilder sb6 = new StringBuilder("getLocalSenderFeedBeforeTime1 ");
        sb6.append(cVar);
        m2.j("Finder.FinderFeedStorage", sb6.toString(), null);
        LinkedList linkedList = new LinkedList();
        try {
            if (cursorA.moveToFirst()) {
                do {
                    FinderItem finderItem = new FinderItem();
                    finderItem.convertFrom(cursorA);
                    finderItem.getFeedObject();
                    linkedList.add(finderItem);
                } while (cursorA.moveToNext());
            }
            ai5.b.a(cursorA, null);
            m2.j("Finder.FinderFeedStorage", "getLocalSenderFeedBeforeTime2 " + cVar, null);
            return linkedList;
        } finally {
        }
    }

    public final ConcurrentHashMap i() {
        return t.f214870c;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x00b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List j(java.util.List r18, int r19, wq4.al2 r20) {
        /*
            Method dump skipped, instructions count: 536
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: dl2.s.j(java.util.List, int, wq4.al2):java.util.List");
    }

    public final boolean k(long j16) {
        return ((w6) n0.c(w6.class)).jd().G0(j16) != null;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean l(com.tencent.mm.plugin.finder.storage.FinderItem r14) {
        /*
            r13 = this;
            java.lang.String r0 = "feedObject"
            kotlin.jvm.internal.o.g(r14, r0)
            long r0 = r14.field_id
            long r2 = r14.getLocalId()
            java.lang.Class<dz0.w6> r4 = dz0.w6.class
            bv4.m r4 = bv4.n0.c(r4)
            dz0.w6 r4 = (dz0.w6) r4
            com.tencent.mm.plugin.finder.storage.m30 r4 = r4.jd()
            boolean r5 = r13.k(r2)
            r6 = 1
            java.lang.String r7 = "FinderFeedItem"
            java.lang.String r8 = ""
            java.lang.String r9 = "rowid"
            r10 = 0
            if (r5 == 0) goto L4d
            r4.getClass()
            android.content.ContentValues r5 = r14.convertTo()
            r5.remove(r9)
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>(r8)
            r9.append(r2)
            java.lang.String r8 = r9.toString()
            java.lang.String[] r8 = new java.lang.String[]{r8}
            ht4.i0 r4 = r4.f120019f
            java.lang.String r9 = "localId=?"
            int r4 = r4.e(r7, r5, r9, r8)
            if (r4 <= 0) goto L4a
            goto L4b
        L4a:
            r6 = r10
        L4b:
            r10 = r6
            goto La8
        L4d:
            r11 = 0
            int r5 = (r0 > r11 ? 1 : (r0 == r11 ? 0 : -1))
            if (r5 == 0) goto La8
            r4.getClass()
            if (r5 != 0) goto L86
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r11 = "update svrId "
            r5.<init>(r11)
            r5.append(r0)
            r11 = 32
            r5.append(r11)
            java.lang.String r12 = r14.info()
            r5.append(r12)
            r5.append(r11)
            boolean r11 = com.tencent.mm.sdk.platformtools.x8.f182599a
            com.tencent.mm.sdk.platformtools.c4 r11 = new com.tencent.mm.sdk.platformtools.c4
            r11.<init>()
            r5.append(r11)
            java.lang.String r5 = r5.toString()
            java.lang.Object[] r11 = new java.lang.Object[r10]
            java.lang.String r12 = "Finder.FinderFeedStorage"
            com.tencent.mm.sdk.platformtools.m2.o(r12, r5, r11)
        L86:
            android.content.ContentValues r5 = r14.convertTo()
            r5.remove(r9)
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>(r8)
            r9.append(r0)
            java.lang.String r8 = r9.toString()
            java.lang.String[] r8 = new java.lang.String[]{r8}
            ht4.i0 r4 = r4.f120019f
            java.lang.String r9 = "id=?"
            int r4 = r4.e(r7, r5, r9, r8)
            if (r4 <= 0) goto L4a
            goto L4b
        La8:
            if (r10 == 0) goto Laf
            long r4 = r14.getLocalId()
            goto Lb1
        Laf:
            r4 = -1
        Lb1:
            dl2.s r14 = dl2.t.f214868a
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            java.lang.String r6 = "replace feedSucc:"
            r14.<init>(r6)
            r14.append(r10)
            java.lang.String r6 = ", rowId:"
            r14.append(r6)
            r14.append(r4)
            java.lang.String r4 = " localId:"
            r14.append(r4)
            r14.append(r2)
            java.lang.String r2 = " id:"
            r14.append(r2)
            r14.append(r0)
            java.lang.String r14 = r14.toString()
            r0 = 0
            java.lang.String r1 = "Finder.FinderFeedLogic"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r14, r0)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: dl2.s.l(com.tencent.mm.plugin.finder.storage.FinderItem):boolean");
    }

    public final void m(List list, int i16, String username, boolean z16) {
        kotlin.jvm.internal.o.g(list, "list");
        kotlin.jvm.internal.o.g(username, "username");
        if (z16) {
            int iA = j42.y.a(i16);
            if ((username.length() > 0) && !kotlin.jvm.internal.o.b(username, k12.b.f285577e.m0()) && iA == 1) {
                iA = 3;
            }
            LinkedList linkedList = new LinkedList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                j5 j5Var = (j5) it.next();
                if (j5Var instanceof BaseFinderFeed) {
                    BaseFinderFeed baseFinderFeed = (BaseFinderFeed) j5Var;
                    FinderObject feedObject = baseFinderFeed.getFeedObject().getFeedObject();
                    linkedList.add(new k0(0, feedObject.getId(), feedObject, i16, baseFinderFeed.getIsUnReadCacheFeed()));
                }
            }
            cl2.e0.f24667a.a(iA, username, linkedList);
        }
    }

    public final void n(FinderItem finderObj) {
        kotlin.jvm.internal.o.g(finderObj, "finderObj");
        LinkedList<FinderItem> linkedList = new LinkedList<>();
        linkedList.addAll(finderObj.getClipListExt());
        finderObj.setClipListExt(linkedList);
        l(finderObj);
    }

    public final BaseFinderFeed o(FinderItem finderObject, int i16) {
        kotlin.jvm.internal.o.g(finderObject, "finderObject");
        BaseFinderFeed m1Var = i16 != 4 ? i16 != 11001 ? i16 != 11003 ? new m1(finderObject) : new cf2.c(finderObject) : new af2.c(finderObject) : new af2.a(finderObject);
        FinderContact contact = finderObject.getFeedObject().getContact();
        String username = contact != null ? contact.getUsername() : null;
        if (username == null || username.length() == 0) {
            m1Var.P0(new s1());
        } else {
            FinderContact contact2 = finderObject.getFeedObject().getContact();
            m1Var.P0(contact2 != null ? b32.d.h(contact2, null, false, 3, null) : null);
        }
        return m1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.tencent.mm.plugin.finder.model.BaseFinderFeed p(com.tencent.mm.plugin.finder.storage.FinderItem r6) {
        /*
            r5 = this;
            java.lang.String r0 = "finderObject"
            kotlin.jvm.internal.o.g(r6, r0)
            int r0 = r6.getMediaType()
            r1 = 1
            if (r0 == r1) goto L4b
            r2 = 2
            if (r0 == r2) goto L45
            r2 = 4
            if (r0 == r2) goto L3f
            r2 = 15
            if (r0 == r2) goto L39
            r2 = 7
            if (r0 == r2) goto L33
            r2 = 8
            if (r0 == r2) goto L2d
            r2 = 9
            if (r0 == r2) goto L27
            sf2.m1 r0 = new sf2.m1
            r0.<init>(r6)
            goto L50
        L27:
            sf2.f1 r0 = new sf2.f1
            r0.<init>(r6)
            goto L50
        L2d:
            sf2.j1 r0 = new sf2.j1
            r0.<init>(r6)
            goto L50
        L33:
            sf2.p1 r0 = new sf2.p1
            r0.<init>(r6)
            goto L50
        L39:
            sf2.l1 r0 = new sf2.l1
            r0.<init>(r6)
            goto L50
        L3f:
            sf2.r1 r0 = new sf2.r1
            r0.<init>(r6)
            goto L50
        L45:
            sf2.c1 r0 = new sf2.c1
            r0.<init>(r6)
            goto L50
        L4b:
            sf2.m1 r0 = new sf2.m1
            r0.<init>(r6)
        L50:
            boolean r2 = r6.isQAFeed()
            r3 = 0
            r4 = 0
            if (r2 == 0) goto L7e
            com.tencent.mm.protocal.protobuf.FinderObject r2 = r6.getFeedObject()
            com.tencent.mm.protocal.protobuf.FinderContact r2 = r2.getContact()
            if (r2 == 0) goto L67
            java.lang.String r2 = r2.getUsername()
            goto L68
        L67:
            r2 = r4
        L68:
            if (r2 == 0) goto L72
            int r2 = r2.length()
            if (r2 != 0) goto L71
            goto L72
        L71:
            r1 = r3
        L72:
            if (r1 != 0) goto L75
            goto L7e
        L75:
            b32.s1 r6 = new b32.s1
            r6.<init>()
            r0.P0(r6)
            goto L90
        L7e:
            com.tencent.mm.protocal.protobuf.FinderObject r6 = r6.getFeedObject()
            com.tencent.mm.protocal.protobuf.FinderContact r6 = r6.getContact()
            if (r6 == 0) goto L8d
            r1 = 3
            b32.s1 r4 = b32.d.h(r6, r4, r3, r1, r4)
        L8d:
            r0.P0(r4)
        L90:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: dl2.s.p(com.tencent.mm.plugin.finder.storage.FinderItem):com.tencent.mm.plugin.finder.model.BaseFinderFeed");
    }
}
