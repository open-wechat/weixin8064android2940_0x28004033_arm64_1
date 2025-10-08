package com.tencent.mm.plugin.luckymoney.ui;

import android.app.Dialog;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.media.SoundPool;
import android.os.Bundle;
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
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import wq4.pb0;
import wq4.y45;

@tw4.a(35)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0017\u0018\u00002\u00020\u00012\u00020\u0002:\u0003\u0015\u0016\u0017B\u0007\u00a2\u0006\u0004\b\u0013\u0010\u0014R$\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR$\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000b\u0010\u0005\u001a\u0004\b\f\u0010\u0007\"\u0004\b\r\u0010\tR$\u0010\u0012\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000f\u0010\u0005\u001a\u0004\b\u0010\u0010\u0007\"\u0004\b\u0011\u0010\t\u00a8\u0006\u0018"}, d2 = {"Lcom/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewDetailUI;", "Lcom/tencent/mm/plugin/luckymoney/ui/LuckyMoneyBaseUI;", "Lcom/tencent/mm/sdk/platformtools/i7;", "Landroid/view/View;", "s", "Landroid/view/View;", "getMAmountArea", "()Landroid/view/View;", "setMAmountArea", "(Landroid/view/View;)V", "mAmountArea", "K", "getMHeaderView", "setMHeaderView", "mHeaderView", "s2", "getMToplinkArea", "setMToplinkArea", "mToplinkArea", "<init>", "()V", "com/tencent/mm/plugin/luckymoney/ui/d7", "com/tencent/mm/plugin/luckymoney/ui/e7", "com/tencent/mm/plugin/luckymoney/ui/i7", "plugin-wxpay_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public class LuckyMoneyNewDetailUI extends LuckyMoneyBaseUI implements com.tencent.mm.sdk.platformtools.i7 {

    /* renamed from: l3 */
    public static final /* synthetic */ int f137478l3 = 0;
    public View A;
    public ImageView A1;
    public Bitmap A2;
    public ViewGroup B;
    public EnvelopeAppBarLayout B1;
    public Bitmap B2;
    public View C;
    public Bitmap C2;
    public View D;
    public boolean D1;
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
    public boolean I2;

    /* renamed from: J */
    public ImageView f137479J;
    public String J1;

    /* renamed from: K, reason: from kotlin metadata */
    public View mHeaderView;
    public int K2;
    public SoundPool L;
    public WxRecyclerAdapter L2;
    public int[] M;
    public int M2;
    public int N;
    public String N2;
    public com.tencent.mm.plugin.luckymoney.model.z0 O2;
    public ViewGroup P;
    public String P2;
    public Dialog Q;
    public long Q1;
    public String Q2;
    public RelativeLayout R;
    public boolean R1;
    public String R2;
    public BaseEmojiView S;
    public boolean S1;
    public String S2;
    public TextView T;
    public IEmojiInfo T1;
    public String T2;
    public LinearLayout U;
    public String U1;
    public float U2;
    public LinearLayout V;
    public int V1;
    public float V2;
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
    public RedEnvReplyWithEmoticonClickStruct f137480a2;

    /* renamed from: a3 */
    public int f137481a3;

    /* renamed from: b2 */
    public RedEnvReplyWithEmoticonDataStruct f137482b2;

    /* renamed from: b3 */
    public y13.a f137483b3;

    /* renamed from: c2 */
    public int f137484c2;

    /* renamed from: c3 */
    public int f137485c3;

    /* renamed from: d2 */
    public boolean f137486d2;

    /* renamed from: d3 */
    public String f137487d3;

    /* renamed from: e2 */
    public String f137488e2;

    /* renamed from: e3 */
    public String f137489e3;

    /* renamed from: f2 */
    public int f137490f2;

    /* renamed from: g2 */
    public int f137492g2;

    /* renamed from: h */
    public boolean f137494h;

    /* renamed from: h2 */
    public com.tencent.mm.plugin.wallet_core.utils.n f137495h2;

    /* renamed from: i */
    public boolean f137497i;

    /* renamed from: i2 */
    public com.tencent.mm.plugin.wallet_core.utils.k0 f137498i2;

    /* renamed from: i3 */
    public int f137499i3;

    /* renamed from: j2 */
    public int f137500j2;

    /* renamed from: k2 */
    public int f137502k2;

    /* renamed from: l1 */
    public TextView f137504l1;

    /* renamed from: m */
    public boolean f137506m;

    /* renamed from: m2 */
    public boolean f137507m2;

    /* renamed from: n */
    public RecyclerView f137508n;

    /* renamed from: n2 */
    public boolean f137509n2;

    /* renamed from: o */
    public ImageView f137510o;

    /* renamed from: o2 */
    public boolean f137511o2;

    /* renamed from: p */
    public TextView f137512p;

    /* renamed from: p0 */
    public TextView f137513p0;

    /* renamed from: p1 */
    public LinearLayout f137514p1;

    /* renamed from: p2 */
    public ImageView f137515p2;

    /* renamed from: q */
    public TextView f137516q;

    /* renamed from: q1 */
    public TextView f137517q1;

    /* renamed from: q2 */
    public ImageView f137518q2;

    /* renamed from: r */
    public ImageView f137519r;

    /* renamed from: r1 */
    public BaseEmojiView f137520r1;

    /* renamed from: r2 */
    public View f137521r2;

    /* renamed from: s, reason: from kotlin metadata */
    public View mAmountArea;

    /* renamed from: s1 */
    public RelativeLayout f137523s1;

    /* renamed from: s2, reason: from kotlin metadata */
    public View mToplinkArea;

    /* renamed from: t */
    public TextView f137525t;

    /* renamed from: t1 */
    public ImageView f137526t1;

    /* renamed from: t2 */
    public TextView f137527t2;

    /* renamed from: u */
    public View f137528u;

    /* renamed from: u1 */
    public b f137529u1;

    /* renamed from: u2 */
    public CdnImageView f137530u2;

    /* renamed from: v */
    public TextView f137531v;

    /* renamed from: v1 */
    public View f137532v1;

    /* renamed from: v2 */
    public TextView f137533v2;

    /* renamed from: w */
    public CdnImageView f137534w;

    /* renamed from: w1 */
    public ImageView f137535w1;

    /* renamed from: w2 */
    public TextView f137536w2;

    /* renamed from: x */
    public View f137537x;

    /* renamed from: x0 */
    public LinearLayout f137538x0;

    /* renamed from: x1 */
    public View f137539x1;

    /* renamed from: x2 */
    public int f137540x2;

    /* renamed from: y */
    public TextView f137541y;

    /* renamed from: y0 */
    public ImageView f137542y0;

    /* renamed from: y1 */
    public ViewGroup f137543y1;

    /* renamed from: z */
    public View f137545z;

    /* renamed from: z1 */
    public TextView f137546z1;

    /* renamed from: z2 */
    public Bitmap f137547z2;
    public boolean C1 = true;
    public int K1 = -1;
    public final List L1 = new LinkedList();
    public final ArrayList M1 = new ArrayList();
    public final ArrayList N1 = new ArrayList();
    public final Map O1 = new HashMap();
    public String P1 = "";

    /* renamed from: l2 */
    public final Set f137505l2 = new HashSet();

    /* renamed from: y2 */
    public final androidx.recyclerview.widget.t2 f137544y2 = new l8(this);
    public final fy0.f H2 = new t7(this);
    public final com.tencent.mm.feature.emoji.api.q5 J2 = new k8(this);

    /* renamed from: f3 */
    public final View.OnClickListener f137491f3 = new o8(this);

    /* renamed from: g3 */
    public int f137493g3 = 3;

    /* renamed from: h3 */
    public final com.tencent.mm.modelbase.u0 f137496h3 = new o7(this);

    /* renamed from: j3 */
    public final int f137501j3 = 750;

    /* renamed from: k3 */
    public final int f137503k3 = 240;

    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a8\u0006\u0006"}, d2 = {"com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewDetailUI$initView$4", "Lc75/s;", "", "type", "Lc75/r;", "getItemConvert", "plugin-wxpay_release"}, k = 1, mv = {1, 9, 0})
    /* renamed from: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyNewDetailUI$initView$4 */
    public final class AnonymousClass4 implements c75.s {
        public AnonymousClass4() {
        }

        @Override // c75.s
        public c75.r getItemConvert(int type) {
            return type == 2 ? new i7(LuckyMoneyNewDetailUI.this) : new i7(LuckyMoneyNewDetailUI.this);
        }
    }

    public static final Bitmap M6(LuckyMoneyNewDetailUI luckyMoneyNewDetailUI, int i16) {
        Resources resources = luckyMoneyNewDetailUI.getResources();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(resources);
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewDetailUI", "createBitmap", "(I)Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource((Resources) arrayList.get(0), ((Integer) arrayList.get(1)).intValue());
        ie0.a.e(obj, bitmapDecodeResource, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewDetailUI", "createBitmap", "(I)Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapDecodeResource, 28, 28, false);
        kotlin.jvm.internal.o.f(bitmapCreateScaledBitmap, "createScaledBitmap(...)");
        return bitmapCreateScaledBitmap;
    }

    public static final ArrayList O6(LuckyMoneyNewDetailUI luckyMoneyNewDetailUI) {
        com.tencent.mm.plugin.luckymoney.model.z0 z0Var = luckyMoneyNewDetailUI.O2;
        if (z0Var == null) {
            return null;
        }
        com.tencent.mm.plugin.luckymoney.model.d6 d6VarA = com.tencent.mm.plugin.luckymoney.model.d6.a(z0Var.T);
        if ((d6VarA != null ? d6VarA.f136574c : null) == null || d6VarA.f136574c.size() <= 0) {
            return null;
        }
        return d6VarA.f136574c;
    }

    public static final void P6(LuckyMoneyNewDetailUI luckyMoneyNewDetailUI, y45 y45Var, Dialog dialog, String str) {
        luckyMoneyNewDetailUI.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewDetailUI", "[goWalletLqtSaveFetchUI]", null);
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
                    Object[] objArr = new Object[2];
                    String str2 = pb0Var.f407255d;
                    if (str2 == null) {
                        str2 = "";
                    }
                    objArr[0] = str2;
                    String str3 = pb0Var.f407257f;
                    objArr[1] = str3 != null ? str3 : "";
                    String str4 = String.format("%s||%s", Arrays.copyOf(objArr, 2));
                    kotlin.jvm.internal.o.f(str4, "format(...)");
                    arrayList.add(str4);
                }
            }
        }
        Intent intent = new Intent(luckyMoneyNewDetailUI, (Class<?>) WalletLqtSaveFetchUI.class);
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
        if (((mq4.p) bv4.n0.c(mq4.p.class)).startLqtSaveUseCase(luckyMoneyNewDetailUI.getContext(), intent, z7.f139089a)) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(luckyMoneyNewDetailUI, arrayList2.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewDetailUI", "goWalletLqtSaveFetchUI", "(Lcom/tencent/mm/protocal/protobuf/QryUsrFundDetailRes;Landroid/app/Dialog;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        luckyMoneyNewDetailUI.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(luckyMoneyNewDetailUI, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewDetailUI", "goWalletLqtSaveFetchUI", "(Lcom/tencent/mm/protocal/protobuf/QryUsrFundDetailRes;Landroid/app/Dialog;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public static final void Q6(LuckyMoneyNewDetailUI luckyMoneyNewDetailUI) {
        luckyMoneyNewDetailUI.f137484c2 = 2;
        RedEnvReplyWithEmoticonClickStruct redEnvReplyWithEmoticonClickStruct = new RedEnvReplyWithEmoticonClickStruct();
        luckyMoneyNewDetailUI.f137480a2 = redEnvReplyWithEmoticonClickStruct;
        redEnvReplyWithEmoticonClickStruct.f57013d = 3L;
        redEnvReplyWithEmoticonClickStruct.k();
        b bVar = luckyMoneyNewDetailUI.f137529u1;
        if (bVar != null) {
            bVar.show();
        }
        int i16 = ChatFooterPanel.f179466e;
        LuckyMoneyEmojiSwitch luckyMoneyEmojiSwitch = luckyMoneyNewDetailUI.Z1;
        if (com.tencent.mm.sdk.platformtools.x8.C0(luckyMoneyEmojiSwitch != null ? Integer.valueOf(luckyMoneyEmojiSwitch.f136492g) : null, 0)) {
            ChatFooterPanel chatFooterPanel = luckyMoneyNewDetailUI.W1;
            if (chatFooterPanel != null) {
                chatFooterPanel.setHBScene(3);
            }
        } else {
            ChatFooterPanel chatFooterPanel2 = luckyMoneyNewDetailUI.W1;
            if (chatFooterPanel2 != null) {
                chatFooterPanel2.setHBScene(6);
            }
        }
        h23.j.c("", luckyMoneyNewDetailUI.Y1, luckyMoneyNewDetailUI.W1, 106, new g9(luckyMoneyNewDetailUI));
        ChatFooterPanel chatFooterPanel3 = luckyMoneyNewDetailUI.W1;
        if (chatFooterPanel3 != null) {
            chatFooterPanel3.setOnTextOperationListener(new h9(luckyMoneyNewDetailUI));
        }
    }

    public static /* synthetic */ void S6(LuckyMoneyNewDetailUI luckyMoneyNewDetailUI, int i16, String str, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: exchangeThxEmojiState");
        }
        if ((i17 & 2) != 0) {
            str = "";
        }
        luckyMoneyNewDetailUI.R6(i16, str);
    }

    public static /* synthetic */ void d7(LuckyMoneyNewDetailUI luckyMoneyNewDetailUI, String str, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendEmoji");
        }
        if ((i16 & 1) != 0) {
            str = "";
        }
        luckyMoneyNewDetailUI.c7(str);
    }

    public final void R6(int i16, String str) {
        LinearLayout linearLayout;
        if (i16 == 0) {
            LinearLayout linearLayout2 = this.V;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(8);
            }
        } else if (i16 == 1) {
            LinearLayout linearLayout3 = this.V;
            if (linearLayout3 != null) {
                linearLayout3.setVisibility(0);
            }
            LinearLayout linearLayout4 = this.W;
            if (linearLayout4 != null) {
                linearLayout4.setVisibility(0);
            }
            LinearLayout linearLayout5 = this.X;
            if (linearLayout5 != null) {
                linearLayout5.setVisibility(8);
            }
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_WALLET_HONGBAO_LAST_THX_SEND_EMOJI_MD5_STRING, "");
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_WALLET_HONGBAO_LAST_THX_SEND_EMOJI_NORMAL_STRING, "");
        } else if (i16 == 2) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewDetailUI", "exchangeThxEmojiState emojiType :%s", Integer.valueOf(this.f137500j2));
            int i17 = this.f137500j2;
            if (i17 == 1) {
                ((com.tencent.mm.feature.emoji.z1) ((com.tencent.mm.feature.emoji.api.j6) bv4.n0.c(com.tencent.mm.feature.emoji.api.j6.class))).getClass();
                String strN = ru1.m.n(str);
                if (strN == null) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewDetailUI", "exchangeThxEmojiState() emojiKey == null", null);
                    return;
                }
                ((com.tencent.mm.feature.emoji.z1) ((com.tencent.mm.feature.emoji.api.j6) bv4.n0.c(com.tencent.mm.feature.emoji.api.j6.class))).getClass();
                Drawable drawableC = com.tencent.mm.smiley.d1.b().c(strN);
                BaseEmojiView baseEmojiView = this.f137520r1;
                if (baseEmojiView != null) {
                    baseEmojiView.setImageDrawable(drawableC);
                }
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_WALLET_HONGBAO_LAST_THX_SEND_EMOJI_NORMAL_STRING, str);
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_WALLET_HONGBAO_LAST_THX_SEND_EMOJI_MD5_STRING, "");
                LinearLayout linearLayout6 = this.V;
                if (linearLayout6 != null) {
                    linearLayout6.setVisibility(0);
                }
                LinearLayout linearLayout7 = this.W;
                if (linearLayout7 != null) {
                    linearLayout7.setVisibility(8);
                }
                LinearLayout linearLayout8 = this.X;
                if (linearLayout8 != null) {
                    linearLayout8.setVisibility(0);
                }
            } else if (i17 != 2) {
                T6(str);
            } else {
                T6(str);
            }
        }
        if (!nt0.b2.J(this.F1) || (linearLayout = this.V) == null) {
            return;
        }
        linearLayout.setVisibility(8);
    }

    public final void T6(String str) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return;
        }
        IEmojiInfo iEmojiInfoAa = ((com.tencent.mm.feature.emoji.r1) ((com.tencent.mm.feature.emoji.api.g6) bv4.n0.c(com.tencent.mm.feature.emoji.api.g6.class))).aa(str);
        if (iEmojiInfoAa == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewDetailUI", "exchangeThxEmojiState() temp == null", null);
            return;
        }
        this.X1 = iEmojiInfoAa;
        com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
        com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_WALLET_HONGBAO_LAST_THX_SEND_EMOJI_MD5_STRING;
        IEmojiInfo iEmojiInfo = this.X1;
        r2VarD.x(y2Var, iEmojiInfo != null ? iEmojiInfo.getMd5() : null);
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_WALLET_HONGBAO_LAST_THX_SEND_EMOJI_NORMAL_STRING, "");
        BaseEmojiView baseEmojiView = this.f137520r1;
        if (baseEmojiView != null) {
            baseEmojiView.setEmojiInfo(this.X1);
        }
        LinearLayout linearLayout = this.V;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        LinearLayout linearLayout2 = this.W;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(8);
        }
        LinearLayout linearLayout3 = this.X;
        if (linearLayout3 == null) {
            return;
        }
        linearLayout3.setVisibility(0);
    }

    public final void U6() throws Resources.NotFoundException {
        h23.j.a(this, this.W1);
        b bVar = this.f137529u1;
        if (bVar != null) {
            bVar.dismiss();
        }
    }

    public final boolean V6() {
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.U1)) {
            return false;
        }
        LuckyMoneyEmojiSwitch luckyMoneyEmojiSwitch = this.Z1;
        if (!com.tencent.mm.sdk.platformtools.x8.C0(luckyMoneyEmojiSwitch != null ? Integer.valueOf(luckyMoneyEmojiSwitch.f136489d) : null, 1)) {
            LuckyMoneyEmojiSwitch luckyMoneyEmojiSwitch2 = this.Z1;
            if (!com.tencent.mm.sdk.platformtools.x8.C0(luckyMoneyEmojiSwitch2 != null ? Integer.valueOf(luckyMoneyEmojiSwitch2.f136490e) : null, 1)) {
                return false;
            }
        }
        return true;
    }

    public final boolean W6(com.tencent.mm.plugin.luckymoney.model.z0 z0Var) {
        return z0Var.A == 2 && this.E1 != 3;
    }

    public final int X6() {
        Object objM = rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_WALLET_HONGBAO_LAST_THX_SEND_EMOJI_MD5_STRING, "");
        String str = objM instanceof String ? (String) objM : null;
        if (str == null) {
            str = "";
        }
        Object objM2 = rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_WALLET_HONGBAO_LAST_THX_SEND_EMOJI_NORMAL_STRING, "");
        String str2 = objM2 instanceof String ? (String) objM2 : null;
        return (com.tencent.mm.sdk.platformtools.x8.K0(str) && !com.tencent.mm.sdk.platformtools.x8.K0(str2 != null ? str2 : "")) ? 1 : 2;
    }

    public final void Y6() {
        Object objM = rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_WALLET_HONGBAO_LAST_THX_SEND_EMOJI_MD5_STRING, "");
        String str = objM instanceof String ? (String) objM : null;
        String str2 = str != null ? str : "";
        S6(this, 1, null, 2, null);
        if (com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            return;
        }
        R6(2, str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean Z6(int r7) {
        /*
            r6 = this;
            int r0 = r6.f137492g2
            boolean r0 = com.tencent.mm.plugin.luckymoney.model.z4.t(r0)
            java.lang.String r1 = "MicroMsg.LuckyMoneyNewDetailUI"
            r2 = 1
            r3 = 0
            r4 = 0
            if (r0 == 0) goto L13
            java.lang.String r0 = "[doCheckNormalLuckymoney] is rtx luckymoney"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r4)
            goto L27
        L13:
            int r0 = r6.f137485c3
            r5 = 3
            if (r0 != r5) goto L1e
            java.lang.String r0 = "[doCheckNormalLuckymoney] is live luckymoney"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r4)
            goto L27
        L1e:
            int r0 = r6.f137490f2
            if (r0 != r2) goto L29
            java.lang.String r0 = "[doCheckNormalLuckymoney] is hk luckymoney"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r4)
        L27:
            r0 = r3
            goto L2f
        L29:
            java.lang.String r0 = "[doCheckNormalLuckymoney] is normal luckymoney"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r4)
            r0 = r2
        L2f:
            androidx.appcompat.app.AppCompatActivity r4 = r6.getContext()
            java.lang.String r5 = "getContext(...)"
            kotlin.jvm.internal.o.f(r4, r5)
            d05.z r5 = d05.z.f207384a
            d05.v r4 = r5.a(r4)
            java.lang.Class<com.tencent.mm.plugin.luckymoney.ui.x9> r5 = com.tencent.mm.plugin.luckymoney.ui.x9.class
            androidx.lifecycle.c1 r4 = r4.a(r5)
            com.tencent.mm.plugin.luckymoney.ui.x9 r4 = (com.tencent.mm.plugin.luckymoney.ui.x9) r4
            boolean r4 = r4.f139014g
            android.widget.LinearLayout r5 = r6.V
            if (r5 == 0) goto L54
            int r5 = r5.getVisibility()
            if (r5 != 0) goto L54
            r5 = r2
            goto L55
        L54:
            r5 = r3
        L55:
            if (r5 == 0) goto L6c
            java.lang.String r5 = r6.F1
            boolean r5 = com.tencent.mm.sdk.platformtools.x8.K0(r5)
            if (r5 != 0) goto L6c
            java.lang.String r5 = r6.F1
            boolean r5 = com.tencent.mm.storage.d3.A4(r5)
            if (r5 == 0) goto L6c
            if (r0 == 0) goto L6c
            if (r4 == 0) goto L6c
            goto L6d
        L6c:
            r2 = r3
        L6d:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r4)
            java.lang.String r4 = r6.F1
            int r5 = r6.f137492g2
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            java.lang.Object[] r7 = new java.lang.Object[]{r0, r3, r4, r5, r7}
            java.lang.String r0 = "[needShowNewYeraStyle] final ret: %s , inTimeRange\uff1a%s, talkerName\uff1a%s, mSceneID: %s , hbType :%s"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r7)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyNewDetailUI.Z6(int):boolean");
    }

    public final void a7() {
        View view = this.W2;
        if (view != null && view.getVisibility() == 0) {
            ListScrollPAGView listScrollPAGView = this.X2;
            if (listScrollPAGView != null) {
                listScrollPAGView.n();
            }
            ListScrollPAGView listScrollPAGView2 = this.X2;
            if (listScrollPAGView2 != null) {
                listScrollPAGView2.i(this.Y2);
            }
            View view2 = this.W2;
            if (view2 != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewDetailUI", "releasePagResource", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewDetailUI", "releasePagResource", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            this.X2 = null;
        }
        this.Y2 = null;
        com.tencent.mm.wallet_core.model.z1.f200684a.a(this.Z2);
        this.Z2 = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:669:0x03e0  */
    /* JADX WARN: Removed duplicated region for block: B:671:0x03e3  */
    /* JADX WARN: Removed duplicated region for block: B:675:0x03f5  */
    /* JADX WARN: Removed duplicated region for block: B:794:0x05cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b7(com.tencent.mm.plugin.luckymoney.model.z0 r39) {
        /*
            Method dump skipped, instructions count: 2601
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyNewDetailUI.b7(com.tencent.mm.plugin.luckymoney.model.z0):void");
    }

    public final void c7(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewDetailUI", "sendEmoji emojiType :%s", Integer.valueOf(this.f137500j2));
        int i16 = this.f137500j2;
        if (i16 == 1) {
            ((xp4.j1) ((qo4.o1) bv4.n0.c(qo4.o1.class))).ga(this, this.F1, str, getString(R.string.gnp), new b9(this, str));
        } else if (i16 != 2) {
            e7();
        } else {
            e7();
        }
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        return super.dispatchKeyEvent(event);
    }

    public final void e7() {
        qo4.o1 o1Var = (qo4.o1) bv4.n0.c(qo4.o1.class);
        String str = this.F1;
        IEmojiInfo iEmojiInfo = this.X1;
        String md52 = iEmojiInfo != null ? ((EmojiInfo) iEmojiInfo).getMd5() : null;
        String string = getString(R.string.gnp);
        d9 d9Var = new d9(this);
        ((xp4.j1) o1Var).getClass();
        xp4.h1 h1Var = new xp4.h1(this);
        h1Var.l(str);
        h1Var.e(md52);
        h1Var.g(Boolean.TRUE);
        h1Var.f425981d = string;
        h1Var.a(d9Var);
        h1Var.k();
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity
    public boolean enableActivityAnimation() {
        return false;
    }

    public final void f7(boolean z16) {
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        LinearLayout linearLayout3;
        LinearLayout linearLayout4;
        LinearLayout linearLayout5;
        if (z16) {
            ImageView imageView = this.f137518q2;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            if (this.f137507m2 && (linearLayout5 = this.Y) != null) {
                linearLayout5.setVisibility(0);
            }
            if (this.f137511o2 && (linearLayout4 = this.f137514p1) != null) {
                linearLayout4.setVisibility(0);
            }
            if (!this.f137509n2 || (linearLayout3 = this.f137538x0) == null) {
                return;
            }
            linearLayout3.setVisibility(8);
            return;
        }
        ImageView imageView2 = this.f137518q2;
        if (imageView2 != null) {
            imageView2.setVisibility(8);
        }
        if (this.f137507m2 && (linearLayout2 = this.Y) != null) {
            linearLayout2.setVisibility(8);
        }
        if (this.f137511o2 && (linearLayout = this.f137514p1) != null) {
            linearLayout.setVisibility(8);
        }
        if (this.f137509n2) {
            if (!this.f137506m) {
                i13.h.a(41, this.P2);
                this.f137506m = true;
            }
            LinearLayout linearLayout6 = this.f137538x0;
            if (linearLayout6 == null) {
                return;
            }
            linearLayout6.setVisibility(0);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        if (getIntent().hasExtra("key_realname_guide_helper")) {
            RealnameGuideHelper realnameGuideHelper = (RealnameGuideHelper) getIntent().getParcelableExtra("key_realname_guide_helper");
            Bundle bundle = new Bundle();
            bundle.putString("realname_verify_process_jump_activity", ".ui.LuckyMoneyNewDetailUI");
            bundle.putString("realname_verify_process_jump_plugin", "luckymoney");
            boolean zA = realnameGuideHelper != null ? realnameGuideHelper.a(this, bundle, new s7(this), null) : false;
            getIntent().removeExtra("key_realname_guide_helper");
            if (!zA) {
                super.finish();
            }
        } else {
            super.finish();
        }
        overridePendingTransition(R.anim.e4, R.anim.ed);
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x0089, code lost:
    
        if ((r1 != null && r1.N1()) != false) goto L102;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void g7(boolean r9) {
        /*
            Method dump skipped, instructions count: 261
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyNewDetailUI.g7(boolean):void");
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bu9;
    }

    /* JADX WARN: Removed duplicated region for block: B:599:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:783:0x04d1  */
    /* JADX WARN: Removed duplicated region for block: B:819:0x05a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void h7(com.tencent.mm.plugin.luckymoney.model.z0 r32) {
        /*
            Method dump skipped, instructions count: 2462
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyNewDetailUI.h7(com.tencent.mm.plugin.luckymoney.model.z0):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:490:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:782:0x0741  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void i7(wq4.la5 r27) {
        /*
            Method dump skipped, instructions count: 2036
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyNewDetailUI.i7(wq4.la5):void");
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        View view;
        View view2;
        View view3;
        View viewFindViewById;
        b bVar;
        this.f137498i2 = new com.tencent.mm.plugin.wallet_core.utils.k0(this);
        setMMTitle("");
        K6();
        View viewFindViewById2 = findViewById(R.id.nnk);
        this.f137518q2 = viewFindViewById2 instanceof ImageView ? (ImageView) viewFindViewById2 : null;
        View viewFindViewById3 = findViewById(R.id.nnc);
        ImageView imageView = viewFindViewById3 instanceof ImageView ? (ImageView) viewFindViewById3 : null;
        this.f137515p2 = imageView;
        if (imageView != null) {
            imageView.post(new c8(this));
        }
        ImageView imageView2 = this.f137515p2;
        if (imageView2 != null) {
            imageView2.setOnClickListener(new e8(this));
        }
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.izx);
        this.f137508n = recyclerView;
        boolean z16 = false;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        }
        this.mHeaderView = LayoutInflater.from(this).inflate(R.layout.bu8, (ViewGroup) this.f137508n, false);
        this.f137537x = LayoutInflater.from(this).inflate(R.layout.bu6, (ViewGroup) this.f137508n, false);
        f8 f8Var = new f8(new c75.s() { // from class: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyNewDetailUI.initView.4
            public AnonymousClass4() {
            }

            @Override // c75.s
            public c75.r getItemConvert(int type) {
                return type == 2 ? new i7(LuckyMoneyNewDetailUI.this) : new i7(LuckyMoneyNewDetailUI.this);
            }
        }, this.N1);
        this.L2 = f8Var;
        View view4 = this.mHeaderView;
        if (view4 != null) {
            f8Var.P(view4, 1, false);
        }
        RecyclerView recyclerView2 = this.f137508n;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(this.L2);
        }
        RecyclerView recyclerView3 = this.f137508n;
        if (recyclerView3 != null) {
            recyclerView3.f(this.f137544y2);
        }
        View view5 = this.mHeaderView;
        View viewFindViewById4 = view5 != null ? view5.findViewById(R.id.j01) : null;
        this.f137510o = viewFindViewById4 instanceof ImageView ? (ImageView) viewFindViewById4 : null;
        View view6 = this.mHeaderView;
        View viewFindViewById5 = view6 != null ? view6.findViewById(R.id.j0j) : null;
        this.f137512p = viewFindViewById5 instanceof TextView ? (TextView) viewFindViewById5 : null;
        View view7 = this.mHeaderView;
        this.f137539x1 = view7 != null ? view7.findViewById(R.id.j0g) : null;
        View view8 = this.mHeaderView;
        View viewFindViewById6 = view8 != null ? view8.findViewById(R.id.izf) : null;
        this.f137519r = viewFindViewById6 instanceof ImageView ? (ImageView) viewFindViewById6 : null;
        View view9 = this.mHeaderView;
        View viewFindViewById7 = view9 != null ? view9.findViewById(R.id.j0m) : null;
        this.f137516q = viewFindViewById7 instanceof TextView ? (TextView) viewFindViewById7 : null;
        View view10 = this.mHeaderView;
        this.R = view10 != null ? (RelativeLayout) view10.findViewById(R.id.j0r) : null;
        View view11 = this.mHeaderView;
        View viewFindViewById8 = view11 != null ? view11.findViewById(R.id.j0n) : null;
        this.S = viewFindViewById8 instanceof BaseEmojiView ? (BaseEmojiView) viewFindViewById8 : null;
        View view12 = this.mHeaderView;
        this.T = view12 != null ? (TextView) view12.findViewById(R.id.j6t) : null;
        View view13 = this.mHeaderView;
        this.U = view13 != null ? (LinearLayout) view13.findViewById(R.id.j2g) : null;
        View view14 = this.mHeaderView;
        if (view14 != null) {
        }
        View view15 = this.mHeaderView;
        View viewFindViewById9 = view15 != null ? view15.findViewById(R.id.iyx) : null;
        if (!(viewFindViewById9 instanceof View)) {
            viewFindViewById9 = null;
        }
        this.mAmountArea = viewFindViewById9;
        View view16 = this.mHeaderView;
        View viewFindViewById10 = view16 != null ? view16.findViewById(R.id.iyw) : null;
        this.f137525t = viewFindViewById10 instanceof TextView ? (TextView) viewFindViewById10 : null;
        View view17 = this.mHeaderView;
        View viewFindViewById11 = view17 != null ? view17.findViewById(R.id.j26) : null;
        this.f137543y1 = viewFindViewById11 instanceof ViewGroup ? (ViewGroup) viewFindViewById11 : null;
        View view18 = this.mHeaderView;
        View viewFindViewById12 = view18 != null ? view18.findViewById(R.id.j27) : null;
        this.f137546z1 = viewFindViewById12 instanceof TextView ? (TextView) viewFindViewById12 : null;
        View view19 = this.mHeaderView;
        View viewFindViewById13 = view19 != null ? view19.findViewById(R.id.j25) : null;
        this.A1 = viewFindViewById13 instanceof ImageView ? (ImageView) viewFindViewById13 : null;
        View view20 = this.mHeaderView;
        View viewFindViewById14 = view20 != null ? view20.findViewById(R.id.izi) : null;
        if (!(viewFindViewById14 instanceof View)) {
            viewFindViewById14 = null;
        }
        this.f137528u = viewFindViewById14;
        View view21 = this.mHeaderView;
        View viewFindViewById15 = view21 != null ? view21.findViewById(R.id.j0e) : null;
        this.f137531v = viewFindViewById15 instanceof TextView ? (TextView) viewFindViewById15 : null;
        View view22 = this.mHeaderView;
        View viewFindViewById16 = view22 != null ? view22.findViewById(R.id.izh) : null;
        this.f137534w = viewFindViewById16 instanceof CdnImageView ? (CdnImageView) viewFindViewById16 : null;
        View view23 = this.mHeaderView;
        View viewFindViewById17 = view23 != null ? view23.findViewById(R.id.iz3) : null;
        this.f137541y = viewFindViewById17 instanceof TextView ? (TextView) viewFindViewById17 : null;
        View view24 = this.mHeaderView;
        View viewFindViewById18 = view24 != null ? view24.findViewById(R.id.izs) : null;
        if (!(viewFindViewById18 instanceof View)) {
            viewFindViewById18 = null;
        }
        this.f137545z = viewFindViewById18;
        View view25 = this.mHeaderView;
        View viewFindViewById19 = view25 != null ? view25.findViewById(R.id.iz1) : null;
        if (!(viewFindViewById19 instanceof View)) {
            viewFindViewById19 = null;
        }
        this.A = viewFindViewById19;
        View view26 = this.mHeaderView;
        View viewFindViewById20 = view26 != null ? view26.findViewById(R.id.iz0) : null;
        if (viewFindViewById20 instanceof ImageView) {
        }
        View view27 = this.mHeaderView;
        this.V = view27 != null ? (LinearLayout) view27.findViewById(R.id.j72) : null;
        View view28 = this.mHeaderView;
        this.W = view28 != null ? (LinearLayout) view28.findViewById(R.id.j76) : null;
        View view29 = this.mHeaderView;
        TextView textView = view29 != null ? (TextView) view29.findViewById(R.id.j77) : null;
        com.tencent.mm.ui.oj.p0(textView != null ? textView.getPaint() : null);
        View view30 = this.mHeaderView;
        this.X = view30 != null ? (LinearLayout) view30.findViewById(R.id.j79) : null;
        View view31 = this.mHeaderView;
        this.f137520r1 = view31 != null ? (BaseEmojiView) view31.findViewById(R.id.j73) : null;
        View view32 = this.mHeaderView;
        this.f137523s1 = view32 != null ? (RelativeLayout) view32.findViewById(R.id.j78) : null;
        View view33 = this.mHeaderView;
        this.f137526t1 = view33 != null ? (ImageView) view33.findViewById(R.id.j74) : null;
        View view34 = this.mHeaderView;
        this.B = view34 != null ? (ViewGroup) view34.findViewById(R.id.iz5) : null;
        View view35 = this.mHeaderView;
        this.C = view35 != null ? view35.findViewById(R.id.iz4) : null;
        View view36 = this.mHeaderView;
        this.D = view36 != null ? view36.findViewById(R.id.iz6) : null;
        View view37 = this.mHeaderView;
        this.E = view37 != null ? view37.findViewById(R.id.iz7) : null;
        View view38 = this.mHeaderView;
        View viewFindViewById21 = view38 != null ? view38.findViewById(R.id.iz1) : null;
        this.I = viewFindViewById21 instanceof RelativeLayout ? (RelativeLayout) viewFindViewById21 : null;
        View view39 = this.mHeaderView;
        View viewFindViewById22 = view39 != null ? view39.findViewById(R.id.iz0) : null;
        this.f137479J = viewFindViewById22 instanceof ImageView ? (ImageView) viewFindViewById22 : null;
        View view40 = this.mHeaderView;
        this.f137535w1 = view40 != null ? (ImageView) view40.findViewById(R.id.j7b) : null;
        this.P = (ViewGroup) findViewById(R.id.j1l);
        View view41 = this.mHeaderView;
        this.f137521r2 = view41 != null ? view41.findViewById(R.id.j00) : null;
        View view42 = this.mHeaderView;
        this.mToplinkArea = view42 != null ? view42.findViewById(R.id.j0i) : null;
        View view43 = this.mHeaderView;
        this.f137527t2 = view43 != null ? (TextView) view43.findViewById(R.id.izj) : null;
        View view44 = this.mHeaderView;
        this.f137530u2 = view44 != null ? (CdnImageView) view44.findViewById(R.id.izu) : null;
        View view45 = this.mHeaderView;
        this.f137533v2 = view45 != null ? (TextView) view45.findViewById(R.id.izv) : null;
        View view46 = this.mHeaderView;
        this.f137536w2 = view46 != null ? (TextView) view46.findViewById(R.id.tfa) : null;
        this.W2 = findViewById(R.id.quq);
        this.X2 = (ListScrollPAGView) findViewById(R.id.qut);
        TextView textView2 = this.T;
        if (textView2 != null) {
            textView2.setOnClickListener(new g8(this));
        }
        this.f137529u1 = new b(this);
        View viewInflate = getLayoutInflater().inflate(R.layout.buc, (ViewGroup) null);
        this.f137532v1 = viewInflate;
        if (viewInflate != null && (bVar = this.f137529u1) != null) {
            bVar.setContentView(viewInflate, new ViewGroup.LayoutParams(-1, -1));
        }
        View view47 = this.f137532v1;
        if (view47 != null && (viewFindViewById = view47.findViewById(R.id.j0q)) != null) {
            viewFindViewById.setOnClickListener(new h8(this));
        }
        b bVar2 = this.f137529u1;
        if (bVar2 != null) {
            bVar2.f138091f = new i8(this);
        }
        View view48 = this.f137532v1;
        View viewFindViewById23 = view48 != null ? view48.findViewById(R.id.j0s) : null;
        this.Y1 = viewFindViewById23 instanceof ViewGroup ? (ViewGroup) viewFindViewById23 : null;
        if (com.tencent.mm.pluginsdk.ui.chat.t5.a() == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyNewDetailUI", "can't show correctly", null);
            finish();
            return;
        }
        ChatFooterPanel chatFooterPanelAa = ((gz.b0) com.tencent.mm.pluginsdk.ui.chat.t5.a()).aa(getContext());
        this.W1 = chatFooterPanelAa;
        chatFooterPanelAa.setTalkerName(this.F1);
        h23.j.b(this.W1);
        ChatFooterPanel chatFooterPanel = this.W1;
        if (chatFooterPanel != null) {
            chatFooterPanel.setShowSmiley(true);
        }
        ChatFooterPanel chatFooterPanel2 = this.W1;
        if (chatFooterPanel2 != null) {
            int i16 = ChatFooterPanel.f179466e;
            chatFooterPanel2.setSearchSource(7);
        }
        CdnImageView cdnImageView = this.f137534w;
        if (cdnImageView != null) {
            cdnImageView.setUseSdcardCache(true);
        }
        BaseEmojiView baseEmojiView = this.S;
        if (baseEmojiView != null) {
            baseEmojiView.setOnClickListener(new b8(this));
        }
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        x9 x9Var = (x9) zVar.a(context).a(x9.class);
        AppCompatActivity activity = x9Var.getActivity();
        LuckyMoneyNewDetailUI luckyMoneyNewDetailUI = activity instanceof LuckyMoneyNewDetailUI ? (LuckyMoneyNewDetailUI) activity : null;
        WeButton weButton = (luckyMoneyNewDetailUI == null || (view3 = luckyMoneyNewDetailUI.mHeaderView) == null) ? null : (WeButton) view3.findViewById(R.id.r7x);
        if (!(weButton instanceof WeButton)) {
            weButton = null;
        }
        x9Var.f139011d = weButton;
        AppCompatActivity activity2 = x9Var.getActivity();
        LuckyMoneyNewDetailUI luckyMoneyNewDetailUI2 = activity2 instanceof LuckyMoneyNewDetailUI ? (LuckyMoneyNewDetailUI) activity2 : null;
        x9Var.f139012e = (luckyMoneyNewDetailUI2 == null || (view2 = luckyMoneyNewDetailUI2.mHeaderView) == null) ? null : view2.findViewById(R.id.r7z);
        AppCompatActivity activity3 = x9Var.getActivity();
        LuckyMoneyNewDetailUI luckyMoneyNewDetailUI3 = activity3 instanceof LuckyMoneyNewDetailUI ? (LuckyMoneyNewDetailUI) activity3 : null;
        x9Var.f139013f = (luckyMoneyNewDetailUI3 == null || (view = luckyMoneyNewDetailUI3.mHeaderView) == null) ? null : (TextView) view.findViewById(R.id.r7y);
        String strFa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.c0.clicfg_lucky_money_new_year_style_time_limit_switch, "", true);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewDetailUI.LuckyMoneyNewDetailUINewYearUIC", "[isInActivityServerTime] timeServer \uff1a" + strFa + ' ', null);
        if (strFa == null || strFa.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyNewDetailUI.LuckyMoneyNewDetailUINewYearUIC", "[isInActivityServerTime] timeServer is null, return false ", strFa);
        } else {
            List listB0 = wk5.n0.b0(strFa, new String[]{"-"}, false, 0, 6, null);
            if ((!listB0.isEmpty()) && listB0.size() == 2) {
                long j16 = 1000;
                long jE1 = com.tencent.mm.sdk.platformtools.x8.E1((String) listB0.get(0)) * j16;
                long jE12 = com.tencent.mm.sdk.platformtools.x8.E1((String) listB0.get(1)) * j16;
                long jC = nt0.kc.c();
                if (jC > jE1 && jC < jE12) {
                    z16 = true;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewDetailUI.LuckyMoneyNewDetailUINewYearUIC", "[isInActivityServerTime] finalRet\uff1a" + z16 + " , activityStartTime: " + jE1 + " , activityEndTime: " + jE12 + " , nowTime: " + jC, null);
            }
        }
        x9Var.f139014g = z16;
        AppCompatActivity context2 = getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        ((v9) zVar.a(context2).a(v9.class)).getClass();
        EnvelopeAppBarLayout envelopeAppBarLayout = (EnvelopeAppBarLayout) findViewById(R.id.j18);
        this.B1 = envelopeAppBarLayout;
        if (envelopeAppBarLayout != null) {
            envelopeAppBarLayout.setNewActivityLifeCycle(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x006a  */
    @Override // com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onActivityResult(int r8, int r9, android.content.Intent r10) throws android.content.res.Resources.NotFoundException {
        /*
            r7 = this;
            r0 = -1
            java.lang.String r1 = "MicroMsg.LuckyMoneyNewDetailUI"
            r2 = 1
            r3 = 0
            if (r8 == r2) goto L41
            r4 = 2
            if (r8 == r4) goto L3b
            r5 = 1111(0x457, float:1.557E-42)
            if (r8 == r5) goto L10
            goto L94
        L10:
            if (r9 != r0) goto L35
            if (r10 == 0) goto L1b
            java.lang.String r0 = "gif_md5"
            java.lang.String r0 = r10.getStringExtra(r0)
            goto L1d
        L1b:
            java.lang.String r0 = ""
        L1d:
            boolean r5 = com.tencent.mm.sdk.platformtools.x8.K0(r0)
            if (r5 != 0) goto L2f
            r7.f137500j2 = r4
            r7.R6(r4, r0)
            d7(r7, r3, r2, r3)
            r7.U6()
            goto L94
        L2f:
            java.lang.String r0 = "md5 == null go emoji capture failed!"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r3)
            goto L94
        L35:
            java.lang.String r0 = "go emoji capture failed!"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r3)
            goto L94
        L3b:
            r0 = 8
            i13.i.a(r0)
            goto L94
        L41:
            if (r9 != r0) goto L94
            if (r10 == 0) goto L94
            java.lang.String r0 = "Select_Conv_User"
            java.lang.String r0 = r10.getStringExtra(r0)
            boolean r4 = com.tencent.mm.sdk.platformtools.x8.K0(r0)
            if (r4 != 0) goto L94
            java.lang.String r4 = r7.J1
            if (r4 == 0) goto L6a
            r5 = 0
            if (r4 == 0) goto L62
            java.lang.String r6 = "wxpay://c2cbizmessagehandler/hongbao/festivalhongbao"
            boolean r4 = wk5.i0.w(r4, r6, r5)
            if (r4 != r2) goto L62
            r5 = r2
        L62:
            if (r5 == 0) goto L6a
            java.lang.String r0 = "Not expected branch since 2015 fesitval"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r3)
            goto L94
        L6a:
            if (r0 == 0) goto L87
            java.lang.String r1 = ","
            java.util.regex.Pattern r1 = java.util.regex.Pattern.compile(r1)
            java.lang.String r3 = "compile(...)"
            kotlin.jvm.internal.o.f(r1, r3)
            java.util.regex.Matcher r0 = r1.matcher(r0)
            java.lang.String r1 = "|"
            java.lang.String r3 = r0.replaceAll(r1)
            java.lang.String r0 = "replaceAll(...)"
            kotlin.jvm.internal.o.f(r3, r0)
        L87:
            com.tencent.mm.plugin.luckymoney.model.a6 r0 = new com.tencent.mm.plugin.luckymoney.model.a6
            java.lang.String r1 = r7.H1
            java.lang.String r4 = "v1.0"
            r0.<init>(r3, r1, r2, r4)
            r7.doSceneProgress(r0)
        L94:
            super.onActivityResult(r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyNewDetailUI.onActivityResult(int, int, android.content.Intent):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:436:0x056a  */
    /* JADX WARN: Removed duplicated region for block: B:441:0x0582  */
    @Override // com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r22) {
        /*
            Method dump skipped, instructions count: 1449
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyNewDetailUI.onCreate(android.os.Bundle):void");
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity, android.view.Window.Callback
    public boolean onCreatePanelMenu(int i16, Menu menu) {
        kotlin.jvm.internal.o.g(menu, "menu");
        boolean zOnCreatePanelMenu = super.onCreatePanelMenu(i16, menu);
        View viewFindViewById = findViewById(R.id.fu);
        TextView textView = viewFindViewById instanceof TextView ? (TextView) viewFindViewById : null;
        if (textView != null) {
            textView.setTextColor(getResources().getColor(R.color.x3));
        }
        return zOnCreatePanelMenu;
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        int i16 = this.f137499i3;
        if (i16 == 1 || i16 == 2) {
            RedEnvSendWithEmoticonClickStruct redEnvSendWithEmoticonClickStruct = new RedEnvSendWithEmoticonClickStruct();
            redEnvSendWithEmoticonClickStruct.f57017d = 12L;
            redEnvSendWithEmoticonClickStruct.k();
        }
        SoundPool soundPool = this.L;
        if (soundPool != null) {
            soundPool.release();
            int[] iArr = this.M;
            if (iArr == null) {
                kotlin.jvm.internal.o.o("soundId");
                throw null;
            }
            int length = iArr.length;
            for (int i17 = 0; i17 < length; i17++) {
                SoundPool soundPool2 = this.L;
                if (soundPool2 != null) {
                    int[] iArr2 = this.M;
                    if (iArr2 == null) {
                        kotlin.jvm.internal.o.o("soundId");
                        throw null;
                    }
                    soundPool2.unload(iArr2[i17]);
                }
            }
        }
        if (this.W1 != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewDetailUI", "[onDestroy] commentfooter release", null);
            ChatFooterPanel chatFooterPanel = this.W1;
            if (chatFooterPanel != null) {
                chatFooterPanel.h();
            }
            ChatFooterPanel chatFooterPanel2 = this.W1;
            if (chatFooterPanel2 != null) {
                chatFooterPanel2.a();
            }
        }
        ((com.tencent.mm.feature.emoji.b0) ((com.tencent.mm.feature.emoji.api.s5) bv4.n0.c(com.tencent.mm.feature.emoji.api.s5.class))).Ia(null);
        ((HashMap) i13.g.f266205a).clear();
        ((HashMap) i13.g.f266206b).clear();
        i13.h.b();
        com.tencent.mm.plugin.luckymoney.story.f1.a(1);
        rg0.j1.n().f345592b.s(697, this.f137496h3);
        HashSet hashSet = (HashSet) this.f137505l2;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((nt0.w6) nt0.x7.a()).e((String) it.next());
        }
        hashSet.clear();
        a7();
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i16, KeyEvent event) {
        com.tencent.mm.plugin.wallet_core.utils.n nVar;
        kotlin.jvm.internal.o.g(event, "event");
        if (i16 == 4 && (nVar = this.f137495h2) != null && com.tencent.mm.plugin.wallet_core.utils.k0.d(nVar)) {
            com.tencent.mm.plugin.wallet_core.utils.k0 k0Var = this.f137498i2;
            if (k0Var != null) {
                k0Var.b(this.f137495h2, new p8(this));
            }
            this.f137495h2 = null;
            return true;
        }
        return super.onKeyUp(i16, event);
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
        vr.b2 b2Var = (vr.b2) bv4.n0.c(vr.b2.class);
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        ((a15.c0) b2Var).fa(context, this);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        com.tencent.mm.sdk.platformtools.x8.i1();
        Object bounceView = getBounceView();
        if (bounceView != null) {
            ((NestedBounceView) bounceView).h(false);
        }
        vr.b2 b2Var = (vr.b2) bv4.n0.c(vr.b2.class);
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        ((a15.c0) b2Var).aa(context, this);
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        String str2;
        StringBuilder sb6 = new StringBuilder("[onSceneEnd] errType:");
        sb6.append(i16);
        sb6.append(" errCode:");
        sb6.append(i17);
        sb6.append(" errMsg:");
        sb6.append(str);
        sb6.append(" netsceneType:");
        sb6.append(n1Var != null ? Integer.valueOf(n1Var.getType()) : null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewDetailUI", sb6.toString(), null);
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
            h7(z0Var);
            return true;
        }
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
        List list = this.L1;
        if (list != null) {
            int size = ((LinkedList) list).size();
            int i18 = 0;
            while (true) {
                if (i18 >= size) {
                    break;
                }
                com.tencent.mm.plugin.luckymoney.model.u4 u4Var = (com.tencent.mm.plugin.luckymoney.model.u4) ((LinkedList) list).get(i18);
                if ((u4Var == null || (str2 = u4Var.f136930i) == null || !wk5.i0.n(str2, ((com.tencent.mm.plugin.luckymoney.model.r5) n1Var).f136858h, true)) ? false : true) {
                    u4Var.f136929h = ((com.tencent.mm.plugin.luckymoney.model.r5) n1Var).f136859i;
                    WxRecyclerAdapter wxRecyclerAdapter = this.L2;
                    if (wxRecyclerAdapter != null) {
                        wxRecyclerAdapter.notifyDataSetChanged();
                    }
                } else {
                    i18++;
                }
            }
        }
        return true;
    }

    public final void setMAmountArea(View view) {
        this.mAmountArea = view;
    }

    public final void setMHeaderView(View view) {
        this.mHeaderView = view;
    }

    public final void setMToplinkArea(View view) {
        this.mToplinkArea = view;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet set) {
        kotlin.jvm.internal.o.g(set, "set");
        super.superImportUIComponents(set);
        set.add(d7.class);
        set.add(x9.class);
        set.add(v9.class);
    }

    @Override // com.tencent.mm.sdk.platformtools.i7
    public void t0(String str, long j16, boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewDetailUI", "onScreenShot", null);
        int i16 = this.f137540x2;
        if (i16 == 0 || i16 == 1) {
            LinkedList linkedList = new LinkedList(this.M1);
            int i17 = this.f137540x2;
            if (i17 == 1) {
                ((pb0.p3) ((qb0.f0) bv4.n0.c(qb0.f0.class))).aa("client_lucky_money_detail_group_page", linkedList, 0);
            } else if (i17 == 0) {
                ((pb0.p3) ((qb0.f0) bv4.n0.c(qb0.f0.class))).aa("client_lucky_money_detail_normal_page", linkedList, 0);
            }
        }
    }
}
