package com.tencent.mm.plugin.luckymoney.ui;

import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.ResultReceiver;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.kinda.gen.ITransmitKvData;
import com.tencent.mm.R;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.autogen.mmdata.rpt.RedEnvSendWithEmoticonClickStruct;
import com.tencent.mm.chatting.component.ListScrollPAGView;
import com.tencent.mm.emoji.view.BaseEmojiView;
import com.tencent.mm.plugin.wallet_core.id_verify.util.RealnameGuideHelper;
import com.tencent.mm.repairer.config.global.RepairerConfigRfxPaySwitch;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.MMPAGView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import wq4.em3;
import wq4.fm3;

@rg0.a2
@tw4.a(7)
@p55.d(0)
/* loaded from: classes10.dex */
public class LuckyMoneyNotHookReceiveUI extends LuckyMoneyBaseUI {
    public static final /* synthetic */ int F1 = 0;
    public ImageView A;
    public View B;
    public View C;
    public MMPAGView D;
    public View E;
    public MMPAGView F;
    public s65.v1 G;
    public kotlinx.coroutines.x0 H;
    public View K;
    public ListScrollPAGView L;
    public s65.v1 M;
    public ViewGroup N;
    public RelativeLayout P;
    public BaseEmojiView Q;
    public TextView R;
    public LinearLayout S;
    public String T;
    public String U;
    public String V;
    public long X;
    public IEmojiInfo Y;
    public String Z;

    /* renamed from: h */
    public LinearLayout f137803h;

    /* renamed from: i */
    public ImageView f137804i;

    /* renamed from: l1 */
    public int f137805l1;

    /* renamed from: m */
    public TextView f137806m;

    /* renamed from: n */
    public TextView f137807n;

    /* renamed from: o */
    public TextView f137808o;

    /* renamed from: p */
    public Button f137809p;

    /* renamed from: p0 */
    public int f137810p0;

    /* renamed from: p1 */
    public int f137811p1;

    /* renamed from: q */
    public ImageView f137812q;

    /* renamed from: q1 */
    public String f137813q1;

    /* renamed from: r */
    public View f137814r;

    /* renamed from: r1 */
    public String f137815r1;

    /* renamed from: s */
    public ImageView f137816s;

    /* renamed from: s1 */
    public ResultReceiver f137817s1;

    /* renamed from: t */
    public TextView f137818t;

    /* renamed from: t1 */
    public int f137819t1;

    /* renamed from: u */
    public TextView f137820u;

    /* renamed from: v */
    public WeImageView f137822v;

    /* renamed from: v1 */
    public long f137823v1;

    /* renamed from: w */
    public View f137824w;

    /* renamed from: x0 */
    public int f137827x0;

    /* renamed from: x1 */
    public com.tencent.mm.plugin.luckymoney.model.y5 f137828x1;

    /* renamed from: y */
    public ImageView f137829y;

    /* renamed from: y0 */
    public String f137830y0;

    /* renamed from: z */
    public ImageView f137832z;

    /* renamed from: x */
    public com.tencent.mm.ui.widget.dialog.r3 f137826x = null;
    public float I = 0.0f;

    /* renamed from: J */
    public float f137802J = 0.0f;
    public rf4.k1 W = null;

    /* renamed from: u1 */
    public int f137821u1 = 0;

    /* renamed from: w1 */
    public int f137825w1 = 0;

    /* renamed from: y1 */
    public boolean f137831y1 = false;

    /* renamed from: z1 */
    public final Set f137833z1 = new HashSet();
    public long A1 = 0;
    public final com.tencent.mm.feature.emoji.api.q5 B1 = new qi(this);
    public int C1 = 3;
    public int D1 = 0;
    public final com.tencent.mm.modelbase.u0 E1 = new ij(this);

