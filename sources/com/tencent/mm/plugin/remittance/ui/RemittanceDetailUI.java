package com.tencent.mm.plugin.remittance.ui;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Looper;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.util.Base64;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.kinda.gen.ITransmitKvData;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.RemittanceAccountDetailEvent;
import com.tencent.mm.autogen.events.RemittanceDetailUIFinishEvent;
import com.tencent.mm.autogen.events.RemittanceRefuseEvent;
import com.tencent.mm.autogen.events.RevokeMsgEvent;
import com.tencent.mm.autogen.events.WalletGetUserInfoEvent;
import com.tencent.mm.autogen.mmdata.rpt.TransferActionStruct;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.plugin.wallet.balance.ui.lqt.WalletLqtDetailUI;
import com.tencent.mm.plugin.wallet.balance.ui.lqt.WalletLqtSaveFetchUI;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.oj;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import com.tencent.mm.wallet_core.ui.WcPayBannerView;
import com.tencent.rtmp.TXLiveConstants;
import dl.k10;
import dl.qq;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import wq4.c86;
import wq4.cq3;
import wq4.fl4;
import wq4.jh5;
import wq4.kv;
import wq4.ov;
import wq4.pb0;
import wq4.ue6;
import wq4.uv;
import wq4.ve6;
import wq4.y45;

@tw4.a(3)
/* loaded from: classes10.dex */
public class RemittanceDetailUI extends WalletBaseUI implements com.tencent.mm.sdk.platformtools.i7 {

    /* renamed from: j2 */
    public static final /* synthetic */ int f148028j2 = 0;
    public ViewGroup A;
    public LinearLayout A1;
    public ImageView B;
    public LinearLayout B1;
    public TextView C;
    public View C1;
    public TextView D;
    public RelativeLayout D1;
    public ImageView E;
    public LinearLayout E1;
    public Button F;
    public LinearLayout F1;
    public TextView G;
    public View G1;
    public View H;
    public LinearLayout H1;
    public View I;
    public LinearLayout I1;

    /* renamed from: J */
    public View f148029J;
    public TextView J1;
    public View K1;
    public RecyclerView L1;
    public LinearLayout M;
    public View M1;
    public LinearLayout N;
    public LinearLayout P;
    public LinearLayout Q;
    public com.tencent.mm.plugin.wallet_core.utils.k0 Q1;
    public LinearLayout R;
    public TextView S;
    public TextView T;
    public f3 T1;
    public TextView U;
    public Bundle U1;
    public TextView V;
    public TextView W;
    public com.tencent.mm.plugin.remittance.model.g1 W1;
    public WcPayBannerView X;
    public final IListener X1;
    public int Y;
    public final IListener Y1;
    public final IListener Z1;

    /* renamed from: a2 */
    public final IListener f148030a2;

    /* renamed from: b2 */
    public final IListener f148031b2;

    /* renamed from: c2 */
    public o55.r f148032c2;

    /* renamed from: d2 */
    public int f148033d2;

    /* renamed from: e */
    public RelativeLayout f148034e;

    /* renamed from: e2 */
    public int f148035e2;

    /* renamed from: f2 */
    public int f148037f2;

    /* renamed from: g2 */
    public final tw4.t4 f148039g2;

    /* renamed from: h2 */
    public final View.OnTouchListener f148041h2;

    /* renamed from: i2 */
    public final View.OnLongClickListener f148043i2;

    /* renamed from: p */
    public View f148048p;

    /* renamed from: q */
    public LinearLayout f148051q;

    /* renamed from: q1 */
    public int f148052q1;

    /* renamed from: r */
    public LinearLayout f148053r;

    /* renamed from: r1 */
    public com.tencent.mm.plugin.remittance.model.n0 f148054r1;

    /* renamed from: s */
    public LinearLayout f148055s;

    /* renamed from: s1 */
    public com.tencent.mm.plugin.remittance.model.k1 f148056s1;

    /* renamed from: t */
    public LinearLayout f148057t;

    /* renamed from: t1 */
    public String f148058t1;

    /* renamed from: u */
    public LinearLayout f148059u;

    /* renamed from: u1 */
    public String f148060u1;

    /* renamed from: v */
    public TextView f148061v;

    /* renamed from: v1 */
    public String f148062v1;

    /* renamed from: w */
    public TextView f148063w;

    /* renamed from: w1 */
    public long f148064w1;

    /* renamed from: x */
    public TextView f148065x;

    /* renamed from: x1 */
    public String f148067x1;

    /* renamed from: y */
    public TextView f148068y;

    /* renamed from: y1 */
    public String f148070y1;

    /* renamed from: z */
    public TextView f148071z;

    /* renamed from: f */
    public ImageView f148036f = null;

    /* renamed from: g */
    public TextView f148038g = null;

    /* renamed from: h */
    public TextView f148040h = null;

    /* renamed from: i */
    public TextView f148042i = null;

    /* renamed from: m */
    public TextView f148045m = null;

    /* renamed from: n */
    public TextView f148046n = null;

    /* renamed from: o */
    public TextView f148047o = null;
    public Button K = null;
    public TextView L = null;
    public String Z = null;

    /* renamed from: p0 */
    public String f148049p0 = null;

    /* renamed from: x0 */
    public String f148066x0 = null;

    /* renamed from: y0 */
    public String f148069y0 = null;

    /* renamed from: l1 */
    public int f148044l1 = 3;

    /* renamed from: p1 */
    public boolean f148050p1 = false;

