package rz0;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes7.dex */
public class e0 extends ht4.q0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f350920e = {"CREATE TABLE IF NOT EXISTS facebookfriend ( fbid long  PRIMARY KEY , fbname text  , fbimgkey int  , status int  , username text  , nickname text  , nicknamepyinitial text  , nicknamequanpin text  , sex int  , personalcard int  , province text  , city text  , signature text  , alias text  , type int  , email text  ) "};

    /* renamed from: d, reason: collision with root package name */
    public final xu4.a0 f350921d;

    public e0(xu4.a0 a0Var) {
        this.f350921d = a0Var;
    }

    public boolean e0(d0 d0Var) {
        nh5.a.g("Func Set always conv_flag == flag_all", d0Var.f350910q == -1);
        long j16 = d0Var.f350894a;
        StringBuilder sb6 = new StringBuilder("select facebookfriend.fbid,facebookfriend.fbname,facebookfriend.fbimgkey,facebookfriend.status,facebookfriend.username,facebookfriend.nickname,facebookfriend.nicknamepyinitial,facebookfriend.nicknamequanpin,facebookfriend.sex,facebookfriend.personalcard,facebookfriend.province,facebookfriend.city,facebookfriend.signature,facebookfriend.alias,facebookfriend.type,facebookfriend.email from facebookfriend   where facebookfriend.fbid = \"");
        String str = "" + j16;
        x8.n(str);
        sb6.append(str);
        sb6.append("\"");
        String string = sb6.toString();
        xu4.a0 a0Var = this.f350921d;
        Cursor cursorA = a0Var.a(string, null, 2);
        boolean zMoveToFirst = cursorA.moveToFirst();
        cursorA.close();
        if (!zMoveToFirst) {
            d0Var.f350910q = -1;
            return ((int) a0Var.y("facebookfriend", "fbid", d0Var.b(), false)) != -1;
        }
        int iE = a0Var.e("facebookfriend", d0Var.b(), "fbid=?", new String[]{"" + d0Var.f350894a});
        if (iE > 0) {
            doNotify();
        }
        return iE > 0;
    }
}
