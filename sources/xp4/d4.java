package xp4;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.base.MMLimitedClearEditText;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import wq4.dp3;

/* loaded from: classes13.dex */
public class d4 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.r3 f425922d;

    /* renamed from: f, reason: collision with root package name */
    public gr.h f425924f;

    /* renamed from: g, reason: collision with root package name */
    public Context f425925g;

    /* renamed from: h, reason: collision with root package name */
    public View f425926h;

    /* renamed from: i, reason: collision with root package name */
    public MMLimitedClearEditText f425927i;

    /* renamed from: m, reason: collision with root package name */
    public LinkedList f425928m;

    /* renamed from: n, reason: collision with root package name */
    public List f425929n;

    /* renamed from: o, reason: collision with root package name */
    public LinkedList f425930o;

    /* renamed from: p, reason: collision with root package name */
    public LinkedList f425931p;

    /* renamed from: r, reason: collision with root package name */
    public Map f425933r;

    /* renamed from: s, reason: collision with root package name */
    public String f425934s;

    /* renamed from: t, reason: collision with root package name */
    public String f425935t;

    /* renamed from: u, reason: collision with root package name */
    public String f425936u;

    /* renamed from: v, reason: collision with root package name */
    public String f425937v;

    /* renamed from: y, reason: collision with root package name */
    public com.tencent.mm.pluginsdk.model.a3 f425940y;

    /* renamed from: z, reason: collision with root package name */
    public dp3 f425941z;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.g0 f425923e = null;

    /* renamed from: q, reason: collision with root package name */
    public String f425932q = "";

    /* renamed from: w, reason: collision with root package name */
    public boolean f425938w = true;

    /* renamed from: x, reason: collision with root package name */
    public boolean f425939x = true;
    public boolean A = false;

    public d4(Context context, gr.h hVar) {
        this.f425925g = context;
        this.f425924f = hVar;
    }

    public final void a(int i16, int i17, String str) {
        if (i16 == 4 && i17 == -22) {
            Context context = this.f425925g;
            co.a.makeText(context, context.getString(R.string.f45826dl), 1).show();
        } else if (i16 == 4 && i17 == -24 && !x8.K0(str)) {
            co.a.makeText(this.f425925g, str, 1).show();
        } else {
            Context context2 = this.f425925g;
            co.a.makeText(context2, context2.getString(R.string.f45825dk), 1).show();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SendVerifyRequest", "dealFail.", null);
    }

    public final void b() {
        com.tencent.mm.pluginsdk.model.a3 a3Var = new com.tencent.mm.pluginsdk.model.a3(2, this.f425928m, this.f425930o, this.f425932q, "", this.f425933r, this.f425936u, this.f425929n);
        this.f425940y = a3Var;
        a3Var.S(this.f425938w);
        this.f425940y.U(this.f425934s, this.f425935t);
        this.f425940y.R(this.f425941z);
        rg0.j1.n().f345592b.g(this.f425940y);
    }

    public final void c() {
        LinkedList linkedList = this.f425931p;
        if (linkedList != null && !linkedList.isEmpty()) {
            rg0.j1.n().f345592b.g(new ox0.f0((String) this.f425928m.getFirst(), this.f425932q, (String) this.f425931p.getFirst(), 0));
            return;
        }
        this.A = true;
        rg0.j1.n().f345592b.a(881, this);
        rg0.j1.n().f345592b.g(new ox0.x((String) this.f425928m.getFirst(), "", ""));
    }

    public final void d() {
        rg0.j1.n().f345592b.a(30, this);
        rg0.j1.n().f345592b.a(243, this);
    }

    public final void e() {
        rg0.j1.n().f345592b.s(30, this);
        rg0.j1.n().f345592b.s(243, this);
        com.tencent.mm.ui.widget.dialog.g0 g0Var = this.f425923e;
        if (g0Var != null) {
            g0Var.dismiss();
            this.f425923e = null;
        }
    }

    public void f(LinkedList linkedList, LinkedList linkedList2, LinkedList linkedList3) {
        nh5.a.g(null, linkedList.size() >= 1);
        nh5.a.g(null, linkedList2.size() >= 1);
        d();
        this.f425928m = linkedList;
        this.f425930o = linkedList2;
        this.f425931p = linkedList3;
        this.f425926h = View.inflate(this.f425925g, R.layout.ckf, null);
        Object[] objArr = new Object[3];
        objArr[0] = Boolean.valueOf(this.f425937v == null);
        String str = this.f425937v;
        objArr[1] = Integer.valueOf(str != null ? str.length() : 0);
        objArr[2] = this.f425937v;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SendVerifyRequest", "verifyTip is null: %b, length : %d, value : [%s]", objArr);
        if (!x8.K0(this.f425937v)) {
            ((TextView) this.f425926h.findViewById(R.id.mmq)).setText(this.f425937v);
        }
        MMLimitedClearEditText mMLimitedClearEditText = (MMLimitedClearEditText) this.f425926h.findViewById(R.id.mmp);
        this.f425927i = mMLimitedClearEditText;
        mMLimitedClearEditText.setText((String) null);
        v3 v3Var = new v3(this);
        w3 w3Var = new w3(this);
        Context context = this.f425925g;
        com.tencent.mm.ui.widget.dialog.g0 g0VarW = tw4.e1.w(context, context.getString(R.string.iip), null, this.f425926h, v3Var, w3Var);
        this.f425923e = g0VarW;
        if (g0VarW == null) {
            e();
        }
        this.f425927i.post(new x3(this));
    }

    public void g(List list, List list2) {
        this.f425939x = false;
        d();
        this.f425928m = new LinkedList(list);
        this.f425930o = new LinkedList(list2);
        if (list.size() == 1 && com.tencent.mm.storage.d3.d4((String) this.f425928m.getFirst())) {
            c();
        } else {
            b();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:123:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01e9  */
    @Override // com.tencent.mm.modelbase.u0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onSceneEnd(int r22, int r23, java.lang.String r24, com.tencent.mm.modelbase.n1 r25) {
        /*
            Method dump skipped, instructions count: 610
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: xp4.d4.onSceneEnd(int, int, java.lang.String, com.tencent.mm.modelbase.n1):void");
    }
}
