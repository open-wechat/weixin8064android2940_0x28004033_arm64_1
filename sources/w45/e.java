package w45;

import android.content.Context;
import android.content.res.ColorStateList;
import android.database.Cursor;
import android.database.MergeCursor;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.u2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.h7;
import com.tencent.mm.storage.o3;
import com.tencent.mm.storage.p3;
import com.tencent.mm.ui.q9;
import com.tencent.mm.ui.r9;
import gl.d4;
import ht4.u0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import nt0.b2;
import nt0.n8;

/* loaded from: classes7.dex */
public class e extends r9 {

    /* renamed from: o */
    public List f388921o;

    /* renamed from: p */
    public final ColorStateList[] f388922p;

    /* renamed from: q */
    public final HashMap f388923q;

    /* renamed from: r */
    public final boolean f388924r;

    /* renamed from: s */
    public String f388925s;

    /* renamed from: t */
    public rw4.e f388926t;

    /* renamed from: u */
    public final rw4.g f388927u;

    public e(Context context, q9 q9Var) {
        super(context, new p3());
        this.f388921o = null;
        this.f388922p = new ColorStateList[]{is4.a.e(context, R.color.yn), is4.a.e(context, R.color.yo)};
        this.f388924r = true;
        this.f388926t = null;
        this.f388927u = new rw4.g(15, new a(this));
        this.f196428h = q9Var;
        this.f388923q = new HashMap();
    }

    @Override // com.tencent.mm.ui.r9
    public Object d(Object obj, Cursor cursor) {
        p3 p3Var = (p3) obj;
        if (cursor.getString(0) != null && cursor.getString(0).equals("1")) {
            if (p3Var == null) {
                p3Var = new p3();
            }
            p3Var.convertFrom(cursor);
        } else if (cursor.getString(0).equals("2")) {
            h7 h7VarR = n8.b().r();
            u2 u2Var = d3.F2;
            d3 d3VarL = ((o3) h7VarR).L(cursor.getString(cursor.getColumnIndex(d4.COL_USERNAME)));
            if (d3VarL == null) {
                d3VarL = new d3();
                d3VarL.convertFrom(cursor);
                ((o3) n8.b().r()).r0(d3VarL, false);
            }
            if (p3Var == null) {
                p3Var = new p3();
            }
            p3Var.Z1(2);
            p3Var.u1(-1L);
            p3Var.P1(1);
            p3Var.t1(this.f196425e.getString(R.string.ffi));
            p3Var.e2(d3VarL.h1());
            p3Var.b2(0);
            p3Var.V1(Integer.toString(1));
        } else {
            if (p3Var == null) {
                p3Var = new p3();
            }
            p3Var.convertFrom(cursor);
        }
        return p3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:178:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x044e  */
    @Override // android.widget.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View getView(int r18, android.view.View r19, android.view.ViewGroup r20) {
        /*
            Method dump skipped, instructions count: 1108
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: w45.e.getView(int, android.view.View, android.view.ViewGroup):android.view.View");
    }

    @Override // com.tencent.mm.ui.r9
    public void o() {
        q();
    }

    @Override // com.tencent.mm.ui.r9, ht4.o0
    public void onNotifyChange(String str, u0 u0Var) {
        HashMap map = this.f388923q;
        if (str != null && !str.equals("") && map != null) {
            map.remove(str);
        } else if (map != null) {
            map.clear();
        }
        f();
    }

    @Override // com.tencent.mm.ui.r9
    public void q() {
        Cursor[] cursorArr = new Cursor[2];
        cursorArr[0] = n8.b().B().a(b2.f314099e, this.f388921o, this.f388925s);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        List list = this.f388921o;
        if (list != null && list.size() > 0) {
            arrayList.addAll(this.f388921o);
        }
        while (cursorArr[0].moveToNext()) {
            try {
                Cursor cursor = cursorArr[0];
                String string = cursor.getString(cursor.getColumnIndex(d4.COL_USERNAME));
                arrayList.add(string);
                if (!d3.E4(string)) {
                    arrayList2.add(string);
                }
            } catch (Exception e16) {
                m2.n("MicroMsg.SearchConversationAdapter", e16, "", new Object[0]);
            }
        }
        cursorArr[1] = n8.b().A().c(this.f388925s, "@micromsg.with.all.biz.qq.com", null, arrayList, false, true, true, 2, arrayList2);
        s(new MergeCursor(cursorArr));
        notifyDataSetChanged();
    }
}
