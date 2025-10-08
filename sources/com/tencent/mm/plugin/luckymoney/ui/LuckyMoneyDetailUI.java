package com.tencent.mm.plugin.luckymoney.ui;

import android.app.Dialog;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.SoundPool;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.autogen.mmdata.rpt.RedEnvReplyWithEmoticonClickStruct;
import com.tencent.mm.autogen.mmdata.rpt.RedEnvReplyWithEmoticonDataStruct;
import com.tencent.mm.autogen.mmdata.rpt.RedEnvSendWithEmoticonClickStruct;
import com.tencent.mm.chatting.component.ListScrollPAGView;
import com.tencent.mm.emoji.view.BaseEmojiView;
import com.tencent.mm.plugin.luckymoney.model.LuckyMoneyEmojiSwitch;
import com.tencent.mm.plugin.luckymoney.story.EnvelopeAppBarLayout;
import com.tencent.mm.plugin.wallet.balance.ui.lqt.WalletLqtSaveFetchUI;
import com.tencent.mm.plugin.wallet_core.id_verify.util.RealnameGuideHelper;
import com.tencent.mm.pluginsdk.ui.ChatFooterPanel;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.ui.widget.button.WeButton;
import com.tencent.mm.ui.widget.pulldown.NestedBounceView;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;
import wq4.em3;
import wq4.ka5;
import wq4.la5;
import wq4.pb0;
import wq4.y45;

@tw4.a(35)
/* loaded from: classes10.dex */
public class LuckyMoneyDetailUI extends LuckyMoneyBaseUI implements com.tencent.mm.sdk.platformtools.i7 {

    /* renamed from: j3 */
    public static final /* synthetic */ int f137356j3 = 0;
    public View A;
    public ImageView A1;
    public Bitmap A2;
    public ViewGroup B;
    public EnvelopeAppBarLayout B1;
    public Bitmap B2;
    public View C;
    public Bitmap C2;
    public View D;
    public Bitmap D2;
    public View E;
    public int E1;
    public Bitmap E2;
    public TextView F;
    public String F1;
    public Bitmap F2;
    public TextView G;
    public String G1;
    public Bitmap G2;
    public ViewGroup H;
    public String H1;
    public RelativeLayout I;
    public String I1;

    /* renamed from: J */
    public ImageView f137357J;
    public String J1;
    public View K;
    public int K2;
    public SoundPool L;
    public WxRecyclerAdapter L2;
    public int[] M;
    public int M2;
    public String N2;
    public com.tencent.mm.plugin.luckymoney.model.z0 O2;
    public ViewGroup P;
    public String P2;
    public Dialog Q;
    public long Q1;
    public String Q2;
    public RelativeLayout R;
    public String R2;
    public BaseEmojiView S;
    public String S2;
    public TextView T;
    public IEmojiInfo T1;
    public String T2;
    public LinearLayout U;
    public String U1;
    public LinearLayout V;
    public int V1;
    public LinearLayout W;
    public ChatFooterPanel W1;
    public View W2;
    public LinearLayout X;
    public IEmojiInfo X1;
    public ListScrollPAGView X2;
    public LinearLayout Y;
    public ViewGroup Y1;
    public s65.v1 Y2;
    public ImageView Z;
    public LuckyMoneyEmojiSwitch Z1;
    public kotlinx.coroutines.x0 Z2;

    /* renamed from: a2 */
    public RedEnvReplyWithEmoticonClickStruct f137358a2;

    /* renamed from: a3 */
    public int f137359a3;

    /* renamed from: b2 */
    public RedEnvReplyWithEmoticonDataStruct f137360b2;

    /* renamed from: b3 */
    public y13.a f137361b3;

    /* renamed from: c3 */
    public int f137363c3;

    /* renamed from: d3 */
    public String f137365d3;

    /* renamed from: e2 */
    public String f137366e2;

    /* renamed from: e3 */
    public String f137367e3;

    /* renamed from: f2 */
    public int f137368f2;

    /* renamed from: g2 */
    public int f137370g2;

    /* renamed from: h2 */
    public com.tencent.mm.plugin.wallet_core.utils.n f137373h2;

    /* renamed from: i2 */
    public com.tencent.mm.plugin.wallet_core.utils.k0 f137376i2;

    /* renamed from: j2 */
    public int f137378j2;

    /* renamed from: k2 */
    public int f137379k2;

    /* renamed from: l1 */
    public TextView f137380l1;

    /* renamed from: n */
    public RecyclerView f137384n;

    /* renamed from: o */
    public ImageView f137386o;

    /* renamed from: p */
    public TextView f137388p;

    /* renamed from: p0 */
    public TextView f137389p0;

    /* renamed from: p1 */
    public LinearLayout f137390p1;

    /* renamed from: p2 */
    public ImageView f137391p2;

    /* renamed from: q */
    public TextView f137392q;

    /* renamed from: q1 */
    public TextView f137393q1;

    /* renamed from: q2 */
    public ImageView f137394q2;

    /* renamed from: r */
    public ImageView f137395r;

    /* renamed from: r1 */
    public BaseEmojiView f137396r1;

    /* renamed from: r2 */
    public View f137397r2;

    /* renamed from: s */
    public View f137398s;

    /* renamed from: s1 */
    public RelativeLayout f137399s1;

    /* renamed from: s2 */
    public View f137400s2;

    /* renamed from: t */
    public TextView f137401t;

    /* renamed from: t1 */
    public ImageView f137402t1;

    /* renamed from: t2 */
    public TextView f137403t2;

    /* renamed from: u */
    public View f137404u;

    /* renamed from: u1 */
    public b f137405u1;

    /* renamed from: u2 */
    public CdnImageView f137406u2;

    /* renamed from: v */
    public TextView f137407v;

    /* renamed from: v1 */
    public View f137408v1;

    /* renamed from: v2 */
    public TextView f137409v2;

    /* renamed from: w */
    public CdnImageView f137410w;

    /* renamed from: w1 */
    public ImageView f137411w1;

    /* renamed from: w2 */
    public TextView f137412w2;

    /* renamed from: x */
    public View f137413x;

    /* renamed from: x0 */
    public LinearLayout f137414x0;

    /* renamed from: x1 */
    public View f137415x1;

    /* renamed from: y */
    public TextView f137417y;

    /* renamed from: y0 */
    public ImageView f137418y0;

    /* renamed from: y1 */
    public ViewGroup f137419y1;

    /* renamed from: z */
    public View f137421z;

    /* renamed from: z1 */
    public TextView f137422z1;

    /* renamed from: z2 */
    public Bitmap f137423z2;

    /* renamed from: h */
    public boolean f137372h = false;

    /* renamed from: i */
    public boolean f137375i = false;

    /* renamed from: m */
    public boolean f137382m = false;
    public int N = 0;
    public boolean C1 = true;
    public boolean D1 = false;
    public int K1 = -1;
    public final List L1 = new LinkedList();
    public final ArrayList M1 = new ArrayList();
    public final ArrayList N1 = new ArrayList();
    public final Map O1 = new HashMap();
    public String P1 = "";
    public boolean R1 = false;
    public boolean S1 = false;

    /* renamed from: c2 */
    public int f137362c2 = 0;

    /* renamed from: d2 */
    public boolean f137364d2 = false;

    /* renamed from: l2 */
    public final Set f137381l2 = new HashSet();

    /* renamed from: m2 */
    public boolean f137383m2 = false;

    /* renamed from: n2 */
    public boolean f137385n2 = false;

    /* renamed from: o2 */
    public boolean f137387o2 = false;

    /* renamed from: x2 */
    public int f137416x2 = 0;

    /* renamed from: y2 */
    public final androidx.recyclerview.widget.t2 f137420y2 = new r1(this);
    public final fy0.f H2 = new c2(this);
    public boolean I2 = false;
    public final com.tencent.mm.feature.emoji.api.q5 J2 = new q2(this);
    public float U2 = 0.0f;
    public float V2 = 0.0f;

    /* renamed from: f3 */
    public final View.OnClickListener f137369f3 = new p1(this);

    /* renamed from: g3 */
    public int f137371g3 = 3;

    /* renamed from: h3 */
    public final com.tencent.mm.modelbase.u0 f137374h3 = new s1(this);

    /* renamed from: i3 */
    public int f137377i3 = 0;

    /* renamed from: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyDetailUI$7 */
    class AnonymousClass7 implements c75.s {
        public AnonymousClass7() {
        }

        @Override // c75.s
        public c75.r getItemConvert(int i16) {
            if (i16 == 2) {
                return new q3(LuckyMoneyDetailUI.this);
            }
            return null;
        }
    }

