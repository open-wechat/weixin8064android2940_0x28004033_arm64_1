package com.tencent.mm.plugin.setting.ui.setting;

import android.app.ProgressDialog;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.WC3DTouchHomeShortCutStruct;
import com.tencent.mm.plugin.secdata.ui.MMSecDataActivity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import wq4.jv3;
import wq4.na3;

@rg0.a2
/* loaded from: classes9.dex */
public class SelfQRCodeUI extends MMSecDataActivity implements com.tencent.mm.modelbase.u0 {
    public static final String D = eo.m.b().toString() + "/Pictures/Screenshots/";

    /* renamed from: q, reason: collision with root package name */
    public LinearLayout f150812q;

    /* renamed from: r, reason: collision with root package name */
    public LinearLayout f150813r;

    /* renamed from: s, reason: collision with root package name */
    public View f150814s;

    /* renamed from: t, reason: collision with root package name */
    public TextView f150815t;

    /* renamed from: u, reason: collision with root package name */
    public ImageView f150816u;

    /* renamed from: v, reason: collision with root package name */
    public ImageView f150817v;

    /* renamed from: w, reason: collision with root package name */
    public ImageView f150818w;

    /* renamed from: y, reason: collision with root package name */
    public g4 f150820y;

    /* renamed from: z, reason: collision with root package name */
    public List f150821z;

    /* renamed from: e, reason: collision with root package name */
    public ProgressDialog f150803e = null;

    /* renamed from: f, reason: collision with root package name */
    public ImageView f150804f = null;

    /* renamed from: g, reason: collision with root package name */
    public ImageView f150805g = null;

    /* renamed from: h, reason: collision with root package name */
    public TextView f150806h = null;

    /* renamed from: i, reason: collision with root package name */
    public TextView f150807i = null;

    /* renamed from: m, reason: collision with root package name */
    public String f150808m = "";

    /* renamed from: n, reason: collision with root package name */
    public boolean f150809n = false;

    /* renamed from: o, reason: collision with root package name */
    public byte[] f150810o = null;

    /* renamed from: p, reason: collision with root package name */
    public Bitmap f150811p = null;

    /* renamed from: x, reason: collision with root package name */
    public boolean f150819x = false;
    public final Set A = new HashSet();
    public final com.tencent.mm.sdk.platformtools.e4 B = new com.tencent.mm.sdk.platformtools.e4(new z3(this), true);
    public final ht4.o0 C = new a4(this);

    public static void L6(SelfQRCodeUI selfQRCodeUI) {
        tw4.e1.J(selfQRCodeUI, true, selfQRCodeUI.getString(R.string.i2g), selfQRCodeUI.getString(R.string.i2h), selfQRCodeUI.getString(R.string.i2i), selfQRCodeUI.getString(R.string.f46319sg), new q3(selfQRCodeUI), null);
    }

