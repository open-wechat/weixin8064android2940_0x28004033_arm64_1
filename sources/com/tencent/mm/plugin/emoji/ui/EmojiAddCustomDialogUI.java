package com.tencent.mm.plugin.emoji.ui;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.EmojiUpdatePanelEvent;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.storage.r4;
import com.tencent.mm.ui.MMBaseActivity;
import com.tencent.mm.vfs.w6;
import com.tencent.wxmm.v2helper;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import tw4.u7;
import wq4.af0;
import wq4.hu5;
import wq4.iu5;
import wq4.th6;
import wq4.zf0;

/* loaded from: classes10.dex */
public class EmojiAddCustomDialogUI extends MMBaseActivity implements com.tencent.mm.modelbase.u0 {
    public static final /* synthetic */ int G = 0;
    public zf0 A;
    public Boolean B;
    public Boolean C;
    public Boolean D;
    public Boolean E;
    public final Runnable F = new h(this);

    /* renamed from: f, reason: collision with root package name */
    public String f92293f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f92294g;

    /* renamed from: h, reason: collision with root package name */
    public int f92295h;

    /* renamed from: i, reason: collision with root package name */
    public String f92296i;

    /* renamed from: m, reason: collision with root package name */
    public String f92297m;

    /* renamed from: n, reason: collision with root package name */
    public EmojiInfo f92298n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f92299o;

    /* renamed from: p, reason: collision with root package name */
    public kq.k f92300p;

    /* renamed from: q, reason: collision with root package name */
    public Context f92301q;

    /* renamed from: r, reason: collision with root package name */
    public ProgressDialog f92302r;

    /* renamed from: s, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.g0 f92303s;

    /* renamed from: t, reason: collision with root package name */
    public c65.c f92304t;

    /* renamed from: u, reason: collision with root package name */
    public List f92305u;

    /* renamed from: v, reason: collision with root package name */
    public int f92306v;

    /* renamed from: w, reason: collision with root package name */
    public th6 f92307w;

    /* renamed from: x, reason: collision with root package name */
    public FinderObject f92308x;

    /* renamed from: y, reason: collision with root package name */
    public String f92309y;

    /* renamed from: z, reason: collision with root package name */
    public List f92310z;

    public static void F6(EmojiAddCustomDialogUI emojiAddCustomDialogUI) {
        if (emojiAddCustomDialogUI.isFinishing()) {
            return;
        }
        Context context = emojiAddCustomDialogUI.f92301q;
        tw4.e1.x(context, context.getString(R.string.bvl), "", emojiAddCustomDialogUI.getString(R.string.f48130fz1), new o(emojiAddCustomDialogUI));
    }

