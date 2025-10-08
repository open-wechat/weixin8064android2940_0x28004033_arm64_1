package xp4;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.ModNewContactEvent;
import com.tencent.mm.feature.openim.impl.SpamInfo;
import com.tencent.mm.sdk.platformtools.x8;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import nt0.w6;
import nt0.x7;
import nt0.y7;
import wq4.al6;
import wq4.dp3;
import wq4.el6;
import wq4.fl6;
import wq4.gl6;
import wq4.zk6;

/* loaded from: classes7.dex */
public class a implements com.tencent.mm.modelbase.u0 {
    public dp3 E;
    public al6 F;
    public c4 G;
    public Map I;

    /* renamed from: d */
    public gr.e f425862d;

    /* renamed from: e */
    public gr.f f425863e;

    /* renamed from: f */
    public Context f425864f;

    /* renamed from: i */
    public LinkedList f425867i;

    /* renamed from: n */
    public SpamInfo f425869n;

    /* renamed from: p */
    public String f425871p;

    /* renamed from: t */
    public String f425875t;

    /* renamed from: u */
    public String f425876u;

    /* renamed from: o */
    public String f425870o = "";

    /* renamed from: q */
    public String f425872q = "";

    /* renamed from: r */
    public String f425873r = "";

    /* renamed from: s */
    public String f425874s = "";

    /* renamed from: v */
    public boolean f425877v = true;

    /* renamed from: w */
    public boolean f425878w = true;

    /* renamed from: x */
    public boolean f425879x = true;

    /* renamed from: y */
    public String f425880y = "";

    /* renamed from: z */
    public boolean f425881z = false;
    public String A = "";
    public int B = 0;
    public int C = 0;
    public String D = "";
    public String H = "";

    /* renamed from: J */
    public final List f425861J = new LinkedList();
    public boolean K = false;
    public String L = "";

    /* renamed from: h */
    public LinkedList f425866h = new LinkedList();

    /* renamed from: m */
    public LinkedList f425868m = new LinkedList();

    /* renamed from: g */
    public com.tencent.mm.ui.widget.dialog.r3 f425865g = null;

    public a(Context context, gr.e eVar) {
        this.f425864f = context;
        this.f425862d = eVar;
    }

    public static boolean h(com.tencent.mm.pluginsdk.model.a3 a3Var, gl6 gl6Var) {
        int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_stranger_bad_man_error_dialog_show_switch, 1);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AddContact", "isSupportStrangerBadManDialogShow() swt:%s", Integer.valueOf(iSa));
        if (!(iSa == 1)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AddContact", "needShowDialog, isSupportStrangerBadManDialogShow is 0.", null);
            return false;
        }
        if (gl6Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AddContact", "needShowDialog, verifyUserSpamInfo is null.", null);
            return false;
        }
        if (a3Var.f178571g != 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AddContact", "needShowDialog, is not MM_VERIFYUSER_ADDCONTACT.", null);
            return false;
        }
        if (!x8.K0(gl6Var.f400031f) && !x8.K0(gl6Var.f400030e)) {
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AddContact", "needShowDialog, key word is null.", null);
        return false;
    }

