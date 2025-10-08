package qz0;

import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import android.view.LayoutInflater;
import com.tencent.mm.ui.r9;

/* loaded from: classes4.dex */
public class o3 extends r9 {

    /* renamed from: o, reason: collision with root package name */
    public final Context f341091o;

    /* renamed from: p, reason: collision with root package name */
    public final LayoutInflater f341092p;

    /* renamed from: q, reason: collision with root package name */
    public l3 f341093q;

    /* renamed from: r, reason: collision with root package name */
    public String f341094r;

    /* renamed from: s, reason: collision with root package name */
    public final String f341095s;

    public o3(Context context, String str) {
        super(context, new rz0.r0());
        this.f341095s = str;
        this.f341091o = context;
        this.f341092p = LayoutInflater.from(context);
    }

    @Override // com.tencent.mm.ui.r9
    public Object d(Object obj, Cursor cursor) {
        rz0.r0 r0Var = (rz0.r0) obj;
        if (r0Var == null) {
            r0Var = new rz0.r0();
        }
        r0Var.convertFrom(cursor);
        return r0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0076  */
    @Override // android.widget.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View getView(int r13, android.view.View r14, android.view.ViewGroup r15) {
        /*
            Method dump skipped, instructions count: 395
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qz0.o3.getView(int, android.view.View, android.view.ViewGroup):android.view.View");
    }

    @Override // com.tencent.mm.ui.r9
    public void o() {
        q();
    }

    @Override // com.tencent.mm.ui.r9
    public void q() {
        ((nz0.i) ((yz0.e) bv4.n0.c(yz0.e.class))).getClass();
        rz0.t0 t0VarGa = nz0.k.ga();
        String str = this.f341094r;
        t0VarGa.getClass();
        StringBuilder sb6 = new StringBuilder();
        boolean zIsEmpty = TextUtils.isEmpty(str);
        String str2 = this.f341095s;
        if (zIsEmpty) {
            sb6.append(" WHERE ( GoogleFriend.googlegmail!='" + str2 + "' )");
        } else {
            sb6.append(" WHERE ( ");
            sb6.append("GoogleFriend.googlegmail!='" + str2 + "' AND ");
            sb6.append("GoogleFriend.googlename LIKE '%" + str + "%' OR ");
            sb6.append("GoogleFriend.googlenamepy LIKE '%" + str + "%' OR ");
            sb6.append("GoogleFriend.googlegmail LIKE '%" + str + "%' OR ");
            sb6.append("GoogleFriend.nickname LIKE '%" + str + "%' ) ");
        }
        sb6.append(" GROUP BY googleid,contecttype ORDER BY status , googlenamepy ASC , usernamepy ASC");
        s(t0VarGa.f351015d.j("SELECT GoogleFriend.googleid,GoogleFriend.googlename,GoogleFriend.googlephotourl,GoogleFriend.googlegmail,GoogleFriend.username,GoogleFriend.nickname,GoogleFriend.nicknameqp,GoogleFriend.usernamepy,GoogleFriend.small_url,GoogleFriend.big_url,GoogleFriend.ret,GoogleFriend.status,GoogleFriend.googleitemid,GoogleFriend.googlecgistatus,GoogleFriend.contecttype,GoogleFriend.googlenamepy FROM GoogleFriend  " + sb6.toString(), null));
        notifyDataSetChanged();
    }
}