    public static void G6(final EmojiAddCustomDialogUI emojiAddCustomDialogUI, final String str, af0 af0Var) {
        boolean z16;
        if (str != null && !str.equals(emojiAddCustomDialogUI.f92298n.getMd5())) {
            ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).getClass();
            emojiAddCustomDialogUI.f92298n = r4.f().c().X1(str);
        }
        if (af0Var != null) {
            EmojiInfo emojiInfo = emojiAddCustomDialogUI.f92298n;
            long j16 = emojiInfo.field_emojiFlag;
            ru1.m.a(af0Var, emojiInfo);
            emojiAddCustomDialogUI.f92298n.field_emojiFlag = j16;
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.emoji.EmojiAddCustomDialogUI", "update emoji info for %s", str);
            z16 = true;
        } else {
            z16 = false;
        }
        EmojiInfo emojiInfo2 = emojiAddCustomDialogUI.f92298n;
        int i16 = emojiInfo2.field_catalog;
        ht4.e0 e0Var = EmojiInfo.f183366z2;
        if (i16 != 81) {
            emojiInfo2.field_catalog = 81;
            rp.a.f().d(emojiAddCustomDialogUI.f92298n, false);
            ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).getClass();
            emojiAddCustomDialogUI.f92298n.field_reserved3 = r4.f().c().c2() + 1;
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            Integer numValueOf = Integer.valueOf(emojiAddCustomDialogUI.f92295h);
            String md52 = emojiAddCustomDialogUI.f92298n.getMd5();
            EmojiInfo emojiInfo3 = emojiAddCustomDialogUI.f92298n;
            g0Var.c(10431, numValueOf, md52, emojiInfo3.field_designerID, emojiInfo3.field_groupId, 0, 0, Integer.valueOf(emojiAddCustomDialogUI.f92298n.field_size), emojiAddCustomDialogUI.f92296i, emojiAddCustomDialogUI.f92298n.field_activityid, emojiAddCustomDialogUI.f92297m, emojiAddCustomDialogUI.L6(), "");
            z16 = true;
        }
        if (z16) {
            ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).getClass();
            r4.f().c().F3(emojiAddCustomDialogUI.f92298n);
        }
        if (emojiAddCustomDialogUI.f92294g) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(emojiAddCustomDialogUI.f92298n.getMd5());
            ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).getClass();
            r4.f().c().m3(0, arrayList);
        }
        if (com.tencent.mm.storage.l4.f183600d.da()) {
            com.tencent.mm.smiley.b0 b0Var = com.tencent.mm.smiley.b0.f182735a;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EmojiOcrService", "restart", null);
            b0Var.e(com.tencent.mm.smiley.v.f182915d);
        } else if (!TextUtils.isEmpty(emojiAddCustomDialogUI.f92298n.field_meanings)) {
            com.tencent.mm.storage.d4 d4Var = com.tencent.mm.storage.d4.f183316j;
            if (d4Var.e()) {
                d4Var.g();
            }
        }
        String strI0 = emojiAddCustomDialogUI.f92298n.i0();
        if (!x8.K0(emojiAddCustomDialogUI.f92298n.field_thumbUrl) && !w6.k(strI0)) {
            wu0.f fVar = new wu0.f();
            fVar.f417285f = strI0;
            fVar.f417281b = true;
            fVar.f417280a = false;
            vu0.a.b().h(emojiAddCustomDialogUI.f92298n.field_thumbUrl, null, fVar.a());
        }
        EmojiUpdatePanelEvent emojiUpdatePanelEvent = new EmojiUpdatePanelEvent();
        emojiUpdatePanelEvent.f51452g.f214072a = 1;
        emojiUpdatePanelEvent.e();
        if (!emojiUpdatePanelEvent.f51453h.f214143a) {
            ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).getClass();
            hu5 hu5VarG0 = r4.f().e().G0();
            if (hu5VarG0 != null) {
                Iterator it = hu5VarG0.f401075d.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    iu5 iu5Var = (iu5) it.next();
                    if (iu5Var.f401884d.equals(String.valueOf(18))) {
                        iu5Var.f401885e = 0;
                        break;
                    }
                }
            }
            ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).getClass();
            r4.f().e().R0(hu5VarG0);
            hs4.c.f264708b.a(-29414086, String.valueOf(18));
        }
        emojiAddCustomDialogUI.I6();
        rd5.u0 u0Var = rd5.t0.f344539d;
        Runnable runnable = new Runnable() { // from class: com.tencent.mm.plugin.emoji.ui.EmojiAddCustomDialogUI$$a
            @Override // java.lang.Runnable
            public final void run() {
                EmojiAddCustomDialogUI emojiAddCustomDialogUI2 = this.f92311d;
                if (!emojiAddCustomDialogUI2.C.booleanValue()) {
                    u7.h(com.tencent.mm.sdk.platformtools.a3.f181960a, emojiAddCustomDialogUI2.getString(R.string.f45980i8));
                }
                Intent intent = new Intent();
                intent.putExtra("extra_id", str);
                intent.putExtra("activityId", emojiAddCustomDialogUI2.f92298n.field_activityid);
                emojiAddCustomDialogUI2.setResult(-1, intent);
                emojiAddCustomDialogUI2.finish();
            }
        };
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.z(runnable, 300L, false);
    }

    public final void H6(final String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.EmojiAddCustomDialogUI", "[cpan] save emoji onSceneEnd error.", null);
        I6();
        runOnUiThread(new Runnable() { // from class: com.tencent.mm.plugin.emoji.ui.EmojiAddCustomDialogUI$$c
            @Override // java.lang.Runnable
            public final void run() {
                int i16 = EmojiAddCustomDialogUI.G;
                EmojiAddCustomDialogUI emojiAddCustomDialogUI = this.f92314d;
                emojiAddCustomDialogUI.getClass();
                String str2 = str;
                if (TextUtils.isEmpty(str2)) {
                    tw4.e1.S(emojiAddCustomDialogUI.f92301q, com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.buj));
                } else {
                    tw4.e1.S(emojiAddCustomDialogUI.f92301q, str2);
                }
            }
        });
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        Integer numValueOf = Integer.valueOf(this.f92295h);
        String md52 = this.f92298n.getMd5();
        EmojiInfo emojiInfo = this.f92298n;
        g0Var.c(10431, numValueOf, md52, emojiInfo.field_designerID, emojiInfo.field_groupId, 1, 3, Integer.valueOf(this.f92298n.field_size), this.f92296i, this.f92298n.field_activityid, this.f92297m, L6(), "");
        setResult(0);
        finish();
    }

    public void I6() {
        com.tencent.mm.sdk.platformtools.x3.l(this.F);
        ProgressDialog progressDialog = this.f92302r;
        if (progressDialog == null || !progressDialog.isShowing()) {
            return;
        }
        this.f92302r.dismiss();
    }

    public final void J6(EmojiInfo emojiInfo) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.EmojiAddCustomDialogUI", "[cpan] save emoji start.do NetSceneBackupEmojiOperate", null);
        ArrayList arrayList = new ArrayList();
        arrayList.add(emojiInfo.getMd5());
        jq.b bVar = new jq.b(0, 4, arrayList);
        bVar.f66560i = true;
        bVar.j().m(this.f92304t).s(new i(this, emojiInfo));
    }

    public final void K6(af0 af0Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.EmojiAddCustomDialogUI", "start upload emoji", null);
        kq.k kVar = this.f92300p;
        if (kVar != null) {
            kVar.f293525e = null;
        }
        a45.c cVar = new a45.c(this.f92298n.X0());
        cVar.f993b = ((cu1.h) ((gz.g) ((qt1.s) bv4.n0.c(qt1.s.class))).aa()).L(this.f92298n, this.f92299o);
        int iC = ho.c.c();
        cVar.f994c = iC;
        cVar.f995d = iC;
        cVar.a(new k(this, af0Var));
    }

    public final String L6() {
        String str = this.f92309y;
        if (str != null && !str.isEmpty()) {
            return this.f92309y;
        }
        FinderObject finderObject = this.f92308x;
        return finderObject == null ? "" : ah0.v.t(finderObject.getId());
    }

    public final void M6(String str) {
        if (isFinishing()) {
            return;
        }
        com.tencent.mm.ui.widget.dialog.g0 g0VarE = tw4.e1.E(this, str, "", true);
        this.f92303s = g0VarE;
        g0VarE.setOnDismissListener(new q(this));
    }

    public final void N6(String str) {
        if (str != null && !str.equals(this.f92298n.getMd5())) {
            ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).getClass();
            this.f92298n = r4.f().c().X1(str);
        }
        if (isFinishing()) {
            return;
        }
        if (!this.D.booleanValue()) {
            com.tencent.mm.ui.widget.dialog.g0 g0VarJ = tw4.e1.j(this.f92301q, R.string.c0g, R.string.f46357tj, R.string.byz, R.string.f46319sg, new l(this), new m(this));
            if (g0VarJ != null) {
                g0VarJ.setOnDismissListener(new n(this));
                return;
            }
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("extra_id", str);
        EmojiInfo emojiInfo = this.f92298n;
        if (emojiInfo != null) {
            intent.putExtra("activityId", emojiInfo.field_activityid);
        }
        setResult(1, intent);
        finish();
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(0, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x02d7  */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r18) {
        /*
            Method dump skipped, instructions count: 768
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.emoji.ui.EmojiAddCustomDialogUI.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.ui.MMBaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        rg0.j1.n().f345592b.s(v2helper.EMethodSetNgStrength, this);
        rg0.j1.n().f345592b.s(698, this);
        com.tencent.mm.sdk.platformtools.x3.l(this.F);
        super.onDestroy();
        this.f92304t.dead();
        kq.k kVar = this.f92300p;
        if (kVar != null) {
            kVar.f293525e = null;
        }
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        EmojiInfo emojiInfo;
        int type = n1Var.getType();
        if (type == 698) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.EmojiAddCustomDialogUI", "add backup %d, %d", Integer.valueOf(i16), Integer.valueOf(i17));
            if (i16 != 0 || i17 != 0) {
                H6("");
                return;
            }
            bq.t.g().n(true);
            bq.t.g().l(true);
            r4.f().c().m3(0, Arrays.asList(this.f92298n.getMd5()));
            com.tencent.mm.storage.d4.f183316j.g();
            rd5.u0 u0Var = rd5.t0.f344539d;
            Runnable runnable = new Runnable() { // from class: com.tencent.mm.plugin.emoji.ui.EmojiAddCustomDialogUI$$b
                @Override // java.lang.Runnable
                public final void run() {
                    EmojiAddCustomDialogUI emojiAddCustomDialogUI = this.f92313d;
                    if (!emojiAddCustomDialogUI.C.booleanValue()) {
                        u7.h(com.tencent.mm.sdk.platformtools.a3.f181960a, emojiAddCustomDialogUI.getString(R.string.f45980i8));
                    }
                    Intent intent = new Intent();
                    intent.putExtra("extra_id", emojiAddCustomDialogUI.f92298n.getMd5());
                    intent.putExtra("activityId", emojiAddCustomDialogUI.f92298n.field_activityid);
                    emojiAddCustomDialogUI.setResult(-1, intent);
                    emojiAddCustomDialogUI.finish();
                }
            };
            rd5.t0 t0Var = (rd5.t0) u0Var;
            t0Var.getClass();
            t0Var.z(runnable, 300L, false);
            return;
        }
        if (type == 423 && (n1Var instanceof du1.l)) {
            du1.l lVar = (du1.l) n1Var;
            if (x8.K0(lVar.f216099f) || (emojiInfo = this.f92298n) == null || x8.K0(emojiInfo.field_groupId) || !this.f92298n.field_groupId.equalsIgnoreCase(lVar.f216099f)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.EmojiAddCustomDialogUI", "no the same product ID", null);
                return;
            }
            if (i16 == 0 && i17 == 0) {
                J6(this.f92298n);
                return;
            }
            if (i17 == 4) {
                I6();
                if (this.f92295h != 0) {
                    M6(getString(R.string.bun));
                    return;
                }
                String str2 = this.f92298n.field_groupId;
                if (isFinishing()) {
                    return;
                }
                com.tencent.mm.ui.widget.dialog.g0 g0VarE = tw4.e1.E(this, getString(R.string.bun), "", true);
                this.f92303s = g0VarE;
                g0VarE.t(R.string.f46319sg, new f(this));
                this.f92303s.w(R.string.bup, new g(this, str2));
                return;
            }
            if (i17 == 8) {
                I6();
                M6(getString(R.string.bum));
            } else if (i17 == 9) {
                I6();
                M6(getString(R.string.bul));
            } else if (i17 == -2) {
                I6();
                M6(getString(R.string.buo));
            } else {
                I6();
                M6(getString(R.string.buj));
            }
        }
    }
}