    static {
        new HashMap();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v5 */
    public static void S6(em3 em3Var, View view, MMPAGView mMPAGView, View view2, MMPAGView mMPAGView2, s65.v1 v1Var, kotlinx.coroutines.x0 x0Var) {
        ?? r86;
        fm3 fm3Var = em3Var.f398299g;
        if (fm3Var == null || com.tencent.mm.sdk.platformtools.x8.K0(fm3Var.f399184x)) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNotHookReceiveUI", "renderEnvelopeDynamic", "(Lcom/tencent/mm/protocal/protobuf/HbEnvelopSource;Landroid/view/View;Lcom/tencent/mm/view/MMPAGView;Landroid/view/View;Lcom/tencent/mm/view/MMPAGView;Lcom/tencent/mm/view/MMPAGView$MMPAGViewListener;Lkotlinx/coroutines/CoroutineScope;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNotHookReceiveUI", "renderEnvelopeDynamic", "(Lcom/tencent/mm/protocal/protobuf/HbEnvelopSource;Landroid/view/View;Lcom/tencent/mm/view/MMPAGView;Landroid/view/View;Lcom/tencent/mm/view/MMPAGView;Lcom/tencent/mm/view/MMPAGView$MMPAGViewListener;Lkotlinx/coroutines/CoroutineScope;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNotHookReceiveUI", "renderEnvelopeDynamic", "(Lcom/tencent/mm/protocal/protobuf/HbEnvelopSource;Landroid/view/View;Lcom/tencent/mm/view/MMPAGView;Landroid/view/View;Lcom/tencent/mm/view/MMPAGView;Lcom/tencent/mm/view/MMPAGView$MMPAGViewListener;Lkotlinx/coroutines/CoroutineScope;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNotHookReceiveUI", "renderEnvelopeDynamic", "(Lcom/tencent/mm/protocal/protobuf/HbEnvelopSource;Landroid/view/View;Lcom/tencent/mm/view/MMPAGView;Landroid/view/View;Lcom/tencent/mm/view/MMPAGView;Lcom/tencent/mm/view/MMPAGView$MMPAGViewListener;Lkotlinx/coroutines/CoroutineScope;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        int i16 = em3Var.f398299g.D;
        mMPAGView.a(v1Var);
        mMPAGView.setRepeatCount(0);
        mMPAGView.setScaleMode(3);
        mMPAGView2.a(v1Var);
        mMPAGView2.setRepeatCount(0);
        mMPAGView2.setScaleMode(3);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (i16 == 2) {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view, arrayList3.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNotHookReceiveUI", "renderEnvelopeDynamic", "(Lcom/tencent/mm/protocal/protobuf/HbEnvelopSource;Landroid/view/View;Lcom/tencent/mm/view/MMPAGView;Landroid/view/View;Lcom/tencent/mm/view/MMPAGView;Lcom/tencent/mm/view/MMPAGView$MMPAGViewListener;Lkotlinx/coroutines/CoroutineScope;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNotHookReceiveUI", "renderEnvelopeDynamic", "(Lcom/tencent/mm/protocal/protobuf/HbEnvelopSource;Landroid/view/View;Lcom/tencent/mm/view/MMPAGView;Landroid/view/View;Lcom/tencent/mm/view/MMPAGView;Lcom/tencent/mm/view/MMPAGView$MMPAGViewListener;Lkotlinx/coroutines/CoroutineScope;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            com.tencent.mm.plugin.luckymoney.model.d3.f136561a.b(em3Var, 1, x0Var, new xi(jCurrentTimeMillis, view2, mMPAGView2, em3Var));
            return;
        }
        ArrayList arrayList4 = new ArrayList();
        ThreadLocal threadLocal3 = je0.c.f279565a;
        arrayList4.add(8);
        Collections.reverse(arrayList4);
        ie0.a.d(view2, arrayList4.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNotHookReceiveUI", "renderEnvelopeDynamic", "(Lcom/tencent/mm/protocal/protobuf/HbEnvelopSource;Landroid/view/View;Lcom/tencent/mm/view/MMPAGView;Landroid/view/View;Lcom/tencent/mm/view/MMPAGView;Lcom/tencent/mm/view/MMPAGView$MMPAGViewListener;Lkotlinx/coroutines/CoroutineScope;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNotHookReceiveUI", "renderEnvelopeDynamic", "(Lcom/tencent/mm/protocal/protobuf/HbEnvelopSource;Landroid/view/View;Lcom/tencent/mm/view/MMPAGView;Landroid/view/View;Lcom/tencent/mm/view/MMPAGView;Lcom/tencent/mm/view/MMPAGView$MMPAGViewListener;Lkotlinx/coroutines/CoroutineScope;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        float fB = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 8);
        if (view == 0) {
            r86 = 1;
        } else {
            r86 = 1;
            view.setOutlineProvider(new t55.a(true, true, fB));
        }
        if (view != 0) {
            view.setClipToOutline(r86);
        }
        com.tencent.mm.plugin.luckymoney.model.d3.f136561a.b(em3Var, r86, x0Var, new zi(jCurrentTimeMillis, view2, mMPAGView, em3Var, view));
    }

    public void M6(String str) {
        com.tencent.mm.plugin.luckymoney.model.b5 s5Var;
        String str2 = str == null ? "" : str;
        String stringExtra = getIntent().getStringExtra("key_username");
        if (com.tencent.mm.plugin.luckymoney.model.z4.t(this.f137805l1)) {
            com.tencent.mm.plugin.luckymoney.model.y5 y5Var = this.f137828x1;
            s5Var = new com.tencent.mm.plugin.luckymoney.model.t5(y5Var.f137004h, y5Var.f137005i, y5Var.f137006m, y5Var.f137007n, com.tencent.mm.plugin.luckymoney.model.z4.l(), nt0.w1.m(), stringExtra, "v1.0", this.f137828x1.P);
        } else if (this.f137811p1 == 3) {
            String stringExtra2 = getIntent().getStringExtra("key_live_id");
            String stringExtra3 = getIntent().getStringExtra("key_live_attach");
            com.tencent.mm.plugin.luckymoney.model.y5 y5Var2 = this.f137828x1;
            s5Var = new a23.b(y5Var2.f137004h, y5Var2.f137005i, y5Var2.f137006m, y5Var2.f137007n, com.tencent.mm.plugin.luckymoney.model.z4.l(), nt0.w1.m(), stringExtra, "v1.0", this.f137828x1.P, str2, stringExtra2, stringExtra3, this.f137819t1);
        } else {
            com.tencent.mm.plugin.luckymoney.model.y5 y5Var3 = this.f137828x1;
            s5Var = new com.tencent.mm.plugin.luckymoney.model.s5(y5Var3.f137004h, y5Var3.f137005i, y5Var3.f137006m, y5Var3.f137007n, com.tencent.mm.plugin.luckymoney.model.z4.l(), nt0.w1.m(), stringExtra, "v1.0", this.f137828x1.P, str2);
        }
        if (nt0.b2.J(stringExtra)) {
            s5Var.f136536g = new com.tencent.mm.plugin.luckymoney.model.o3(!com.tencent.mm.sdk.platformtools.x8.K0(r1), getIntent().getStringExtra("key_emoji_md5"));
            i13.i.a(2);
        }
        doSceneProgress(s5Var, false);
        this.f137809p.setVisibility(8);
        com.tencent.mm.plugin.luckymoney.model.z4.G(this.f137812q, this.f137828x1.f137018y);
    }

    public final void N6(View view, String str) {
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).pe(view, str);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(view, 8, 25561);
    }

    public final int O6() {
        return nt0.w1.s().equals(this.V) ? 1 : 0;
    }

    public final void P6(com.tencent.mm.plugin.luckymoney.model.s5 s5Var) {
        com.tencent.mm.plugin.luckymoney.model.z0 z0Var = s5Var.f136883h;
        if (z0Var.A != 2) {
            this.f137809p.setBackgroundResource(R.drawable.caz);
            this.f137809p.setText(R.string.gmj);
            this.f137809p.setOnClickListener(null);
            this.f137809p.setVisibility(8);
            this.f137812q.setVisibility(8);
            if (com.tencent.mm.sdk.platformtools.x8.K0(z0Var.L)) {
                this.f137807n.setVisibility(8);
            } else {
                this.f137807n.setText(z0Var.L);
                this.f137807n.setVisibility(0);
            }
            this.f137808o.setText(z0Var.f137023f);
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f137814r.getLayoutParams();
            layoutParams.bottomMargin = com.tencent.mm.sdk.platformtools.j.d(getContext(), 30.0f);
            this.f137814r.setLayoutParams(layoutParams);
            if (nt0.w1.s().equals(this.V) || z0Var.f137021d == 1) {
                View view = this.f137814r;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNotHookReceiveUI", "openLuckyDetail", "(Lcom/tencent/mm/plugin/luckymoney/model/NetSceneOpenLuckyMoney;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNotHookReceiveUI", "openLuckyDetail", "(Lcom/tencent/mm/plugin/luckymoney/model/NetSceneOpenLuckyMoney;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                this.f137814r.setOnClickListener(new dj(this, s5Var));
                this.f137816s.setVisibility(8);
            } else {
                View view2 = this.f137814r;
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNotHookReceiveUI", "openLuckyDetail", "(Lcom/tencent/mm/plugin/luckymoney/model/NetSceneOpenLuckyMoney;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNotHookReceiveUI", "openLuckyDetail", "(Lcom/tencent/mm/plugin/luckymoney/model/NetSceneOpenLuckyMoney;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                this.f137816s.setVisibility(8);
            }
            if (z0Var.f137021d == 1 && z0Var.f137022e == 4) {
                com.tencent.mm.plugin.luckymoney.model.z4.t(this.f137805l1);
            }
            ResultReceiver resultReceiver = this.f137817s1;
            if (resultReceiver != null) {
                resultReceiver.send(1, null);
                return;
            }
            return;
        }
        Intent intent = new Intent();
        intent.setClass(getContext(), LuckyMoneyBeforeDetailUI.class);
        intent.putExtra("key_swipe", this.f137821u1);
        intent.putExtra("key_lucky_intercept_win_after", s5Var.f136894v);
        intent.putExtra("key_lucky_money_can_received", true);
        try {
            i13.g.b(this.T, s5Var.f136883h);
            intent.putExtra("key_jump_from", 2);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LuckyMoneyNotHookReceiveUI", "luckyMoneyDetail.toByteArray() fail! " + e16.getLocalizedMessage(), null);
        }
        intent.putExtra("key_native_url", s5Var.f136885m);
        intent.putExtra("key_sendid", s5Var.f136884i);
        Q6(intent);
        if (((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("PlayCoinSound", 0) > 0) {
            intent.putExtra("play_sound", true);
        }
        RealnameGuideHelper realnameGuideHelper = s5Var.f136888p;
        if (realnameGuideHelper != null) {
            intent.putExtra("key_realname_guide_helper", realnameGuideHelper);
        }
        intent.putExtra("key_username", getIntent().getStringExtra("key_username"));
        intent.putExtra("key_from_username", getIntent().getStringExtra("key_from_username"));
        intent.putExtra("scene_id", this.f137805l1);
        intent.putExtra("key_emoji_switch", s5Var.f136890r);
        intent.putExtra("key_detail_emoji_md5", s5Var.f136891s);
        intent.putExtra("key_detail_emoji_type", s5Var.f136892t);
        intent.putExtra("key_msgid", this.X);
        intent.putExtra("scene_id", this.f137805l1);
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(intent);
        Collections.reverse(arrayList3);
        ie0.a.d(this, arrayList3.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNotHookReceiveUI", "openLuckyDetail", "(Lcom/tencent/mm/plugin/luckymoney/model/NetSceneOpenLuckyMoney;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        startActivity((Intent) arrayList3.get(0));
        ie0.a.f(this, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNotHookReceiveUI", "openLuckyDetail", "(Lcom/tencent/mm/plugin/luckymoney/model/NetSceneOpenLuckyMoney;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        finish();
        String stringExtra = getIntent().getStringExtra("key_username");
        if (!nt0.b2.J(stringExtra)) {
            rf4.k1 k1VarG0 = ((pb0.a3) bv4.n0.c(pb0.a3.class)).Ba().G0(this.U);
            if (k1VarG0 == null) {
                k1VarG0 = new rf4.k1();
            }
            k1VarG0.field_mNativeUrl = this.U;
            k1VarG0.field_receiveAmount = z0Var.f137031q;
            k1VarG0.field_receiveTime = System.currentTimeMillis();
            k1VarG0.field_hbStatus = z0Var.f137022e;
            k1VarG0.field_receiveStatus = z0Var.A;
            k1VarG0.field_sender = stringExtra;
            k1VarG0.field_sendId = this.T;
            k1VarG0.field_exclusiveUsername = getIntent().getStringExtra("key_exclusive_username");
            if (k1VarG0.field_receiveAmount > 0) {
                ((pb0.a3) bv4.n0.c(pb0.a3.class)).Ba().replace(k1VarG0);
            }
        }
        ResultReceiver resultReceiver2 = this.f137817s1;
        if (resultReceiver2 != null) {
            resultReceiver2.send(-1, null);
        }
    }

    public final void Q6(Intent intent) {
        intent.putExtra("key_detail_envelope_url", getIntent().getStringExtra("key_detail_envelope_url"));
        intent.putExtra("key_detail_envelope_md5", getIntent().getStringExtra("key_detail_envelope_md5"));
        intent.putExtra("key_detail_envelope_dynamic_url", getIntent().getStringExtra("key_detail_envelope_dynamic_url"));
        intent.putExtra("key_detail_envelope_dynamic_md5", getIntent().getStringExtra("key_detail_envelope_dynamic_md5"));
        intent.putExtra("key_detail_envelope_atmosphere_dynamic_url", getIntent().getStringExtra("key_detail_envelope_atmosphere_dynamic_url"));
        intent.putExtra("key_detail_envelope_atmosphere_dynamic_y", this.I);
        intent.putExtra("key_detail_envelope_atmosphere_dynamic_width", this.f137802J);
        intent.putExtra("key_about_url", getIntent().getStringExtra("key_about_url"));
        intent.putExtra("key_store_action_type", getIntent().getStringExtra("key_store_action_type"));
        intent.putExtra("key_story_url", getIntent().getStringExtra("key_story_url"));
        intent.putExtra("key_cropname", getIntent().getStringExtra("key_cropname"));
        intent.putExtra("key_packet_id", getIntent().getStringExtra("key_packet_id"));
        intent.putExtra("key_receive_envelope_widget_status_flag", getIntent().getIntExtra("key_receive_envelope_widget_status_flag", 0));
        intent.putExtra("key_receive_envelope_fission_info", getIntent().getStringExtra("key_receive_envelope_fission_info"));
        intent.putExtra("key_packet_create_time", getIntent().getIntExtra("key_packet_create_time", 0));
        intent.putExtra("key_packet_source", getIntent().getIntExtra("key_packet_source", 0));
        intent.putExtra("key_has_story", getIntent().getBooleanExtra("key_has_story", false));
        intent.putExtra("key_material_flag", this.f137827x0);
        intent.putExtra("key_from", getIntent().getIntExtra("key_from", 0));
        intent.putExtra("key_live_id", getIntent().getStringExtra("key_live_id"));
        intent.putExtra("key_live_attach", getIntent().getStringExtra("key_live_attach"));
        intent.putExtra("key_live_anchor_type", getIntent().getIntExtra("key_live_anchor_type", 0));
    }

    public final void R6(em3 em3Var) throws Throwable {
        fm3 fm3Var;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNotHookReceiveUI", "[renderEnvelopeDecoration]", null);
        if (em3Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyNotHookReceiveUI", "[renderEnvelopeDecoration] envelopSource == null", null);
            return;
        }
        if (em3Var.f398299g == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyNotHookReceiveUI", "[renderEnvelopeStatic] envelopSource.sourceObject == null", null);
        } else {
            this.f137832z.setImageResource(R.drawable.c9u);
            ((com.tencent.mm.plugin.luckymoney.model.r2) ((i13.f) bv4.n0.c(i13.f.class))).Fa(this.f137829y, em3Var, null, 0, 0, 0);
            this.f137829y.setVisibility(0);
            this.f137816s.setVisibility(8);
            this.f137831y1 = true;
            if (this.f137827x0 == 2) {
                this.f137820u.setVisibility(0);
            } else {
                this.f137820u.setVisibility(8);
            }
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f137803h.getLayoutParams();
            layoutParams.topMargin = com.tencent.mm.sdk.platformtools.j.d(getContext(), 88.0f);
            this.f137803h.setLayoutParams(layoutParams);
            com.tencent.mm.plugin.luckymoney.model.z4.D(this.f137808o);
            com.tencent.mm.plugin.luckymoney.model.z4.D(this.f137807n);
            com.tencent.mm.plugin.luckymoney.model.z4.D(this.f137806m);
            fm3 fm3Var2 = em3Var.f398299g;
            i13.h.a(2, fm3Var2 != null ? fm3Var2.f399169f : "");
        }
        if (com.tencent.mm.plugin.luckymoney.model.z4.y() || (fm3Var = em3Var.f398299g) == null || com.tencent.mm.sdk.platformtools.x8.K0(fm3Var.f399184x)) {
            View view = this.C;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNotHookReceiveUI", "renderEnvelopeDynamic", "(Lcom/tencent/mm/protocal/protobuf/HbEnvelopSource;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNotHookReceiveUI", "renderEnvelopeDynamic", "(Lcom/tencent/mm/protocal/protobuf/HbEnvelopSource;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view2 = this.E;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNotHookReceiveUI", "renderEnvelopeDynamic", "(Lcom/tencent/mm/protocal/protobuf/HbEnvelopSource;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNotHookReceiveUI", "renderEnvelopeDynamic", "(Lcom/tencent/mm/protocal/protobuf/HbEnvelopSource;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyNotHookReceiveUI", "[renderEnvelopeDynamic] data == null", null);
        } else {
            kotlinx.coroutines.x0 x0VarB = com.tencent.mm.wallet_core.model.z1.f200684a.b();
            this.H = x0VarB;
            vi viVar = new vi(this, em3Var.f398299g.D);
            this.G = viVar;
            S6(em3Var, this.C, this.D, this.E, this.F, viVar, x0VarB);
        }
        fm3 fm3Var3 = em3Var.f398299g;
        if (fm3Var3 == null || com.tencent.mm.sdk.platformtools.x8.K0(fm3Var3.f399175o) || com.tencent.mm.sdk.platformtools.x8.K0(em3Var.f398299g.f399176p)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyNotHookReceiveUI", "[renderEnvelopeWidget] data == null", null);
            this.A.setVisibility(8);
            View view3 = this.B;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNotHookReceiveUI", "renderEnvelopeWidget", "(Lcom/tencent/mm/protocal/protobuf/HbEnvelopSource;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNotHookReceiveUI", "renderEnvelopeWidget", "(Lcom/tencent/mm/protocal/protobuf/HbEnvelopSource;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f137822v.getLayoutParams();
            if (marginLayoutParams != null) {
                marginLayoutParams.topMargin = is4.a.b(getContext(), 24);
                this.f137822v.setLayoutParams(marginLayoutParams);
            }
        } else {
            this.A.postDelayed(new ri(this), nt0.b2.J(getIntent().getStringExtra("key_username")) ? 30 : 0);
            ((com.tencent.mm.plugin.luckymoney.model.r2) ((i13.f) bv4.n0.c(i13.f.class))).Ia(this.A, em3Var, null, 0, 0);
            this.A.setVisibility(0);
            View view4 = this.B;
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNotHookReceiveUI", "renderEnvelopeWidget", "(Lcom/tencent/mm/protocal/protobuf/HbEnvelopSource;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNotHookReceiveUI", "renderEnvelopeWidget", "(Lcom/tencent/mm/protocal/protobuf/HbEnvelopSource;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            com.tencent.mm.plugin.luckymoney.model.z4.A(this.A);
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.f137822v.getLayoutParams();
            if (marginLayoutParams2 != null) {
                marginLayoutParams2.topMargin = 0;
                this.f137822v.setLayoutParams(marginLayoutParams2);
            }
        }
        if (com.tencent.mm.plugin.luckymoney.model.z4.w()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyNotHookReceiveUI", "[renderEnvelopeAtmosphereDynamic] switch close, return ", null);
            return;
        }
        fm3 fm3Var4 = em3Var.f398299g;
        if (fm3Var4 == null || com.tencent.mm.sdk.platformtools.x8.K0(fm3Var4.F)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyNotHookReceiveUI", "[renderEnvelopeAtmosphereDynamic] data is null ,return ", null);
            return;
        }
        if (this.H == null) {
            this.H = com.tencent.mm.wallet_core.model.z1.f200684a.b();
        }
        this.M = new aj(this);
        this.L.b(new bj(this));
        this.L.a(this.M);
        this.L.setScaleMode(3);
        this.L.setRepeatCount(0);
        com.tencent.mm.wallet_core.ui.r1.w0(this);
        this.f137824w.postDelayed(new cj(this, em3Var), 150L);
    }

    public final void T6() {
        Button button = this.f137809p;
        if (button == null) {
            return;
        }
        xc3.r.INSTANCE.yb(button.getId());
        String strN = com.tencent.mm.sdk.platformtools.k2.n(com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences(com.tencent.mm.sdk.platformtools.a3.e(), 0), com.tencent.mm.sdk.platformtools.a3.f181960a);
        if (strN == null || strN.length() <= 0 || !(strN.equals("zh_CN") || strN.equals("zh_TW") || strN.equals("zh_HK"))) {
            this.f137809p.setBackgroundResource(R.drawable.amv);
            this.f137809p.setText(R.string.gmm);
        }
    }

    public final void U6(yc2.l4 l4Var, boolean z16) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.f137813q1) || bv4.n0.c(y00.w0.class) == null) {
            return;
        }
        ((yc2.p0) ((y00.w0) bv4.n0.c(y00.w0.class))).Te(l4Var, yc2.k4.f434067e, z16, 0);
    }

    public final void V6(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNotHookReceiveUI", "showEmoji() circle:%s", Boolean.TRUE);
        this.R.setVisibility(8);
        this.D1 = 1;
        if (z16) {
            this.C1 = 3;
        } else {
            int i16 = this.C1 - 1;
            this.C1 = i16;
            if (i16 == 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNotHookReceiveUI", "showEmoji() circle fail!", null);
                this.S.setVisibility(8);
                this.R.setVisibility(0);
                this.D1 = 2;
                return;
            }
        }
        IEmojiInfo iEmojiInfoAa = ((com.tencent.mm.feature.emoji.r1) ((com.tencent.mm.feature.emoji.api.g6) bv4.n0.c(com.tencent.mm.feature.emoji.api.g6.class))).aa(this.Z);
        this.Y = iEmojiInfoAa;
        if (iEmojiInfoAa == null) {
            ((com.tencent.mm.feature.emoji.k0) ((com.tencent.mm.feature.emoji.api.v5) bv4.n0.c(com.tencent.mm.feature.emoji.api.v5.class))).getClass();
            EmojiInfo emojiInfo = new EmojiInfo();
            this.Y = emojiInfo;
            emojiInfo.field_md5 = this.Z;
            emojiInfo.setType(this.f137810p0);
        } else if (com.tencent.mm.vfs.w6.l(((EmojiInfo) iEmojiInfoAa).X0()) > 0 || this.Y.k() || this.Y.N1()) {
            this.Q.setVisibility(0);
            IEmojiInfo iEmojiInfo = this.Y;
            this.D1 = 4;
            this.Q.setEmojiInfo(iEmojiInfo);
            RedEnvSendWithEmoticonClickStruct redEnvSendWithEmoticonClickStruct = new RedEnvSendWithEmoticonClickStruct();
            redEnvSendWithEmoticonClickStruct.f57017d = 8L;
            redEnvSendWithEmoticonClickStruct.k();
            return;
        }
        if (z16) {
            this.Q.setVisibility(8);
            this.S.setVisibility(0);
            ((com.tencent.mm.feature.emoji.b0) ((com.tencent.mm.feature.emoji.api.s5) bv4.n0.c(com.tencent.mm.feature.emoji.api.s5.class))).Ia(this.B1);
        }
        ((com.tencent.mm.feature.emoji.b0) ((com.tencent.mm.feature.emoji.api.s5) bv4.n0.c(com.tencent.mm.feature.emoji.api.s5.class))).Ca(this.Y);
        rg0.j1.n().f345592b.a(697, this.E1);
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity
    public boolean enableActivityAnimation() {
        return false;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(0, R.anim.b_);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bv6;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() throws Resources.NotFoundException {
        this.f137824w = findViewById(R.id.j69);
        this.N = (ViewGroup) findViewById(R.id.j66);
        this.f137803h = (LinearLayout) findViewById(R.id.j6u);
        this.f137804i = (ImageView) findViewById(R.id.j67);
        this.f137806m = (TextView) findViewById(R.id.j68);
        this.f137807n = (TextView) findViewById(R.id.j6_);
        this.f137808o = (TextView) findViewById(R.id.j6c);
        this.P = (RelativeLayout) findViewById(R.id.j0r);
        this.Q = (BaseEmojiView) findViewById(R.id.j0n);
        this.R = (TextView) findViewById(R.id.j6t);
        this.S = (LinearLayout) findViewById(R.id.j2g);
        this.f137809p = (Button) findViewById(R.id.j6g);
        this.f137812q = (ImageView) findViewById(R.id.j6h);
        this.f137818t = (TextView) findViewById(R.id.j6d);
        this.f137814r = findViewById(R.id.j6e);
        this.f137816s = (ImageView) findViewById(R.id.iy6);
        this.f137829y = (ImageView) findViewById(R.id.j5v);
        this.f137832z = (ImageView) findViewById(R.id.j5w);
        this.A = (ImageView) findViewById(R.id.j5z);
        this.B = findViewById(R.id.j60);
        this.C = findViewById(R.id.j5y);
        MMPAGView mMPAGView = (MMPAGView) findViewById(R.id.j5x);
        this.D = mMPAGView;
        if (mMPAGView != null) {
            mMPAGView.o(qy1.d.g().c(new RepairerConfigRfxPaySwitch()) == 1);
        }
        this.E = findViewById(R.id.j62);
        MMPAGView mMPAGView2 = (MMPAGView) findViewById(R.id.j61);
        this.F = mMPAGView2;
        if (mMPAGView2 != null) {
            mMPAGView2.o(qy1.d.g().c(new RepairerConfigRfxPaySwitch()) == 1);
        }
        this.K = findViewById(R.id.quu);
        this.L = (ListScrollPAGView) findViewById(R.id.qut);
        this.f137820u = (TextView) findViewById(R.id.j6i);
        WeImageView weImageView = (WeImageView) findViewById(R.id.j6f);
        this.f137822v = weImageView;
        weImageView.setOnClickListener(new fj(this));
        if (this.f137811p1 == 3) {
            this.f137822v.setEnableColorFilter(true);
            this.f137822v.setImageResource(R.raw.icons_outlined_close2);
            this.f137822v.setIconColor(getResources().getColor(R.color.an));
        } else {
            this.f137822v.setEnableColorFilter(false);
            this.f137822v.setImageResource(R.drawable.alt);
        }
        this.R.setOnClickListener(new gj(this));
        this.f137807n.setLines(2);
        androidx.core.widget.a0.c(this.f137807n, 1);
        is4.a.f(getContext(), R.dimen.a4t);
        is4.a.h(getContext(), R.dimen.a4t);
        View contentView = getContentView();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(contentView, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNotHookReceiveUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        contentView.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(contentView, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNotHookReceiveUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        showLoading();
        T6();
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        boolean z16;
        boolean z17;
        fixStatusbar(true);
        super.onCreate(bundle);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(31063, "", 1, 32);
        Window window = getWindow();
        window.addFlags(Integer.MIN_VALUE);
        window.setStatusBarColor(getResources().getColor(R.color.a9e));
        this.f137823v1 = SystemClock.elapsedRealtime();
        this.U = getIntent().getStringExtra("key_native_url");
        getIntent().getStringExtra("key_cropname");
        this.X = getIntent().getLongExtra("key_msgid", 0L);
        this.f137827x0 = getIntent().getIntExtra("key_material_flag", 0);
        this.f137805l1 = getIntent().getIntExtra("scene_id", 1002);
        this.f137830y0 = getIntent().getStringExtra("key_username");
        this.f137811p1 = getIntent().getIntExtra("key_from", 0);
        this.f137813q1 = getIntent().getStringExtra("key_live_id");
        this.f137815r1 = getIntent().getStringExtra("key_live_attach");
        this.f137817s1 = (ResultReceiver) getIntent().getParcelableExtra("key_open_result_receiver");
        this.f137819t1 = getIntent().getIntExtra("key_live_anchor_type", 0);
        this.f137821u1 = getIntent().getIntExtra("key_swipe", 0);
        String str = this.U;
        if (str == null) {
            str = "";
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNotHookReceiveUI", "nativeUrl= ".concat(str), null);
        initView();
        String str2 = this.U;
        if (str2 == null) {
            str2 = "";
        }
        Uri uri = Uri.parse(str2);
        try {
            this.T = uri.getQueryParameter("sendid");
        } catch (Exception unused) {
        }
        rf4.k1 k1VarG0 = ((pb0.a3) bv4.n0.c(pb0.a3.class)).Ba().G0(this.U);
        this.W = k1VarG0;
        if (k1VarG0 != null && k1VarG0.field_receiveAmount > 0) {
            if (System.currentTimeMillis() - k1VarG0.field_receiveTime < 86400000) {
                Object[] objArr = new Object[2];
                objArr[0] = Long.valueOf(this.W.field_receiveTime);
                String str3 = this.U;
                objArr[1] = str3 != null ? str3 : "";
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNotHookReceiveUI", "use cache this item %s %s", objArr);
                Intent intent = new Intent();
                intent.setClass(getContext(), LuckyMoneyBeforeDetailUI.class);
                intent.putExtra("key_swipe", this.f137821u1);
                intent.putExtra("key_native_url", this.W.field_mNativeUrl);
                intent.putExtra("key_sendid", this.T);
                intent.putExtra("key_anim_slide", true);
                intent.putExtra("key_lucky_money_can_received", true);
                intent.putExtra("key_username", getIntent().getStringExtra("key_username"));
                intent.putExtra("key_from_username", getIntent().getStringExtra("key_from_username"));
                intent.putExtra("scene_id", this.f137805l1);
                intent.putExtra("key_msgid", this.X);
                Q6(intent);
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent);
                Collections.reverse(arrayList);
                ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNotHookReceiveUI", "onCreate", "(Landroid/os/Bundle;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                startActivity((Intent) arrayList.get(0));
                ie0.a.f(this, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNotHookReceiveUI", "onCreate", "(Landroid/os/Bundle;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                finish();
                return;
            }
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.T)) {
            z16 = false;
            z17 = true;
            finish();
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LuckyMoneyNotHookReceiveUI", "sendid null & finish", null);
        } else {
            int iO = com.tencent.mm.sdk.platformtools.x8.O(uri.getQueryParameter("channelid"), 1);
            this.V = uri.getQueryParameter("sendusername");
            String stringExtra = getIntent().getStringExtra("key_username");
            com.tencent.mm.plugin.luckymoney.model.b5 z5Var = com.tencent.mm.plugin.luckymoney.model.z4.t(this.f137805l1) ? new com.tencent.mm.plugin.luckymoney.model.z5(1, iO, this.T, this.U, getIntent().getIntExtra("key_way", 0), "v1.0") : this.f137811p1 == 3 ? new a23.e(1, iO, this.T, this.U, getIntent().getIntExtra("key_way", 0), "v1.0", stringExtra, getIntent().getStringExtra("key_live_id"), getIntent().getStringExtra("key_live_attach"), this.f137819t1) : new com.tencent.mm.plugin.luckymoney.model.y5(1, iO, this.T, this.U, getIntent().getIntExtra("key_way", 0), "v1.0", stringExtra);
            if (nt0.b2.J(stringExtra)) {
                z17 = true;
                z5Var.f136536g = new com.tencent.mm.plugin.luckymoney.model.n3(!com.tencent.mm.sdk.platformtools.x8.K0(r0), getIntent().getStringExtra("key_emoji_md5"));
            } else {
                z17 = true;
            }
            z16 = false;
            doSceneProgress(z5Var, false);
            com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f137826x;
            if (r3Var != null) {
                r3Var.show();
            }
        }
        setBackBtn(new ej(this));
        ((kq1.a) ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.LuckyMoneyNotHookReceiveUI)).sd(this, qq1.a.FinderLive);
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.T)) {
            return;
        }
        yc2.l4 l4Var = yc2.l4.f434087g;
        if (this.f137811p1 == 3) {
            z16 = z17;
        }
        U6(l4Var, z16);
        if (this.f137811p1 == 3) {
            HashMap map = new HashMap();
            ((mz.m) ((nz.q) bv4.n0.c(nz.q.class))).getClass();
            map.put("comment_scene", ex1.a.f224471n);
            map.put("finder_username", this.f137830y0);
            map.put("live_id", this.f137813q1);
            map.put("feed_id", getIntent().getStringExtra("key_live_feed_id"));
            map.put("session_buffer", getIntent().getStringExtra("key_live_session_buff"));
            map.put("live_start_time", Long.valueOf(getIntent().getLongExtra("key_live_start_time", 0L)));
            map.put("live_time", Long.valueOf(getIntent().getLongExtra("key_live_now_live_time", 0L)));
            map.put("enter_session_id", Long.valueOf(getIntent().getLongExtra("key_live_enter_session_id", 0L)));
            map.put("behaviour_session_id", ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya());
            ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
            map.put("finder_context_id", fx1.b.c());
            ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
            map.put("finder_tab_context_id", fx1.b.d());
            map.put("cur_red_packet_source", Integer.valueOf(this.f137819t1));
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Xd(this, map);
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(this, 4, 25561);
        }
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        int i16 = this.D1;
        if (i16 == 1 || i16 == 2) {
            RedEnvSendWithEmoticonClickStruct redEnvSendWithEmoticonClickStruct = new RedEnvSendWithEmoticonClickStruct();
            redEnvSendWithEmoticonClickStruct.f57017d = 9L;
            redEnvSendWithEmoticonClickStruct.k();
        }
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f137826x;
        if (r3Var != null && r3Var.isShowing()) {
            this.f137826x.dismiss();
        }
        ((com.tencent.mm.feature.emoji.b0) ((com.tencent.mm.feature.emoji.api.s5) bv4.n0.c(com.tencent.mm.feature.emoji.api.s5.class))).Ia(null);
        rg0.j1.n().f345592b.s(697, this.E1);
        HashSet hashSet = (HashSet) this.f137833z1;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((nt0.w6) nt0.x7.a()).e((String) it.next());
        }
        hashSet.clear();
        MMPAGView mMPAGView = this.D;
        if (mMPAGView != null && mMPAGView.getVisibility() == 0) {
            this.D.n();
            this.D.i(this.G);
        }
        MMPAGView mMPAGView2 = this.F;
        if (mMPAGView2 != null && mMPAGView2.getVisibility() == 0) {
            this.F.n();
            this.F.i(this.G);
        }
        this.G = null;
        ListScrollPAGView listScrollPAGView = this.L;
        if (listScrollPAGView != null && listScrollPAGView.getVisibility() == 0) {
            this.L.n();
            this.L.i(this.M);
        }
        this.M = null;
        com.tencent.mm.wallet_core.model.z1.f200684a.a(this.H);
        this.H = null;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        com.tencent.mm.sdk.platformtools.x8.i1();
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) throws Throwable {
        Integer num;
        boolean z16;
        Integer num2;
        com.tencent.mm.plugin.luckymoney.model.y5 y5Var;
        int i18;
        int i19;
        int i26;
        Long lValueOf = null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNotHookReceiveUI", "onSceneEnd() errType:" + i16 + " errCode:" + i17 + " errMsg:" + str + " netsceneType:" + n1Var.getType(), null);
        if (!(n1Var instanceof com.tencent.mm.plugin.luckymoney.model.y5)) {
            if (!(n1Var instanceof com.tencent.mm.plugin.luckymoney.model.s5)) {
                if (!(n1Var instanceof com.tencent.mm.plugin.luckymoney.model.i5)) {
                    return false;
                }
                com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f137826x;
                if (r3Var != null && r3Var.isShowing()) {
                    this.f137826x.dismiss();
                }
                if (i16 != 0 || i17 != 0) {
                    tw4.e1.S(this, str);
                    finish();
                    return true;
                }
                com.tencent.mm.plugin.luckymoney.model.i5 i5Var = (com.tencent.mm.plugin.luckymoney.model.i5) n1Var;
                Intent intent = new Intent();
                intent.setClass(getContext(), LuckyMoneyBeforeDetailUI.class);
                intent.putExtra("key_swipe", this.f137821u1);
                intent.putExtra("key_lucky_money_can_received", true);
                try {
                    i13.g.b(this.T, i5Var.f136698h);
                    intent.putExtra("key_jump_from", 2);
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LuckyMoneyNotHookReceiveUI", "luckyMoneyDetail.toByteArray() fail! " + e16.getLocalizedMessage(), null);
                }
                intent.putExtra("key_native_url", this.U);
                intent.putExtra("key_sendid", this.T);
                intent.putExtra("key_anim_slide", true);
                intent.putExtra("key_detail_emoji_md5", i5Var.f136700m);
                intent.putExtra("key_detail_emoji_type", i5Var.f136701n);
                intent.putExtra("key_username", getIntent().getStringExtra("key_username"));
                String stringExtra = getIntent().getStringExtra("key_from_username");
                com.tencent.mm.plugin.luckymoney.model.z0 z0Var = i5Var.f136698h;
                if (z0Var != null && !com.tencent.mm.sdk.platformtools.x8.K0(z0Var.Q)) {
                    stringExtra = i5Var.f136698h.Q;
                }
                intent.putExtra("key_from_username", stringExtra);
                intent.putExtra("scene_id", this.f137805l1);
                intent.putExtra("key_emoji_switch", i5Var.f136702o);
                intent.putExtra("key_msgid", this.X);
                Q6(intent);
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent);
                Collections.reverse(arrayList);
                ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNotHookReceiveUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                startActivity((Intent) arrayList.get(0));
                ie0.a.f(this, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNotHookReceiveUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                finish();
                return true;
            }
            if (n1Var instanceof a23.b) {
                a23.b bVar = (a23.b) n1Var;
                if (i17 != 0) {
                    int i27 = bVar.C;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNotHookReceiveUI", "whether doing the retry logic of NetSceneLiveOpenLuckyMoney, delayTimeMs: %s", Integer.valueOf(i27));
                    if (i27 > 0) {
                        a23.b bVarO = bVar.O();
                        if (bVarO != null) {
                            ((rd5.t0) rd5.t0.f344539d).j(new ji(this, bVarO), i27);
                            return true;
                        }
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyNotHookReceiveUI", "The retryNetScene is null", null);
                    }
                }
            }
            com.tencent.mm.ui.widget.dialog.r3 r3Var2 = this.f137826x;
            if (r3Var2 != null && r3Var2.isShowing()) {
                this.f137826x.dismiss();
            }
            com.tencent.mm.plugin.luckymoney.model.z4.H(this.f137812q);
            this.f137809p.setClickable(true);
            T6();
            if (i16 != 0 || i17 != 0) {
                if (i17 != 416) {
                    if (i17 != 419) {
                        tw4.e1.F(this, TextUtils.isEmpty(str) ? getString(R.string.l0g) : str, null, false, new pi(this));
                        return true;
                    }
                    tw4.e1.x(getContext(), str, "", getContext().getString(R.string.gk3), new oi(this));
                    this.f137809p.setVisibility(0);
                    return true;
                }
                com.tencent.mm.ui.widget.dialog.r3 r3Var3 = this.f137826x;
                if (r3Var3 != null && r3Var3.isShowing()) {
                    this.f137826x.dismiss();
                }
                Bundle bundle = new Bundle();
                bundle.putString("realname_verify_process_jump_activity", ".ui.LuckyMoneyNotHookReceiveUI");
                bundle.putString("realname_verify_process_jump_plugin", "luckymoney");
                bundle.putInt("realname_verify_process_from_scene", 9);
                this.f137809p.setVisibility(0);
                String strN = com.tencent.mm.sdk.platformtools.k2.n(com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences(com.tencent.mm.sdk.platformtools.a3.e(), 0), com.tencent.mm.sdk.platformtools.a3.f181960a);
                if (strN == null || strN.length() <= 0 || !(strN.equals("zh_CN") || strN.equals("zh_TW") || strN.equals("zh_HK"))) {
                    this.f137809p.setBackgroundResource(R.drawable.amv);
                    this.f137809p.setText(R.string.gmm);
                } else {
                    this.f137809p.setBackgroundResource(R.drawable.c3t);
                }
                return com.tencent.mm.plugin.luckymoney.model.z4.d(this, i17, str, n1Var, bundle, false, new ni(this), null, 1003);
            }
            com.tencent.mm.plugin.luckymoney.model.s5 s5Var = (com.tencent.mm.plugin.luckymoney.model.s5) n1Var;
            uo.a(this, R.string.gj5);
            if (s5Var.isJumpRemind()) {
                s5Var.f136535f.g(this, new ki(this, s5Var));
                return true;
            }
            if (com.tencent.mm.plugin.wallet_core.utils.k0.d(s5Var.f136893u)) {
                setContentViewVisibility(4);
                new com.tencent.mm.plugin.wallet_core.utils.k0(this).b(s5Var.f136893u, new li(this, s5Var));
                return true;
            }
            if (com.tencent.mm.sdk.platformtools.x8.K0(s5Var.f136897y)) {
                P6(s5Var);
                if (this.f137831y1) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.y(991, 13);
                }
                return true;
            }
            setContentViewVisibility(4);
            if (this.A1 != 0) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyNotHookReceiveUI", "last compliance usecase wast not stopped as expected!", null);
            }
            String str2 = s5Var.f136895w;
            String base64Data = s5Var.f136897y;
            mi miVar = new mi(this, str2);
            kotlin.jvm.internal.o.g(base64Data, "base64Data");
            byte[] bArrDecode = Base64.decode(base64Data, 0);
            kotlin.jvm.internal.o.f(bArrDecode, "decode(...)");
            if (!(bArrDecode.length == 0)) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
                iTransmitKvDataCreate.putBinary("half_page_view_data", bArrDecode);
                iTransmitKvDataCreate.putLong("usecase_platform_session", jCurrentTimeMillis);
                mq4.p pVar = (mq4.p) bv4.n0.c(mq4.p.class);
                if (pVar != null) {
                    pVar.startUseCase("complianceHalfPage", iTransmitKvDataCreate, new com.tencent.mm.plugin.wallet_core.utils.y(miVar));
                }
                lValueOf = Long.valueOf(jCurrentTimeMillis);
            }
            this.A1 = lValueOf != null ? lValueOf.longValue() : 0L;
            return true;
        }
        com.tencent.mm.ui.widget.dialog.r3 r3Var4 = this.f137826x;
        if (r3Var4 != null && r3Var4.isShowing()) {
            this.f137826x.dismiss();
        }
        if (i16 != 0 || i17 != 0) {
            return false;
        }
        com.tencent.mm.plugin.luckymoney.model.y5 y5Var2 = (com.tencent.mm.plugin.luckymoney.model.y5) n1Var;
        this.f137828x1 = y5Var2;
        this.f137825w1 = y5Var2.L;
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        int i28 = this.f137828x1.f137018y;
        g0Var.c(11701, 5, Integer.valueOf(i28 == 1 ? 1 : i28 == 0 ? 2 : 0), Integer.valueOf(O6()), 0, 1);
        rf4.k1 k1VarG0 = ((pb0.a3) bv4.n0.c(pb0.a3.class)).Ba().G0(this.U);
        if (k1VarG0 == null) {
            k1VarG0 = new rf4.k1();
        }
        k1VarG0.field_mNativeUrl = this.U;
        com.tencent.mm.plugin.luckymoney.model.y5 y5Var3 = this.f137828x1;
        k1VarG0.field_hbType = y5Var3.f137018y;
        k1VarG0.field_hbStatus = y5Var3.f137012s;
        k1VarG0.field_receiveStatus = y5Var3.f137013t;
        k1VarG0.field_sendId = this.T;
        k1VarG0.field_sender = this.f137830y0;
        ((pb0.a3) bv4.n0.c(pb0.a3.class)).Ba().replace(k1VarG0);
        if (this.f137828x1.f137013t == 2) {
            doSceneProgress(com.tencent.mm.plugin.luckymoney.model.z4.t(this.f137805l1) ? new com.tencent.mm.plugin.luckymoney.model.j5(this.T, 11, 0, this.U, "v1.0") : this.f137811p1 == 3 ? new a23.d(this.T, 11, 0, this.U, "v1.0", this.f137813q1, this.f137815r1, this.f137819t1) : new com.tencent.mm.plugin.luckymoney.model.i5(this.T, 11, 0, this.U, "v1.0"), false);
            ResultReceiver resultReceiver = this.f137817s1;
            if (resultReceiver != null) {
                resultReceiver.send(-1, null);
            }
            return true;
        }
        i13.j.f266223a.a(3);
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.f137828x1.M)) {
            num = 0;
        } else {
            RedEnvSendWithEmoticonClickStruct redEnvSendWithEmoticonClickStruct = new RedEnvSendWithEmoticonClickStruct();
            num = 0;
            redEnvSendWithEmoticonClickStruct.f57017d = 7L;
            redEnvSendWithEmoticonClickStruct.k();
        }
        com.tencent.mm.plugin.luckymoney.model.y5 y5Var4 = this.f137828x1;
        if (y5Var4.A == 1) {
            this.f137804i.setVisibility(8);
        } else {
            com.tencent.mm.plugin.luckymoney.model.z4.b(this.f137804i, y5Var4.f137010q, y5Var4.f137019z);
        }
        String stringExtra2 = getIntent().getStringExtra("key_username");
        if (com.tencent.mm.plugin.luckymoney.model.z4.t(this.f137805l1)) {
            if (nt0.b2.J(stringExtra2)) {
                if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f137828x1.f137019z) && com.tencent.mm.sdk.platformtools.x8.K0(this.f137828x1.f137008o)) {
                    com.tencent.mm.plugin.luckymoney.model.y5 y5Var5 = this.f137828x1;
                    p53.u0 u0Var = (p53.u0) bv4.n0.c(p53.u0.class);
                    String str3 = this.f137828x1.f137019z;
                    ((o53.a) u0Var).getClass();
                    y5Var5.f137008o = nt0.x1.c(str3);
                }
                this.f137806m.setText(this.f137828x1.f137008o);
            } else if (com.tencent.mm.sdk.platformtools.x8.K0(this.f137828x1.f137019z) || !com.tencent.mm.sdk.platformtools.x8.K0(this.f137828x1.f137008o)) {
                com.tencent.mm.plugin.luckymoney.model.z4.E(getContext(), this.f137806m, this.f137828x1.f137008o);
            } else {
                com.tencent.mm.plugin.luckymoney.model.y5 y5Var6 = this.f137828x1;
                p53.u0 u0Var2 = (p53.u0) bv4.n0.c(p53.u0.class);
                String str4 = this.f137828x1.f137019z;
                ((o53.a) u0Var2).getClass();
                y5Var6.f137008o = nt0.x1.c(str4);
                com.tencent.mm.plugin.luckymoney.model.z4.E(getContext(), this.f137806m, getString(R.string.god, this.f137828x1.f137008o));
            }
        } else if (nt0.b2.J(stringExtra2)) {
            this.f137806m.setText(this.f137828x1.f137008o);
        } else {
            com.tencent.mm.plugin.luckymoney.model.y5 y5Var7 = this.f137828x1;
            if (y5Var7.f137018y == 3) {
                com.tencent.mm.plugin.luckymoney.model.z4.E(getContext(), this.f137806m, getString(R.string.goe, this.f137828x1.f137008o));
            } else if (this.f137811p1 != 3) {
                com.tencent.mm.plugin.luckymoney.model.z4.E(getContext(), this.f137806m, getString(R.string.god, this.f137828x1.f137008o));
            } else if (y5Var7.f137009p) {
                rg0.j1.i();
                com.tencent.mm.storage.d3 d3VarF0 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().f0(this.f137828x1.f137019z);
                if (d3VarF0 == null || com.tencent.mm.sdk.platformtools.x8.K0(d3VarF0.h1())) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNotHookReceiveUI", "do get contact: %s", this.f137828x1.f137019z);
                    ((HashSet) this.f137833z1).add(this.f137828x1.f137019z);
                    ((nt0.w6) nt0.x7.a()).a(this.f137828x1.f137019z, "", new kj(this));
                } else {
                    com.tencent.mm.plugin.luckymoney.model.z4.E(getContext(), this.f137806m, getString(R.string.goe, this.f137828x1.f137008o));
                }
            } else {
                com.tencent.mm.plugin.luckymoney.model.z4.E(getContext(), this.f137806m, this.f137828x1.f137008o);
            }
        }
        com.tencent.mm.plugin.luckymoney.model.y5 y5Var8 = this.f137828x1;
        if (y5Var8.f137018y == 1 && y5Var8.f137012s == 4 && !com.tencent.mm.plugin.luckymoney.model.z4.t(this.f137805l1) && this.f137811p1 != 3) {
            g0Var.c(22105, 1);
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f137828x1.M)) {
            if (this.f137825w1 == 1) {
                com.tencent.mm.plugin.luckymoney.model.y5 y5Var9 = this.f137828x1;
                this.Z = y5Var9.M;
                this.f137810p0 = y5Var9.N;
                this.P.setVisibility(0);
                V6(true);
            }
        }
        String stringExtra3 = getIntent().getStringExtra("key_live_error_msg");
        if (!com.tencent.mm.sdk.platformtools.x8.K0(stringExtra3)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNotHookReceiveUI", "live errorMsg: %s", stringExtra3);
        }
        com.tencent.mm.plugin.luckymoney.model.y5 y5Var10 = this.f137828x1;
        if (y5Var10 != null) {
            int i29 = y5Var10.f137012s;
            if (i29 == 5) {
                U6(yc2.l4.f434091n, true);
                yc2.j4[] j4VarArr = yc2.j4.f434053d;
                i26 = 2;
            } else if (y5Var10.f137013t == 1) {
                U6(yc2.l4.f434090m, true);
                yc2.j4[] j4VarArr2 = yc2.j4.f434053d;
                i26 = 1;
            } else if (i29 == 4) {
                U6(yc2.l4.f434089i, true);
                yc2.j4[] j4VarArr3 = yc2.j4.f434053d;
                i26 = 0;
            } else {
                i26 = -1;
            }
            ArrayMap arrayMap = new ArrayMap();
            arrayMap.put("red_packet_err_type", Integer.valueOf(i26));
            if (i26 != -1) {
                ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).hc("finder_live_red_packet_hold_up", this.B, arrayMap, 25561);
            }
        }
        com.tencent.mm.plugin.luckymoney.model.y5 y5Var11 = this.f137828x1;
        if (y5Var11.f137013t == 1 || (i19 = y5Var11.f137012s) == 4 || i19 == 5 || i19 == 1 || !com.tencent.mm.sdk.platformtools.x8.K0(stringExtra3)) {
            this.f137809p.setVisibility(8);
            this.f137812q.setVisibility(8);
            if (com.tencent.mm.sdk.platformtools.x8.K0(stringExtra3)) {
                if (com.tencent.mm.sdk.platformtools.x8.K0(this.f137828x1.f137015v)) {
                    this.f137807n.setVisibility(8);
                } else {
                    this.f137807n.setText(this.f137828x1.f137015v);
                    this.f137807n.setVisibility(0);
                }
                if (com.tencent.mm.sdk.platformtools.x8.K0(this.f137828x1.f137014u)) {
                    this.f137808o.setVisibility(8);
                } else {
                    this.f137808o.setText(this.f137828x1.f137014u);
                    this.f137808o.setVisibility(0);
                    this.f137808o.setSingleLine(false);
                }
            } else {
                this.f137807n.setText(stringExtra3);
                this.f137807n.setVisibility(0);
                this.f137808o.setVisibility(8);
            }
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f137814r.getLayoutParams();
            layoutParams.bottomMargin = com.tencent.mm.sdk.platformtools.j.d(getContext(), 30.0f);
            this.f137814r.setLayoutParams(layoutParams);
            ResultReceiver resultReceiver2 = this.f137817s1;
            if (resultReceiver2 != null) {
                resultReceiver2.send(1, null);
            }
            z16 = true;
        } else {
            if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f137828x1.f137014u)) {
                this.f137807n.setText(this.f137828x1.f137014u);
                this.f137807n.setVisibility(0);
            }
            if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f137828x1.f137016w)) {
                com.tencent.mm.plugin.luckymoney.model.z4.E(getContext(), this.f137808o, this.f137828x1.f137016w);
                this.f137808o.setVisibility(0);
                this.f137807n.setVisibility(8);
            }
            N6(this.f137809p, "finder_live_red_packet_open");
            this.f137809p.setOnClickListener(new lj(this, new xc3.m(this.f137809p, "ce_open_lm", "<LuckyMoney>")));
            z16 = false;
        }
        if ((nt0.w1.s().equals(this.V) || (((i18 = (y5Var = this.f137828x1).f137018y) == 1 && y5Var.f137012s == 4) || (i18 == 3 && y5Var.f137012s == 4))) && com.tencent.mm.sdk.platformtools.x8.K0(stringExtra3)) {
            if (this.f137828x1.f137018y == 1) {
                this.f137818t.setText(R.string.gk1);
            }
            N6(this.f137814r, "red_packet_check_detail");
            View view = this.f137814r;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            num2 = num;
            arrayList2.add(num2);
            Collections.reverse(arrayList2);
            ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNotHookReceiveUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNotHookReceiveUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f137814r.setOnClickListener(new ii(this, z16));
            this.f137816s.setVisibility(8);
        } else {
            num2 = num;
            View view2 = this.f137814r;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view2, arrayList3.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNotHookReceiveUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNotHookReceiveUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f137816s.setVisibility(8);
        }
        if (nt0.b2.J(stringExtra2)) {
            com.tencent.mm.plugin.luckymoney.model.y5 y5Var12 = this.f137828x1;
            if (y5Var12.Q == null) {
                y5Var12.Q = new com.tencent.mm.plugin.luckymoney.model.e6();
            }
        }
        if (this.f137828x1.Q != null) {
            String stringExtra4 = getIntent().getStringExtra("key_receive_envelope_url");
            String stringExtra5 = getIntent().getStringExtra("key_receive_envelope_md5");
            String stringExtra6 = getIntent().getStringExtra("key_receive_envelope_widget_url");
            String stringExtra7 = getIntent().getStringExtra("key_receive_envelope_widget_md5");
            String stringExtra8 = getIntent().getStringExtra("key_receive_envelope_dynamic_url");
            String stringExtra9 = getIntent().getStringExtra("key_receive_envelope_dynamic_md5");
            int intExtra = getIntent().getIntExtra("key_receive_envelope_dynamic_type", 0);
            String stringExtra10 = getIntent().getStringExtra("key_receive_envelope_atmosphere_dynamic_url");
            if (!com.tencent.mm.sdk.platformtools.x8.K0(stringExtra4)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNotHookReceiveUI", "use bubble xml content", null);
                com.tencent.mm.plugin.luckymoney.model.e6 e6Var = this.f137828x1.Q;
                if (e6Var.f136600a == null) {
                    e6Var.f136600a = new em3();
                }
                this.f137828x1.Q.f136600a.f398299g = new fm3();
                fm3 fm3Var = this.f137828x1.Q.f136600a.f398299g;
                fm3Var.f399169f = stringExtra4;
                fm3Var.f399172i = stringExtra5;
                fm3Var.f399175o = stringExtra6;
                fm3Var.f399176p = stringExtra7;
                fm3Var.f399184x = stringExtra8;
                fm3Var.B = stringExtra9;
                fm3Var.D = intExtra;
                fm3Var.F = stringExtra10;
            }
            R6(this.f137828x1.Q.f136600a);
        } else {
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f137803h.getLayoutParams();
            if (com.tencent.mm.sdk.platformtools.x8.K0(this.Z)) {
                layoutParams2.topMargin = com.tencent.mm.sdk.platformtools.j.d(getContext(), 118.0f);
            } else {
                layoutParams2.topMargin = com.tencent.mm.sdk.platformtools.j.d(getContext(), 88.0f);
            }
            float f16 = js4.e.f284028g;
            if (f16 != 1.0f) {
                layoutParams2.topMargin = (int) (layoutParams2.topMargin / f16);
            }
            this.f137803h.setLayoutParams(layoutParams2);
        }
        AppCompatActivity activity = getContext();
        kotlin.jvm.internal.o.g(activity, "activity");
        bo boVar = (bo) d05.z.f207384a.a(activity).a(bo.class);
        TextView textView = this.f137806m;
        TextView textView2 = this.f137807n;
        TextView textView3 = this.f137808o;
        TextView textView4 = this.f137818t;
        String stringExtra11 = boVar.getIntent().getStringExtra("key_receive_envelope_url");
        if (stringExtra11 == null || stringExtra11.length() == 0) {
            af0.c.b("MicroMsg.LuckyMoneyReceiveUIC", "envelopeUrl is null", new Object[0]);
        } else {
            com.tencent.mm.ui.oj.o0(textView != null ? textView.getPaint() : null, 0.8f);
            com.tencent.mm.ui.oj.o0(textView2 != null ? textView2.getPaint() : null, 0.8f);
            com.tencent.mm.ui.oj.o0(textView3 != null ? textView3.getPaint() : null, 0.8f);
            int color = Color.parseColor("#FA755411");
            if (textView != null) {
                textView.setShadowLayer(12.0f, 0.0f, 0.0f, color);
            }
            if (textView2 != null) {
                textView2.setShadowLayer(12.0f, 0.0f, 0.0f, color);
            }
            if (textView3 != null) {
                textView3.setShadowLayer(12.0f, 0.0f, 0.0f, color);
            }
            if (textView != null) {
                textView.setTextColor(boVar.getResources().getColor(R.color.ail));
            }
            if (textView2 != null) {
                textView2.setTextColor(boVar.getResources().getColor(R.color.ail));
            }
            if (textView3 != null) {
                textView3.setTextColor(boVar.getResources().getColor(R.color.aik));
            }
            if (textView4 != null) {
                textView4.setTextColor(boVar.getResources().getColor(R.color.ail));
            }
            if (textView4 != null) {
                textView4.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, boVar.getResources().getDrawable(R.drawable.d2e), (Drawable) null);
            }
        }
        if (this.f137811p1 == 3) {
            this.N.setBackgroundResource(R.drawable.amc);
            com.tencent.mm.ui.oj.m0(this, getResources().getColor(R.color.UN_BW_0_Alpha_0_3));
            View viewFindViewById = findViewById(R.id.j5q);
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(viewFindViewById, arrayList4.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNotHookReceiveUI", "setActivityBg", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNotHookReceiveUI", "setActivityBg", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else if (com.tencent.mm.ui.oj.C()) {
            this.N.setBackgroundResource(R.color.BW_0_Alpha_0_8);
            com.tencent.mm.ui.oj.m0(this, getResources().getColor(R.color.BW_0_Alpha_0_8));
        } else {
            this.N.setBackgroundResource(R.color.x8);
            com.tencent.mm.ui.oj.m0(this, getResources().getColor(R.color.x8));
        }
        View contentView = getContentView();
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add(num2);
        Collections.reverse(arrayList5);
        ie0.a.d(contentView, arrayList5.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNotHookReceiveUI", "setActivityBg", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        contentView.setVisibility(((Integer) arrayList5.get(0)).intValue());
        ie0.a.f(contentView, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNotHookReceiveUI", "setActivityBg", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view3 = this.f137824w;
        ArrayList arrayList6 = new ArrayList();
        arrayList6.add(num2);
        Collections.reverse(arrayList6);
        ie0.a.d(view3, arrayList6.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNotHookReceiveUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList6.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNotHookReceiveUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        com.tencent.mm.plugin.luckymoney.model.z4.A(this.f137824w);
        return true;
    }

    public void showLoading() {
        this.f137826x = tw4.e1.N(getContext(), null, 3, R.style.i6, getString(R.string.ggc), true, true, new hj(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(bo.class);
    }
}
