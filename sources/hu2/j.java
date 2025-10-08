package hu2;

import android.database.Cursor;
import bu2.y;
import com.tencent.stubs.logger.Log;
import gl.q5;
import ht4.l0;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.o;
import ph5.c0;
import ph5.h0;
import xu4.a0;

/* loaded from: classes9.dex */
public final class j extends l0 implements h {

    /* renamed from: f */
    public static final String[] f265243f;

    /* renamed from: d */
    public final a0 f265244d;

    /* renamed from: e */
    public final su2.a f265245e;

    static {
        ArrayList arrayListD = c0.d(l0.getCreateSQLs(g.f265242z, "GameSimpleUserInfo"));
        String[] INDEX_CREATE = q5.f252004o;
        o.f(INDEX_CREATE, "INDEX_CREATE");
        h0.v(arrayListD, INDEX_CREATE);
        f265243f = (String[]) arrayListD.toArray(new String[0]);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(a0 storage) {
        super(storage, g.f265242z, "GameSimpleUserInfo", q5.f252004o);
        o.g(storage, "storage");
        this.f265244d = storage;
        this.f265245e = new i(storage);
    }

    @Override // hu2.h
    public List D1(List userNameList, String chatroomName) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        o.g(userNameList, "userNameList");
        o.g(chatroomName, "chatroomName");
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str = "SELECT * FROM GameSimpleUserInfo WHERE userName IN " + y.d(userNameList) + " AND roomName = " + a0.q(chatroomName) + " ORDER BY role ASC";
        ArrayList arrayList = new ArrayList();
        Cursor cursorA = this.f265244d.a(str, null, 2);
        try {
            if (cursorA.moveToFirst()) {
                while (!cursorA.isAfterLast()) {
                    g gVar = new g();
                    gVar.convertFrom(cursorA);
                    arrayList.add(gVar);
                    cursorA.moveToNext();
                }
            }
            ai5.b.a(cursorA, null);
            Log.i("ChatroomMemberPreloadManager.daoImpl", "query cost time = " + (System.currentTimeMillis() - jCurrentTimeMillis) + " rawSize = " + userNameList.size() + "   result.size = " + arrayList.size() + ' ');
            return arrayList;
        } finally {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x002c  */
    @Override // hu2.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long I2(java.lang.String r5) throws java.lang.IllegalAccessException, java.io.IOException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            r4 = this;
            java.lang.String r0 = "chatroomName"
            kotlin.jvm.internal.o.g(r5, r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "SELECT count(*) FROM GameSimpleUserInfo WHERE roomName = "
            r0.<init>(r1)
            java.lang.String r5 = xu4.a0.q(r5)
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            r0 = 2
            xu4.a0 r1 = r4.f265244d
            r2 = 0
            android.database.Cursor r5 = r1.a(r5, r2, r0)
            r0 = 0
            if (r5 == 0) goto L2c
            boolean r1 = r5.moveToNext()     // Catch: java.lang.Throwable -> L2a
            r3 = 1
            if (r1 != r3) goto L2c
            goto L2d
        L2a:
            r0 = move-exception
            goto L34
        L2c:
            r3 = r0
        L2d:
            if (r3 == 0) goto L3a
            long r0 = r5.getLong(r0)     // Catch: java.lang.Throwable -> L2a
            goto L3c
        L34:
            throw r0     // Catch: java.lang.Throwable -> L35
        L35:
            r1 = move-exception
            ai5.b.a(r5, r0)
            throw r1
        L3a:
            r0 = 0
        L3c:
            ai5.b.a(r5, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: hu2.j.I2(java.lang.String):long");
    }

    @Override // hu2.h
    public List Sb(String chatroomName, int i16) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        o.g(chatroomName, "chatroomName");
        String str = "SELECT * FROM GameSimpleUserInfo WHERE roomName = " + a0.q(chatroomName) + " ORDER BY role ASC LIMIT " + i16;
        ArrayList arrayList = new ArrayList();
        Cursor cursorA = this.f265244d.a(str, null, 2);
        try {
            if (cursorA.moveToFirst()) {
                while (!cursorA.isAfterLast()) {
                    g gVar = new g();
                    gVar.convertFrom(cursorA);
                    String str2 = gVar.field_nickName;
                    if (!(str2 == null || str2.length() == 0)) {
                        arrayList.add(gVar);
                    }
                    cursorA.moveToNext();
                }
            }
            ai5.b.a(cursorA, null);
            return arrayList;
        } finally {
        }
    }

    @Override // hu2.h
    public void Ya(String chatroomName) {
        o.g(chatroomName, "chatroomName");
        Log.i("ChatroomMemberPreloadManager.daoImpl", "deleteAll By chatroomName = " + chatroomName + "  delete num = " + this.f265244d.delete("GameSimpleUserInfo", "roomName = ?", new String[]{chatroomName}));
    }

    @Override // hu2.h
    public List d(String userName) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        o.g(userName, "userName");
        String str = "SELECT * FROM GameSimpleUserInfo WHERE userName = " + a0.q(userName);
        ArrayList arrayList = new ArrayList();
        Cursor cursorA = this.f265244d.a(str, null, 2);
        try {
            if (cursorA.moveToFirst()) {
                while (!cursorA.isAfterLast()) {
                    g gVar = new g();
                    gVar.convertFrom(cursorA);
                    arrayList.add(gVar);
                    cursorA.moveToNext();
                }
            }
            ai5.b.a(cursorA, null);
            return arrayList;
        } finally {
        }
    }

    @Override // hu2.h
    public void j2(List users, String chatroomName) {
        o.g(users, "users");
        o.g(chatroomName, "chatroomName");
        if (users.isEmpty()) {
            Log.i("ChatroomMemberPreloadManager.daoImpl", "insertAll  size = " + users.size());
            return;
        }
        int size = users.size();
        long jCurrentTimeMillis = System.currentTimeMillis();
        a0 a0Var = this.f265244d;
        long jN = a0Var.n();
        try {
            this.f265245e.c(users);
            a0Var.h(jN);
            Log.i("ChatroomMemberPreloadManager.daoImpl", "insertAll insertDataSize = " + size + "  cost time = " + (System.currentTimeMillis() - jCurrentTimeMillis));
        } catch (Throwable th6) {
            a0Var.h(jN);
            throw th6;
        }
    }

    @Override // hu2.h
    public void t8(String chatroomName, String userName) {
        o.g(chatroomName, "chatroomName");
        o.g(userName, "userName");
        Log.i("ChatroomMemberPreloadManager.daoImpl", "deleteByUserName chatroomName = " + chatroomName + "  userName " + userName + "  result = " + this.f265244d.delete("GameSimpleUserInfo", "roomName = ? and userName=? ", new String[]{chatroomName, userName}));
    }

    @Override // hu2.h
    public List vc(String keyword, String chatroomName) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        o.g(keyword, "keyword");
        o.g(chatroomName, "chatroomName");
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str = "SELECT * FROM GameSimpleUserInfo WHERE roomName = " + a0.q(chatroomName) + " AND nickName LIKE '%" + keyword + "%' ORDER BY role ASC";
        ArrayList arrayList = new ArrayList();
        Cursor cursorA = this.f265244d.a(str, null, 2);
        try {
            if (cursorA.moveToFirst()) {
                while (!cursorA.isAfterLast()) {
                    g gVar = new g();
                    gVar.convertFrom(cursorA);
                    arrayList.add(gVar);
                    cursorA.moveToNext();
                }
            }
            ai5.b.a(cursorA, null);
            Log.i("ChatroomMemberPreloadManager.daoImpl", "query cost time = " + (System.currentTimeMillis() - jCurrentTimeMillis) + " keyword = " + keyword + "  result.size = " + arrayList.size() + ' ');
            return arrayList;
        } finally {
        }
    }
}
