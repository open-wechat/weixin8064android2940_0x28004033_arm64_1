package com.tencent.mm.plugin.ipcall.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mapsdk.internal.km;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.CheckCanSyncAddrBookEvent;
import com.tencent.mm.sdk.platformtools.SensorController;
import com.tencent.mm.sdk.platformtools.x8;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import nt0.n8;

/* loaded from: classes13.dex */
public class l6 implements com.tencent.mm.plugin.ipcall.l, sy2.a {
    public long A;

    /* renamed from: a */
    public EditText f134427a;

    /* renamed from: b */
    public TextView f134428b;

    /* renamed from: c */
    public TextView f134429c;

    /* renamed from: d */
    public ImageView f134430d;

    /* renamed from: e */
    public ImageView f134431e;

    /* renamed from: f */
    public IPCallFuncButton f134432f;

    /* renamed from: g */
    public IPCallFuncButton f134433g;

    /* renamed from: h */
    public IPCallFuncButton f134434h;

    /* renamed from: i */
    public ImageButton f134435i;

    /* renamed from: j */
    public DialPad f134436j;

    /* renamed from: k */
    public TextView f134437k;

    /* renamed from: l */
    public View f134438l;

    /* renamed from: m */
    public ImageButton f134439m;

    /* renamed from: n */
    public String f134440n;

    /* renamed from: o */
    public String f134441o;

    /* renamed from: q */
    public String f134443q;

    /* renamed from: r */
    public String f134444r;

    /* renamed from: s */
    public String f134445s;

    /* renamed from: t */
    public String f134446t;

    /* renamed from: u */
    public int f134447u;

    /* renamed from: v */
    public int f134448v;

    /* renamed from: w */
    public IPCallTalkUI f134449w;

    /* renamed from: x */
    public Bitmap f134450x;

    /* renamed from: y */
    public final com.tencent.mm.plugin.ipcall.j f134451y;

    /* renamed from: z */
    public k6 f134452z;

    /* renamed from: p */
    public int f134442p = -1;
    public long B = -1;
    public boolean C = false;
    public boolean D = true;
    public boolean E = false;
    public boolean F = false;

    public l6(IPCallTalkUI iPCallTalkUI) {
        this.f134449w = iPCallTalkUI;
        com.tencent.mm.plugin.ipcall.j jVar = com.tencent.mm.plugin.ipcall.model.r.fa().f134038i;
        this.f134451y = jVar;
        jVar.f133974d = this;
    }

    public final void a() {
        com.tencent.mm.plugin.ipcall.model.r.ga().f376889e = this.f134449w;
        uy2.d dVarGa = com.tencent.mm.plugin.ipcall.model.r.ga();
        uy2.l lVar = dVarGa.f376885a;
        lVar.f376907h = dVarGa;
        SensorController sensorController = lVar.f376903d;
        if (!sensorController.f181941h) {
            sensorController.b(lVar);
            if (lVar.f376904e.a(new uy2.i(lVar))) {
                lVar.f376905f = 0L;
            } else {
                lVar.f376905f = -1L;
            }
        }
        sy2.b bVar = com.tencent.mm.plugin.ipcall.model.r.ga().f376886b;
        if (bVar != null) {
            bVar.f359547k = this;
        }
        com.tencent.mm.plugin.ipcall.model.r.ga().f376888d = this;
        com.tencent.mm.plugin.ipcall.model.r.fa().f134038i.b(false);
    }