    /* renamed from: z1 */
    public boolean f148072z1 = false;
    public int N1 = 1;
    public final Map O1 = new HashMap();
    public String P1 = "";
    public long R1 = 0;
    public boolean S1 = false;
    public boolean V1 = false;

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceDetailUI$1 */
    public class AnonymousClass1 extends IListener<RemittanceJsapiConfirmEvent> {
        public AnonymousClass1(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 884410592;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            RemittanceDetailUI remittanceDetailUI = RemittanceDetailUI.this;
            remittanceDetailUI.V1 = true;
            remittanceDetailUI.Q6();
            return true;
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceDetailUI$2 */
    public class AnonymousClass2 extends IListener<RemittanceRefuseEvent> {
        public AnonymousClass2(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 1781011512;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            RemittanceRefuseEvent remittanceRefuseEvent = (RemittanceRefuseEvent) iEvent;
            if (!com.tencent.mm.sdk.platformtools.x8.K0(remittanceRefuseEvent.f52024g.f214175a) && !com.tencent.mm.sdk.platformtools.x8.K0(remittanceRefuseEvent.f52024g.f214176b)) {
                RemittanceDetailUI remittanceDetailUI = RemittanceDetailUI.this;
                tw4.e1.z(remittanceDetailUI, remittanceDetailUI.getString(R.string.hzl, remittanceDetailUI.X6(remittanceDetailUI.f148058t1, false)), "", remittanceDetailUI.getString(R.string.hzq), remittanceDetailUI.getString(R.string.sg), new y3(this, remittanceRefuseEvent), new z3(this));
            }
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceDetailUI$3 */
    public class AnonymousClass3 extends IListener<RemittanceDetailUIFinishEvent> {
        public AnonymousClass3(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 442276148;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceDetailUI", "RemittanceDetailUIFinishEvent", null);
            com.tencent.mm.sdk.platformtools.x3.i(new o4(this), 500L);
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceDetailUI$4 */
    public class AnonymousClass4 extends IListener<RevokeMsgEvent> {
        public AnonymousClass4(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 675629679;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            RevokeMsgEvent revokeMsgEvent = (RevokeMsgEvent) iEvent;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceDetailUI", "receive revoke msg: %s", Long.valueOf(revokeMsgEvent.f52060g.f212649a));
            long j16 = revokeMsgEvent.f52060g.f212649a;
            RemittanceDetailUI remittanceDetailUI = RemittanceDetailUI.this;
            if (j16 == remittanceDetailUI.f148064w1) {
                tw4.e1.x(remittanceDetailUI.getContext(), remittanceDetailUI.getString(R.string.i18, remittanceDetailUI.X6(remittanceDetailUI.f148058t1, false)), "", remittanceDetailUI.getString(R.string.vj), new a5(this));
            }
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceDetailUI$5 */
    public class AnonymousClass5 extends IListener<RemittanceAccountDetailEvent> {
        public AnonymousClass5(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -391635254;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            qq qqVar;
            int i16;
            RemittanceAccountDetailEvent remittanceAccountDetailEvent = (RemittanceAccountDetailEvent) iEvent;
            if (remittanceAccountDetailEvent == null || (qqVar = remittanceAccountDetailEvent.f52021g) == null || (i16 = qqVar.f213941a) == 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceDetailUI", "remittanceAccountDetailEventListener event == null || event.data == null || event.data.jumpInfoType == 0", null);
                return false;
            }
            com.tencent.mm.plugin.remittance.model.v0 v0Var = new com.tencent.mm.plugin.remittance.model.v0();
            v0Var.f147726a = i16;
            v0Var.f147727b = qqVar.f213942b;
            v0Var.f147728c = qqVar.f213943c;
            v0Var.f147729d = qqVar.f213944d;
            int i17 = RemittanceDetailUI.f148028j2;
            RemittanceDetailUI.this.Z6(v0Var, 0, "", 0, null, null);
            return false;
        }
    }

    public RemittanceDetailUI() {
        com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.X1 = new IListener<RemittanceJsapiConfirmEvent>(b0Var) { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceDetailUI.1
            public AnonymousClass1(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = 884410592;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                RemittanceDetailUI remittanceDetailUI = RemittanceDetailUI.this;
                remittanceDetailUI.V1 = true;
                remittanceDetailUI.Q6();
                return true;
            }
        };
        this.Y1 = new AnonymousClass2(b0Var2);
        this.Z1 = new AnonymousClass3(b0Var2);
        this.f148030a2 = new AnonymousClass4(b0Var2);
        this.f148031b2 = new IListener<RemittanceAccountDetailEvent>(b0Var2) { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceDetailUI.5
            public AnonymousClass5(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = -391635254;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                qq qqVar;
                int i16;
                RemittanceAccountDetailEvent remittanceAccountDetailEvent = (RemittanceAccountDetailEvent) iEvent;
                if (remittanceAccountDetailEvent == null || (qqVar = remittanceAccountDetailEvent.f52021g) == null || (i16 = qqVar.f213941a) == 0) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceDetailUI", "remittanceAccountDetailEventListener event == null || event.data == null || event.data.jumpInfoType == 0", null);
                    return false;
                }
                com.tencent.mm.plugin.remittance.model.v0 v0Var = new com.tencent.mm.plugin.remittance.model.v0();
                v0Var.f147726a = i16;
                v0Var.f147727b = qqVar.f213942b;
                v0Var.f147728c = qqVar.f213943c;
                v0Var.f147729d = qqVar.f213944d;
                int i17 = RemittanceDetailUI.f148028j2;
                RemittanceDetailUI.this.Z6(v0Var, 0, "", 0, null, null);
                return false;
            }
        };
        this.f148032c2 = null;
        this.f148037f2 = 0;
        this.f148039g2 = new s4(this);
        this.f148041h2 = new t4(this);
        this.f148043i2 = new u4(this);
    }

    public static void N6(RemittanceDetailUI remittanceDetailUI, com.tencent.mm.plugin.remittance.model.v0 v0Var, com.tencent.mm.plugin.remittance.model.g1 g1Var, int i16) {
        remittanceDetailUI.getClass();
        remittanceDetailUI.Z6(v0Var, g1Var.f147521h, g1Var.f147517d, i16, null, null);
    }

    public static void O6(RemittanceDetailUI remittanceDetailUI, y45 y45Var, Dialog dialog, String str) throws ClassNotFoundException {
        remittanceDetailUI.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceDetailUI", "goWalletLqtSaveFetchUI()", null);
        if (dialog != null) {
            dialog.dismiss();
        }
        ArrayList<String> arrayList = new ArrayList<>();
        LinkedList linkedList = y45Var.f414910q;
        if (linkedList != null && linkedList.size() > 0) {
            Iterator it = y45Var.f414910q.iterator();
            while (it.hasNext()) {
                pb0 pb0Var = (pb0) it.next();
                if (!com.tencent.mm.sdk.platformtools.x8.K0(pb0Var.f407255d) && !com.tencent.mm.sdk.platformtools.x8.K0(pb0Var.f407257f)) {
                    arrayList.add(String.format("%s||%s", pb0Var.f407255d, pb0Var.f407257f));
                }
            }
        }
        Intent intent = new Intent(remittanceDetailUI, (Class<?>) WalletLqtSaveFetchUI.class);
        intent.putExtra("lqt_save_fund_code", y45Var.f414912r);
        intent.putExtra("lqt_account_type", y45Var.C);
        intent.putExtra("lqt_fund_spid", y45Var.D);
        intent.putExtra("lqt_save_fetch_mode", 1);
        intent.putExtra("lqt_is_show_protocol", y45Var.f414906o == 1);
        intent.putExtra("lqt_is_agree_protocol", y45Var.f414907p == 1);
        intent.putExtra("operate_id", str);
        intent.putStringArrayListExtra("lqt_protocol_list", arrayList);
        intent.putExtra("lqt_profile_wording", y45Var.f414930z);
        intent.putExtra("entrance_type", 2);
        if (((mq4.p) bv4.n0.c(mq4.p.class)).startLqtSaveUseCase(remittanceDetailUI.getContext(), intent, new r4(remittanceDetailUI))) {
            return;
        }
        remittanceDetailUI.startActivityForResult(intent, 2);
    }

    public static String V6(com.tencent.mm.plugin.remittance.model.v0 v0Var) {
        if (v0Var == null) {
            return "";
        }
        String str = "type=" + String.valueOf(v0Var.f147726a) + ";";
        int i16 = v0Var.f147726a;
        if ((i16 == 1 || i16 == 3) && !com.tencent.mm.sdk.platformtools.x8.K0(v0Var.f147727b)) {
            return str + "url=" + v0Var.f147727b;
        }
        if (v0Var.f147726a != 2) {
            return str;
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(v0Var.f147728c)) {
            str = str + "username=" + v0Var.f147728c;
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(v0Var.f147729d)) {
            return str;
        }
        return (str + ";") + "pagepath=" + v0Var.f147729d;
    }

    public static String W6(com.tencent.mm.plugin.remittance.model.m0 m0Var) {
        String str;
        if (m0Var.f147586c != null) {
            str = "content_link:" + V6(m0Var.f147586c.f147502b) + "|";
        } else {
            str = "";
        }
        if (m0Var.f147587d != null) {
            str = str + "left_btn:" + V6(m0Var.f147587d.f147502b) + "|";
        }
        if (m0Var.f147588e == null) {
            return str;
        }
        return str + "right_btn:" + V6(m0Var.f147588e.f147502b);
    }

    public final void P6(ArrayList arrayList) {
        if (arrayList != null && arrayList.size() != 0) {
            addIconOptionMenu(0, R.raw.icons_outlined_more, new m5(this, arrayList));
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceDetailUI", "ComplaintEntrance is false || mTextInfoList == null || mTextInfoList.size() ==0", null);
            removeAllOptionMenu();
        }
    }

    public void Q6() {
        R6("", "");
    }

    public void R6(String str, String str2) {
        Map map;
        if (this.f148072z1) {
            doSceneProgress(new com.tencent.mm.plugin.remittance.model.k1(this.Z, this.f148066x0, this.f148062v1, 1, str, str2));
            return;
        }
        f3 f3Var = this.T1;
        if (f3Var != null) {
            f3Var.getClass();
            map = f3.f148393s;
        } else {
            map = null;
        }
        Map map2 = map;
        Long l16 = (Long) ((HashMap) this.O1).get(Integer.valueOf(this.N1));
        if (l16 == null) {
            l16 = 0L;
        }
        com.tencent.mm.plugin.remittance.model.n0 n0Var = new com.tencent.mm.plugin.remittance.model.n0(this.Z, this.f148066x0, this.f148052q1, "confirm", this.f148049p0, this.Y, str, this.f148062v1, this.N1, map2, l16.longValue(), this.f148058t1);
        n0Var.setProcessName("RemittanceProcess");
        doSceneProgress(n0Var);
    }

    public void S6() {
        Map map;
        if (this.f148072z1) {
            doSceneProgress(new com.tencent.mm.plugin.remittance.model.k1(this.Z, this.f148066x0, this.f148062v1, 2, "", ""));
            return;
        }
        f3 f3Var = this.T1;
        if (f3Var != null) {
            f3Var.getClass();
            map = f3.f148393s;
        } else {
            map = null;
        }
        Map map2 = map;
        Long l16 = (Long) ((HashMap) this.O1).get(Integer.valueOf(this.N1));
        if (l16 == null) {
            l16 = 0L;
        }
        com.tencent.mm.plugin.remittance.model.n0 n0Var = new com.tencent.mm.plugin.remittance.model.n0(this.Z, this.f148066x0, this.f148052q1, "refuse", this.f148049p0, this.Y, this.f148062v1, this.N1, map2, l16.longValue(), this.f148058t1);
        n0Var.setProcessName("RemittanceProcess");
        doSceneProgress(n0Var);
    }

    public void T6(int i16) {
        if (this.f148072z1) {
            doSceneProgress(new com.tencent.mm.plugin.remittance.model.p1(i16, this.f148066x0, this.f148062v1), true);
        } else {
            doSceneProgress(new com.tencent.mm.plugin.remittance.model.g1(i16, this.Z, this.f148066x0, this.Y, this.f148062v1), true);
        }
    }

    public final void U6(com.tencent.mm.plugin.remittance.model.n0 n0Var) throws Resources.NotFoundException {
        if ("confirm".equals(n0Var.f147600d)) {
            T6(1);
            return;
        }
        String string = getResources().getString(R.string.hzf);
        Intent intent = new Intent();
        intent.putExtra("result_msg", string);
        setResult(0, intent);
        finish();
    }

    public SpannableString X6(String str, boolean z16) {
        p53.u0 u0Var = (p53.u0) bv4.n0.c(p53.u0.class);
        String str2 = this.f148062v1;
        ((o53.a) u0Var).getClass();
        String strD = nt0.x1.d(str, str2);
        if (strD == null) {
            return new SpannableString("");
        }
        if (z16) {
            strD = com.tencent.mm.wallet_core.ui.r1.F0(strD, 9);
        }
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        ((w90.e) xVar).getClass();
        return com.tencent.mm.pluginsdk.ui.span.a0.i(context, strD);
    }

    public final String Y6(String str) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return "";
        }
        if (!this.f148072z1) {
            if (str.contains("%s") && !com.tencent.mm.sdk.platformtools.x8.K0(this.f148060u1)) {
                str = str.trim().replace("%s", X6(this.f148060u1, false));
            }
            return (!str.contains("%d") || com.tencent.mm.sdk.platformtools.x8.K0(this.f148058t1)) ? str : str.trim().replace("%d", X6(this.f148058t1, false));
        }
        if (com.tencent.mm.storage.d3.d4(this.f148060u1) || com.tencent.mm.storage.d3.d4(this.f148058t1)) {
            this.f148038g.post(new c6(this, str));
        }
        if (str.contains("{recver}") && !com.tencent.mm.sdk.platformtools.x8.K0(this.f148060u1)) {
            str = str.replace("{recver}", X6(this.f148060u1, false));
        }
        return (!str.contains("{sender}") || com.tencent.mm.sdk.platformtools.x8.K0(this.f148058t1)) ? str : str.replace("{sender}", X6(this.f148058t1, false));
    }

    public final void Z6(com.tencent.mm.plugin.remittance.model.v0 v0Var, int i16, String str, int i17, j11.z0 z0Var, Runnable runnable) {
        com.tencent.mm.plugin.wallet.balance.model.lqt.u0 u0Var;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceDetailUI", "jump() jumpInfo=%s", v0Var.toString());
        TransferActionStruct transferActionStruct = new TransferActionStruct();
        transferActionStruct.f58413d = 31L;
        transferActionStruct.f58414e = i17;
        transferActionStruct.f58415f = i16;
        transferActionStruct.f58416g = transferActionStruct.b("TransferId", str, true);
        transferActionStruct.k();
        int i18 = v0Var.f147726a;
        if (i18 == 1) {
            if (runnable != null) {
                yb0.k3 k3Var = (yb0.k3) bv4.n0.c(yb0.k3.class);
                String rawUrl = v0Var.f147727b;
                ((xb0.d4) k3Var).getClass();
                synchronized (com.tencent.mm.plugin.webview.ui.tools.y4.f177481a) {
                    kotlin.jvm.internal.o.g(rawUrl, "rawUrl");
                    ConcurrentHashMap concurrentHashMap = com.tencent.mm.plugin.webview.ui.tools.y4.f177483c;
                    ArrayList arrayList = (ArrayList) concurrentHashMap.get(rawUrl);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        concurrentHashMap.put(rawUrl, arrayList);
                    }
                    if (!arrayList.contains(runnable)) {
                        arrayList.add(runnable);
                    }
                }
            }
            dr.c0 c0Var = (dr.c0) bv4.n0.c(dr.c0.class);
            String str2 = v0Var.f147727b;
            ((cr.a) c0Var).getClass();
            c01.b.c(this, str2, 0, true);
            return;
        }
        if (i18 == 2) {
            if (z0Var != null) {
                com.tencent.mm.wallet_core.ui.r1.e0(v0Var.f147728c, v0Var.f147729d, 0, 1034, z0Var);
                return;
            } else {
                com.tencent.mm.wallet_core.ui.r1.d0(v0Var.f147728c, v0Var.f147729d, 0, 1034);
                return;
            }
        }
        if (i18 != 3) {
            return;
        }
        Dialog dialogE = com.tencent.mm.wallet_core.ui.b2.e(this, false, false, null);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(v0Var.f147727b) && (v0Var.f147727b.startsWith("weixin://wcpay/lqt/detail") || v0Var.f147727b.equals("qryusrfunddetail"))) {
            com.tencent.mm.plugin.wallet.balance.model.lqt.b3.b(v0Var.f147727b);
            if (me4.f1.aa().da().f345170h != null) {
                if (dialogE != null) {
                    dialogE.dismiss();
                }
                Intent intent = new Intent(this, (Class<?>) WalletLqtDetailUI.class);
                intent.putExtra("key_account_type", 0);
                k7(intent, true);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceDetailUI", "publish WalletGetUserInfoEvent", null);
            WalletGetUserInfoEvent walletGetUserInfoEvent = new WalletGetUserInfoEvent();
            k10 k10Var = walletGetUserInfoEvent.f52299g;
            k10Var.f213374a = 1;
            k10Var.f213375b = true;
            k10Var.f213376c = true;
            walletGetUserInfoEvent.f52300h.f213458a = new m4(this, dialogE);
            walletGetUserInfoEvent.b(Looper.myLooper());
            return;
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(v0Var.f147727b) && (v0Var.f147727b.startsWith("weixin://wcpay/lqt/save") || v0Var.f147727b.equals("purchasefund"))) {
            com.tencent.mm.plugin.wallet.balance.model.lqt.b3.b(v0Var.f147727b);
            String strA = com.tencent.mm.plugin.wallet.balance.model.lqt.b3.a(v0Var.f147727b);
            com.tencent.mm.plugin.wallet.balance.model.lqt.z0 z0Var2 = (com.tencent.mm.plugin.wallet.balance.model.lqt.z0) new y55.i().a(this, com.tencent.mm.plugin.wallet.balance.model.lqt.z0.class);
            if (z0Var2 == null || (u0Var = z0Var2.f167729b) == null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceDetailUI", "fetchDetail() interactorGlueApi == null || interactorGlueApi.fetchLqtDetail == null", null);
                return;
            } else {
                ((e65.q) u0Var.b().s(new q4(this, z0Var2, dialogE, strA))).p(new n4(this, dialogE));
                return;
            }
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(v0Var.f147727b) || !v0Var.f147727b.equals("weixin://wcpay/transfer/detail_action/refund")) {
            if (dialogE != null) {
                dialogE.dismiss();
                return;
            }
            return;
        }
        if (dialogE != null) {
            dialogE.dismiss();
        }
        RemittanceRefuseEvent remittanceRefuseEvent = new RemittanceRefuseEvent();
        remittanceRefuseEvent.f52024g.f214175a = this.U1.getString(oa.b.TRANSACTION_ID);
        remittanceRefuseEvent.f52024g.f214176b = this.U1.getString("transfer_id");
        remittanceRefuseEvent.f52024g.f214177c = this.U1.getInt("total_fee");
        remittanceRefuseEvent.f52024g.f214178d = this.U1.getString("sender_name");
        this.Y1.callback(remittanceRefuseEvent);
    }

    public final boolean a7(String str, String str2) {
        TextPaint paint = this.f148038g.getPaint();
        int width = this.f148038g.getWidth();
        float fMeasureText = paint.measureText(str + "@");
        float fMeasureText2 = paint.measureText(str2);
        float f16 = width;
        return ((int) (fMeasureText / f16)) != ((int) ((fMeasureText2 + fMeasureText) / f16));
    }

    public final boolean b7(String str) {
        boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_remittance_detail_result_simple_switch, false);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceDetailUI", "[doSetSimpleResultDesc] %s", Boolean.valueOf(zNa));
        if (!zNa) {
            return false;
        }
        TextView textView = this.f148038g;
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        float textSize = this.f148038g.getTextSize();
        ((w90.e) xVar).getClass();
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(this, str, textSize));
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v132 */
    /* JADX WARN: Type inference failed for: r1v140 */
    /* JADX WARN: Type inference failed for: r1v142, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v148 */
    /* JADX WARN: Type inference failed for: r1v163 */
    /* JADX WARN: Type inference failed for: r1v174 */
    /* JADX WARN: Type inference failed for: r1v181 */
    /* JADX WARN: Type inference failed for: r1v187 */
    /* JADX WARN: Type inference failed for: r1v188, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v193 */
    /* JADX WARN: Type inference failed for: r1v200 */
    public void c7(com.tencent.mm.plugin.remittance.model.g1 g1Var) {
        char c16;
        int i16;
        String string;
        NestedScrollView nestedScrollView;
        int i17;
        String str;
        int i18;
        ?? r16;
        ?? r17;
        Bundle bundle;
        int i19;
        if (g1Var != null) {
            if (h7()) {
                if (g7()) {
                    f7(R.id.lvg, 16);
                    f7(R.id.lvw, 16);
                    f7(R.id.lvk, 8);
                    f7(R.id.lvr, 24);
                    f7(R.id.lve, 24);
                    f7(R.id.lvn, 16);
                    this.E1.setPadding(0, 0, 0, is4.a.b(getContext(), 24));
                }
            } else if (g7()) {
                f7(R.id.lvg, 8);
                f7(R.id.lvw, 8);
                f7(R.id.lvk, 8);
                View viewFindViewById = findViewById(R.id.lve);
                if (viewFindViewById != null) {
                    ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
                    if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                        marginLayoutParams.bottomMargin = is4.a.b(getContext(), 8);
                        viewFindViewById.setLayoutParams(marginLayoutParams);
                    }
                }
                f7(R.id.lvr, 16);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceDetailUI", "groupname: %s, %s", this.f148062v1, Integer.valueOf(g1Var.A));
            if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f148062v1) && (i19 = g1Var.A) > 0) {
                this.f148058t1 = g1Var.f147523m;
                this.f148060u1 = g1Var.f147522i;
                c16 = i19 == 1 ? g1Var.f147524n ? (char) 1 : (char) 2 : i19 == 2 ? (char) 3 : (char) 0;
            } else if (g1Var.f147524n) {
                this.f148058t1 = nt0.w1.s();
                this.f148060u1 = this.f148049p0;
            } else {
                this.f148058t1 = this.f148049p0;
                this.f148060u1 = nt0.w1.s();
            }
            nt0.w1.s();
            this.f148040h.setText(com.tencent.mm.wallet_core.ui.r1.n(g1Var.f147519f, g1Var.f147520g));
            this.f148040h.setTextSize(1, 48.0f);
            String strY6 = Y6(g1Var.f147528r);
            String str2 = g1Var.f147529s;
            Bundle bundle2 = new Bundle();
            bundle2.putString(oa.b.TRANSACTION_ID, this.Z);
            bundle2.putString("receiver_name", this.f148060u1);
            bundle2.putString("transfer_id", this.f148066x0);
            bundle2.putInt("total_fee", this.f148052q1);
            bundle2.putString("sender_name", this.f148049p0);
            bundle2.putInt("invalid_time", this.Y);
            bundle2.putParcelable("resend_msg_info", g1Var.f147535y);
            bundle2.putInt("is_open_im", this.f148072z1 ? 1 : 0);
            this.U1 = bundle2;
            this.f148046n.setClickable(true);
            this.f148038g.setClickable(true);
            this.L.setClickable(true);
            int i26 = g1Var.f147521h;
            switch (i26) {
                case 2000:
                    if (c16 == 1) {
                        this.f148036f.setImageDrawable(gk.e(getContext(), R.raw.icons_filled_time, getContext().getResources().getColor(R.color.g)));
                        if (com.tencent.mm.sdk.platformtools.x8.K0(strY6) || com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
                            String string2 = getString(R.string.hzy, X6(this.f148060u1, true));
                            TextView textView = this.f148038g;
                            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
                            float textSize = this.f148038g.getTextSize();
                            ((w90.e) xVar).getClass();
                            textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(this, string2, textSize));
                            String string3 = getString(R.string.i02, Integer.valueOf(this.f148044l1));
                            String string4 = getString(R.string.i0y);
                            SpannableString spannableString = new SpannableString(string3 + string4);
                            yd3.b bVar = new yd3.b(this);
                            bVar.f434978e = new p3(this, g1Var);
                            spannableString.setSpan(bVar, string3.length(), string3.length() + string4.length(), 33);
                            this.f148046n.setMovementMethod(LinkMovementMethod.getInstance());
                            this.f148046n.setText(spannableString);
                        } else {
                            if (!b7(strY6)) {
                                this.f148038g.setText(((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).Pa(this, strY6, (int) this.f148038g.getTextSize(), 1, bundle2));
                                this.f148038g.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w0());
                            }
                            this.f148046n.setText(((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).Pa(this, str2, (int) this.f148046n.getTextSize(), 1, bundle2));
                            this.f148046n.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w0());
                        }
                        i16 = 0;
                        m7(false, false, g1Var);
                    } else if (c16 == 2) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceDetailUI", "set click reveive btn", null);
                        this.f148036f.setImageDrawable(gk.e(getContext(), R.raw.icons_outlined_time, getContext().getResources().getColor(R.color.g)));
                        if (!((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_android_disable_remittance_detail_page_scroll_to_end, false) && (nestedScrollView = (NestedScrollView) findViewById(R.id.root_view)) != null && nestedScrollView.getChildCount() != 0 && nestedScrollView.getChildAt(0) != null && nestedScrollView.getHeight() <= nestedScrollView.getChildAt(0).getHeight()) {
                            nestedScrollView.postDelayed(new com.tencent.mm.ui.tools.r6(nestedScrollView), 200L);
                        }
                        this.K.setVisibility(0);
                        this.K.setOnClickListener(new r3(this, true));
                        if (com.tencent.mm.sdk.platformtools.x8.K0(strY6) || com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
                            this.f148038g.setText(R.string.hzx);
                            if (g1Var.f147530t == 0) {
                                string = getString(R.string.i00, Integer.valueOf(this.f148044l1));
                            } else if (com.tencent.mm.sdk.platformtools.x8.K0(g1Var.f147529s)) {
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceDetailUI", "use hardcode wording", null);
                                string = getString(R.string.hzz, g1Var.f147530t == 1 ? "24" : "2") + getString(R.string.i00, Integer.valueOf(this.f148044l1));
                            } else {
                                string = g1Var.f147529s;
                            }
                            String string5 = getString(R.string.hzp);
                            SpannableString spannableString2 = new SpannableString(string + string5);
                            yd3.b bVar2 = new yd3.b(this);
                            bVar2.f434978e = new u3(this, g1Var);
                            spannableString2.setSpan(bVar2, string.length(), string.length() + string5.length(), 33);
                            this.L.setMovementMethod(LinkMovementMethod.getInstance());
                            this.L.setText(spannableString2);
                        } else {
                            if (!b7(strY6)) {
                                this.f148038g.setText(((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).Pa(this, strY6, (int) this.f148038g.getTextSize(), 1, bundle2));
                                this.f148038g.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w0());
                            }
                            this.L.setText(((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).Pa(this, str2, (int) this.L.getTextSize(), 1, bundle2));
                            this.L.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w0());
                        }
                        m7(true, false, g1Var);
                        i16 = 0;
                    } else {
                        this.f148036f.setImageDrawable(gk.e(getContext(), R.raw.icons_filled_time, getContext().getResources().getColor(R.color.g)));
                        if (com.tencent.mm.sdk.platformtools.x8.K0(strY6)) {
                            this.f148038g.setText(R.string.hzg);
                        } else if (!b7(strY6)) {
                            this.f148038g.setText(((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).Pa(this, strY6, (int) this.f148038g.getTextSize(), 1, bundle2));
                            this.f148038g.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w0());
                        }
                        if (!com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
                            this.f148046n.setText(((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).Pa(this, str2, (int) this.f148046n.getTextSize(), 1, bundle2));
                            this.f148046n.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w0());
                            this.f148046n.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w0());
                        }
                        i16 = 0;
                        m7(false, false, g1Var);
                    }
                    this.f148042i.setText(getString(R.string.i03, com.tencent.mm.wallet_core.ui.r1.p(g1Var.f147518e)));
                    this.f148042i.setVisibility(i16);
                    this.f148042i.setVisibility(8);
                    this.f148045m.setVisibility(8);
                    break;
                case 2001:
                    this.f148036f.setImageDrawable(gk.e(getContext(), R.raw.icons_filled_done2, getContext().getResources().getColor(R.color.m)));
                    if (!com.tencent.mm.sdk.platformtools.x8.K0(strY6)) {
                        if (!b7(strY6)) {
                            this.f148038g.setText(((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).Pa(this, strY6, (int) this.f148038g.getTextSize(), 1, bundle2));
                            this.f148038g.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w0());
                        }
                        if (!com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
                            this.f148046n.setText(((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).Pa(this, str2, (int) this.f148046n.getTextSize(), 1, bundle2));
                            this.f148046n.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w0());
                            this.f148046n.setVisibility(0);
                        }
                    } else if (c16 == 2) {
                        this.f148038g.setText(R.string.hzs);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(getString(R.string.hzb));
                        yd3.b bVar3 = new yd3.b(this);
                        bVar3.f434978e = new v3(this);
                        spannableStringBuilder.setSpan(bVar3, 0, spannableStringBuilder.length(), 18);
                        this.f148046n.setMovementMethod(LinkMovementMethod.getInstance());
                        this.f148046n.setText(spannableStringBuilder);
                        this.f148046n.setVisibility(0);
                    } else if (c16 == 1) {
                        String str3 = ((Object) X6(this.f148060u1, true)) + getString(R.string.hzs);
                        TextView textView2 = this.f148038g;
                        x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
                        float textSize2 = this.f148038g.getTextSize();
                        ((w90.e) xVar2).getClass();
                        textView2.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(this, str3, textSize2));
                        this.f148046n.setVisibility(8);
                    } else if (com.tencent.mm.sdk.platformtools.x8.K0(strY6)) {
                        this.f148038g.setText(R.string.hzg);
                    } else if (!b7(strY6)) {
                        this.f148038g.setText(((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).Pa(this, strY6, (int) this.f148038g.getTextSize(), 1, bundle2));
                        this.f148038g.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w0());
                    }
                    if (c16 == 2) {
                        i17 = 0;
                        m7(false, true, g1Var);
                    } else {
                        i17 = 0;
                        m7(false, false, g1Var);
                    }
                    this.f148042i.setText(getString(R.string.i03, com.tencent.mm.wallet_core.ui.r1.p(g1Var.f147518e)));
                    this.f148042i.setVisibility(i17);
                    this.f148042i.setVisibility(8);
                    this.f148045m.setText(getString(R.string.hzh, com.tencent.mm.wallet_core.ui.r1.p(g1Var.f147525o)));
                    this.f148045m.setVisibility(i17);
                    this.f148045m.setVisibility(8);
                    break;
                case 2002:
                case 2003:
                    if (i26 == 2003) {
                        this.f148036f.setImageDrawable(gk.e(getContext(), R.raw.icons_filled_error, getContext().getResources().getColor(R.color.ac)));
                    } else {
                        this.f148036f.setImageDrawable(gk.e(getContext(), R.raw.icons_filled_previous2, getContext().getResources().getColor(R.color.ao)));
                    }
                    if (com.tencent.mm.sdk.platformtools.x8.K0(strY6)) {
                        str = "CFT";
                        i18 = R.string.hzc;
                        if (c16 == 1) {
                            if (i26 == 2003) {
                                this.f148038g.setText(R.string.hzw);
                            } else {
                                String str4 = ((Object) X6(this.f148060u1, true)) + getString(R.string.hzu);
                                TextView textView3 = this.f148038g;
                                x90.x xVar3 = (x90.x) bv4.n0.c(x90.x.class);
                                float textSize3 = this.f148038g.getTextSize();
                                ((w90.e) xVar3).getClass();
                                textView3.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(this, str4, textSize3));
                            }
                        } else if (c16 == 2) {
                            this.f148038g.setText(R.string.hzu);
                        } else {
                            this.f148038g.setText(R.string.hzg);
                        }
                    } else if (b7(strY6)) {
                        str = "CFT";
                        i18 = R.string.hzc;
                    } else {
                        TextView textView4 = this.f148038g;
                        x90.x xVar4 = (x90.x) bv4.n0.c(x90.x.class);
                        int textSize4 = (int) this.f148038g.getTextSize();
                        str = "CFT";
                        i18 = R.string.hzc;
                        textView4.setText(((w90.e) xVar4).Pa(this, strY6, textSize4, 1, bundle2));
                        this.f148038g.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w0());
                    }
                    if (!com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
                        this.f148046n.setText(((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).Pa(this, str2, (int) this.f148046n.getTextSize(), 1, bundle2));
                        this.f148046n.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w0());
                        r16 = 0;
                        this.f148046n.setVisibility(0);
                    } else if (c16 == 1) {
                        if (str.equals(g1Var.f147526p) || "LQT".equals(g1Var.f147526p)) {
                            boolean zEquals = "LQT".equals(g1Var.f147526p);
                            String string6 = getString(zEquals ? R.string.hzo : R.string.hzm);
                            String string7 = getString(zEquals ? i18 : R.string.hzb);
                            SpannableString spannableString3 = new SpannableString(string6 + string7);
                            yd3.b bVar4 = new yd3.b(this);
                            bVar4.f434978e = new w3(this, zEquals);
                            spannableString3.setSpan(bVar4, string6.length(), string6.length() + string7.length(), 33);
                            this.f148046n.setMovementMethod(LinkMovementMethod.getInstance());
                            this.f148046n.setText(spannableString3);
                        } else {
                            this.f148046n.setText(R.string.hzn);
                        }
                        r16 = 0;
                        this.f148046n.setVisibility(0);
                    } else {
                        r16 = 0;
                        this.f148046n.setVisibility(8);
                    }
                    m7(r16, r16, g1Var);
                    this.f148042i.setText(getString(R.string.i03, com.tencent.mm.wallet_core.ui.r1.p(g1Var.f147518e)));
                    this.f148042i.setVisibility(r16);
                    this.f148042i.setVisibility(8);
                    this.f148045m.setText(getString(R.string.hzk, com.tencent.mm.wallet_core.ui.r1.p(g1Var.f147525o)));
                    this.f148045m.setVisibility(r16);
                    this.f148045m.setVisibility(8);
                    break;
                case 2004:
                    if (c16 == 2) {
                        this.f148036f.setImageDrawable(gk.e(getContext(), R.raw.icons_filled_time, getContext().getResources().getColor(R.color.g)));
                        if (com.tencent.mm.sdk.platformtools.x8.K0(strY6) || com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
                            if (com.tencent.mm.sdk.platformtools.x8.K0(g1Var.f147528r)) {
                                this.f148038g.setText(R.string.hzt);
                            } else {
                                this.f148038g.setText(g1Var.f147528r);
                            }
                            if (com.tencent.mm.sdk.platformtools.x8.K0(g1Var.f147529s)) {
                                this.f148046n.setText("");
                                r17 = 0;
                            } else {
                                this.f148046n.setText(g1Var.f147529s);
                                r17 = 0;
                                this.f148046n.setVisibility(0);
                            }
                        } else {
                            if (!b7(strY6)) {
                                this.f148038g.setText(((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).Pa(this, strY6, (int) this.f148038g.getTextSize(), 1, bundle2));
                                this.f148038g.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w0());
                            }
                            this.f148046n.setText(((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).Pa(this, str2, (int) this.f148046n.getTextSize(), 1, bundle2));
                            this.f148046n.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w0());
                            r17 = 0;
                            this.f148046n.setVisibility(0);
                        }
                        m7(r17, r17, g1Var);
                        this.f148042i.setText(getString(R.string.i03, com.tencent.mm.wallet_core.ui.r1.p(g1Var.f147518e)));
                        this.f148042i.setVisibility(r17);
                        this.f148042i.setVisibility(8);
                        this.f148045m.setText(getString(R.string.hzh, com.tencent.mm.wallet_core.ui.r1.p(g1Var.f147525o)));
                        this.f148045m.setVisibility(r17);
                        this.f148045m.setVisibility(8);
                        break;
                    } else if (c16 == 1) {
                        this.f148036f.setImageDrawable(gk.e(getContext(), R.raw.icons_filled_time, getContext().getResources().getColor(R.color.g)));
                        if (com.tencent.mm.sdk.platformtools.x8.K0(strY6) || com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
                            if (com.tencent.mm.sdk.platformtools.x8.K0(g1Var.f147528r)) {
                                this.f148038g.setText(getString(R.string.hzv, X6(this.f148060u1, true)));
                            } else {
                                try {
                                    this.f148038g.setText(String.format(g1Var.f147528r, X6(this.f148060u1, true)));
                                } catch (Exception e16) {
                                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.RemittanceDetailUI", e16, "", new Object[0]);
                                    this.f148038g.setText(getString(R.string.hzv, X6(this.f148060u1, true)));
                                }
                            }
                            if (com.tencent.mm.sdk.platformtools.x8.K0(g1Var.f147529s)) {
                                this.f148046n.setText("");
                                r17 = 0;
                            } else {
                                this.f148046n.setText(g1Var.f147529s);
                                r17 = 0;
                                this.f148046n.setVisibility(0);
                            }
                        } else {
                            if (!b7(strY6)) {
                                this.f148038g.setText(((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).Pa(this, strY6, (int) this.f148038g.getTextSize(), 1, bundle2));
                                this.f148038g.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w0());
                            }
                            this.f148046n.setText(((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).Pa(this, str2, (int) this.f148046n.getTextSize(), 1, bundle2));
                            this.f148046n.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w0());
                            r17 = 0;
                            this.f148046n.setVisibility(0);
                        }
                        m7(r17, r17, g1Var);
                        this.f148042i.setText(getString(R.string.i03, com.tencent.mm.wallet_core.ui.r1.p(g1Var.f147518e)));
                        this.f148042i.setVisibility(r17);
                        this.f148042i.setVisibility(8);
                        this.f148045m.setText(getString(R.string.hzh, com.tencent.mm.wallet_core.ui.r1.p(g1Var.f147525o)));
                        this.f148045m.setVisibility(r17);
                        this.f148045m.setVisibility(8);
                    } else {
                        this.f148036f.setImageDrawable(gk.e(getContext(), R.raw.icons_filled_time, getContext().getResources().getColor(R.color.g)));
                        if (com.tencent.mm.sdk.platformtools.x8.K0(strY6)) {
                            this.f148038g.setText(R.string.hzg);
                        } else if (!b7(strY6)) {
                            this.f148038g.setText(((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).Pa(this, strY6, (int) this.f148038g.getTextSize(), 1, bundle2));
                            this.f148038g.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w0());
                        }
                        if (com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
                            r17 = 0;
                        } else {
                            this.f148046n.setText(((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).Pa(this, str2, (int) this.f148046n.getTextSize(), 1, bundle2));
                            this.f148046n.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w0());
                            this.f148046n.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w0());
                            r17 = 0;
                            this.f148046n.setVisibility(0);
                        }
                        m7(r17, r17, g1Var);
                        this.f148042i.setText(getString(R.string.i03, com.tencent.mm.wallet_core.ui.r1.p(g1Var.f147518e)));
                        this.f148042i.setVisibility(r17);
                        this.f148042i.setVisibility(8);
                        this.f148045m.setText(getString(R.string.hzh, com.tencent.mm.wallet_core.ui.r1.p(g1Var.f147525o)));
                        this.f148045m.setVisibility(r17);
                        this.f148045m.setVisibility(8);
                    }
                    break;
                case TXLiveConstants.PLAY_EVT_PLAY_PROGRESS /* 2005 */:
                    this.f148036f.setImageResource(R.raw.remittance_cancle);
                    if (c16 != 1 && c16 != 2) {
                        this.f148036f.setImageResource(R.raw.remittance_cancle);
                        if (com.tencent.mm.sdk.platformtools.x8.K0(strY6)) {
                            bundle = bundle2;
                            this.f148038g.setText(R.string.hzg);
                        } else if (b7(strY6)) {
                            bundle = bundle2;
                        } else {
                            bundle = bundle2;
                            this.f148038g.setText(((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).Pa(this, strY6, (int) this.f148038g.getTextSize(), 1, bundle2));
                            this.f148038g.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w0());
                        }
                        if (!com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
                            this.f148046n.setText(((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).Pa(this, str2, (int) this.f148046n.getTextSize(), 1, bundle));
                            this.f148046n.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w0());
                            this.f148046n.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w0());
                        }
                    } else if (com.tencent.mm.sdk.platformtools.x8.K0(strY6) || com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
                        if (com.tencent.mm.sdk.platformtools.x8.K0(g1Var.f147528r)) {
                            this.f148038g.setText(R.string.hzr);
                        } else {
                            this.f148038g.setText(g1Var.f147528r);
                        }
                        if (com.tencent.mm.sdk.platformtools.x8.K0(g1Var.f147529s)) {
                            if (c16 == 2) {
                                this.f148046n.setText(R.string.hzi);
                            } else if (c16 == 1) {
                                this.f148046n.setText(R.string.i01);
                            }
                        } else if ("CFT".equals(g1Var.f147526p) || "LQT".equals(g1Var.f147526p)) {
                            boolean zEquals2 = "LQT".equals(g1Var.f147526p);
                            String str5 = g1Var.f147529s;
                            CharSequence string8 = zEquals2 ? getString(R.string.hzc) : getString(R.string.hzb);
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                            spannableStringBuilder2.append((CharSequence) str5);
                            spannableStringBuilder2.append(string8);
                            yd3.b bVar5 = new yd3.b(this);
                            bVar5.f434978e = new x3(this, zEquals2);
                            spannableStringBuilder2.setSpan(bVar5, str5.length(), spannableStringBuilder2.length(), 18);
                            this.f148046n.setMovementMethod(LinkMovementMethod.getInstance());
                            this.f148046n.setText(spannableStringBuilder2);
                        } else {
                            this.f148046n.setText(g1Var.f147529s);
                        }
                    } else {
                        if (!b7(strY6)) {
                            this.f148038g.setText(((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).Pa(this, strY6, (int) this.f148038g.getTextSize(), 1, bundle2));
                            this.f148038g.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w0());
                        }
                        this.f148046n.setText(((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).Pa(this, str2, (int) this.f148046n.getTextSize(), 1, bundle2));
                        this.f148046n.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w0());
                    }
                    m7(false, false, g1Var);
                    this.f148042i.setText(getString(R.string.i03, com.tencent.mm.wallet_core.ui.r1.p(g1Var.f147518e)));
                    this.f148042i.setVisibility(0);
                    this.f148042i.setVisibility(8);
                    int i27 = g1Var.f147525o;
                    if (i27 <= 0) {
                        this.f148045m.setVisibility(8);
                        break;
                    } else {
                        this.f148045m.setText(getString(R.string.hza, com.tencent.mm.wallet_core.ui.r1.p(i27)));
                        this.f148045m.setVisibility(0);
                        this.f148045m.setVisibility(8);
                        break;
                    }
                    break;
                default:
                    finish();
                    break;
            }
            this.X.setBannerData(g1Var.C);
        }
        int i28 = g1Var.f147530t;
        rg0.j1.i();
        this.f148069y0 = (String) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_DELAY_TRANSFER_DESC_URL_STRING, "");
        rg0.j1.i();
        ((Integer) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_DELAY_TRANSFER_DESC_URL_FLAG_INT, 0)).intValue();
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.f148069y0)) {
            jf4.k0.K(true, this.mNetSceneMgr, null);
        } else {
            jf4.k0.K(false, this.mNetSceneMgr, null);
        }
        this.f148034e.post(new a4(this));
    }

    public void d7(com.tencent.mm.plugin.remittance.model.p1 p1Var) {
        int i16;
        int i17;
        Bundle bundle;
        String str;
        String str2;
        boolean z16;
        boolean z17;
        fl4 fl4Var;
        if (p1Var != null) {
            uv uvVar = p1Var.f147645r;
            if (com.tencent.mm.sdk.platformtools.x8.K0(uvVar.f411999r)) {
                if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f148067x1)) {
                    if (nt0.w1.s().equals(this.f148067x1)) {
                        this.f148050p1 = true;
                    } else {
                        this.f148050p1 = false;
                    }
                }
            } else if (nt0.w1.s().equals(uvVar.f411999r)) {
                this.f148050p1 = true;
            } else {
                this.f148050p1 = false;
            }
            if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f148062v1)) {
                this.f148058t1 = this.f148067x1;
                this.f148060u1 = this.f148070y1;
                if (!com.tencent.mm.sdk.platformtools.x8.K0(uvVar.f411999r)) {
                    this.f148058t1 = uvVar.f411999r;
                }
                if (!com.tencent.mm.sdk.platformtools.x8.K0(uvVar.f412000s)) {
                    this.f148060u1 = uvVar.f412000s;
                }
                i16 = this.f148050p1 ? 1 : nt0.w1.s().equals(this.f148060u1) ? 2 : 3;
            } else if (this.f148050p1) {
                this.f148058t1 = nt0.w1.s();
                this.f148060u1 = this.f148049p0;
            } else {
                this.f148058t1 = this.f148049p0;
                this.f148060u1 = nt0.w1.s();
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceDetailUI", "refreshUIAfterQuery groupname:%s payer:%s receiver:%s role:%s", this.f148062v1, uvVar.f411999r, uvVar.f412000s, Integer.valueOf(i16));
            this.f148040h.setText(com.tencent.mm.wallet_core.ui.r1.m(uvVar.f411991g / 100.0d));
            this.f148040h.setTextSize(1, 48.0f);
            String strY6 = Y6(uvVar.f411992h);
            String str3 = uvVar.f411993i;
            Bundle bundle2 = new Bundle();
            bundle2.putString(oa.b.TRANSACTION_ID, this.Z);
            bundle2.putString("receiver_name", this.f148060u1);
            bundle2.putString("transfer_id", this.f148066x0);
            bundle2.putInt("total_fee", this.f148052q1);
            bundle2.putString("sender_name", this.f148049p0);
            bundle2.putInt("invalid_time", this.Y);
            bundle2.putParcelable("resend_msg_info", p1Var.S());
            bundle2.putInt("is_open_im", this.f148072z1 ? 1 : 0);
            this.f148046n.setClickable(true);
            this.f148038g.setClickable(true);
            this.L.setClickable(true);
            int i18 = uvVar.f411990f;
            if (com.tencent.mm.sdk.platformtools.x8.K0(uvVar.f411998q)) {
                i17 = i18;
                bundle = bundle2;
                str = str3;
                str2 = strY6;
            } else {
                i17 = i18;
                bundle = bundle2;
                str = str3;
                str2 = strY6;
                this.G.setText(((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).Pa(this, uvVar.f411998q, (int) this.G.getTextSize(), 1, bundle));
                this.G.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w0());
            }
            switch (i17) {
                case 2000:
                    String str4 = str2;
                    if (i16 == 1) {
                        this.f148036f.setImageDrawable(gk.e(getContext(), R.raw.icons_filled_time, getContext().getResources().getColor(R.color.g)));
                        if (com.tencent.mm.sdk.platformtools.x8.K0(str4) || com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                            String string = getString(R.string.hzy, X6(this.f148060u1, true));
                            TextView textView = this.f148038g;
                            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
                            float textSize = this.f148038g.getTextSize();
                            ((w90.e) xVar).getClass();
                            textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(this, string, textSize));
                            String string2 = getString(R.string.i02, Integer.valueOf(this.f148044l1));
                            String string3 = getString(R.string.i0y);
                            SpannableString spannableString = new SpannableString(string2 + string3);
                            yd3.b bVar = new yd3.b(this);
                            bVar.f434978e = new h3(this, p1Var);
                            spannableString.setSpan(bVar, string2.length(), string2.length() + string3.length(), 33);
                            this.f148046n.setMovementMethod(LinkMovementMethod.getInstance());
                            this.f148046n.setText(spannableString);
                        } else {
                            if (!b7(str4)) {
                                this.f148038g.setText(((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).Pa(this, str4, (int) this.f148038g.getTextSize(), 1, bundle));
                                this.f148038g.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w0());
                            }
                            this.f148046n.setText(((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).Pa(this, str, (int) this.f148046n.getTextSize(), 1, bundle));
                            this.f148046n.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w0());
                        }
                        n7(false, false, p1Var);
                    } else if (i16 == 2) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceDetailUI", "set click reveive btn", null);
                        this.f148036f.setImageDrawable(gk.e(getContext(), R.raw.icons_outlined_time, getContext().getResources().getColor(R.color.g)));
                        this.K.setVisibility(0);
                        this.K.setOnClickListener(new j3(this, true));
                        if (com.tencent.mm.sdk.platformtools.x8.K0(str4) || com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                            this.f148038g.setText(R.string.hzx);
                            String string4 = getString(R.string.i00, Integer.valueOf(this.f148044l1));
                            String string5 = getString(R.string.hzp);
                            SpannableString spannableString2 = new SpannableString(string4 + string5);
                            yd3.b bVar2 = new yd3.b(this);
                            bVar2.f434978e = new m3(this);
                            spannableString2.setSpan(bVar2, string4.length(), string4.length() + string5.length(), 33);
                            this.L.setMovementMethod(LinkMovementMethod.getInstance());
                            this.L.setText(spannableString2);
                        } else {
                            if (!b7(str4)) {
                                this.f148038g.setText(((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).Pa(this, str4, (int) this.f148038g.getTextSize(), 1, bundle));
                                this.f148038g.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w0());
                            }
                            this.L.setText(((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).Pa(this, str, (int) this.L.getTextSize(), 1, bundle));
                            this.L.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w0());
                        }
                        n7(true, false, p1Var);
                    } else {
                        this.f148036f.setImageDrawable(gk.e(getContext(), R.raw.icons_filled_time, getContext().getResources().getColor(R.color.g)));
                        if (com.tencent.mm.sdk.platformtools.x8.K0(str4)) {
                            this.f148038g.setText(R.string.hzg);
                        } else if (!b7(str4)) {
                            this.f148038g.setText(((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).Pa(this, str4, (int) this.f148038g.getTextSize(), 1, bundle));
                            this.f148038g.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w0());
                        }
                        if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                            this.f148046n.setText(((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).Pa(this, str, (int) this.f148046n.getTextSize(), 1, bundle));
                            this.f148046n.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w0());
                            this.f148046n.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w0());
                        }
                        n7(false, false, p1Var);
                    }
                    this.f148042i.setVisibility(8);
                    this.f148045m.setVisibility(8);
                    break;
                case 2001:
                    String str5 = str2;
                    this.f148036f.setImageDrawable(gk.e(getContext(), R.raw.icons_filled_done2, getContext().getResources().getColor(R.color.m)));
                    if (!com.tencent.mm.sdk.platformtools.x8.K0(str5)) {
                        if (!b7(str5)) {
                            this.f148038g.setText(((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).Pa(this, str5, (int) this.f148038g.getTextSize(), 1, bundle));
                            this.f148038g.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w0());
                        }
                        if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                            this.f148046n.setText(((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).Pa(this, str, (int) this.f148046n.getTextSize(), 1, bundle));
                            this.f148046n.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w0());
                            this.f148046n.setVisibility(0);
                        }
                    } else if (i16 == 2) {
                        this.f148038g.setText(R.string.hzs);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(getString(R.string.hzb));
                        yd3.b bVar3 = new yd3.b(this);
                        bVar3.f434978e = new n3(this);
                        spannableStringBuilder.setSpan(bVar3, 0, spannableStringBuilder.length(), 18);
                        this.f148046n.setMovementMethod(LinkMovementMethod.getInstance());
                        this.f148046n.setText(spannableStringBuilder);
                        this.f148046n.setVisibility(0);
                    } else if (i16 == 1) {
                        String str6 = ((Object) X6(this.f148060u1, true)) + getString(R.string.hzs);
                        TextView textView2 = this.f148038g;
                        x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
                        float textSize2 = this.f148038g.getTextSize();
                        ((w90.e) xVar2).getClass();
                        textView2.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(this, str6, textSize2));
                        this.f148046n.setVisibility(8);
                    } else if (com.tencent.mm.sdk.platformtools.x8.K0(str5)) {
                        this.f148038g.setText(R.string.hzg);
                    } else if (!b7(str5)) {
                        this.f148038g.setText(((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).Pa(this, str5, (int) this.f148038g.getTextSize(), 1, bundle));
                        this.f148038g.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w0());
                    }
                    if (i16 == 2) {
                        n7(false, true, p1Var);
                    } else {
                        n7(false, false, p1Var);
                    }
                    this.f148042i.setVisibility(8);
                    this.f148045m.setVisibility(8);
                    break;
                case 2002:
                case 2003:
                    String str7 = str2;
                    if (i17 == 2003) {
                        this.f148036f.setImageDrawable(gk.e(getContext(), R.raw.icons_filled_error, getContext().getResources().getColor(R.color.ac)));
                    } else {
                        this.f148036f.setImageDrawable(gk.e(getContext(), R.raw.icons_filled_previous2, getContext().getResources().getColor(R.color.ao)));
                    }
                    if (com.tencent.mm.sdk.platformtools.x8.K0(str7)) {
                        if (i16 == 1) {
                            if (i17 == 2003) {
                                this.f148038g.setText(R.string.hzw);
                            } else {
                                String str8 = ((Object) X6(this.f148060u1, true)) + getString(R.string.hzu);
                                TextView textView3 = this.f148038g;
                                x90.x xVar3 = (x90.x) bv4.n0.c(x90.x.class);
                                float textSize3 = this.f148038g.getTextSize();
                                ((w90.e) xVar3).getClass();
                                textView3.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(this, str8, textSize3));
                            }
                        } else if (i16 == 2) {
                            this.f148038g.setText(R.string.hzu);
                        } else {
                            this.f148038g.setText(R.string.hzg);
                        }
                    } else if (!b7(str7)) {
                        this.f148038g.setText(((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).Pa(this, str7, (int) this.f148038g.getTextSize(), 1, bundle));
                        this.f148038g.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w0());
                    }
                    if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                        z16 = false;
                        if (i16 == 1) {
                            this.f148046n.setText(R.string.hzn);
                            this.f148046n.setVisibility(0);
                        } else {
                            this.f148046n.setVisibility(8);
                        }
                    } else {
                        this.f148046n.setText(((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).Pa(this, str, (int) this.f148046n.getTextSize(), 1, bundle));
                        this.f148046n.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w0());
                        z16 = false;
                        this.f148046n.setVisibility(0);
                    }
                    n7(z16, z16, p1Var);
                    this.f148042i.setVisibility(8);
                    this.f148045m.setVisibility(8);
                    break;
                case 2004:
                    String str9 = str2;
                    if (i16 == 2) {
                        this.f148036f.setImageDrawable(gk.e(getContext(), R.raw.icons_filled_time, getContext().getResources().getColor(R.color.g)));
                        if (com.tencent.mm.sdk.platformtools.x8.K0(str9) || com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                            if (com.tencent.mm.sdk.platformtools.x8.K0(str9)) {
                                this.f148038g.setText(R.string.hzt);
                            } else {
                                this.f148038g.setText(str9);
                            }
                            if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                                this.f148046n.setText("");
                                z17 = false;
                            } else {
                                this.f148046n.setText(str);
                                z17 = false;
                                this.f148046n.setVisibility(0);
                            }
                        } else {
                            if (!b7(str9)) {
                                this.f148038g.setText(((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).Pa(this, str9, (int) this.f148038g.getTextSize(), 1, bundle));
                                this.f148038g.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w0());
                            }
                            this.f148046n.setText(((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).Pa(this, str, (int) this.f148046n.getTextSize(), 1, bundle));
                            this.f148046n.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w0());
                            z17 = false;
                            this.f148046n.setVisibility(0);
                        }
                        n7(z17, z17, p1Var);
                        this.f148042i.setVisibility(8);
                        this.f148045m.setVisibility(8);
                        break;
                    } else if (i16 == 1) {
                        this.f148036f.setImageDrawable(gk.e(getContext(), R.raw.icons_filled_time, getContext().getResources().getColor(R.color.g)));
                        if (com.tencent.mm.sdk.platformtools.x8.K0(str9) || com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                            if (com.tencent.mm.sdk.platformtools.x8.K0(str9)) {
                                this.f148038g.setText(getString(R.string.hzv, X6(this.f148060u1, true)));
                            } else {
                                try {
                                    this.f148038g.setText(String.format(str9, X6(this.f148060u1, true)));
                                } catch (Exception e16) {
                                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.RemittanceDetailUI", e16, "", new Object[0]);
                                    this.f148038g.setText(getString(R.string.hzv, X6(this.f148060u1, true)));
                                }
                            }
                            if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                                this.f148046n.setText("");
                                z17 = false;
                            } else {
                                this.f148046n.setText(str);
                                z17 = false;
                                this.f148046n.setVisibility(0);
                            }
                        } else {
                            if (!b7(str9)) {
                                this.f148038g.setText(((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).Pa(this, str9, (int) this.f148038g.getTextSize(), 1, bundle));
                                this.f148038g.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w0());
                            }
                            this.f148046n.setText(((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).Pa(this, str, (int) this.f148046n.getTextSize(), 1, bundle));
                            this.f148046n.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w0());
                            z17 = false;
                            this.f148046n.setVisibility(0);
                        }
                        n7(z17, z17, p1Var);
                        this.f148042i.setVisibility(8);
                        this.f148045m.setVisibility(8);
                    } else {
                        this.f148036f.setImageDrawable(gk.e(getContext(), R.raw.icons_filled_time, getContext().getResources().getColor(R.color.g)));
                        if (com.tencent.mm.sdk.platformtools.x8.K0(str9)) {
                            this.f148038g.setText(R.string.hzg);
                        } else if (!b7(str9)) {
                            this.f148038g.setText(((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).Pa(this, str9, (int) this.f148038g.getTextSize(), 1, bundle));
                            this.f148038g.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w0());
                        }
                        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                            z17 = false;
                        } else {
                            this.f148046n.setText(((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).Pa(this, str, (int) this.f148046n.getTextSize(), 1, bundle));
                            this.f148046n.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w0());
                            this.f148046n.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w0());
                            z17 = false;
                            this.f148046n.setVisibility(0);
                        }
                        n7(z17, z17, p1Var);
                        this.f148042i.setVisibility(8);
                        this.f148045m.setVisibility(8);
                    }
                    break;
                case TXLiveConstants.PLAY_EVT_PLAY_PROGRESS /* 2005 */:
                    this.f148036f.setImageResource(R.raw.remittance_cancle);
                    if (i16 == 1 || i16 == 2) {
                        String str10 = str2;
                        if (com.tencent.mm.sdk.platformtools.x8.K0(str10) || com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                            if (com.tencent.mm.sdk.platformtools.x8.K0(str10)) {
                                this.f148038g.setText(R.string.hzr);
                            } else {
                                this.f148038g.setText(str10);
                            }
                            if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                                this.f148046n.setText(str);
                            } else if (i16 == 2) {
                                this.f148046n.setText(R.string.hzi);
                            } else if (i16 == 1) {
                                this.f148046n.setText(R.string.i01);
                            }
                        } else {
                            if (!b7(str10)) {
                                this.f148038g.setText(((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).Pa(this, str10, (int) this.f148038g.getTextSize(), 1, bundle));
                                this.f148038g.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w0());
                            }
                            this.f148046n.setText(((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).Pa(this, str, (int) this.f148046n.getTextSize(), 1, bundle));
                            this.f148046n.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w0());
                        }
                    } else {
                        this.f148036f.setImageResource(R.raw.remittance_cancle);
                        if (com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
                            this.f148038g.setText(R.string.hzg);
                        } else {
                            String str11 = str2;
                            if (!b7(str11)) {
                                this.f148038g.setText(((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).Pa(this, str11, (int) this.f148038g.getTextSize(), 1, bundle));
                                this.f148038g.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w0());
                            }
                        }
                        if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                            this.f148046n.setText(((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).Pa(this, str, (int) this.f148046n.getTextSize(), 1, bundle));
                            this.f148046n.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w0());
                            this.f148046n.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w0());
                        }
                    }
                    n7(false, false, p1Var);
                    this.f148042i.setVisibility(8);
                    this.f148045m.setVisibility(8);
                    break;
                default:
                    finish();
                    break;
            }
            WcPayBannerView wcPayBannerView = this.X;
            if (p1Var.f147645r.f411994m == null) {
                fl4Var = null;
            } else {
                fl4Var = new fl4();
                kv kvVar = p1Var.f147645r.f411994m;
                fl4Var.f399148d = kvVar.f403474d;
                fl4Var.f399149e = kvVar.f403475e;
                fl4Var.f399150f = kvVar.f403476f;
                fl4Var.f399151g = kvVar.f403477g;
                fl4Var.f399152h = kvVar.f403478h;
            }
            wcPayBannerView.setBannerData(fl4Var);
        }
        rg0.j1.i();
        this.f148069y0 = (String) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_DELAY_TRANSFER_DESC_URL_STRING, "");
        rg0.j1.i();
        ((Integer) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_DELAY_TRANSFER_DESC_URL_FLAG_INT, 0)).intValue();
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.f148069y0)) {
            jf4.k0.K(true, this.mNetSceneMgr, null);
        } else {
            jf4.k0.K(false, this.mNetSceneMgr, null);
        }
    }

    public final void e7() {
        ArrayList arrayList = (ArrayList) ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).sb("wxalite5902f97ca32a59d74355fc2e32843e79@pay");
        if (!arrayList.isEmpty()) {
            Intent intent = new Intent();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                LiteAppCenter.closeWindow(((Long) it.next()).longValue(), intent);
            }
        }
        ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Fd("wxalite5902f97ca32a59d74355fc2e32843e79@pay", "pages/home/home");
    }

    public final void f7(int i16, int i17) {
        View viewFindViewById = findViewById(i16);
        if (viewFindViewById == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.topMargin = is4.a.b(getContext(), i17);
            viewFindViewById.setLayoutParams(marginLayoutParams);
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        Bundle bundle = new Bundle();
        bundle.putString("realname_verify_process_jump_plugin", "remittance");
        bundle.putString("realname_verify_process_jump_activity", ".ui.RemittanceDetailUI");
        if (this.f148072z1) {
            com.tencent.mm.plugin.remittance.model.k1 k1Var = this.f148056s1;
            if (k1Var == null || !qf4.q.d(this, 0, k1Var.S(), bundle, false, null, null, 1008, 1)) {
                super.finish();
                return;
            } else {
                this.f148056s1 = null;
                return;
            }
        }
        com.tencent.mm.plugin.remittance.model.n0 n0Var = this.f148054r1;
        if (n0Var == null || !qf4.q.e(this, n0Var, bundle, true, null, null, 1008, 1)) {
            super.finish();
        } else {
            this.f148054r1 = null;
        }
    }

    public final boolean g7() {
        float fQ = is4.a.q(this);
        if (fQ == 0.8f || fQ == 1.0f || fQ == 1.1f) {
            return false;
        }
        return fQ == 1.12f || fQ == 1.125f || fQ == 1.4f || fQ == 1.55f || fQ == 1.65f;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.ce5;
    }

    public final boolean h7() {
        com.tencent.mm.plugin.remittance.model.w0 w0Var;
        com.tencent.mm.plugin.remittance.model.g1 g1Var = this.W1;
        if (g1Var == null || (w0Var = g1Var.D) == null) {
            return false;
        }
        return !com.tencent.mm.sdk.platformtools.x8.L0(w0Var.f147736e);
    }

    public void i7(MMActivity mMActivity, String str, boolean z16) {
        if (TextUtils.isEmpty(str)) {
            str = mMActivity.getString(R.string.l0g);
        }
        tw4.e1.F(mMActivity, str, null, false, new d5(this, z16));
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle("");
        hideActionbarLine();
        setActionbarColor(getResources().getColor(R.color.aaw));
        setNavigationbarColor(getResources().getColor(R.color.aaw));
        this.f148034e = (RelativeLayout) findViewById(R.id.lx7);
        this.f148036f = (ImageView) findViewById(R.id.lvg);
        this.f148038g = (TextView) findViewById(R.id.lvw);
        this.f148040h = (TextView) findViewById(R.id.lvk);
        this.f148046n = (TextView) findViewById(R.id.lvl);
        this.f148047o = (TextView) findViewById(R.id.lvm);
        this.f148048p = findViewById(R.id.cur);
        this.f148051q = (LinearLayout) findViewById(R.id.lvc);
        this.f148053r = (LinearLayout) findViewById(R.id.lw6);
        this.f148055s = (LinearLayout) findViewById(R.id.lv5);
        this.f148057t = (LinearLayout) findViewById(R.id.lu9);
        this.f148059u = (LinearLayout) findViewById(R.id.lua);
        this.f148061v = (TextView) findViewById(R.id.lv_);
        this.f148063w = (TextView) findViewById(R.id.lv7);
        this.f148065x = (TextView) findViewById(R.id.k3r);
        this.f148068y = (TextView) findViewById(R.id.mn);
        this.f148071z = (TextView) findViewById(R.id.mm);
        this.A = (ViewGroup) findViewById(R.id.lwh);
        this.B = (ImageView) findViewById(R.id.lwj);
        this.C = (TextView) findViewById(R.id.lwl);
        this.D = (TextView) findViewById(R.id.lwm);
        this.E = (ImageView) findViewById(R.id.lwg);
        this.F = (Button) findViewById(R.id.kao);
        this.G = (TextView) findViewById(R.id.lv1);
        this.H = findViewById(R.id.lwk);
        this.I = findViewById(R.id.lw7);
        this.f148029J = findViewById(R.id.lw8);
        this.K = (Button) findViewById(R.id.lvb);
        this.L = (TextView) findViewById(R.id.lvn);
        this.M = (LinearLayout) findViewById(R.id.lvo);
        this.N = (LinearLayout) findViewById(R.id.lw9);
        this.P = (LinearLayout) findViewById(R.id.lv8);
        this.Q = (LinearLayout) findViewById(R.id.luc);
        this.R = (LinearLayout) findViewById(R.id.lub);
        this.S = (TextView) findViewById(R.id.lv9);
        this.T = (TextView) findViewById(R.id.lv6);
        this.U = (TextView) findViewById(R.id.k3q);
        this.V = (TextView) findViewById(R.id.mk);
        this.W = (TextView) findViewById(R.id.ml);
        this.f148042i = (TextView) findViewById(R.id.lvy);
        this.f148045m = (TextView) findViewById(R.id.lvz);
        this.A1 = (LinearLayout) findViewById(R.id.lvh);
        this.B1 = (LinearLayout) findViewById(R.id.lve);
        this.C1 = findViewById(R.id.lvi);
        this.D1 = (RelativeLayout) findViewById(R.id.lvp);
        this.E1 = (LinearLayout) findViewById(R.id.lvv);
        this.G1 = findViewById(R.id.s29);
        this.F1 = (LinearLayout) findViewById(R.id.lvd);
        this.H1 = (LinearLayout) findViewById(R.id.lv3);
        this.I1 = (LinearLayout) findViewById(R.id.lvr);
        this.J1 = (TextView) findViewById(R.id.lvt);
        this.K1 = findViewById(R.id.lvu);
        this.L1 = (RecyclerView) findViewById(R.id.lvs);
        this.M1 = findViewById(R.id.lvq);
        WcPayBannerView wcPayBannerView = (WcPayBannerView) findViewById(R.id.pga);
        this.X = wcPayBannerView;
        wcPayBannerView.a();
    }

    public final void j7(com.tencent.mm.plugin.remittance.model.m0 m0Var) {
        float f16;
        int i16;
        int i17 = com.tencent.mm.sdk.platformtools.x8.K0(m0Var.f147584a) ? 0 : 3;
        com.tencent.mm.ui.widget.dialog.o3 o3Var = new com.tencent.mm.ui.widget.dialog.o3(getContext(), 1, i17);
        View viewInflate = View.inflate(getContext(), R.layout.d6t, null);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.aa_);
        imageView.setOnClickListener(new q5(this, o3Var));
        TextView textView = (TextView) viewInflate.findViewById(R.id.obc);
        if (com.tencent.mm.sdk.platformtools.x8.K0(m0Var.f147584a)) {
            f16 = 0.8f;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewInflate, arrayList.toArray(), "com/tencent/mm/plugin/remittance/ui/RemittanceDetailUI", "showOpenMiniMhGuide", "(Lcom/tencent/mm/plugin/remittance/model/NetSceneTenpayRemittanceConfirm$OpenMinimchGuide;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewInflate.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewInflate, "com/tencent/mm/plugin/remittance/ui/RemittanceDetailUI", "showOpenMiniMhGuide", "(Lcom/tencent/mm/plugin/remittance/model/NetSceneTenpayRemittanceConfirm$OpenMinimchGuide;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            i16 = 8;
            imageView.setVisibility(8);
        } else {
            textView.setText(m0Var.f147584a);
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            f16 = 0.8f;
            ie0.a.d(viewInflate, arrayList2.toArray(), "com/tencent/mm/plugin/remittance/ui/RemittanceDetailUI", "showOpenMiniMhGuide", "(Lcom/tencent/mm/plugin/remittance/model/NetSceneTenpayRemittanceConfirm$OpenMinimchGuide;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewInflate.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewInflate, "com/tencent/mm/plugin/remittance/ui/RemittanceDetailUI", "showOpenMiniMhGuide", "(Lcom/tencent/mm/plugin/remittance/model/NetSceneTenpayRemittanceConfirm$OpenMinimchGuide;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            imageView.setVisibility(0);
            oj.o0(textView.getPaint(), 0.8f);
            o3Var.r(viewInflate);
            i16 = 8;
        }
        View viewInflate2 = View.inflate(getContext(), R.layout.d6s, null);
        View viewFindViewById = viewInflate2.findViewById(R.id.gwc);
        if (i17 == 0) {
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(viewFindViewById, arrayList3.toArray(), "com/tencent/mm/plugin/remittance/ui/RemittanceDetailUI", "showOpenMiniMhGuide", "(Lcom/tencent/mm/plugin/remittance/model/NetSceneTenpayRemittanceConfirm$OpenMinimchGuide;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/remittance/ui/RemittanceDetailUI", "showOpenMiniMhGuide", "(Lcom/tencent/mm/plugin/remittance/model/NetSceneTenpayRemittanceConfirm$OpenMinimchGuide;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(Integer.valueOf(i16));
            Collections.reverse(arrayList4);
            ie0.a.d(viewFindViewById, arrayList4.toArray(), "com/tencent/mm/plugin/remittance/ui/RemittanceDetailUI", "showOpenMiniMhGuide", "(Lcom/tencent/mm/plugin/remittance/model/NetSceneTenpayRemittanceConfirm$OpenMinimchGuide;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/remittance/ui/RemittanceDetailUI", "showOpenMiniMhGuide", "(Lcom/tencent/mm/plugin/remittance/model/NetSceneTenpayRemittanceConfirm$OpenMinimchGuide;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        TextView textView2 = (TextView) viewInflate2.findViewById(R.id.gw8);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(m0Var.f147585b)) {
            textView2.setText(m0Var.f147585b);
        }
        oj.o0(textView2.getPaint(), f16);
        TextView textView3 = (TextView) viewInflate2.findViewById(R.id.gw_);
        String str = m0Var.f147586c.f147501a;
        if (str.length() == 0) {
            textView3.setVisibility(i16);
        }
        com.tencent.mm.wallet_core.ui.r1.y0(textView3, str, 0, str.length(), new com.tencent.mm.wallet_core.ui.a0((com.tencent.mm.wallet_core.ui.z) new r5(this, m0Var), true), getContext());
        o3Var.j(viewInflate2);
        o3Var.m(m0Var.f147587d.f147501a, m0Var.f147588e.f147501a);
        s5 s5Var = new s5(this, o3Var, m0Var);
        w5 w5Var = new w5(this, o3Var, m0Var);
        o3Var.D = s5Var;
        o3Var.E = w5Var;
        o3Var.A();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(28399, W6(m0Var), 2, 0, 1, 0);
    }

    public final void k7(Intent intent, boolean z16) {
        if (((mq4.p) bv4.n0.c(mq4.p.class)).startLqtDetailUseCaseInMMProcess(getContext())) {
            return;
        }
        if (z16) {
            oq4.l.n(getContext(), "wallet", ".balance.ui.lqt.WalletLqtDetailUI", intent, 2);
        } else {
            oq4.l.j(getContext(), "wallet", ".balance.ui.lqt.WalletLqtDetailUI", intent, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x023c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void l7(java.util.ArrayList r25) {
        /*
            Method dump skipped, instructions count: 680
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.remittance.ui.RemittanceDetailUI.l7(java.util.ArrayList):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:386:0x069f  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x06ac  */
    /* JADX WARN: Removed duplicated region for block: B:505:0x0a27  */
    /* JADX WARN: Removed duplicated region for block: B:506:0x0a34  */
    /* JADX WARN: Removed duplicated region for block: B:509:0x0a40  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m7(boolean r35, boolean r36, com.tencent.mm.plugin.remittance.model.g1 r37) {
        /*
            Method dump skipped, instructions count: 2904
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.remittance.ui.RemittanceDetailUI.m7(boolean, boolean, com.tencent.mm.plugin.remittance.model.g1):void");
    }

    public final void n7(boolean z16, boolean z17, com.tencent.mm.plugin.remittance.model.p1 p1Var) {
        uv uvVar = p1Var.f147645r;
        this.G.setVisibility(8);
        if (z16) {
            this.f148051q.setVisibility(8);
            this.D1.setVisibility(8);
            this.M.setVisibility(0);
            this.E1.setVisibility(0);
            com.tencent.mm.ui.tools.s6.a(this, (ViewGroup) findViewById(R.id.root_view), findViewById(R.id.kp4), findViewById(R.id.lva), findViewById(R.id.lvv), 72);
            this.N.setVisibility(8);
        } else {
            this.f148051q.setVisibility(0);
            this.D1.setVisibility(0);
            this.M.setVisibility(8);
            this.E1.setVisibility(8);
            View view = this.I;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/remittance/ui/RemittanceDetailUI", "updateRemittanceInfo", "(ZZLcom/tencent/mm/plugin/remittance/model/NetSceneUnionTransferQuery;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/remittance/ui/RemittanceDetailUI", "updateRemittanceInfo", "(ZZLcom/tencent/mm/plugin/remittance/model/NetSceneUnionTransferQuery;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f148055s.setVisibility(8);
            this.f148057t.setVisibility(8);
            View view2 = this.f148029J;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/remittance/ui/RemittanceDetailUI", "updateRemittanceInfo", "(ZZLcom/tencent/mm/plugin/remittance/model/NetSceneUnionTransferQuery;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/remittance/ui/RemittanceDetailUI", "updateRemittanceInfo", "(ZZLcom/tencent/mm/plugin/remittance/model/NetSceneUnionTransferQuery;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f148053r.setVisibility(8);
            if (!com.tencent.mm.sdk.platformtools.x8.K0(uvVar.f411998q)) {
                this.G.setVisibility(0);
            }
        }
        View view3 = this.f148029J;
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/remittance/ui/RemittanceDetailUI", "updateRemittanceInfo", "(ZZLcom/tencent/mm/plugin/remittance/model/NetSceneUnionTransferQuery;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/remittance/ui/RemittanceDetailUI", "updateRemittanceInfo", "(ZZLcom/tencent/mm/plugin/remittance/model/NetSceneUnionTransferQuery;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.A.setVisibility(8);
        View view4 = this.H;
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(8);
        Collections.reverse(arrayList4);
        ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/remittance/ui/RemittanceDetailUI", "updateRemittanceInfo", "(ZZLcom/tencent/mm/plugin/remittance/model/NetSceneUnionTransferQuery;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(view4, "com/tencent/mm/plugin/remittance/ui/RemittanceDetailUI", "updateRemittanceInfo", "(ZZLcom/tencent/mm/plugin/remittance/model/NetSceneUnionTransferQuery;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        o7(null, p1Var);
        ArrayList arrayList5 = new ArrayList();
        LinkedList linkedList = p1Var.f147645r.f411996o;
        if (linkedList != null && linkedList.size() > 0) {
            Iterator it = p1Var.f147645r.f411996o.iterator();
            while (it.hasNext()) {
                ue6 ue6Var = (ue6) it.next();
                com.tencent.mm.plugin.remittance.model.t0 t0Var = new com.tencent.mm.plugin.remittance.model.t0();
                t0Var.f147710a = ue6Var.f411568d;
                t0Var.f147711b = ue6Var.f411569e;
                arrayList5.add(t0Var);
            }
        }
        l7(arrayList5);
        ArrayList arrayList6 = new ArrayList();
        LinkedList linkedList2 = p1Var.f147645r.f411997p;
        if (linkedList2 != null && linkedList2.size() > 0) {
            Iterator it5 = p1Var.f147645r.f411997p.iterator();
            while (it5.hasNext()) {
                c86 c86Var = (c86) it5.next();
                com.tencent.mm.plugin.remittance.model.e1 e1Var = new com.tencent.mm.plugin.remittance.model.e1();
                e1Var.f147501a = c86Var.f396231d;
                ve6 ve6Var = c86Var.f396232e;
                com.tencent.mm.plugin.remittance.model.v0 v0Var = new com.tencent.mm.plugin.remittance.model.v0();
                v0Var.f147726a = ve6Var.f412457d;
                v0Var.f147727b = ve6Var.f412458e;
                v0Var.f147728c = ve6Var.f412459f;
                v0Var.f147729d = ve6Var.f412460g;
                e1Var.f147502b = v0Var;
                arrayList6.add(e1Var);
            }
        }
        P6(arrayList6);
        com.tencent.mm.ui.tools.s6.a(this, (ViewGroup) findViewById(R.id.root_view), findViewById(R.id.kp4), findViewById(R.id.lva), findViewById(R.id.lvx), 72);
    }

    public final void o7(com.tencent.mm.plugin.remittance.model.g1 g1Var, com.tencent.mm.plugin.remittance.model.p1 p1Var) {
        com.tencent.mm.plugin.remittance.model.e1 e1Var = g1Var != null ? g1Var.f147534x : null;
        if (e1Var == null || com.tencent.mm.sdk.platformtools.x8.K0(e1Var.f147501a)) {
            return;
        }
        if (!this.f148046n.isShown() || com.tencent.mm.sdk.platformtools.x8.J0(this.f148046n.getText())) {
            this.f148047o.setVisibility(8);
            View view = this.f148048p;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/remittance/ui/RemittanceDetailUI", "updateTextInfoLayout", "(Lcom/tencent/mm/plugin/remittance/model/NetSceneTenpayRemittanceQuery;Lcom/tencent/mm/plugin/remittance/model/NetSceneUnionTransferQuery;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/remittance/ui/RemittanceDetailUI", "updateTextInfoLayout", "(Lcom/tencent/mm/plugin/remittance/model/NetSceneTenpayRemittanceQuery;Lcom/tencent/mm/plugin/remittance/model/NetSceneUnionTransferQuery;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ((RelativeLayout.LayoutParams) this.f148046n.getLayoutParams()).addRule(13);
            TextView textView = this.f148046n;
            String str = e1Var.f147501a;
            com.tencent.mm.wallet_core.ui.r1.y0(textView, str, 0, str.length(), new com.tencent.mm.wallet_core.ui.a0((com.tencent.mm.wallet_core.ui.z) new l4(this, g1Var, e1Var, p1Var), false), this);
            return;
        }
        this.f148047o.setVisibility(0);
        View view2 = this.f148048p;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/remittance/ui/RemittanceDetailUI", "updateTextInfoLayout", "(Lcom/tencent/mm/plugin/remittance/model/NetSceneTenpayRemittanceQuery;Lcom/tencent/mm/plugin/remittance/model/NetSceneUnionTransferQuery;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/remittance/ui/RemittanceDetailUI", "updateTextInfoLayout", "(Lcom/tencent/mm/plugin/remittance/model/NetSceneTenpayRemittanceQuery;Lcom/tencent/mm/plugin/remittance/model/NetSceneUnionTransferQuery;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ((RelativeLayout.LayoutParams) this.f148046n.getLayoutParams()).removeRule(13);
        TextView textView2 = this.f148047o;
        String str2 = e1Var.f147501a;
        com.tencent.mm.wallet_core.ui.r1.z0(textView2, str2, 0, str2.length(), new com.tencent.mm.wallet_core.ui.a0((com.tencent.mm.wallet_core.ui.z) new k4(this, g1Var, e1Var, p1Var), false), this, false);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceDetailUI", "onActivityResult %s %s %s", Integer.valueOf(i16), Integer.valueOf(i17), intent);
        super.onActivityResult(i16, i17, intent);
        if (i16 == 2) {
            T6(0);
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.Q1 = new com.tencent.mm.plugin.wallet_core.utils.k0(this);
        addSceneEndListener(2838);
        addSceneEndListener(2717);
        setBackBtn(new b6(this));
        this.Y = getIntent().getIntExtra("invalid_time", 0);
        getIntent().getIntExtra("appmsg_type", 0);
        this.Z = getIntent().getStringExtra(oa.b.TRANSACTION_ID);
        getIntent().getStringExtra("bill_id");
        this.f148066x0 = getIntent().getStringExtra("transfer_id");
        this.f148049p0 = getIntent().getStringExtra("sender_name");
        this.f148044l1 = getIntent().getIntExtra("effective_date", 3);
        this.f148052q1 = getIntent().getIntExtra("total_fee", 0);
        this.f148064w1 = getIntent().getLongExtra("key_msg_id", 0L);
        this.f148067x1 = getIntent().getStringExtra("payer_name");
        this.f148070y1 = getIntent().getStringExtra("receiver_name");
        if (com.tencent.mm.storage.d3.E4(this.f148049p0)) {
            this.f148062v1 = this.f148049p0;
        } else if (com.tencent.mm.sdk.platformtools.x8.K0(this.f148067x1)) {
            this.f148067x1 = this.f148049p0;
        }
        this.f148072z1 = com.tencent.mm.storage.d3.d4(this.f148067x1) || com.tencent.mm.storage.d3.d4(this.f148070y1);
        initView();
        T6(0);
        getIntent();
        this.X1.alive();
        this.Y1.alive();
        this.Z1.alive();
        this.f148030a2.alive();
        this.f148031b2.alive();
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f148036f.getLayoutParams();
        layoutParams.width = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 64);
        layoutParams.height = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 64);
        this.f148036f.setLayoutParams(layoutParams);
    }

    @Override // android.app.Activity, android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        super.onCreateContextMenu(contextMenu, view, contextMenuInfo);
        contextMenu.add(0, 0, 0, getString(R.string.sr));
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        try {
            e7();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RemittanceDetailUI", "releaseLiteApp exception", null);
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RemittanceDetailUI", com.tencent.mm.sdk.platformtools.c4.c(e16), null);
        }
        this.X1.dead();
        this.Y1.dead();
        IListener iListener = this.Z1;
        if (iListener != null) {
            iListener.dead();
        }
        this.f148030a2.dead();
        IListener iListener2 = this.f148031b2;
        if (iListener2 != null) {
            iListener2.dead();
        }
        super.onDestroy();
        removeSceneEndListener(2838);
        removeSceneEndListener(2717);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i16, KeyEvent keyEvent) {
        com.tencent.mm.plugin.wallet_core.utils.n nVar;
        cq3 cq3Var;
        if (i16 != 4) {
            return super.onKeyUp(i16, keyEvent);
        }
        if (this.f148072z1) {
            com.tencent.mm.plugin.remittance.model.k1 k1Var = this.f148056s1;
            if (k1Var != null && (cq3Var = k1Var.f147566r.f406828i) != null && com.tencent.mm.plugin.wallet_core.utils.k0.e(cq3Var)) {
                this.Q1.c(this.f148056s1.f147566r.f406828i, new x5(this));
                this.f148056s1.f147566r.f406828i = null;
                return true;
            }
            return super.onKeyUp(i16, keyEvent);
        }
        com.tencent.mm.plugin.remittance.model.n0 n0Var = this.f148054r1;
        if (n0Var != null && (nVar = n0Var.f147602f) != null && com.tencent.mm.plugin.wallet_core.utils.k0.d(nVar)) {
            this.Q1.b(this.f148054r1.f147602f, new y5(this));
            this.f148054r1.f147602f = null;
            return true;
        }
        return super.onKeyUp(i16, keyEvent);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        ((a15.c0) ((vr.b2) bv4.n0.c(vr.b2.class))).fa(getContext(), this);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        ((a15.c0) ((vr.b2) bv4.n0.c(vr.b2.class))).aa(getContext(), this);
        f3 f3Var = this.T1;
        if (f3Var == null || !f3Var.f148404q) {
            return;
        }
        T6(0);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) throws Resources.NotFoundException {
        Long lValueOf;
        if (n1Var instanceof com.tencent.mm.plugin.remittance.model.g1) {
            com.tencent.mm.plugin.remittance.model.g1 g1Var = (com.tencent.mm.plugin.remittance.model.g1) n1Var;
            this.W1 = g1Var;
            if (i16 != 0 || i17 != 0) {
                return false;
            }
            yk3.c cVarG0 = rk3.p.da().ma().G0(this.f148066x0);
            if (cVarG0 != null) {
                cVarG0.field_hasClicked = true;
                int i18 = g1Var.f147521h;
                if (i18 != 2000) {
                    if (i18 == 2001) {
                        cVarG0.field_receiveStatus = 3;
                    } else if (i18 == 2002) {
                        cVarG0.field_receiveStatus = 4;
                    } else if (i18 == 2003) {
                        cVarG0.field_receiveStatus = 2;
                    } else if (i18 == 2004) {
                        cVarG0.field_receiveStatus = 5;
                    } else if (i18 == 2005) {
                        cVarG0.field_receiveStatus = 6;
                    }
                }
                rk3.p.da().ma().replace(cVarG0);
                rk3.p.da().Ba(cVarG0.field_talker, null, cVarG0);
            }
            c7(g1Var);
            if (g1Var.f147527q == 1) {
                rg0.j1.i();
                if (((String) rg0.j1.u().d().l(327729, "0")).equals("0")) {
                    tw4.e1.s(getContext(), com.tencent.mm.wallet_core.model.c2.c(), getString(R.string.ky8), new v4(this));
                    rg0.j1.i();
                    rg0.j1.u().d().w(327729, "1");
                }
            }
            return true;
        }
        if (n1Var instanceof com.tencent.mm.plugin.remittance.model.p1) {
            com.tencent.mm.plugin.remittance.model.p1 p1Var = (com.tencent.mm.plugin.remittance.model.p1) n1Var;
            uv uvVar = p1Var.f147645r;
            if (i16 != 0 || i17 != 0) {
                i7(this, str, true);
            } else if (uvVar.f411988d == 0) {
                yk3.c cVarG02 = rk3.p.da().ma().G0(this.f148066x0);
                if (cVarG02 != null) {
                    cVarG02.field_hasClicked = true;
                    int i19 = uvVar.f411990f;
                    if (i19 != 2000) {
                        if (i19 == 2001) {
                            cVarG02.field_receiveStatus = 3;
                        } else if (i19 == 2002) {
                            cVarG02.field_receiveStatus = 4;
                        } else if (i19 == 2003) {
                            cVarG02.field_receiveStatus = 2;
                        } else if (i19 == 2004) {
                            cVarG02.field_receiveStatus = 5;
                        } else if (i19 == 2005) {
                            cVarG02.field_receiveStatus = 6;
                        }
                    }
                    rk3.p.da().ma().replace(cVarG02);
                    rk3.p.da().Ba(cVarG02.field_talker, null, cVarG02);
                }
                d7(p1Var);
                if (p1Var.f147646s == 1) {
                    rg0.j1.i();
                    if (((String) rg0.j1.u().d().l(327729, "0")).equals("0")) {
                        tw4.e1.s(getContext(), com.tencent.mm.wallet_core.model.c2.c(), getString(R.string.ky8), new w4(this));
                        rg0.j1.i();
                        rg0.j1.u().d().w(327729, "1");
                    }
                }
            } else {
                i7(this, uvVar.f411989e, true);
            }
            return true;
        }
        if (!(n1Var instanceof com.tencent.mm.plugin.remittance.model.n0)) {
            if (!(n1Var instanceof com.tencent.mm.plugin.remittance.model.k1)) {
                if (!(n1Var instanceof jf4.k0)) {
                    return false;
                }
                if (i16 == 0 && i17 == 0) {
                    this.f148069y0 = ((jf4.k0) n1Var).f279708i;
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceDetailUI", "net error", null);
                }
                return true;
            }
            if (i16 != 0 || i17 != 0) {
                if (i17 != 416) {
                    i7(this, str, false);
                    return true;
                }
                Bundle bundle = new Bundle();
                bundle.putString("realname_verify_process_jump_plugin", "remittance");
                bundle.putString("realname_verify_process_jump_activity", ".ui.RemittanceDetailUI");
                return qf4.q.d(this, i17, this.f148056s1.S(), bundle, false, null, null, 1008, 2);
            }
            com.tencent.mm.plugin.remittance.model.k1 k1Var = (com.tencent.mm.plugin.remittance.model.k1) n1Var;
            this.f148056s1 = k1Var;
            ov ovVar = k1Var.f147566r;
            int i26 = ovVar.f406823d;
            if (i26 != 0) {
                if (i26 != 416) {
                    i7(this, ovVar.f406824e, false);
                    return true;
                }
                Bundle bundle2 = new Bundle();
                bundle2.putString("realname_verify_process_jump_plugin", "remittance");
                bundle2.putString("realname_verify_process_jump_activity", ".ui.RemittanceDetailUI");
                com.tencent.mm.plugin.remittance.model.k1 k1Var2 = this.f148056s1;
                return qf4.q.d(this, k1Var2.f147566r.f406823d, k1Var2.S(), bundle2, false, null, null, 1008, 2);
            }
            if (com.tencent.mm.plugin.wallet_core.utils.k0.e(ovVar.f406827h)) {
                new com.tencent.mm.plugin.wallet_core.utils.k0(this).c(this.f148056s1.f147566r.f406827h, new c5(this));
                return true;
            }
            if (1 == this.f148056s1.f147567s) {
                T6(1);
            } else {
                String string = getResources().getString(R.string.hzf);
                Intent intent = new Intent();
                intent.putExtra("result_msg", string);
                setResult(0, intent);
                finish();
            }
            return true;
        }
        if (i16 != 0 || i17 != 0) {
            if (i17 != 416) {
                i7(this, str, false);
                return true;
            }
            Bundle bundle3 = new Bundle();
            bundle3.putString("realname_verify_process_jump_plugin", "remittance");
            bundle3.putString("realname_verify_process_jump_activity", ".ui.RemittanceDetailUI");
            bundle3.putInt("realname_verify_process_from_scene", 9);
            return qf4.q.a(this, i17, str, n1Var, bundle3, false, null, null, 1008);
        }
        com.tencent.mm.plugin.remittance.model.n0 n0Var = (com.tencent.mm.plugin.remittance.model.n0) n1Var;
        this.f148054r1 = n0Var;
        if (n0Var.isJumpRemind()) {
            this.f148054r1.getJumpRemind().g(this, new x4(this));
            return true;
        }
        if (com.tencent.mm.plugin.wallet_core.utils.k0.d(this.f148054r1.f147601e)) {
            new com.tencent.mm.plugin.wallet_core.utils.k0(this).b(this.f148054r1.f147601e, new y4(this));
            return true;
        }
        if (this.f148054r1.f147604h.length() <= 0) {
            com.tencent.mm.plugin.remittance.model.n0 n0Var2 = this.f148054r1;
            com.tencent.mm.plugin.remittance.model.m0 m0Var = n0Var2.f147605i;
            if (m0Var == null) {
                U6(n0Var2);
                return true;
            }
            if (com.tencent.mm.sdk.platformtools.x8.K0(m0Var.f147589f)) {
                j7(this.f148054r1.f147605i);
            } else {
                jh5 jh5Var = new jh5();
                try {
                    byte[] bArrDecode = Base64.decode(this.f148054r1.f147605i.f147589f, 0);
                    if (bArrDecode.length != 0) {
                        jh5Var.parseFrom(bArrDecode);
                    }
                    ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
                    iTransmitKvDataCreate.putBinary("route_info", jh5Var.toByteArray());
                    ((mq4.p) bv4.n0.c(mq4.p.class)).startUseCase("commonRoute", iTransmitKvDataCreate, new b5(this));
                } catch (IOException e16) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceDetailUI", "parse cross_route error\uff1a%s", e16.getMessage());
                    j7(this.f148054r1.f147605i);
                }
            }
            return true;
        }
        if (this.R1 != 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RemittanceDetailUI", "last compliance usecase wast not stopped as expected!", null);
        }
        com.tencent.mm.plugin.remittance.model.n0 n0Var3 = this.f148054r1;
        String str2 = n0Var3.f147603g;
        String base64Data = n0Var3.f147604h;
        z4 z4Var = new z4(this, str2);
        kotlin.jvm.internal.o.g(base64Data, "base64Data");
        byte[] bArrDecode2 = Base64.decode(base64Data, 0);
        kotlin.jvm.internal.o.f(bArrDecode2, "decode(...)");
        if (bArrDecode2.length == 0) {
            lValueOf = null;
        } else {
            long jCurrentTimeMillis = System.currentTimeMillis();
            ITransmitKvData iTransmitKvDataCreate2 = ITransmitKvData.create();
            iTransmitKvDataCreate2.putBinary("half_page_view_data", bArrDecode2);
            iTransmitKvDataCreate2.putLong("usecase_platform_session", jCurrentTimeMillis);
            mq4.p pVar = (mq4.p) bv4.n0.c(mq4.p.class);
            if (pVar != null) {
                pVar.startUseCase("complianceHalfPage", iTransmitKvDataCreate2, new com.tencent.mm.plugin.wallet_core.utils.y(z4Var));
            }
            lValueOf = Long.valueOf(jCurrentTimeMillis);
        }
        this.R1 = lValueOf != null ? lValueOf.longValue() : 0L;
        return true;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.plugin.secdata.ui.MMSecDataActivity, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(com.tencent.mm.plugin.remittance.model.r1.class);
    }

    @Override // com.tencent.mm.sdk.platformtools.i7
    public void t0(String str, long j16, boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceDetailUI", "onScreenShot", null);
        LinkedList linkedList = new LinkedList();
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.Z)) {
            linkedList.add(this.Z);
        }
        ((pb0.p3) ((qb0.f0) bv4.n0.c(qb0.f0.class))).aa("client_transfer_detail_page", linkedList, 0);
    }
}