    public final void M6(int i16) {
        com.tencent.mm.modelbase.n1 wVar;
        int iQ1 = this.f150809n ? com.tencent.mm.sdk.platformtools.x8.q1((Integer) rg0.j1.u().d().l(66561, null)) : 0;
        if (com.tencent.mm.storage.d3.h4(this.f150808m)) {
            o60.y yVar = (o60.y) bv4.n0.c(o60.y.class);
            String str = this.f150808m;
            ((n60.i) yVar).getClass();
            wVar = new ox0.w(str);
            rg0.j1.d().g(wVar);
        } else {
            w80.n2 n2Var = (w80.n2) bv4.n0.c(w80.n2.class);
            String str2 = this.f150808m;
            ((v80.q2) n2Var).getClass();
            nv0.a aVar = new nv0.a(str2, iQ1, i16);
            rg0.j1.d().g(aVar);
            wVar = aVar;
        }
        this.f150803e = tw4.e1.P(getContext(), getString(R.string.f46545yv), getString(R.string.f48759ih3), true, true, new n3(this, wVar));
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00ff  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void N6(int r9, int r10, java.lang.String r11, com.tencent.mm.plugin.setting.ui.setting.f4 r12) {
        /*
            Method dump skipped, instructions count: 316
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.setting.ui.setting.SelfQRCodeUI.N6(int, int, java.lang.String, com.tencent.mm.plugin.setting.ui.setting.f4):void");
    }

    public final void O6() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelfQRCodeNewUI", "updateNewFriendData, selfCode = %s", Boolean.valueOf(this.f150819x));
        if (this.f150819x) {
            s53.q qVarSa = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).sa();
            if (qVarSa instanceof com.tencent.mm.storage.s6) {
                com.tencent.mm.storage.s6 s6Var = (com.tencent.mm.storage.s6) qVarSa;
                try {
                    int iS0 = s6Var.S0();
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelfQRCodeNewUI", "initView, newCount = %s", Integer.valueOf(iS0));
                    if (iS0 > 0) {
                        this.f150813r.setVisibility(0);
                        View view = this.f150814s;
                        ArrayList arrayList = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList.add(0);
                        Collections.reverse(arrayList);
                        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SelfQRCodeUI", "updateNewFriendData", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view.setVisibility(((Integer) arrayList.get(0)).intValue());
                        ie0.a.f(view, "com/tencent/mm/plugin/setting/ui/setting/SelfQRCodeUI", "updateNewFriendData", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        this.f150812q.setBackground(getResources().getDrawable(R.drawable.azc));
                        ((rd5.t0) rd5.t0.f344539d).g(new t3(this, 2L));
                        this.f150815t.setText(getString(R.string.f48760ih4, Integer.valueOf(iS0)));
                        this.f150813r.setOnClickListener(new b4(this));
                        List listD1 = s6Var.d1(3);
                        this.f150821z = listD1;
                        if (((ArrayList) listD1).size() >= 3) {
                            P6((com.tencent.mm.storage.q6) ((ArrayList) this.f150821z).get(2), (com.tencent.mm.storage.q6) ((ArrayList) this.f150821z).get(1), (com.tencent.mm.storage.q6) ((ArrayList) this.f150821z).get(0));
                        } else if (((ArrayList) this.f150821z).size() >= 2) {
                            P6((com.tencent.mm.storage.q6) ((ArrayList) this.f150821z).get(1), (com.tencent.mm.storage.q6) ((ArrayList) this.f150821z).get(0), null);
                        } else if (((ArrayList) this.f150821z).size() >= 1) {
                            P6((com.tencent.mm.storage.q6) ((ArrayList) this.f150821z).get(0), null, null);
                        } else {
                            P6(null, null, null);
                        }
                    } else {
                        this.f150813r.setVisibility(4);
                        View view2 = this.f150814s;
                        ArrayList arrayList2 = new ArrayList();
                        ThreadLocal threadLocal2 = je0.c.f279565a;
                        arrayList2.add(4);
                        Collections.reverse(arrayList2);
                        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SelfQRCodeUI", "updateNewFriendData", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                        ie0.a.f(view2, "com/tencent/mm/plugin/setting/ui/setting/SelfQRCodeUI", "updateNewFriendData", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        this.f150812q.setBackground(getResources().getDrawable(R.drawable.az8));
                    }
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelfQRCodeNewUI", "updateNewFriendData, e = %s", e16);
                }
            }
        }
    }

    public final void P6(com.tencent.mm.storage.q6 q6Var, com.tencent.mm.storage.q6 q6Var2, com.tencent.mm.storage.q6 q6Var3) {
        Set set = this.A;
        if (q6Var != null) {
            this.f150816u.setVisibility(0);
            ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(this.f150816u, q6Var.field_talker);
            ((HashSet) set).add(q6Var.field_talker);
        } else {
            this.f150816u.setVisibility(8);
        }
        if (q6Var2 != null) {
            this.f150817v.setVisibility(0);
            ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(this.f150817v, q6Var2.field_talker);
            ((HashSet) set).add(q6Var2.field_talker);
        } else {
            this.f150817v.setVisibility(8);
        }
        if (q6Var3 == null) {
            this.f150818w.setVisibility(8);
            return;
        }
        this.f150818w.setVisibility(0);
        ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(this.f150818w, q6Var3.field_talker);
        ((HashSet) set).add(q6Var3.field_talker);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.ckc;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0251  */
    @Override // com.tencent.mm.ui.MMActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void initView() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 765
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.setting.ui.setting.SelfQRCodeUI.initView():void");
    }

    @Override // com.tencent.mm.ui.MMActivity
    public boolean isLayoutInDecorView() {
        return true;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        hideActionbarLine();
        g4 g4Var = new g4(this, this);
        this.f150820y = g4Var;
        g4Var.startWatching();
        rg0.j1.d().a(x61.r0.CTRL_INDEX, this);
        rg0.j1.d().a(q51.o1.CTRL_INDEX, this);
        initView();
        this.f150804f.post(new v3(this));
        jv3 jv3Var = (jv3) ((y80.e) ((z80.e) bv4.n0.c(z80.e.class))).ma(this, 1, 3, jv3.class);
        if (jv3Var != null && "launch_type_my_qrcode".equals(jv3Var.f402705d)) {
            WC3DTouchHomeShortCutStruct wC3DTouchHomeShortCutStruct = new WC3DTouchHomeShortCutStruct();
            wC3DTouchHomeShortCutStruct.f59131d = 3L;
            wC3DTouchHomeShortCutStruct.f59132e = 1L;
            wC3DTouchHomeShortCutStruct.k();
            wC3DTouchHomeShortCutStruct.o();
        }
        if (this.f150819x) {
            s53.q qVarSa = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).sa();
            if (qVarSa instanceof com.tencent.mm.storage.s6) {
                ((com.tencent.mm.storage.s6) qVarSa).add(this.C);
            }
            O6();
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        rg0.j1.d().s(x61.r0.CTRL_INDEX, this);
        rg0.j1.d().s(q51.o1.CTRL_INDEX, this);
        g4 g4Var = this.f150820y;
        if (g4Var != null) {
            g4Var.stopWatching();
        }
        Bitmap bitmap = this.f150811p;
        if (bitmap != null && !bitmap.isRecycled()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelfQRCodeNewUI", "bitmap recycle %s", this.f150811p.toString());
            this.f150811p.recycle();
        }
        if (this.f150819x) {
            List list = this.f150821z;
            if (list != null && !((ArrayList) list).isEmpty()) {
                s53.q qVarSa = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).sa();
                if (!(qVarSa instanceof com.tencent.mm.storage.s6)) {
                    return;
                }
                com.tencent.mm.storage.s6 s6Var = (com.tencent.mm.storage.s6) qVarSa;
                Iterator it = ((HashSet) this.A).iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelfQRCodeNewUI", "onDestroy, unsetNew item.field_talker = %s,", str);
                        s6Var.e1(str);
                    }
                }
            }
            rg0.j1.i();
            if (rg0.j1.a()) {
                s53.q qVarSa2 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).sa();
                if (qVarSa2 instanceof com.tencent.mm.storage.s6) {
                    ((com.tencent.mm.storage.s6) qVarSa2).remove(this.C);
                }
            }
        }
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (com.tencent.mm.storage.d3.E4(this.f150808m)) {
            return;
        }
        yt.u2 u2Var = (yt.u2) bv4.n0.c(yt.u2.class);
        String str = this.f150808m;
        ((xt.o) u2Var).getClass();
        if (bu0.z.i(str)) {
            return;
        }
        View viewFindViewById = findViewById(R.id.ml7);
        if ((nt0.w1.k() & 2) == 0) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SelfQRCodeUI", "checkHideQRCode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/setting/ui/setting/SelfQRCodeUI", "checkHideQRCode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f150804f.setAlpha(1.0f);
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SelfQRCodeUI", "checkHideQRCode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/setting/ui/setting/SelfQRCodeUI", "checkHideQRCode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f150804f.setAlpha(0.1f);
        findViewById(R.id.ml6).setOnClickListener(new c4(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelfQRCodeNewUI", "onSceneEnd: errType = " + i16 + " errCode = " + i17 + " errMsg = " + str, null);
        ProgressDialog progressDialog = this.f150803e;
        if (progressDialog != null) {
            progressDialog.dismiss();
            this.f150803e = null;
        }
        if (n1Var instanceof w80.a2) {
            N6(i16, i17, str, new r3(this, (w80.a2) n1Var));
        } else if (n1Var instanceof o60.t) {
            na3 na3Var = (na3) ((com.tencent.mm.modelbase.o) n1Var.getReqResp()).f66621b.f66604a;
            N6(i16, i17, str, new s3(this, na3Var.f405533d.f181696a, na3Var.f405534e));
        }
    }

    @Override // com.tencent.mm.plugin.secdata.ui.MMSecDataActivity, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(op3.b.class);
    }
}