    public static boolean i(com.tencent.mm.pluginsdk.model.a3 a3Var) {
        if (!(a3Var instanceof com.tencent.mm.pluginsdk.model.a3)) {
            return false;
        }
        fl6 fl6Var = (fl6) a3Var.f178569e.f66621b.f66604a;
        if (fl6Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AddContact", "needShowErrorDialog, response is null.", null);
            return false;
        }
        if (a3Var.f178571g == 1) {
            return h(a3Var, fl6Var.f399157f);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AddContact", "needShowErrorDialog, MM_VERIFYUSER_ADDCONTACT is not.", null);
        return false;
    }

    public void a(String str, String str2, LinkedList linkedList) {
        this.f425874s = str2;
        b(str, linkedList, false, "");
    }

    public void b(String str, LinkedList linkedList, boolean z16, String str2) {
        nh5.a.g(null, str != null && str.length() > 0);
        nh5.a.g(null, linkedList != null);
        this.f425877v = z16;
        this.f425870o = str2;
        this.f425867i = linkedList;
        this.f425866h.add(str);
        this.f425873r = str;
        d();
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(int r5, int r6, java.lang.String r7) {
        /*
            r4 = this;
            android.content.Context r0 = r4.f425864f
            boolean r0 = r0 instanceof android.app.Activity
            if (r0 == 0) goto L1a
            java.lang.Class<em.k> r0 = em.k.class
            bv4.m r0 = bv4.n0.c(r0)
            em.k r0 = (em.k) r0
            android.content.Context r1 = r4.f425864f
            em.a r0 = (em.a) r0
            boolean r0 = r0.Ca(r1, r5, r6, r7)
            if (r0 == 0) goto L1a
            goto La8
        L1a:
            tl.a r0 = tl.a.b(r7)
            if (r0 == 0) goto L2a
            java.lang.String r1 = r0.f365352b
            boolean r1 = com.tencent.mm.sdk.platformtools.x8.K0(r1)
            if (r1 != 0) goto L2a
            java.lang.String r7 = r0.f365352b
        L2a:
            boolean r1 = r4.f425881z
            if (r1 == 0) goto L3d
            boolean r1 = com.tencent.mm.sdk.platformtools.x8.K0(r7)
            if (r1 != 0) goto L3d
            android.content.Context r5 = r4.f425864f
            java.lang.String r6 = ""
            tw4.e1.r(r5, r7, r6)
            goto La8
        L3d:
            r1 = 4
            r2 = 1
            if (r5 != r1) goto L56
            r3 = -22
            if (r6 != r3) goto L56
            android.content.Context r5 = r4.f425864f
            r6 = 2131755233(0x7f1000e1, float:1.914134E38)
            java.lang.String r6 = r5.getString(r6)
            android.widget.Toast r5 = co.a.makeText(r5, r6, r2)
            r5.show()
            goto La8
        L56:
            if (r5 != r1) goto L98
            r5 = -24
            if (r6 == r5) goto L60
            r5 = -20604(0xffffffffffffaf84, float:NaN)
            if (r6 != r5) goto L98
        L60:
            boolean r5 = com.tencent.mm.sdk.platformtools.x8.K0(r7)
            if (r5 != 0) goto L98
            if (r0 == 0) goto L8e
            java.lang.String r5 = r0.f365352b
            boolean r6 = com.tencent.mm.sdk.platformtools.x8.K0(r5)
            if (r6 != 0) goto La8
            int r6 = r0.f365353c
            if (r6 != r1) goto L84
            tl.i r6 = r0.f365356f
            if (r6 == 0) goto L84
            int r6 = r6.f365387d
            if (r6 != r2) goto L84
            w55.b r5 = w55.b.f389067a
            android.content.Context r6 = r4.f425864f
            r5.a(r6, r0)
            goto La8
        L84:
            android.content.Context r6 = r4.f425864f
            android.widget.Toast r5 = co.a.makeText(r6, r5, r2)
            r5.show()
            goto La8
        L8e:
            android.content.Context r5 = r4.f425864f
            android.widget.Toast r5 = co.a.makeText(r5, r7, r2)
            r5.show()
            goto La8
        L98:
            android.content.Context r5 = r4.f425864f
            r6 = 2131755232(0x7f1000e0, float:1.9141337E38)
            java.lang.String r6 = r5.getString(r6)
            android.widget.Toast r5 = co.a.makeText(r5, r6, r2)
            r5.show()
        La8:
            java.lang.String r5 = r4.f425873r
            java.lang.String r6 = r4.f425880y
            r7 = 0
            r4.f(r7, r7, r5, r6)
            r4.e()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: xp4.a.c(int, int, java.lang.String):void");
    }

    public final void d() {
        rg0.j1.n().f345592b.a(30, this);
        rg0.j1.n().f345592b.a(i31.a.CTRL_INDEX, this);
        if (this.f425878w) {
            Context context = this.f425864f;
            this.f425865g = tw4.e1.P(context, context.getString(R.string.yv), this.f425864f.getString(R.string.bbj), true, true, new b(this));
        }
        if (com.tencent.mm.storage.d3.d4((String) this.f425866h.getFirst())) {
            SpamInfo spamInfo = this.f425869n;
            rg0.j1.n().f345592b.g(new ox0.o((String) this.f425866h.getFirst(), this.f425868m.isEmpty() ? "" : (String) this.f425868m.getFirst(), spamInfo == null ? null : spamInfo.f63373f));
            return;
        }
        com.tencent.mm.pluginsdk.model.a3 a3Var = new com.tencent.mm.pluginsdk.model.a3(1, this.f425866h, this.f425867i, this.f425868m, this.H, this.f425872q, this.I, this.f425874s, this.f425870o, this.L, this.f425861J);
        if (!x8.K0(this.f425875t)) {
            a3Var.U(this.f425875t, this.f425876u);
        }
        a3Var.T(this.A);
        a3Var.V(this.B);
        a3Var.Q(this.F);
        int i16 = this.C;
        com.tencent.mm.modelbase.o oVar = a3Var.f178569e;
        Iterator it = ((el6) oVar.f66620a.f66594a).f398273f.iterator();
        while (it.hasNext()) {
            ((zk6) it.next()).f416157u = i16;
        }
        String str = this.D;
        Iterator it5 = ((el6) oVar.f66620a.f66594a).f398273f.iterator();
        while (it5.hasNext()) {
            ((zk6) it5.next()).f416158v = str;
        }
        a3Var.S(this.f425879x);
        a3Var.R(this.E);
        rg0.j1.n().f345592b.g(a3Var);
    }

    public final void e() {
        c4 c4Var = this.G;
        if (c4Var != null) {
            c4Var.b();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AddContact", "errorFinishAddContact.", null);
        }
    }

    public final void f(boolean z16, boolean z17, String str, String str2) {
        gr.e eVar = this.f425862d;
        if (eVar != null) {
            eVar.a(z16, z17, str, str2);
        }
        if (z16) {
            ModNewContactEvent modNewContactEvent = new ModNewContactEvent();
            modNewContactEvent.f51844g.f214376a = str;
            modNewContactEvent.e();
        }
    }

    public final void g(com.tencent.mm.storage.d3 d3Var, final String str, final String str2) {
        String str3 = "";
        if (d3Var != null) {
            String str4 = d3Var.f248426y1;
            boolean z16 = x8.f182599a;
            if (str4 != null) {
                str3 = str4;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AddContact", "handleContactWithTicket userName:%s roomId:%s ticket:%s", str, str2, str3);
        if (!TextUtils.isEmpty(str3)) {
            m(str3);
            a(str, str2, this.f425867i);
        } else {
            ((w6) x7.a()).a(str, str2, new y7() { // from class: xp4.a$$c
                @Override // nt0.y7
                public final void a(String str5, boolean z17) {
                    String str6;
                    a aVar = this.f425884a;
                    aVar.getClass();
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AddContact", "handleContactWithTicket getContactCallBack() called with: username =%s, succ =%s", str5, Boolean.valueOf(z17));
                    com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str5, true);
                    if (d3VarN == null || (str6 = d3VarN.f248426y1) == null) {
                        str6 = "";
                    }
                    String str7 = str;
                    String str8 = str2;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AddContact", "handleContactWithTicket userName:%s roomId:%s ticket:%s", str7, str8, str6);
                    aVar.m(str6);
                    aVar.a(str7, str8, aVar.f425867i);
                }
            });
        }
    }

    public final void j(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var, String str2) {
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f425865g;
        if (r3Var != null) {
            r3Var.dismiss();
            this.f425865g = null;
        }
        rg0.j1.n().f345592b.s(30, this);
        rg0.j1.n().f345592b.s(i31.a.CTRL_INDEX, this);
        this.K = false;
        tl.a aVarB = tl.a.b(str);
        String str3 = (aVarB == null || x8.K0(aVarB.f365352b)) ? str : aVarB.f365352b;
        if (n1Var.getType() == 667) {
            boolean z16 = (i16 == 0 && i17 == 0) || i17 == -44;
            SpamInfo spamInfo = this.f425869n;
            int i18 = spamInfo != null && !TextUtils.isEmpty(spamInfo.f63372e) ? 4 : 3;
            int i19 = z16 ? 1 : 2;
            SpamInfo spamInfo2 = this.f425869n;
            q60.a.a(i18, i19, spamInfo2 != null ? spamInfo2.f63371d : 0);
        }
        if (i16 == 0 && i17 == 0) {
            if (n1Var.getType() == 30) {
                this.f425873r = ((com.tencent.mm.pluginsdk.model.a3) n1Var).L();
            } else if (n1Var.getType() == 667) {
                this.f425873r = ((ox0.o) n1Var).f322932f;
            }
            f(true, false, this.f425873r, this.f425880y);
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            Object[] objArr = new Object[7];
            objArr[0] = this.f425875t;
            objArr[1] = 1;
            objArr[2] = 0;
            objArr[3] = 0;
            objArr[4] = Integer.valueOf(this.f425867i.size() > 0 ? ((Integer) this.f425867i.getLast()).intValue() : 0);
            objArr[5] = 1;
            objArr[6] = 0;
            g0Var.c(18713, objArr);
            return;
        }
        if (i17 == -44) {
            String str4 = this.f425880y;
            gr.f fVar = this.f425863e;
            if (fVar != null) {
                if (fVar.a(this.f425873r, str4, this.f425868m.isEmpty() ? "" : (String) this.f425868m.getFirst(), i17, str2)) {
                    f(false, false, this.f425873r, str4);
                    return;
                }
            }
            l();
            return;
        }
        if (i17 == -4000) {
            String str5 = this.f425880y;
            gr.f fVar2 = this.f425863e;
            if (fVar2 != null) {
                if (fVar2.a(this.f425873r, str5, this.f425868m.isEmpty() ? "" : (String) this.f425868m.getFirst(), i17, str2)) {
                    f(false, false, this.f425873r, str5);
                    return;
                }
            }
            l();
            return;
        }
        if (i17 == -87) {
            Context context = this.f425864f;
            tw4.e1.F(context, context.getString(R.string.bc5), "", false, new DialogInterface.OnClickListener() { // from class: xp4.a$$a
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i26) {
                    a aVar = this.f425882d;
                    aVar.f(false, false, aVar.f425873r, aVar.f425880y);
                    aVar.e();
                }
            });
            return;
        }
        if (i17 == -101 && !x8.K0(str3)) {
            tw4.e1.F(this.f425864f, str3, "", false, new g(this));
            return;
        }
        if (i17 == -2) {
            if (x8.K0(str3)) {
                c(i16, i17, null);
                return;
            } else {
                Context context2 = this.f425864f;
                tw4.e1.D(context2, str3, context2.getString(R.string.yv), this.f425864f.getString(R.string.x1), false, new DialogInterface.OnClickListener() { // from class: xp4.a$$b
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i26) {
                        a aVar = this.f425883d;
                        aVar.f(false, false, aVar.f425873r, aVar.f425880y);
                        aVar.e();
                    }
                });
                return;
            }
        }
        if (i17 != -160) {
            c(i16, i17, str);
        } else if (x8.K0(str3)) {
            c(i16, i17, str);
        } else {
            Context context3 = this.f425864f;
            tw4.e1.z(context3, str3, "", context3.getResources().getString(R.string.sq), this.f425864f.getResources().getString(R.string.sg), new h(this), null);
        }
    }

    public void k(Activity activity, com.tencent.mm.storage.d3 d3Var, String str, LinkedList linkedList) {
        this.f425867i = linkedList;
        if (this.f425868m == null) {
            this.f425868m = new LinkedList();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AddContact", "sendRequestImmediateAddContact, userName: %s.", str);
        if (linkedList != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AddContact", "sendRequestImmediateAddContact, lstScene.size: %s.", Integer.valueOf(linkedList.size()));
        }
        if (d3Var != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AddContact", "sendRequestImmediateAddContact, contact getUsername: %s, getAntiSpamTicket: %s.", d3Var.h1(), d3Var.f248426y1);
        }
        String stringExtra = activity.getIntent().getStringExtra("room_name");
        String stringExtra2 = activity.getIntent().getStringExtra("AntispamTicket");
        boolean z16 = x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AddContact", "sendRequestImmediateAddContact\uff0c roomId = %s, antispamTicketFromCard = %s. lstScene:%s %s", stringExtra, stringExtra2, linkedList, new com.tencent.mm.sdk.platformtools.c4());
        if (!TextUtils.isEmpty(stringExtra2)) {
            m(stringExtra2);
            a(str, stringExtra, linkedList);
        } else if (TextUtils.isEmpty(stringExtra)) {
            g(d3Var, str, stringExtra);
        } else if (TextUtils.isEmpty(this.f425872q)) {
            g(d3Var, str, stringExtra);
        } else {
            a(str, stringExtra, linkedList);
        }
    }

    public final void l() {
        d4 d4Var = new d4(this.f425864f, new i(this));
        String str = this.f425871p;
        if (str != null) {
            d4Var.f425937v = str;
        }
        if (this.f425877v) {
            d4Var.g(this.f425866h, this.f425867i);
        } else {
            d4Var.f(this.f425866h, this.f425867i, this.f425868m);
        }
    }

    public void m(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f425868m.add(str);
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AddContact", "onSceneEnd, errType = " + i16 + ", errCode = " + i17 + "," + str, null);
        if (n1Var.getType() != 30 && n1Var.getType() != 667) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AddContact", "not expected scene,  type = " + n1Var.getType(), null);
            return;
        }
        boolean z16 = n1Var instanceof com.tencent.mm.pluginsdk.model.a3;
        if (z16 && ((com.tencent.mm.pluginsdk.model.a3) n1Var).f178571g != 1) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AddContact", "not opcode addcontact!", null);
            return;
        }
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f425865g;
        if (r3Var != null) {
            r3Var.dismiss();
            this.f425865g = null;
        }
        if (z16) {
            com.tencent.mm.pluginsdk.model.a3 a3Var = (com.tencent.mm.pluginsdk.model.a3) n1Var;
            fl6 fl6Var = (fl6) a3Var.f178569e.f66621b.f66604a;
            if (this.K) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AddContact", "needShowDialog, isShowErrorDialog.", null);
                return;
            }
            if (fl6Var != null && h(a3Var, fl6Var.f399157f)) {
                WeakReference weakReferenceJ = com.tencent.mm.app.x.INSTANCE.j();
                Activity activity = weakReferenceJ != null ? (Activity) weakReferenceJ.get() : null;
                if (activity != null) {
                    tw4.i3 i3Var = new tw4.i3(activity);
                    i3Var.L.setText(fl6Var.f399157f.f400030e);
                    i3Var.M.setText(fl6Var.f399157f.f400031f);
                    i3Var.N.setOnClickListener(new e(this, i3Var, i16, i17, str, n1Var, fl6Var));
                    d dVar = new d(this, i3Var);
                    i3Var.P.setOnClickListener(dVar);
                    View view = i3Var.G;
                    if (view != null) {
                        view.setOnClickListener(dVar);
                    }
                    c cVar = new c(this, fl6Var);
                    TextView textView = i3Var.Q;
                    textView.setOnClickListener(cVar);
                    if (x8.K0(fl6Var.f399157f.f400032g)) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMHalfBottomDialog", "hideLinkTips", null);
                        textView.setVisibility(4);
                    }
                    i3Var.A();
                    this.K = true;
                    c4 c4Var = this.G;
                    if (c4Var != null) {
                        c4Var.a();
                    }
                    i3Var.l(new f(this));
                    return;
                }
            }
        }
        j(i16, i17, str, n1Var, null);
    }
}
