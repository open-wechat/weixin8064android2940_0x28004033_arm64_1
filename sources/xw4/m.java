package xw4;

import android.content.Context;
import android.content.res.ColorStateList;
import android.database.Cursor;
import bu0.x2;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.base.MMSlideDelView;
import com.tencent.mm.ui.q9;
import com.tencent.mm.ui.r9;
import java.util.HashMap;
import java.util.LinkedHashMap;
import tw4.c6;

/* loaded from: classes7.dex */
public class m extends r9 implements cu0.f {
    public boolean A;
    public boolean B;
    public long C;

    /* renamed from: o */
    public final MMFragmentActivity f428086o;

    /* renamed from: p */
    public final String f428087p;

    /* renamed from: q */
    public final c6 f428088q;

    /* renamed from: r */
    public final float f428089r;

    /* renamed from: s */
    public final int f428090s;

    /* renamed from: t */
    public final HashMap f428091t;

    /* renamed from: u */
    public final float f428092u;

    /* renamed from: v */
    public final float f428093v;

    /* renamed from: w */
    public final ColorStateList[] f428094w;

    /* renamed from: x */
    public wu0.g f428095x;

    /* renamed from: y */
    public wu0.g f428096y;

    /* renamed from: z */
    public HashMap f428097z;

    public m(Context context, q9 q9Var, String str) {
        super(context, new cu0.b());
        this.f428088q = MMSlideDelView.getItemStatusCallBack();
        this.f428089r = -1.0f;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.f428091t = linkedHashMap;
        this.f428092u = -1.0f;
        this.f428093v = -1.0f;
        ColorStateList[] colorStateListArr = new ColorStateList[5];
        this.f428094w = colorStateListArr;
        this.f428095x = null;
        this.f428096y = null;
        this.A = false;
        this.B = false;
        this.C = 0L;
        this.f196428h = q9Var;
        this.f428086o = (MMFragmentActivity) context;
        this.f428087p = str;
        this.f428097z = new HashMap();
        colorStateListArr[0] = is4.a.e(context, R.color.tk);
        colorStateListArr[1] = is4.a.e(context, R.color.yo);
        colorStateListArr[3] = is4.a.e(context, R.color.a0c);
        colorStateListArr[2] = is4.a.e(context, R.color.ym);
        colorStateListArr[2] = is4.a.e(context, R.color.ym);
        colorStateListArr[4] = is4.a.e(context, R.color.vl);
        linkedHashMap.put(cu0.a.ALL, Integer.valueOf(R.drawable.bqq));
        linkedHashMap.put(cu0.a.DEPARTMENT, Integer.valueOf(R.drawable.bqr));
        linkedHashMap.put(cu0.a.EXTERNAL, Integer.valueOf(R.drawable.bqs));
        this.f428090s = is4.a.b(context, 8);
        this.f428089r = is4.a.h(context, R.dimen.ia);
        this.f428092u = is4.a.h(context, R.dimen.h2);
        this.f428093v = is4.a.h(context, R.dimen.ja);
        wu0.f fVar = new wu0.f();
        String str2 = cu0.r.f206087a;
        fVar.f417286g = vj.b.a(str);
        fVar.f417281b = true;
        fVar.f417298s = true;
        fVar.f417294o = R.raw.default_avatar;
        fVar.f417299t = true;
        fVar.f417300u = is4.a.f(r8, R.dimen.i3) * 0.1f;
        this.f428095x = fVar.a();
        fVar.f417300u = is4.a.f(r8, R.dimen.i) * 0.1f;
        this.f428096y = fVar.a();
    }

    @Override // cu0.f
    public void a(cu0.e eVar) {
        if (this.A) {
            f();
        } else {
            this.B = true;
        }
    }

    @Override // com.tencent.mm.ui.r9
    public Object d(Object obj, Cursor cursor) {
        cu0.b bVar = (cu0.b) obj;
        if (bVar == null) {
            bVar = new cu0.b();
            this.C = bVar.field_bizChatId;
        }
        bVar.field_bizChatId = this.C;
        bVar.convertFrom(cursor);
        return bVar;
    }

    @Override // com.tencent.mm.ui.r9, ht4.x0
    public void g(int i16, ht4.y0 y0Var, Object obj) {
        super.g(i16, y0Var, obj);
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int i16) {
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0355  */
    /* JADX WARN: Type inference failed for: r1v20, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v11, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v19 */
    @Override // android.widget.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View getView(int r29, android.view.View r30, android.view.ViewGroup r31) {
        /*
            Method dump skipped, instructions count: 1436
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: xw4.m.getView(int, android.view.View, android.view.ViewGroup):android.view.View");
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return 1;
    }

    @Override // com.tencent.mm.ui.r9
    public Cursor j() {
        return super.j();
    }

    @Override // com.tencent.mm.ui.r9
    public void o() {
        q();
    }

    @Override // com.tencent.mm.ui.r9, ht4.o0
    public void onNotifyChange(String str, ht4.u0 u0Var) {
        if (this.A) {
            f();
        } else {
            this.B = true;
        }
    }

    @Override // com.tencent.mm.ui.r9
    public void q() {
        c();
        s(x2.Fa().S0(this.f428087p));
        q9 q9Var = this.f196428h;
        if (q9Var != null) {
            q9Var.b(null);
        }
        notifyDataSetChanged();
    }

    public final String t(String str) {
        if (str == null || str.length() != 32) {
            return null;
        }
        return ((cu1.h) ((gz.g) ((qt1.s) bv4.n0.c(qt1.s.class))).aa()).u(str);
    }

    public void u(long j16) {
        HashMap map = this.f428097z;
        if (map != null) {
            map.remove(j16 + "");
        }
    }
}