    public void b() {
        TextView textView = this.f134437k;
        if (textView != null) {
            textView.setVisibility(4);
        }
        View view = this.f134438l;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(4);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/ipcall/ui/TalkUIController", "dismissNetStatusWarning", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/ipcall/ui/TalkUIController", "dismissNetStatusWarning", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    public final void c() throws NoSuchAlgorithmException {
        this.f134427a.setKeyListener(null);
        this.f134427a.setHorizontallyScrolling(true);
        this.f134436j.setVisibility(4);
        this.f134436j.setTalkUIMode(true);
        if (!x8.K0(this.f134446t)) {
            h(this.f134446t);
        }
        if (eo.h.c(16)) {
            this.f134427a.setTypeface(Typeface.create("sans-serif-light", 0));
            this.f134428b.setTypeface(Typeface.create("sans-serif-light", 0));
        }
        if (!x8.K0(this.f134443q)) {
            this.f134450x = cz2.c.d(this.f134449w, this.f134443q, true);
        }
        if (this.f134450x == null && !x8.K0(this.f134441o)) {
            com.tencent.mm.sdk.platformtools.g5 g5Var = cz2.c.f207027a;
            CheckCanSyncAddrBookEvent checkCanSyncAddrBookEvent = new CheckCanSyncAddrBookEvent();
            checkCanSyncAddrBookEvent.e();
            if (checkCanSyncAddrBookEvent.f51393g.f213481a) {
                IPCallTalkUI iPCallTalkUI = this.f134449w;
                String str = this.f134441o;
                String strE = cz2.c.e(iPCallTalkUI, str);
                Bitmap bitmapD = x8.K0(strE) ? null : cz2.c.d(iPCallTalkUI, strE, true);
                if (bitmapD == null) {
                    CheckCanSyncAddrBookEvent checkCanSyncAddrBookEvent2 = new CheckCanSyncAddrBookEvent();
                    checkCanSyncAddrBookEvent2.e();
                    if (checkCanSyncAddrBookEvent2.f51393g.f213481a) {
                        String strJ = cz2.c.j(str);
                        if (!x8.K0(strJ)) {
                            bitmapD = ((com.tencent.mm.feature.avatar.w) ((rt.c0) bv4.n0.c(rt.c0.class))).ya(strJ, km.f31538e, km.f31538e, 4);
                        }
                    }
                }
                this.f134450x = bitmapD;
            }
        }
        if (this.f134450x == null && !x8.K0(this.f134445s)) {
            this.f134450x = ((com.tencent.mm.feature.avatar.w) ((rt.c0) bv4.n0.c(rt.c0.class))).ya(this.f134445s, 480, 480, 4);
        }
        if (this.f134450x == null) {
            this.f134430d.setVisibility(0);
            this.f134431e.setVisibility(8);
        }
        if (this.f134450x != null) {
            this.f134430d.setVisibility(8);
            this.f134431e.setVisibility(0);
            this.f134431e.setImageBitmap(this.f134450x);
        }
        this.f134439m.setOnClickListener(new f6(this));
        this.f134434h.setClickCallback(new g6(this));
        this.f134432f.setClickCallback(new h6(this));
        this.f134433g.setClickCallback(new i6(this));
        this.f134435i.setOnClickListener(new j6(this));
        this.f134436j.setDialButtonClickListener(new y5(this));
    }

    public void d(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TalkUIController", "onBluetoothPlugStateChange, isPlugged: %b", Boolean.valueOf(z16));
        if (com.tencent.mm.plugin.ipcall.model.r.Ia().b()) {
            if (!z16) {
                uy2.d dVarGa = com.tencent.mm.plugin.ipcall.model.r.ga();
                sy2.b bVarDa = com.tencent.mm.plugin.ipcall.model.r.da();
                dVarGa.b(bVarDa != null ? bVarDa.f359553q : false);
                this.f134434h.setEnable(true);
                IPCallFuncButton iPCallFuncButton = this.f134434h;
                sy2.b bVarDa2 = com.tencent.mm.plugin.ipcall.model.r.da();
                iPCallFuncButton.setChecked(bVarDa2 != null ? bVarDa2.f359553q : false);
                return;
            }
            boolean zA = this.f134434h.a();
            sy2.b bVarDa3 = com.tencent.mm.plugin.ipcall.model.r.da();
            if (bVarDa3 != null) {
                bVarDa3.f359553q = zA;
            }
            com.tencent.mm.plugin.ipcall.model.r.ga().b(false);
            this.f134434h.setEnable(false);
            sy2.b bVarDa4 = com.tencent.mm.plugin.ipcall.model.r.da();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TalkUIController", "mBluetoothResumeSpeaker:%s", Boolean.valueOf(bVarDa4 != null ? bVarDa4.f359553q : false));
        }
    }

    public void e(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TalkUIController", "onHeadsetPlugStateChange, isPlugged: %b", Boolean.valueOf(z16));
        if (com.tencent.mm.plugin.ipcall.model.r.Ia().b()) {
            if (!z16) {
                uy2.d dVarGa = com.tencent.mm.plugin.ipcall.model.r.ga();
                sy2.b bVarDa = com.tencent.mm.plugin.ipcall.model.r.da();
                dVarGa.b(bVarDa != null ? bVarDa.f359552p : false);
                this.f134434h.setEnable(true);
                IPCallFuncButton iPCallFuncButton = this.f134434h;
                sy2.b bVarDa2 = com.tencent.mm.plugin.ipcall.model.r.da();
                iPCallFuncButton.setChecked(bVarDa2 != null ? bVarDa2.f359552p : false);
                return;
            }
            boolean zA = this.f134434h.a();
            sy2.b bVarDa3 = com.tencent.mm.plugin.ipcall.model.r.da();
            if (bVarDa3 != null) {
                bVarDa3.f359552p = zA;
            }
            com.tencent.mm.plugin.ipcall.model.r.ga().b(false);
            this.f134434h.setEnable(false);
            sy2.b bVarDa4 = com.tencent.mm.plugin.ipcall.model.r.da();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TalkUIController", "mHeadsetResumeSpeaker:%s", Boolean.valueOf(bVarDa4 != null ? bVarDa4.f359552p : false));
        }
    }

    public void f() {
        if (com.tencent.mm.plugin.ipcall.model.r.Ia().b()) {
            boolean zA = this.f134434h.a();
            sy2.b bVarDa = com.tencent.mm.plugin.ipcall.model.r.da();
            if (bVarDa != null) {
                bVarDa.f359552p = zA;
            }
            boolean zA2 = this.f134434h.a();
            sy2.b bVarDa2 = com.tencent.mm.plugin.ipcall.model.r.da();
            if (bVarDa2 != null) {
                bVarDa2.f359553q = zA2;
            }
            com.tencent.mm.plugin.ipcall.model.r.ga().b(this.f134434h.a());
        }
        if (com.tencent.mm.plugin.ipcall.model.r.Ia().f134012a == 5) {
            com.tencent.mm.plugin.ipcall.model.r.ga().f376886b.f359549m.b(this.f134432f.a());
        }
    }

    public void g(int i16) {
        String str;
        if (i16 != 3) {
            if (i16 == 5) {
                this.f134429c.setText(String.format("%02d:%02d", Long.valueOf(this.A / 60), Long.valueOf(this.A % 60)));
                return;
            } else {
                if (i16 != 10) {
                    return;
                }
                this.f134429c.setText(R.string.g4y);
                return;
            }
        }
        int i17 = com.tencent.mm.plugin.ipcall.model.r.Ka().f134028u.f368083t;
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        if ((i17 & 1) > 0 && (i17 & 2) <= 0) {
            str = context.getString(R.string.g6h) + " ";
        } else if ((i17 & 8) > 0) {
            str = context.getString(R.string.g6i) + " ";
        } else {
            str = "";
        }
        int i18 = this.f134442p;
        if (i18 == -1) {
            this.f134429c.setText(str + this.f134449w.getString(R.string.g4v));
            return;
        }
        String strN = cz2.c.n(i18);
        this.f134429c.setText(str + this.f134449w.getString(R.string.g4w, strN));
    }

    public final void h(String str) {
        if (x8.K0(this.f134440n)) {
            i(cz2.c.c(str), "");
        } else {
            i(this.f134440n, cz2.c.c(str));
        }
    }

    public final void i(String str, String str2) {
        this.f134427a.setText(str);
        if (!x8.K0(str)) {
            this.f134427a.setSelection(r2.getText().length() - 1);
        }
        this.f134428b.setText(str2);
    }

    public final void j(String str, String str2, int i16, String str3) {
        String str4;
        b();
        if (!x8.K0(str)) {
            str4 = str;
        } else if (x8.K0(str3)) {
            str = this.f134449w.getString(R.string.g3h);
            str4 = str;
        } else {
            str4 = str3;
        }
        if (2 == i16 && str2 != null) {
            this.f134429c.setText(str2);
        } else {
            if (1 != i16 || str2 == null) {
                return;
            }
            IPCallTalkUI iPCallTalkUI = this.f134449w;
            tw4.e1.D(iPCallTalkUI, str2, str4, iPCallTalkUI.getString(R.string.g3i), false, new e6(this));
        }
    }

    public final void k(int i16) {
        ((com.tencent.mm.booter.notification.x) n8.f()).f(42);
        k6 k6Var = this.f134452z;
        if (k6Var != null) {
            IPCallTalkUI iPCallTalkUI = (IPCallTalkUI) k6Var;
            if (this.D) {
                com.tencent.mm.sdk.platformtools.x3.i(new i5(iPCallTalkUI), 3000L);
            }
        }
    }
}
