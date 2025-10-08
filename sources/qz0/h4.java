package qz0;

import android.content.Context;
import android.database.Cursor;
import com.tencent.mm.plugin.account.bind.ui.MobileFriendUI;
import com.tencent.mm.ui.q9;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class h4 extends z3 {

    /* renamed from: o, reason: collision with root package name */
    public String f341039o;

    /* renamed from: p, reason: collision with root package name */
    public x3 f341040p;

    /* renamed from: q, reason: collision with root package name */
    public final y3 f341041q;

    public h4(Context context, q9 q9Var) {
        super(context, new rz0.a());
        this.f341041q = new a4(this);
        this.f196428h = q9Var;
        this.f196425e = context;
        r(true);
    }

    public static void t(h4 h4Var, rz0.a aVar) {
        h4Var.getClass();
        gr.k kVar = (gr.k) bv4.n0.c(gr.k.class);
        Context context = h4Var.f196425e;
        c4 c4Var = new c4(h4Var);
        ((fr.a) kVar).getClass();
        xp4.a aVar2 = new xp4.a(context, c4Var);
        aVar2.f425863e = new d4(h4Var, aVar);
        Context context2 = h4Var.f196425e;
        if (context2 instanceof MobileFriendUI) {
            ((MobileFriendUI) context2).mmSetOnActivityResultCallback(new e4(h4Var, aVar));
        }
        aVar2.f425880y = aVar.e();
        aVar2.f425878w = false;
        LinkedList linkedList = new LinkedList();
        linkedList.add(13);
        aVar2.b(aVar.i(), linkedList, false, "");
    }

    @Override // com.tencent.mm.ui.r9
    public Object d(Object obj, Cursor cursor) {
        rz0.a aVar = (rz0.a) obj;
        if (aVar == null) {
            aVar = new rz0.a();
        }
        aVar.b(cursor);
        return aVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0147  */
    @Override // android.widget.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View getView(int r13, android.view.View r14, android.view.ViewGroup r15) {
        /*
            Method dump skipped, instructions count: 458
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qz0.h4.getView(int, android.view.View, android.view.ViewGroup):android.view.View");
    }

    @Override // com.tencent.mm.ui.r9
    public void q() {
        Cursor cursorA;
        c();
        ((nz0.i) ((yz0.e) bv4.n0.c(yz0.e.class))).getClass();
        rz0.b bVarAa = nz0.k.aa();
        String str = this.f341039o;
        bVarAa.getClass();
        StringBuilder sb6 = new StringBuilder();
        if (str != null && str.length() > 0) {
            sb6.append(" and ( ");
            sb6.append("addr_upload2.realname like '%" + str + "%' or ");
            sb6.append("addr_upload2.realnamepyinitial like '%" + str + "%' or ");
            sb6.append("addr_upload2.realnamequanpin like '%" + str + "%' or ");
            sb6.append("addr_upload2.username like '%" + str + "%' or ");
            sb6.append("addr_upload2.nickname like '%" + str + "%' or ");
            sb6.append("addr_upload2.nicknamepyinitial like '%" + str + "%' or ");
            sb6.append("addr_upload2.nicknamequanpin like '%" + str + "%' )");
        }
        sb6.append(" and (addr_upload2.status=1 or addr_upload2.status=2)");
        String str2 = (String) rg0.j1.u().d().l(6, null);
        xu4.a0 a0Var = bVarAa.f350877d;
        if (str2 == null || str2.equals("")) {
            cursorA = a0Var.a("select addr_upload2.id,addr_upload2.md5,addr_upload2.peopleid,addr_upload2.uploadtime,addr_upload2.realname,addr_upload2.realnamepyinitial,addr_upload2.realnamequanpin,addr_upload2.username,addr_upload2.nickname,addr_upload2.nicknamepyinitial,addr_upload2.nicknamequanpin,addr_upload2.type,addr_upload2.moblie,addr_upload2.email,addr_upload2.status,addr_upload2.reserved1,addr_upload2.reserved2,addr_upload2.reserved3,addr_upload2.reserved4,addr_upload2.lvbuf,addr_upload2.showhead from addr_upload2  where type = 0" + sb6.toString() + " order by showhead", null, 0);
        } else {
            cursorA = a0Var.a("select addr_upload2.id,addr_upload2.md5,addr_upload2.peopleid,addr_upload2.uploadtime,addr_upload2.realname,addr_upload2.realnamepyinitial,addr_upload2.realnamequanpin,addr_upload2.username,addr_upload2.nickname,addr_upload2.nicknamepyinitial,addr_upload2.nicknamequanpin,addr_upload2.type,addr_upload2.moblie,addr_upload2.email,addr_upload2.status,addr_upload2.reserved1,addr_upload2.reserved2,addr_upload2.reserved3,addr_upload2.reserved4,addr_upload2.lvbuf,addr_upload2.showhead from addr_upload2  where type = 0 and moblie <> " + str2 + sb6.toString() + " order by showhead", null, 0);
        }
        s(cursorA);
        int[] iArr = new int[getCount()];
        x3 x3Var = this.f341040p;
        if (x3Var != null && this.f341039o != null) {
            int count = j().getCount();
            MobileFriendUI mobileFriendUI = ((v4) x3Var).f341155a;
            if (count > 0) {
                mobileFriendUI.f68858o.setVisibility(8);
            } else {
                mobileFriendUI.f68858o.setVisibility(0);
            }
        }
        notifyDataSetChanged();
    }
}