    public static void M6(LuckyMoneyDetailUI luckyMoneyDetailUI) {
        luckyMoneyDetailUI.f137362c2 = 2;
        RedEnvReplyWithEmoticonClickStruct redEnvReplyWithEmoticonClickStruct = new RedEnvReplyWithEmoticonClickStruct();
        luckyMoneyDetailUI.f137358a2 = redEnvReplyWithEmoticonClickStruct;
        redEnvReplyWithEmoticonClickStruct.f57013d = 3L;
        redEnvReplyWithEmoticonClickStruct.k();
        luckyMoneyDetailUI.f137405u1.show();
        int i16 = ChatFooterPanel.f179466e;
        int i17 = luckyMoneyDetailUI.Z1.f136492g;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (i17 == 0) {
            luckyMoneyDetailUI.W1.setHBScene(3);
        } else {
            luckyMoneyDetailUI.W1.setHBScene(6);
        }
        h23.j.c("", luckyMoneyDetailUI.Y1, luckyMoneyDetailUI.W1, 106, new l1(luckyMoneyDetailUI));
        luckyMoneyDetailUI.W1.setOnTextOperationListener(new m1(luckyMoneyDetailUI));
    }

    public static Bitmap O6(LuckyMoneyDetailUI luckyMoneyDetailUI, int i16) {
        Resources resources = luckyMoneyDetailUI.getResources();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(resources);
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyDetailUI", "createBitmap", "(I)Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource((Resources) arrayList.get(0), ((Integer) arrayList.get(1)).intValue());
        ie0.a.e(obj, bitmapDecodeResource, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyDetailUI", "createBitmap", "(I)Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
        return Bitmap.createScaledBitmap(bitmapDecodeResource, 28, 28, false);
    }

    public static void P6(LuckyMoneyDetailUI luckyMoneyDetailUI, y45 y45Var, Dialog dialog, String str) {
        luckyMoneyDetailUI.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyDetailUI", "goWalletLqtSaveFetchUI()", null);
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
        Intent intent = new Intent(luckyMoneyDetailUI, (Class<?>) WalletLqtSaveFetchUI.class);
        intent.putExtra("lqt_save_fund_code", y45Var.f414912r);
        intent.putExtra("lqt_account_type", y45Var.C);
        intent.putExtra("lqt_fund_spid", y45Var.D);
        intent.putExtra("lqt_save_fetch_mode", 1);
        intent.putExtra("lqt_is_show_protocol", y45Var.f414906o == 1);
        intent.putExtra("lqt_is_agree_protocol", y45Var.f414907p == 1);
        intent.putExtra("operate_id", str);
        intent.putStringArrayListExtra("lqt_protocol_list", arrayList);
        intent.putExtra("lqt_profile_wording", y45Var.f414930z);
        intent.putExtra("entrance_type", 6);
        if (((mq4.p) bv4.n0.c(mq4.p.class)).startLqtSaveUseCase(luckyMoneyDetailUI.getContext(), intent, new n2(luckyMoneyDetailUI))) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(luckyMoneyDetailUI, arrayList2.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyDetailUI", "goWalletLqtSaveFetchUI", "(Lcom/tencent/mm/protocal/protobuf/QryUsrFundDetailRes;Landroid/app/Dialog;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        luckyMoneyDetailUI.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(luckyMoneyDetailUI, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyDetailUI", "goWalletLqtSaveFetchUI", "(Lcom/tencent/mm/protocal/protobuf/QryUsrFundDetailRes;Landroid/app/Dialog;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void Q6(int i16) {
        R6(i16, "");
    }

    public final void R6(int i16, String str) {
        if (i16 == 0) {
            this.V.setVisibility(8);
        } else if (i16 == 1) {
            this.V.setVisibility(0);
            this.W.setVisibility(0);
            this.X.setVisibility(8);
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_WALLET_HONGBAO_LAST_THX_SEND_EMOJI_MD5_STRING, "");
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_WALLET_HONGBAO_LAST_THX_SEND_EMOJI_NORMAL_STRING, "");
        } else if (i16 == 2) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyDetailUI", "exchangeThxEmojiState emojiType :%s", Integer.valueOf(this.f137378j2));
            if (this.f137378j2 == 1) {
                ((com.tencent.mm.feature.emoji.z1) ((com.tencent.mm.feature.emoji.api.j6) bv4.n0.c(com.tencent.mm.feature.emoji.api.j6.class))).getClass();
                String strN = ru1.m.n(str);
                if (strN == null) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyDetailUI", "exchangeThxEmojiState() emojiKey == null", null);
                    return;
                }
                ((com.tencent.mm.feature.emoji.z1) ((com.tencent.mm.feature.emoji.api.j6) bv4.n0.c(com.tencent.mm.feature.emoji.api.j6.class))).getClass();
                this.f137396r1.setImageDrawable(com.tencent.mm.smiley.d1.b().c(strN));
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_WALLET_HONGBAO_LAST_THX_SEND_EMOJI_NORMAL_STRING, str);
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_WALLET_HONGBAO_LAST_THX_SEND_EMOJI_MD5_STRING, "");
                this.V.setVisibility(0);
                this.W.setVisibility(8);
                this.X.setVisibility(0);
            } else if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                IEmojiInfo iEmojiInfoAa = ((com.tencent.mm.feature.emoji.r1) ((com.tencent.mm.feature.emoji.api.g6) bv4.n0.c(com.tencent.mm.feature.emoji.api.g6.class))).aa(str);
                if (iEmojiInfoAa == null) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyDetailUI", "exchangeThxEmojiState() temp == null", null);
                    return;
                }
                this.X1 = iEmojiInfoAa;
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_WALLET_HONGBAO_LAST_THX_SEND_EMOJI_MD5_STRING, ((EmojiInfo) this.X1).getMd5());
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_WALLET_HONGBAO_LAST_THX_SEND_EMOJI_NORMAL_STRING, "");
                this.f137396r1.setEmojiInfo(this.X1);
                this.V.setVisibility(0);
                this.W.setVisibility(8);
                this.X.setVisibility(0);
            }
        }
        if (nt0.b2.J(this.F1)) {
            this.V.setVisibility(8);
        }
    }

    public final void S6() throws Resources.NotFoundException {
        h23.j.a(this, this.W1);
        this.f137405u1.dismiss();
    }

    public final boolean T6() {
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.U1)) {
            LuckyMoneyEmojiSwitch luckyMoneyEmojiSwitch = this.Z1;
            if (!(luckyMoneyEmojiSwitch.f136489d == 1)) {
                if (luckyMoneyEmojiSwitch.f136490e == 1) {
                }
            }
            return true;
        }
        return false;
    }

    public final boolean U6(com.tencent.mm.plugin.luckymoney.model.z0 z0Var) {
        return z0Var.A == 2 && this.E1 != 3;
    }

    public final int V6() {
        return (com.tencent.mm.sdk.platformtools.x8.K0((String) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_WALLET_HONGBAO_LAST_THX_SEND_EMOJI_MD5_STRING, "")) && !com.tencent.mm.sdk.platformtools.x8.K0((String) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_WALLET_HONGBAO_LAST_THX_SEND_EMOJI_NORMAL_STRING, ""))) ? 1 : 2;
    }

    public boolean W6(int i16) {
        boolean z16;
        boolean z17 = false;
        if (com.tencent.mm.plugin.luckymoney.model.z4.t(this.f137370g2)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyDetailUI", "[doCheckNormalLuckymoney] is rtx luckymoney", null);
        } else if (this.f137363c3 == 3) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyDetailUI", "[doCheckNormalLuckymoney] is live luckymoney", null);
        } else {
            if (this.f137368f2 != 1) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyDetailUI", "[doCheckNormalLuckymoney] is normal luckymoney", null);
                z16 = true;
                AppCompatActivity activity = getContext();
                kotlin.jvm.internal.o.g(activity, "activity");
                boolean z18 = ((c4) d05.z.f207384a.a(activity).a(c4.class)).f138127g;
                if (this.V.getVisibility() == 0 && !com.tencent.mm.sdk.platformtools.x8.K0(this.F1) && com.tencent.mm.storage.d3.A4(this.F1) && z16 && z18) {
                    z17 = true;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyDetailUI", "[needShowNewYeraStyle] final ret: %s , inTimeRange\uff1a%s, talkerName\uff1a%s, mSceneID: %s , hbType :%s", Boolean.valueOf(z17), Boolean.valueOf(z18), this.F1, Integer.valueOf(this.f137370g2), Integer.valueOf(i16));
                return z17;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyDetailUI", "[doCheckNormalLuckymoney] is hk luckymoney", null);
        }
        z16 = false;
        AppCompatActivity activity2 = getContext();
        kotlin.jvm.internal.o.g(activity2, "activity");
        boolean z182 = ((c4) d05.z.f207384a.a(activity2).a(c4.class)).f138127g;
        if (this.V.getVisibility() == 0) {
            z17 = true;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyDetailUI", "[needShowNewYeraStyle] final ret: %s , inTimeRange\uff1a%s, talkerName\uff1a%s, mSceneID: %s , hbType :%s", Boolean.valueOf(z17), Boolean.valueOf(z182), this.F1, Integer.valueOf(this.f137370g2), Integer.valueOf(i16));
        return z17;
    }

    public final void X6() {
        if (this.X2 != null && this.W2.getVisibility() == 0) {
            this.X2.n();
            this.X2.i(this.Y2);
            View view = this.W2;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyDetailUI", "releasePagResource", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyDetailUI", "releasePagResource", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.X2 = null;
        }
        this.Y2 = null;
        com.tencent.mm.wallet_core.model.z1.f200684a.a(this.Z2);
        this.Z2 = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:224:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x035d  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x04f1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void Y6(com.tencent.mm.plugin.luckymoney.model.z0 r33) {
        /*
            Method dump skipped, instructions count: 2282
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyDetailUI.Y6(com.tencent.mm.plugin.luckymoney.model.z0):void");
    }

    public final void Z6(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyDetailUI", "sendEmoji emojiType :%s", Integer.valueOf(this.f137378j2));
        if (this.f137378j2 == 1) {
            ((xp4.j1) ((qo4.o1) bv4.n0.c(qo4.o1.class))).ga(this, this.F1, str, getString(R.string.gnp), new h1(this, str));
            return;
        }
        qo4.o1 o1Var = (qo4.o1) bv4.n0.c(qo4.o1.class);
        String str2 = this.F1;
        String md52 = ((EmojiInfo) this.X1).getMd5();
        String string = getString(R.string.gnp);
        j1 j1Var = new j1(this);
        ((xp4.j1) o1Var).getClass();
        xp4.h1 h1Var = new xp4.h1(this);
        h1Var.l(str2);
        h1Var.e(md52);
        h1Var.g(Boolean.TRUE);
        h1Var.f425981d = string;
        h1Var.a(j1Var);
        h1Var.k();
    }

    public void a7(boolean z16) {
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        LinearLayout linearLayout3;
        LinearLayout linearLayout4;
        LinearLayout linearLayout5;
        if (z16) {
            this.f137394q2.setVisibility(0);
            if (this.f137383m2 && (linearLayout5 = this.Y) != null) {
                linearLayout5.setVisibility(0);
            }
            if (this.f137387o2 && (linearLayout4 = this.f137390p1) != null) {
                linearLayout4.setVisibility(0);
            }
            if (!this.f137385n2 || (linearLayout3 = this.f137414x0) == null) {
                return;
            }
            linearLayout3.setVisibility(8);
            return;
        }
        this.f137394q2.setVisibility(8);
        if (this.f137383m2 && (linearLayout2 = this.Y) != null) {
            linearLayout2.setVisibility(8);
        }
        if (this.f137387o2 && (linearLayout = this.f137390p1) != null) {
            linearLayout.setVisibility(8);
        }
        if (!this.f137385n2 || this.f137414x0 == null) {
            return;
        }
        if (!this.f137382m) {
            i13.h.a(41, this.P2);
            this.f137382m = true;
        }
        this.f137414x0.setVisibility(0);
    }

    public final void b7(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyDetailUI", "showEmoji() circle:%s", Boolean.TRUE);
        this.T.setVisibility(8);
        this.f137377i3 = 1;
        if (z16) {
            this.f137371g3 = 3;
        } else {
            int i16 = this.f137371g3 - 1;
            this.f137371g3 = i16;
            if (i16 == 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyDetailUI", "showEmoji() circle fail!", null);
                this.U.setVisibility(8);
                this.T.setVisibility(0);
                this.f137377i3 = 2;
                return;
            }
        }
        IEmojiInfo iEmojiInfoAa = ((com.tencent.mm.feature.emoji.r1) ((com.tencent.mm.feature.emoji.api.g6) bv4.n0.c(com.tencent.mm.feature.emoji.api.g6.class))).aa(this.U1);
        this.T1 = iEmojiInfoAa;
        if (iEmojiInfoAa == null) {
            ((com.tencent.mm.feature.emoji.k0) ((com.tencent.mm.feature.emoji.api.v5) bv4.n0.c(com.tencent.mm.feature.emoji.api.v5.class))).getClass();
            EmojiInfo emojiInfo = new EmojiInfo();
            this.T1 = emojiInfo;
            emojiInfo.field_md5 = this.U1;
            emojiInfo.setType(this.V1);
        } else if (com.tencent.mm.vfs.w6.l(((EmojiInfo) iEmojiInfoAa).X0()) > 0 || this.T1.k() || this.T1.N1()) {
            this.S.setVisibility(0);
            IEmojiInfo iEmojiInfo = this.T1;
            this.f137377i3 = 3;
            this.S.setEmojiInfo(iEmojiInfo);
            RedEnvSendWithEmoticonClickStruct redEnvSendWithEmoticonClickStruct = new RedEnvSendWithEmoticonClickStruct();
            redEnvSendWithEmoticonClickStruct.f57017d = 11L;
            redEnvSendWithEmoticonClickStruct.k();
            return;
        }
        if (z16) {
            this.S.setVisibility(8);
            this.U.setVisibility(0);
            ((com.tencent.mm.feature.emoji.b0) ((com.tencent.mm.feature.emoji.api.s5) bv4.n0.c(com.tencent.mm.feature.emoji.api.s5.class))).Ia(this.J2);
        }
        ((com.tencent.mm.feature.emoji.b0) ((com.tencent.mm.feature.emoji.api.s5) bv4.n0.c(com.tencent.mm.feature.emoji.api.s5.class))).Ca(this.T1);
        rg0.j1.n().f345592b.a(697, this.f137374h3);
    }

    public final void c7(com.tencent.mm.plugin.luckymoney.model.z0 z0Var) {
        com.tencent.mm.plugin.luckymoney.model.d6 d6VarA;
        LinkedList linkedList;
        if (z0Var == null) {
            return;
        }
        boolean zU6 = U6(z0Var);
        if (!(z0Var.f137038x == 1) && zU6) {
            T6();
        } else {
            T6();
        }
        if (T6()) {
            this.R.setVisibility(0);
            b7(true);
        } else {
            this.R.setVisibility(8);
        }
        int i16 = this.Z1.f136491f;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if ((i16 == 0) || !U6(z0Var) || !this.f137364d2 || z0Var.f137020J == 7) {
            Q6(0);
        } else {
            LinearLayout linearLayout = this.W;
            View.OnClickListener onClickListener = this.f137369f3;
            linearLayout.setOnClickListener(onClickListener);
            this.W.setTag("nodelete");
            this.f137402t1.setOnClickListener(onClickListener);
            this.f137411w1.setOnClickListener(onClickListener);
            this.f137399s1.setOnClickListener(new k1(this));
            this.f137396r1.setOnClickListener(onClickListener);
            int iV6 = V6();
            this.f137378j2 = iV6;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyDetailUI", "init mEmojiUseType\uff1a%s", Integer.valueOf(iV6));
            if (this.f137378j2 != 1) {
                String str = (String) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_WALLET_HONGBAO_LAST_THX_SEND_EMOJI_MD5_STRING, "");
                Q6(1);
                if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                    R6(2, str);
                }
            } else {
                String str2 = (String) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_WALLET_HONGBAO_LAST_THX_SEND_EMOJI_NORMAL_STRING, "");
                Q6(1);
                if (!com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
                    R6(2, str2);
                }
            }
        }
        boolean z17 = z0Var.f137039y == 1;
        this.C1 = z17;
        int i17 = z0Var.f137022e;
        boolean z18 = (i17 == 3 || i17 == 2) && z0Var.f137038x == 1 && !z17 && z0Var.B == 1;
        com.tencent.mm.plugin.luckymoney.model.d0 d0Var = z0Var.C;
        boolean z19 = (d0Var == null || d0Var.f136554d != 1 || com.tencent.mm.sdk.platformtools.x8.K0(d0Var.f136555e)) ? false : true;
        TextView textView = (TextView) this.f137413x.findViewById(R.id.izz);
        this.F = textView;
        if (z18 || z19) {
            textView.setOnClickListener(new o2(this, z0Var));
            if (z19) {
                com.tencent.mm.plugin.luckymoney.model.d0 d0Var2 = z0Var.C;
                this.J1 = d0Var2.f136555e;
                this.F.setText(d0Var2.f136556f);
            }
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11701, Integer.valueOf(z0Var.f137020J == 2 ? 13 : 7), 0, 0, 0, 2);
            this.F.setVisibility(0);
        } else {
            textView.setVisibility(8);
        }
        this.K1 = z0Var.f137020J;
        TextView textView2 = (TextView) this.f137413x.findViewById(R.id.izw);
        this.G = textView2;
        textView2.setVisibility(8);
        if (!this.S1) {
            this.L2.K(this.f137413x, 3, false);
            this.S1 = true;
        }
        int i18 = z0Var.f137021d;
        this.f137416x2 = i18;
        if (this.N == 0) {
            if (i18 == 0 && (linkedList = z0Var.M) != null && linkedList.size() > 0 && ((com.tencent.mm.plugin.luckymoney.model.u4) z0Var.M.get(0)).f136930i.equals(z0Var.f137036v) && z0Var.f137037w != 1) {
                this.B.setVisibility(8);
            } else {
                this.B.setVisibility(0);
                if ((z0Var.f137038x == 1) && !U6(z0Var)) {
                    View view = this.C;
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(8);
                    Collections.reverse(arrayList);
                    ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyDetailUI", "updateByDetail", "(Lcom/tencent/mm/plugin/luckymoney/model/LuckyMoneyDetail;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(view, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyDetailUI", "updateByDetail", "(Lcom/tencent/mm/plugin/luckymoney/model/LuckyMoneyDetail;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    View view2 = this.D;
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(8);
                    Collections.reverse(arrayList2);
                    ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyDetailUI", "updateByDetail", "(Lcom/tencent/mm/plugin/luckymoney/model/LuckyMoneyDetail;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(view2, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyDetailUI", "updateByDetail", "(Lcom/tencent/mm/plugin/luckymoney/model/LuckyMoneyDetail;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    View view3 = this.E;
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(8);
                    Collections.reverse(arrayList3);
                    ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyDetailUI", "updateByDetail", "(Lcom/tencent/mm/plugin/luckymoney/model/LuckyMoneyDetail;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                    ie0.a.f(view3, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyDetailUI", "updateByDetail", "(Lcom/tencent/mm/plugin/luckymoney/model/LuckyMoneyDetail;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            }
            this.K2 = z0Var.f137020J;
            Y6(z0Var);
            LinkedList linkedList2 = z0Var.F;
            if (linkedList2 != null && linkedList2.size() > 0) {
                View viewFindViewById = this.K.findViewById(R.id.izp);
                View viewFindViewById2 = this.K.findViewById(R.id.izq);
                View viewFindViewById3 = this.K.findViewById(R.id.izr);
                ViewGroup viewGroup = (ViewGroup) this.K.findViewById(R.id.izm);
                ViewGroup viewGroup2 = (ViewGroup) this.K.findViewById(R.id.izn);
                ViewGroup viewGroup3 = (ViewGroup) this.K.findViewById(R.id.izo);
                View viewFindViewById4 = this.K.findViewById(R.id.iz8);
                View viewFindViewById5 = this.K.findViewById(R.id.iz9);
                tj tjVar = new tj();
                tjVar.f138843a = getResources().getColor(R.color.x6);
                if (linkedList2.size() > 0) {
                    wj.a(this, viewGroup, (com.tencent.mm.plugin.luckymoney.model.b6) linkedList2.get(0), tjVar);
                    ArrayList arrayList4 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList4.add(0);
                    Collections.reverse(arrayList4);
                    ie0.a.d(viewFindViewById, arrayList4.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyDetailUI", "renderOperationView", "(Lcom/tencent/mm/plugin/luckymoney/model/LuckyMoneyDetail;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById.setVisibility(((Integer) arrayList4.get(0)).intValue());
                    ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyDetailUI", "renderOperationView", "(Lcom/tencent/mm/plugin/luckymoney/model/LuckyMoneyDetail;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                if (linkedList2.size() > 1) {
                    wj.a(this, viewGroup2, (com.tencent.mm.plugin.luckymoney.model.b6) linkedList2.get(1), tjVar);
                    ArrayList arrayList5 = new ArrayList();
                    ThreadLocal threadLocal3 = je0.c.f279565a;
                    arrayList5.add(0);
                    Collections.reverse(arrayList5);
                    ie0.a.d(viewFindViewById2, arrayList5.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyDetailUI", "renderOperationView", "(Lcom/tencent/mm/plugin/luckymoney/model/LuckyMoneyDetail;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById2.setVisibility(((Integer) arrayList5.get(0)).intValue());
                    ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyDetailUI", "renderOperationView", "(Lcom/tencent/mm/plugin/luckymoney/model/LuckyMoneyDetail;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                if (linkedList2.size() > 2) {
                    wj.a(this, viewGroup3, (com.tencent.mm.plugin.luckymoney.model.b6) linkedList2.get(2), tjVar);
                    ArrayList arrayList6 = new ArrayList();
                    ThreadLocal threadLocal4 = je0.c.f279565a;
                    arrayList6.add(0);
                    Collections.reverse(arrayList6);
                    ie0.a.d(viewFindViewById3, arrayList6.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyDetailUI", "renderOperationView", "(Lcom/tencent/mm/plugin/luckymoney/model/LuckyMoneyDetail;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById3.setVisibility(((Integer) arrayList6.get(0)).intValue());
                    ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyDetailUI", "renderOperationView", "(Lcom/tencent/mm/plugin/luckymoney/model/LuckyMoneyDetail;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                if (viewFindViewById.getVisibility() == 0 && (viewFindViewById2.getVisibility() == 0 || viewFindViewById3.getVisibility() == 0)) {
                    ArrayList arrayList7 = new ArrayList();
                    ThreadLocal threadLocal5 = je0.c.f279565a;
                    arrayList7.add(0);
                    Collections.reverse(arrayList7);
                    ie0.a.d(viewFindViewById4, arrayList7.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyDetailUI", "renderOperationView", "(Lcom/tencent/mm/plugin/luckymoney/model/LuckyMoneyDetail;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById4.setVisibility(((Integer) arrayList7.get(0)).intValue());
                    ie0.a.f(viewFindViewById4, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyDetailUI", "renderOperationView", "(Lcom/tencent/mm/plugin/luckymoney/model/LuckyMoneyDetail;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                if (viewFindViewById2.getVisibility() == 0 && viewFindViewById3.getVisibility() == 0) {
                    ArrayList arrayList8 = new ArrayList();
                    ThreadLocal threadLocal6 = je0.c.f279565a;
                    arrayList8.add(0);
                    Collections.reverse(arrayList8);
                    ie0.a.d(viewFindViewById5, arrayList8.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyDetailUI", "renderOperationView", "(Lcom/tencent/mm/plugin/luckymoney/model/LuckyMoneyDetail;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById5.setVisibility(((Integer) arrayList8.get(0)).intValue());
                    ie0.a.f(viewFindViewById5, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyDetailUI", "renderOperationView", "(Lcom/tencent/mm/plugin/luckymoney/model/LuckyMoneyDetail;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                if (viewFindViewById.getVisibility() == 0 || viewFindViewById2.getVisibility() == 0 || viewFindViewById3.getVisibility() == 0) {
                    this.f137421z.requestLayout();
                    View view4 = this.f137421z;
                    ArrayList arrayList9 = new ArrayList();
                    ThreadLocal threadLocal7 = je0.c.f279565a;
                    arrayList9.add(0);
                    Collections.reverse(arrayList9);
                    ie0.a.d(view4, arrayList9.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyDetailUI", "renderOperationView", "(Lcom/tencent/mm/plugin/luckymoney/model/LuckyMoneyDetail;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view4.setVisibility(((Integer) arrayList9.get(0)).intValue());
                    ie0.a.f(view4, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyDetailUI", "renderOperationView", "(Lcom/tencent/mm/plugin/luckymoney/model/LuckyMoneyDetail;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            }
            this.H = (ViewGroup) this.f137413x.findViewById(R.id.izb);
            ViewGroup viewGroup4 = (ViewGroup) this.f137413x.findViewById(R.id.ize);
            tj tjVar2 = new tj();
            tjVar2.f138843a = getResources().getColor(R.color.UN_BW_0_Alpha_0_5);
            tjVar2.f138844b = getResources().getDimensionPixelSize(R.dimen.h2);
            wj.a(this, this.H, z0Var.G, tjVar2);
            tj tjVar3 = new tj();
            tjVar3.f138843a = getResources().getColor(R.color.a5);
            tjVar3.f138844b = getResources().getDimensionPixelSize(R.dimen.h2);
            if (z0Var.T != null && !nt0.b2.J(this.F1) && (d6VarA = com.tencent.mm.plugin.luckymoney.model.d6.a(z0Var.T)) != null && d6VarA.f136572a != null) {
                em3 em3Var = d6VarA.f136573b;
                tjVar3.f138848f = em3Var;
                if (em3Var == null) {
                    em3 em3Var2 = new em3();
                    tjVar3.f138848f = em3Var2;
                    em3Var2.f398296d = this.f137366e2;
                }
                wj.a(this, this.H, d6VarA.f136572a, tjVar3);
                View viewFindViewById6 = this.f137413x.findViewById(R.id.izd);
                TextView textView3 = (TextView) this.f137413x.findViewById(R.id.izc);
                textView3.setTextSize(0, getContext().getResources().getDimensionPixelSize(R.dimen.h2));
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.H.getLayoutParams();
                layoutParams.width = -1;
                this.H.setLayoutParams(layoutParams);
                ArrayList arrayList10 = new ArrayList();
                ThreadLocal threadLocal8 = je0.c.f279565a;
                arrayList10.add(8);
                Collections.reverse(arrayList10);
                ie0.a.d(viewFindViewById6, arrayList10.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyDetailUI", "renderOperationView", "(Lcom/tencent/mm/plugin/luckymoney/model/LuckyMoneyDetail;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById6.setVisibility(((Integer) arrayList10.get(0)).intValue());
                ie0.a.f(viewFindViewById6, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyDetailUI", "renderOperationView", "(Lcom/tencent/mm/plugin/luckymoney/model/LuckyMoneyDetail;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                textView3.setVisibility(8);
                em3 em3Var3 = d6VarA.f136573b;
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(16589, 1, d6VarA.f136572a.f136540g, this.f137366e2, em3Var3 != null ? em3Var3.f398298f : "", 0, i13.h.f266208a);
            }
            if (this.H.getVisibility() == 0) {
                viewGroup4.setVisibility(0);
            } else {
                viewGroup4.setVisibility(8);
            }
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11701, Integer.valueOf(z0Var.f137020J == 2 ? 13 : 7), 0, 0, 0, 1);
        }
        LinkedList linkedList3 = z0Var.M;
        if (linkedList3 != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyDetailUI", "[updateByDetail] record list\uff1a%s", Integer.valueOf(linkedList3.size()));
            for (int i19 = 0; i19 < linkedList3.size(); i19++) {
                com.tencent.mm.plugin.luckymoney.model.u4 u4Var = (com.tencent.mm.plugin.luckymoney.model.u4) linkedList3.get(i19);
                HashMap map = (HashMap) this.O1;
                if (!map.containsKey(u4Var.f136930i)) {
                    ((LinkedList) this.L1).add((com.tencent.mm.plugin.luckymoney.model.u4) linkedList3.get(i19));
                    this.M1.add(u4Var.f136930i);
                    m3 m3Var = new m3(this);
                    m3Var.f138558d = (com.tencent.mm.plugin.luckymoney.model.u4) linkedList3.get(i19);
                    this.N1.add(m3Var);
                    map.put(u4Var.f136930i, 1);
                }
            }
            this.N += linkedList3.size();
            this.D1 = false;
            this.L2.notifyDataSetChanged();
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyDetailUI", "[updateByDetail] record list is null", null);
        }
        if (z0Var.f137021d == 2 && !com.tencent.mm.sdk.platformtools.x8.K0(z0Var.f137024g)) {
            SoundPool soundPool = new SoundPool(2, 3, 0);
            this.L = soundPool;
            int[] iArr = new int[2];
            this.M = iArr;
            try {
                iArr[0] = soundPool.load(getResources().getAssets().openFd("most_lucky.m4a"), 0);
                this.M[1] = this.L.load(getResources().getAssets().openFd("whistle.m4a"), 0);
            } catch (IOException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyDetailUI", "load lucky money voice fail " + e16.getMessage(), null);
            }
            if (((jk.g) ((jt.s0) bv4.n0.c(jt.s0.class))).Fa()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyDetailUI", "do not play: system is mute", null);
            } else {
                this.L.setOnLoadCompleteListener(new x1(this, z0Var));
            }
            this.K.postDelayed(new y1(this), 300L);
        }
        if (!nt0.b2.J(this.F1)) {
            rf4.k1 k1VarG0 = ((pb0.a3) bv4.n0.c(pb0.a3.class)).Ba().G0(this.I1);
            if (k1VarG0 == null) {
                k1VarG0 = new rf4.k1();
            }
            k1VarG0.field_mNativeUrl = this.I1;
            k1VarG0.field_receiveAmount = z0Var.f137031q;
            k1VarG0.field_receiveTime = System.currentTimeMillis();
            k1VarG0.field_hbStatus = z0Var.f137022e;
            k1VarG0.field_receiveStatus = z0Var.A;
            k1VarG0.field_sendId = this.H1;
            k1VarG0.field_sender = this.F1;
            if (k1VarG0.field_receiveAmount > 0) {
                ((pb0.a3) bv4.n0.c(pb0.a3.class)).Ba().replace(k1VarG0);
            }
        }
        this.f137413x.post(new p2(this));
        Dialog dialog = this.Q;
        if (dialog != null && dialog.isShowing()) {
            this.Q.dismiss();
        }
        if (nt0.b2.J(this.F1)) {
            this.f137394q2.setVisibility(8);
            return;
        }
        this.f137394q2.setVisibility(0);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyDetailUI", "addOptionsMenuIfNeed", null);
        this.f137394q2.post(new r2(this));
        this.f137394q2.setOnClickListener(new u2(this));
        setActionbarElementColor(getResources().getColor(R.color.an));
    }

    /* JADX WARN: Removed duplicated region for block: B:324:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:501:0x06a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d7(wq4.la5 r27) {
        /*
            Method dump skipped, instructions count: 1881
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyDetailUI.d7(wq4.la5):void");
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity
    public boolean enableActivityAnimation() {
        return false;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        if (getIntent().hasExtra("key_realname_guide_helper")) {
            RealnameGuideHelper realnameGuideHelper = (RealnameGuideHelper) getIntent().getParcelableExtra("key_realname_guide_helper");
            Bundle bundle = new Bundle();
            bundle.putString("realname_verify_process_jump_activity", ".ui.LuckyMoneyDetailUI");
            bundle.putString("realname_verify_process_jump_plugin", "luckymoney");
            boolean zA = realnameGuideHelper.a(this, bundle, new q1(this), null);
            getIntent().removeExtra("key_realname_guide_helper");
            if (!zA) {
                super.finish();
            }
        } else {
            super.finish();
        }
        overridePendingTransition(R.anim.e4, R.anim.ed);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bu9;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f137376i2 = new com.tencent.mm.plugin.wallet_core.utils.k0(this);
        setMMTitle("");
        K6();
        this.f137394q2 = (ImageView) findViewById(R.id.nnk);
        ImageView imageView = (ImageView) findViewById(R.id.nnc);
        this.f137391p2 = imageView;
        imageView.post(new b3(this));
        this.f137391p2.setOnClickListener(new d3(this));
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.izx);
        this.f137384n = recyclerView;
        boolean z16 = false;
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        this.K = LayoutInflater.from(this).inflate(R.layout.bu8, (ViewGroup) this.f137384n, false);
        this.f137413x = LayoutInflater.from(this).inflate(R.layout.bu6, (ViewGroup) this.f137384n, false);
        e3 e3Var = new e3(this, new c75.s() { // from class: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyDetailUI.7
            public AnonymousClass7() {
            }

            @Override // c75.s
            public c75.r getItemConvert(int i16) {
                if (i16 == 2) {
                    return new q3(LuckyMoneyDetailUI.this);
                }
                return null;
            }
        }, this.N1, false);
        this.L2 = e3Var;
        e3Var.P(this.K, 1, false);
        this.f137384n.setAdapter(this.L2);
        this.f137384n.f(this.f137420y2);
        this.f137386o = (ImageView) this.K.findViewById(R.id.j01);
        this.f137388p = (TextView) this.K.findViewById(R.id.j0j);
        this.f137415x1 = this.K.findViewById(R.id.j0g);
        this.f137395r = (ImageView) this.K.findViewById(R.id.izf);
        this.f137392q = (TextView) this.K.findViewById(R.id.j0m);
        this.R = (RelativeLayout) this.K.findViewById(R.id.j0r);
        this.S = (BaseEmojiView) this.K.findViewById(R.id.j0n);
        this.T = (TextView) this.K.findViewById(R.id.j6t);
        this.U = (LinearLayout) this.K.findViewById(R.id.j2g);
        this.f137398s = this.K.findViewById(R.id.iyx);
        this.f137401t = (TextView) this.K.findViewById(R.id.iyw);
        this.f137419y1 = (ViewGroup) this.K.findViewById(R.id.j26);
        this.f137422z1 = (TextView) this.K.findViewById(R.id.j27);
        this.A1 = (ImageView) this.K.findViewById(R.id.j25);
        this.f137404u = this.K.findViewById(R.id.izi);
        this.f137407v = (TextView) this.K.findViewById(R.id.j0e);
        this.f137410w = (CdnImageView) this.K.findViewById(R.id.izh);
        this.f137417y = (TextView) this.K.findViewById(R.id.iz3);
        this.f137421z = this.K.findViewById(R.id.izs);
        this.A = this.K.findViewById(R.id.iz1);
        this.V = (LinearLayout) this.K.findViewById(R.id.j72);
        this.W = (LinearLayout) this.K.findViewById(R.id.j76);
        com.tencent.mm.ui.oj.p0(((TextView) this.K.findViewById(R.id.j77)).getPaint());
        this.X = (LinearLayout) this.K.findViewById(R.id.j79);
        this.f137396r1 = (BaseEmojiView) this.K.findViewById(R.id.j73);
        this.f137399s1 = (RelativeLayout) this.K.findViewById(R.id.j78);
        this.f137402t1 = (ImageView) this.K.findViewById(R.id.j74);
        this.B = (ViewGroup) this.K.findViewById(R.id.iz5);
        this.C = this.K.findViewById(R.id.iz4);
        this.D = this.K.findViewById(R.id.iz6);
        this.E = this.K.findViewById(R.id.iz7);
        this.I = (RelativeLayout) this.K.findViewById(R.id.iz1);
        this.f137357J = (ImageView) this.K.findViewById(R.id.iz0);
        this.f137411w1 = (ImageView) this.K.findViewById(R.id.j7b);
        this.P = (ViewGroup) findViewById(R.id.j1l);
        this.f137397r2 = this.K.findViewById(R.id.j00);
        this.f137400s2 = this.K.findViewById(R.id.j0i);
        this.f137403t2 = (TextView) this.K.findViewById(R.id.izj);
        this.f137406u2 = (CdnImageView) this.K.findViewById(R.id.izu);
        this.f137409v2 = (TextView) this.K.findViewById(R.id.izv);
        this.f137412w2 = (TextView) this.K.findViewById(R.id.tfa);
        this.W2 = findViewById(R.id.quq);
        this.X2 = (ListScrollPAGView) findViewById(R.id.qut);
        this.T.setOnClickListener(new f3(this));
        this.f137405u1 = new b(this);
        View viewInflate = getLayoutInflater().inflate(R.layout.buc, (ViewGroup) null);
        this.f137408v1 = viewInflate;
        this.f137405u1.setContentView(viewInflate, new ViewGroup.LayoutParams(-1, -1));
        this.f137408v1.findViewById(R.id.j0q).setOnClickListener(new d1(this));
        this.f137405u1.f138091f = new e1(this);
        this.Y1 = (ViewGroup) this.f137408v1.findViewById(R.id.j0s);
        if (com.tencent.mm.pluginsdk.ui.chat.t5.a() == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LuckyMoneyDetailUI", "can't show correctly", null);
            finish();
            return;
        }
        ChatFooterPanel chatFooterPanelAa = ((gz.b0) com.tencent.mm.pluginsdk.ui.chat.t5.a()).aa(getContext());
        this.W1 = chatFooterPanelAa;
        chatFooterPanelAa.setTalkerName(this.F1);
        h23.j.b(this.W1);
        this.W1.setShowSmiley(true);
        ChatFooterPanel chatFooterPanel = this.W1;
        int i16 = ChatFooterPanel.f179466e;
        chatFooterPanel.setSearchSource(7);
        this.f137410w.setUseSdcardCache(true);
        this.S.setOnClickListener(new f1(this));
        AppCompatActivity activity = getContext();
        kotlin.jvm.internal.o.g(activity, "activity");
        c4 c4Var = (c4) d05.z.f207384a.a(activity).a(c4.class);
        AppCompatActivity activity2 = c4Var.getActivity();
        kotlin.jvm.internal.o.e(activity2, "null cannot be cast to non-null type com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyDetailUI");
        View viewFindViewById = ((LuckyMoneyDetailUI) activity2).K.findViewById(R.id.r7x);
        kotlin.jvm.internal.o.e(viewFindViewById, "null cannot be cast to non-null type com.tencent.mm.ui.widget.button.WeButton");
        c4Var.f138124d = (WeButton) viewFindViewById;
        AppCompatActivity activity3 = c4Var.getActivity();
        kotlin.jvm.internal.o.e(activity3, "null cannot be cast to non-null type com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyDetailUI");
        c4Var.f138125e = ((LuckyMoneyDetailUI) activity3).K.findViewById(R.id.r7z);
        AppCompatActivity activity4 = c4Var.getActivity();
        kotlin.jvm.internal.o.e(activity4, "null cannot be cast to non-null type com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyDetailUI");
        c4Var.f138126f = (TextView) ((LuckyMoneyDetailUI) activity4).K.findViewById(R.id.r7y);
        String strFa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.c0.clicfg_lucky_money_new_year_style_time_limit_switch, "", true);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyDetailUI.LuckyMoneyDetailUINewYearUIC", "[isInActivityServerTime] timeServer \uff1a" + strFa + ' ', null);
        if (strFa == null || strFa.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyDetailUI.LuckyMoneyDetailUINewYearUIC", "[isInActivityServerTime] timeServer is null, return false ", strFa);
        } else {
            List listB0 = wk5.n0.b0(strFa, new String[]{"-"}, false, 0, 6, null);
            if ((!listB0.isEmpty()) && listB0.size() == 2) {
                long j16 = 1000;
                long jE1 = com.tencent.mm.sdk.platformtools.x8.E1((String) listB0.get(0)) * j16;
                long jE12 = com.tencent.mm.sdk.platformtools.x8.E1((String) listB0.get(1)) * j16;
                long jC = nt0.kc.c();
                boolean z17 = jC > jE1 && jC < jE12;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyDetailUI.LuckyMoneyDetailUINewYearUIC", "[isInActivityServerTime] finalRet\uff1a" + z17 + " , activityStartTime: " + jE1 + " , activityEndTime: " + jE12 + " , nowTime: " + jC, null);
                z16 = z17;
            }
        }
        c4Var.f138127g = z16;
        EnvelopeAppBarLayout envelopeAppBarLayout = (EnvelopeAppBarLayout) findViewById(R.id.j18);
        this.B1 = envelopeAppBarLayout;
        envelopeAppBarLayout.setActivityLifeCycle(this);
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) throws Resources.NotFoundException {
        if (i16 != 1) {
            if (i16 == 2) {
                i13.i.a(8);
            } else if (i16 == 1111) {
                if (i17 == -1) {
                    String stringExtra = intent != null ? intent.getStringExtra("gif_md5") : "";
                    if (com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyDetailUI", "md5 == null go emoji capture failed!", null);
                    } else {
                        this.f137378j2 = 2;
                        R6(2, stringExtra);
                        Z6("");
                        S6();
                    }
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyDetailUI", "go emoji capture failed!", null);
                }
            }
        } else if (i17 == -1 && intent != null) {
            String stringExtra2 = intent.getStringExtra("Select_Conv_User");
            if (!com.tencent.mm.sdk.platformtools.x8.K0(stringExtra2)) {
                String str = this.J1;
                if (str == null || !str.startsWith("wxpay://c2cbizmessagehandler/hongbao/festivalhongbao")) {
                    doSceneProgress(new com.tencent.mm.plugin.luckymoney.model.a6(stringExtra2.replaceAll(",", "|"), this.H1, 1, "v1.0"));
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyDetailUI", "Not expected branch since 2015 fesitval", null);
                }
            }
        }
        super.onActivityResult(i16, i17, intent);
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        int i16;
        qo4.l1.f(this);
        customfixStatusbar(true);
        this.f137285f = false;
        if (!getIntent().getBooleanExtra("key_anim_slide", false)) {
            overridePendingTransition(R.anim.d1, R.anim.bd);
        }
        try {
            super.onCreate(bundle);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(31063, "", 1, 34);
            getWindow().getDecorView().setSystemUiVisibility(1280);
            getWindow().setBackgroundDrawableResource(R.color.an);
            this.f137366e2 = getIntent().getStringExtra("key_cropname");
            this.f137359a3 = getIntent().getIntExtra("key_material_flag", 0);
            this.f137368f2 = getIntent().getIntExtra("key_hk_flag", 0);
            this.f137363c3 = getIntent().getIntExtra("key_from", 0);
            this.f137365d3 = getIntent().getStringExtra("key_live_id");
            this.f137367e3 = getIntent().getStringExtra("key_live_attach");
            this.f137379k2 = getIntent().getIntExtra("key_live_anchor_type", 0);
            getController().f199230d0 = false;
            setActionbarColor(getResources().getColor(R.color.a9e));
            hideActionbarLine();
            this.f137364d2 = getIntent().getBooleanExtra("key_lucky_money_can_received", false);
            try {
                this.f137373h2 = com.tencent.mm.plugin.wallet_core.utils.n.a(new JSONObject(getIntent().getStringExtra("key_lucky_intercept_win_after")));
            } catch (Exception unused) {
            }
            this.F1 = getIntent().getStringExtra("key_username");
            this.G1 = getIntent().getStringExtra("key_from_username");
            this.f137370g2 = getIntent().getIntExtra("scene_id", 1002);
            this.H1 = getIntent().getStringExtra("key_sendid");
            this.I1 = getIntent().getStringExtra("key_native_url");
            this.E1 = getIntent().getIntExtra("key_jump_from", 2);
            this.P1 = getIntent().getStringExtra("key_process_content");
            this.Q1 = getIntent().getLongExtra("key_msgid", 0L);
            String stringExtra = getIntent().getStringExtra("key_packet_id");
            this.N2 = stringExtra;
            com.tencent.mm.plugin.luckymoney.story.f1.f137168g = stringExtra;
            this.P2 = getIntent().getStringExtra("key_detail_envelope_url");
            this.Q2 = getIntent().getStringExtra("key_detail_envelope_md5");
            this.R2 = getIntent().getStringExtra("key_detail_envelope_dynamic_url");
            this.S2 = getIntent().getStringExtra("key_detail_envelope_dynamic_md5");
            this.T2 = getIntent().getStringExtra("key_detail_envelope_atmosphere_dynamic_url");
            this.U2 = getIntent().getFloatExtra("key_detail_envelope_atmosphere_dynamic_y", 0.0f);
            this.V2 = getIntent().getFloatExtra("key_detail_envelope_atmosphere_dynamic_width", 0.0f);
            StringBuilder sb6 = new StringBuilder("sendid=");
            String str = this.H1;
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            if (str == null) {
                str = "";
            }
            sb6.append(str);
            sb6.append(", nativeurl=");
            String str2 = this.I1;
            sb6.append(str2 != null ? str2 : "");
            sb6.append(", jumpFrom=");
            sb6.append(this.E1);
            sb6.append(", packetId: ");
            sb6.append(this.N2);
            ka5 ka5Var = null;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyDetailUI", sb6.toString(), null);
            if (com.tencent.mm.sdk.platformtools.x8.K0(this.H1) && !com.tencent.mm.sdk.platformtools.x8.K0(this.I1)) {
                try {
                    this.H1 = Uri.parse(this.I1).getQueryParameter("sendid");
                } catch (Exception unused2) {
                }
            }
            try {
                this.U1 = getIntent().getStringExtra("key_detail_emoji_md5");
                this.V1 = getIntent().getIntExtra("key_detail_emoji_type", 0);
                if (!com.tencent.mm.sdk.platformtools.x8.K0(this.U1)) {
                    RedEnvSendWithEmoticonClickStruct redEnvSendWithEmoticonClickStruct = new RedEnvSendWithEmoticonClickStruct();
                    redEnvSendWithEmoticonClickStruct.f57017d = 10L;
                    redEnvSendWithEmoticonClickStruct.k();
                }
                LuckyMoneyEmojiSwitch luckyMoneyEmojiSwitch = (LuckyMoneyEmojiSwitch) getIntent().getParcelableExtra("key_emoji_switch");
                this.Z1 = luckyMoneyEmojiSwitch;
                if (luckyMoneyEmojiSwitch == null) {
                    this.Z1 = new LuckyMoneyEmojiSwitch();
                }
                com.tencent.mm.plugin.luckymoney.model.z0 z0VarA = i13.g.a(this.H1);
                if (z0VarA != null) {
                    this.O2 = z0VarA;
                } else {
                    byte[] byteArrayExtra = getIntent().getByteArrayExtra("key_detail_info");
                    if (byteArrayExtra != null) {
                        this.O2 = (com.tencent.mm.plugin.luckymoney.model.z0) new com.tencent.mm.plugin.luckymoney.model.z0().parseFrom(byteArrayExtra);
                    } else {
                        finish();
                    }
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LuckyMoneyDetailUI", "Parse LuckyMoneyDetail fail!" + e16.getLocalizedMessage(), null);
                finish();
            }
            this.Y = (LinearLayout) findViewById(R.id.nnf);
            this.Z = (ImageView) findViewById(R.id.nng);
            this.f137389p0 = (TextView) findViewById(R.id.nnh);
            if (nt0.b2.J(this.F1)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyDetailUI", "getRedpacketFissionEntrance\uff1aisFackUser return ", null);
                this.f137383m2 = false;
                this.Y.setVisibility(8);
            } else {
                getIntent().getIntExtra("key_receive_envelope_widget_status_flag", 0);
                String stringExtra2 = getIntent().getStringExtra("key_receive_envelope_fission_info");
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyDetailUI", "getRedpacketFissionEntrance fissionInfo :%s", stringExtra2);
                if (com.tencent.mm.sdk.platformtools.x8.K0(stringExtra2)) {
                    this.f137383m2 = false;
                    this.Y.setVisibility(8);
                } else {
                    String stringExtra3 = getIntent().getStringExtra("key_packet_id");
                    String str3 = this.F1;
                    int intExtra = getIntent().getIntExtra("key_packet_create_time", 0);
                    int intExtra2 = getIntent().getIntExtra("key_packet_source", 0);
                    if (this.f137363c3 == 3) {
                        i16 = 3;
                    } else {
                        i16 = com.tencent.mm.storage.d3.E4(this.F1) ? 2 : 1;
                    }
                    this.Y.post(new v2(this));
                    new com.tencent.mm.plugin.luckymoney.model.g(stringExtra3, str3, intExtra, intExtra2, i16, stringExtra2).j().s(new x2(this)).m(this);
                }
            }
            this.f137390p1 = (LinearLayout) findViewById(R.id.tyd);
            this.f137393q1 = (TextView) findViewById(R.id.tyf);
            AppCompatActivity activity = getContext();
            kotlin.jvm.internal.o.g(activity, "activity");
            a4 a4Var = (a4) d05.z.f207384a.a(activity).a(a4.class);
            LinearLayout linearLayout = this.f137390p1;
            TextView textView = this.f137393q1;
            String str4 = this.F1;
            a4Var.getClass();
            if (nt0.b2.J(str4)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyDetailUIFunctionUIC", "[doRedpacketPersonEntranceStyle] isFackUser\uff0creturn ", null);
                AppCompatActivity activity2 = a4Var.getActivity();
                LuckyMoneyDetailUI luckyMoneyDetailUI = activity2 instanceof LuckyMoneyDetailUI ? (LuckyMoneyDetailUI) activity2 : null;
                if (luckyMoneyDetailUI != null) {
                    luckyMoneyDetailUI.f137387o2 = false;
                }
                if (linearLayout != null) {
                    linearLayout.setVisibility(8);
                }
            } else {
                int intExtra3 = a4Var.getIntent().getIntExtra("key_receive_envelope_widget_status_flag", 0);
                boolean z17 = (intExtra3 & 64) != 0;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyDetailUIFunctionUIC", "[doRedpacketPersonEntranceStyle] needShow \uff1a" + z17 + " , statusFlag \uff1a" + intExtra3, null);
                if (z17) {
                    AppCompatActivity activity3 = a4Var.getActivity();
                    LuckyMoneyDetailUI luckyMoneyDetailUI2 = activity3 instanceof LuckyMoneyDetailUI ? (LuckyMoneyDetailUI) activity3 : null;
                    if (luckyMoneyDetailUI2 != null) {
                        luckyMoneyDetailUI2.f137387o2 = true;
                    }
                    if (linearLayout != null) {
                        linearLayout.setVisibility(0);
                    }
                    AppCompatActivity activity4 = a4Var.getActivity();
                    LuckyMoneyDetailUI luckyMoneyDetailUI3 = activity4 instanceof LuckyMoneyDetailUI ? (LuckyMoneyDetailUI) activity4 : null;
                    i13.h.a(63, luckyMoneyDetailUI3 != null ? luckyMoneyDetailUI3.P2 : null);
                    if (linearLayout != null) {
                        linearLayout.setOnClickListener(new t3(a4Var));
                    }
                    if (linearLayout != null) {
                        linearLayout.post(new u3(a4Var, linearLayout));
                    }
                    com.tencent.mm.ui.oj.o0(textView != null ? textView.getPaint() : null, 0.8f);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyDetailUIFunctionUIC", "[doRedpacketPersonEntranceStyle] not show", null);
                    AppCompatActivity activity5 = a4Var.getActivity();
                    LuckyMoneyDetailUI luckyMoneyDetailUI4 = activity5 instanceof LuckyMoneyDetailUI ? (LuckyMoneyDetailUI) activity5 : null;
                    if (luckyMoneyDetailUI4 != null) {
                        luckyMoneyDetailUI4.f137387o2 = false;
                    }
                    if (linearLayout != null) {
                        linearLayout.setVisibility(8);
                    }
                }
            }
            initView();
            com.tencent.mm.plugin.luckymoney.model.z0 z0Var = this.O2;
            if (z0Var == null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LuckyMoneyDetailUI", "lucky detail is null!!", null);
                finish();
                return;
            }
            com.tencent.mm.plugin.luckymoney.model.d6 d6VarA = com.tencent.mm.plugin.luckymoney.model.d6.a(z0Var.T);
            if (d6VarA != null && d6VarA.f136573b != null) {
                if (com.tencent.mm.sdk.platformtools.x8.K0(this.N2)) {
                    String str5 = d6VarA.f136573b.f398298f;
                    this.N2 = str5;
                    com.tencent.mm.plugin.luckymoney.story.f1.f137168g = str5;
                }
                if (com.tencent.mm.sdk.platformtools.x8.K0(this.f137366e2)) {
                    this.f137366e2 = d6VarA.f136573b.f398296d;
                }
            }
            if (nt0.b2.J(this.F1)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyDetailUI", "[fetchStoryData] scene: preview", null);
                Long lValueOf = Long.valueOf(this.Q1);
                if (lValueOf == null) {
                    Map map = i13.g.f266205a;
                } else {
                    ka5Var = (ka5) ((HashMap) i13.g.f266207c).get(lValueOf);
                }
                if (ka5Var != null) {
                    d7(ka5Var.f403007g);
                }
            } else if (com.tencent.mm.sdk.platformtools.x8.K0(this.N2)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyDetailUI", "[fetchStoryData] scene: do not has mPacketId", null);
                d7(null);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyDetailUI", "[fetchStoryData] scene: has mPacketId", null);
                String str6 = this.N2;
                Map map2 = i13.g.f266205a;
                d7(com.tencent.mm.sdk.platformtools.x8.K0(str6) ? null : (la5) ((HashMap) i13.g.f266206b).get(str6));
            }
            c7(this.O2);
            if (getIntent().getBooleanExtra("play_sound", false)) {
                uo.a(this, R.string.gj5);
            }
            getIntent().getIntExtra("key_hk_flag", 0);
            int i17 = this.E1;
            int i18 = (i17 == 4 || i17 == 2) ? 1 : (i17 == 1 || i17 == 3) ? 2 : 0;
            String str7 = this.F1;
            f23.e eVar = new f23.e();
            eVar.field_send_id = this.H1;
            if (j13.m.ma().sa().get(eVar, new String[0])) {
                int i19 = eVar.field_open_count;
                i = i19 <= 0 ? 1 : 2;
                eVar.field_open_count = i19 + 1;
                j13.m.ma().sa().update(eVar, new String[0]);
            }
            com.tencent.mm.plugin.luckymoney.story.f1.f137162a = i18;
            com.tencent.mm.plugin.luckymoney.story.f1.f137163b = str7;
            com.tencent.mm.plugin.luckymoney.story.f1.f137164c = i;
            com.tencent.mm.plugin.luckymoney.story.f1.f137167f = SystemClock.elapsedRealtime();
            i13.j.f266223a.a(6);
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.LuckyMoneyDetailUI", e17, "", new Object[0]);
            co.a.makeText(com.tencent.mm.sdk.platformtools.a3.f181960a, "inflate view failed", 0).show();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity, android.view.Window.Callback
    public boolean onCreatePanelMenu(int i16, Menu menu) {
        boolean zOnCreatePanelMenu = super.onCreatePanelMenu(i16, menu);
        TextView textView = (TextView) findViewById(R.id.fu);
        if (textView != null) {
            textView.setTextColor(getResources().getColor(R.color.x3));
        }
        return zOnCreatePanelMenu;
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        int i16 = this.f137377i3;
        if (i16 == 1 || i16 == 2) {
            RedEnvSendWithEmoticonClickStruct redEnvSendWithEmoticonClickStruct = new RedEnvSendWithEmoticonClickStruct();
            redEnvSendWithEmoticonClickStruct.f57017d = 12L;
            redEnvSendWithEmoticonClickStruct.k();
        }
        SoundPool soundPool = this.L;
        if (soundPool != null) {
            soundPool.release();
            int i17 = 0;
            while (true) {
                int[] iArr = this.M;
                if (i17 >= iArr.length) {
                    break;
                }
                this.L.unload(iArr[i17]);
                i17++;
            }
        }
        if (this.W1 != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyDetailUI", "commentfooter release", null);
            this.W1.h();
            this.W1.getClass();
            this.W1.a();
        }
        ((com.tencent.mm.feature.emoji.b0) ((com.tencent.mm.feature.emoji.api.s5) bv4.n0.c(com.tencent.mm.feature.emoji.api.s5.class))).Ia(null);
        ((HashMap) i13.g.f266205a).clear();
        ((HashMap) i13.g.f266206b).clear();
        i13.h.b();
        com.tencent.mm.plugin.luckymoney.story.f1.a(1);
        rg0.j1.n().f345592b.s(697, this.f137374h3);
        HashSet hashSet = (HashSet) this.f137381l2;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((nt0.w6) nt0.x7.a()).e((String) it.next());
        }
        hashSet.clear();
        X6();
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i16, KeyEvent keyEvent) {
        com.tencent.mm.plugin.wallet_core.utils.n nVar;
        if (i16 == 4 && (nVar = this.f137373h2) != null && com.tencent.mm.plugin.wallet_core.utils.k0.d(nVar)) {
            this.f137376i2.b(this.f137373h2, new a3(this));
            this.f137373h2 = null;
            return true;
        }
        return super.onKeyUp(i16, keyEvent);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void onKeyboardStateChanged() {
        super.onKeyboardStateChanged();
        keyboardState();
        keyboardState();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        ((a15.c0) ((vr.b2) bv4.n0.c(vr.b2.class))).fa(getContext(), this);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        com.tencent.mm.sdk.platformtools.x8.i1();
        Object bounceView = getBounceView();
        if (bounceView != null) {
            ((NestedBounceView) bounceView).h(false);
        }
        ((a15.c0) ((vr.b2) bv4.n0.c(vr.b2.class))).aa(getContext(), this);
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyDetailUI", "onSceneEnd() errType:" + i16 + " errCode:" + i17 + " errMsg:" + str + " netsceneType:" + n1Var.getType(), null);
        if (n1Var instanceof com.tencent.mm.plugin.luckymoney.model.i5) {
            if (i16 != 0 || i17 != 0) {
                tw4.e1.S(this, str);
                return true;
            }
            com.tencent.mm.plugin.luckymoney.model.i5 i5Var = (com.tencent.mm.plugin.luckymoney.model.i5) n1Var;
            com.tencent.mm.plugin.luckymoney.model.z0 z0Var = i5Var.f136698h;
            this.P1 = i5Var.f136699i;
            this.U1 = i5Var.f136700m;
            this.V1 = i5Var.f136701n;
            this.Z1 = i5Var.f136702o;
            this.O2 = z0Var;
            c7(z0Var);
            return true;
        }
        int i18 = 0;
        if (!(n1Var instanceof com.tencent.mm.plugin.luckymoney.model.r5)) {
            if (!(n1Var instanceof com.tencent.mm.plugin.luckymoney.model.a6)) {
                return false;
            }
            if (i16 == 0 && i17 == 0) {
                com.tencent.mm.ui.widget.snackbar.j.b(getString(R.string.fw6), null, this, null, null);
                return true;
            }
            tw4.e1.S(this, str);
            return true;
        }
        if (i16 != 0 || i17 != 0) {
            tw4.e1.S(this, str);
            return true;
        }
        com.tencent.mm.plugin.luckymoney.model.r5 r5Var = (com.tencent.mm.plugin.luckymoney.model.r5) n1Var;
        List list = this.L1;
        if (list != null) {
            while (true) {
                if (i18 >= ((LinkedList) list).size()) {
                    break;
                }
                com.tencent.mm.plugin.luckymoney.model.u4 u4Var = (com.tencent.mm.plugin.luckymoney.model.u4) ((LinkedList) list).get(i18);
                if (u4Var.f136930i.equalsIgnoreCase(r5Var.f136858h)) {
                    u4Var.f136929h = r5Var.f136859i;
                    this.L2.notifyDataSetChanged();
                    break;
                }
                i18++;
            }
        }
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(l3.class);
        hashSet.add(c4.class);
        hashSet.add(a4.class);
    }

    @Override // com.tencent.mm.sdk.platformtools.i7
    public void t0(String str, long j16, boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyDetailUI", "onScreenShot", null);
        int i16 = this.f137416x2;
        if (i16 == 0 || i16 == 1) {
            LinkedList linkedList = new LinkedList(this.M1);
            int i17 = this.f137416x2;
            if (i17 == 1) {
                ((pb0.p3) ((qb0.f0) bv4.n0.c(qb0.f0.class))).aa("client_lucky_money_detail_group_page", linkedList, 0);
            } else if (i17 == 0) {
                ((pb0.p3) ((qb0.f0) bv4.n0.c(qb0.f0.class))).aa("client_lucky_money_detail_normal_page", linkedList, 0);
            }
        }
    }
}
