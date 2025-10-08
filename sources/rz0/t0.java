package rz0;

import android.database.Cursor;
import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class t0 extends ht4.l0 {

    /* renamed from: f, reason: collision with root package name */
    public static final String[] f351014f = {ht4.l0.getCreateSQLs(r0.S, "GoogleFriend")};

    /* renamed from: d, reason: collision with root package name */
    public final ht4.i0 f351015d;

    /* renamed from: e, reason: collision with root package name */
    public final ht4.y0 f351016e;

    public t0(ht4.i0 i0Var) {
        super(i0Var, r0.S, "GoogleFriend", null);
        this.f351016e = new s0(this);
        this.f351015d = i0Var;
    }

    public boolean G0(ArrayList arrayList) {
        long jB;
        xu4.a0 a0Var;
        if (arrayList == null || arrayList.size() <= 0) {
            return false;
        }
        ht4.i0 i0Var = this.f351015d;
        if (i0Var instanceof xu4.a0) {
            a0Var = (xu4.a0) i0Var;
            jB = a0Var.b(Thread.currentThread().getId());
            m2.j("MicroMsg.GoogleContact.GoogleFriendUI", "surround insertList in a transaction, ticket = %d", Long.valueOf(jB));
        } else {
            jB = -1;
            a0Var = null;
        }
        for (int i16 = 0; i16 < arrayList.size(); i16++) {
            insert((r0) arrayList.get(i16));
        }
        if (a0Var != null) {
            a0Var.h(jB);
            m2.j("MicroMsg.GoogleContact.GoogleFriendUI", "end updateList transaction", null);
        }
        ht4.y0 y0Var = this.f351016e;
        y0Var.b(2, y0Var, "");
        return true;
    }

    public Cursor O0(String str) {
        StringBuilder sb6 = new StringBuilder();
        if (!TextUtils.isEmpty(str)) {
            sb6.append(" WHERE ( ");
            sb6.append("GoogleFriend.googleid='" + str + "'");
            sb6.append(" ) ");
        }
        return this.f351015d.j("SELECT GoogleFriend.googleid,GoogleFriend.googlename,GoogleFriend.googlephotourl,GoogleFriend.googlegmail,GoogleFriend.username,GoogleFriend.nickname,GoogleFriend.nicknameqp,GoogleFriend.usernamepy,GoogleFriend.small_url,GoogleFriend.big_url,GoogleFriend.ret,GoogleFriend.status,GoogleFriend.googleitemid,GoogleFriend.googlecgistatus,GoogleFriend.contecttype,GoogleFriend.googlenamepy FROM GoogleFriend  " + ((Object) sb6), null);
    }

    public boolean R0(r0 r0Var) {
        String str = r0Var.field_googleitemid;
        StringBuilder sb6 = new StringBuilder("SELECT GoogleFriend.googleid,GoogleFriend.googlename,GoogleFriend.googlephotourl,GoogleFriend.googlegmail,GoogleFriend.username,GoogleFriend.nickname,GoogleFriend.nicknameqp,GoogleFriend.usernamepy,GoogleFriend.small_url,GoogleFriend.big_url,GoogleFriend.ret,GoogleFriend.status,GoogleFriend.googleitemid,GoogleFriend.googlecgistatus,GoogleFriend.contecttype,GoogleFriend.googlenamepy FROM GoogleFriend   WHERE GoogleFriend.googleitemid = \"");
        String str2 = "" + str;
        x8.n(str2);
        sb6.append(str2);
        sb6.append("\"");
        String string = sb6.toString();
        ht4.i0 i0Var = this.f351015d;
        Cursor cursorA = i0Var.a(string, null, 2);
        boolean zMoveToFirst = cursorA.moveToFirst();
        cursorA.close();
        if (!zMoveToFirst) {
            return insert(r0Var);
        }
        int iE = i0Var.e("GoogleFriend", r0Var.convertTo(), "googleitemid=?", new String[]{"" + r0Var.field_googleitemid});
        if (iE > 0) {
            doNotify();
        }
        return iE > 0;
    }

    public boolean S0(String str, int i16) {
        return this.f351015d.i("GoogleFriend", "UPDATE GoogleFriend SET googlecgistatus='" + i16 + "' WHERE googleitemid='" + str + "'");
    }

    public boolean d1(String str, int i16, int i17) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return this.f351015d.i("GoogleFriend", "UPDATE GoogleFriend SET googlecgistatus='" + i16 + "' , status='" + i17 + "' WHERE username='" + str + "'");
    }

    @Override // ht4.l0
    public String getTableName() {
        return "GoogleFriend";
    }

    @Override // ht4.l0, ht4.g0
    /* renamed from: x0, reason: merged with bridge method [inline-methods] */
    public boolean insert(r0 r0Var) {
        if (r0Var == null) {
            return false;
        }
        return ((int) this.f351015d.c("GoogleFriend", "googleitemid", r0Var.convertTo())) > 0;
    }
}
