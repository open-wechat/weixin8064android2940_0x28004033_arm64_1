package lu2;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.game.autogen.chatroom.ChatroomJumpInfo;
import com.tencent.mm.plugin.game.autogen.chatroom.ChatroomMsgPack;
import com.tencent.mm.plugin.game.autogen.chatroom.JumpInfo;
import com.tencent.mm.plugin.game.autogen.chatroom.MsgOptions;
import com.tencent.mm.plugin.game.autogen.chatroom.TopicInfo;
import com.tencent.mm.plugin.game.autogen.chatroom.VoteInfo;
import com.tencent.mm.repairer.config.global.RepairerConfigRfxChatSwitch;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.MMNeat7extView;
import com.tencent.mm.ui.widget.dialog.i1;
import com.tencent.mm.view.MMPAGView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import rg0.j1;
import tw4.g4;

/* loaded from: classes9.dex */
public class x extends h3 {
    public final MMNeat7extView A;
    public final ViewGroup B;
    public final ProgressBar C;
    public final ImageView D;
    public final ViewGroup E;
    public final ViewGroup F;
    public final TextView G;
    public final TextView H;
    public final ImageView I;

    /* renamed from: J */
    public final FrameLayout f300706J;
    public final TextView K;
    public final ImageView L;
    public du2.h M;
    public du2.h N;
    public JumpInfo P;
    public ChatroomJumpInfo Q;
    public long R;
    public String S;
    public final Map T;
    public long U;
    public String V;
    public List W;
    public int X;
    public long Y;

    /* renamed from: d */
    public final View f300707d;

    /* renamed from: e */
    public final TextView f300708e;

    /* renamed from: f */
    public final int f300709f;

    /* renamed from: g */
    public final Context f300710g;

    /* renamed from: h */
    public final long f300711h;

    /* renamed from: i */
    public final long f300712i;

    /* renamed from: m */
    public ChatroomMsgPack f300713m;

    /* renamed from: n */
    public final ViewGroup f300714n;

    /* renamed from: o */
    public final View f300715o;

    /* renamed from: p */
    public final ImageView f300716p;

    /* renamed from: q */
    public final MMPAGView f300717q;

    /* renamed from: r */
    public final ImageView f300718r;

    /* renamed from: s */
    public final TextView f300719s;

    /* renamed from: t */
    public final TextView f300720t;

    /* renamed from: u */
    public final View f300721u;

    /* renamed from: v */
    public final ImageView f300722v;

    /* renamed from: w */
    public final TextView f300723w;

    /* renamed from: x */
    public final ViewGroup f300724x;

    /* renamed from: y */
    public final ViewGroup f300725y;

    /* renamed from: z */
    public final ViewGroup f300726z;

    public x(View view, int i16) {
        super(view);
        this.R = -1L;
        this.T = new HashMap();
        this.U = 0L;
        this.Y = -1L;
        this.f300707d = view.findViewById(R.id.k9q);
        this.f300708e = (TextView) view.findViewById(R.id.jub);
        ViewGroup viewGroup = (ViewGroup) view.findViewById(R.id.jtd);
        Context context = view.getContext();
        this.f300710g = context;
        Activity activity = (Activity) context;
        this.f300711h = activity.getIntent().getLongExtra("game_report_sourceid", 0L);
        this.f300712i = activity.getIntent().getLongExtra("game_report_ssid", 0L);
        Map map = bu2.x.f18086a;
        int i17 = i16 != 10003 ? i16 != 10004 ? 1 : 3 : 2;
        this.f300709f = i17;
        if (i17 == 1) {
            LayoutInflater.from(context).inflate(R.layout.ber, viewGroup, true);
            this.f300714n = (ViewGroup) view.findViewById(R.id.bfr);
            this.f300715o = view.findViewById(R.id.oup);
            this.f300716p = (ImageView) view.findViewById(R.id.hoe);
            MMPAGView mMPAGView = (MMPAGView) view.findViewById(R.id.o7g);
            this.f300717q = mMPAGView;
            mMPAGView.o(qy1.d.g().c(new RepairerConfigRfxChatSwitch()) == 1);
            this.f300718r = (ImageView) view.findViewById(R.id.ov4);
            this.f300719s = (TextView) view.findViewById(R.id.ouw);
            this.f300720t = (TextView) view.findViewById(R.id.ov8);
            this.f300721u = view.findViewById(R.id.ov0);
            this.f300722v = (ImageView) view.findViewById(R.id.ouz);
            this.f300723w = (TextView) view.findViewById(R.id.ov1);
            this.f300724x = (ViewGroup) view.findViewById(R.id.cgh);
            this.f300725y = (ViewGroup) view.findViewById(R.id.jtn);
            this.f300726z = (ViewGroup) view.findViewById(R.id.beu);
            MMNeat7extView mMNeat7extView = (MMNeat7extView) view.findViewById(R.id.bev);
            this.A = mMNeat7extView;
            mMNeat7extView.setTextColor(Color.parseColor("#7D90A9"));
            this.B = (ViewGroup) view.findViewById(R.id.jtc);
            this.C = (ProgressBar) view.findViewById(R.id.jtl);
            this.D = (ImageView) view.findViewById(R.id.jtk);
            this.E = (ViewGroup) view.findViewById(R.id.jte);
            this.f300706J = (FrameLayout) view.findViewById(R.id.dy4);
            this.K = (TextView) view.findViewById(R.id.dy2);
            this.L = (ImageView) view.findViewById(R.id.dy0);
            this.F = (ViewGroup) view.findViewById(R.id.glg);
            this.G = (TextView) view.findViewById(R.id.omw);
            this.H = (TextView) view.findViewById(R.id.omx);
            this.I = (ImageView) view.findViewById(R.id.hll);
        } else if (i17 == 2) {
            LayoutInflater.from(context).inflate(R.layout.bew, viewGroup, true);
            this.f300714n = (ViewGroup) view.findViewById(R.id.bfs);
        } else if (i17 == 3) {
            LayoutInflater.from(context).inflate(R.layout.bev, viewGroup, true);
            this.f300714n = (ViewGroup) view.findViewById(R.id.bfq);
        }
        z(this.f300714n);
    }

    public static void h(x xVar, long j16, boolean z16) throws JSONException {
        xVar.getClass();
        int i16 = z16 ? 11 : 12;
        Context context = xVar.f300710g;
        i1 i1Var = new i1(context, 1, true);
        i1Var.f198461i = new i0(xVar, z16);
        i1Var.f198469q = new j0(xVar, j16, z16, i16);
        i1Var.A = new l0(xVar, i16);
        i1Var.s(true);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.bht, (ViewGroup) null);
        ((TextView) viewInflate.findViewById(R.id.mty)).setText(z16 ? R.string.iiv : R.string.aqc);
        i1Var.r(viewInflate, false);
        i1Var.u();
        xVar.x(i16, 1);
    }

    public void A() {
        ImageView imageView;
        GradientDrawable gradientDrawable;
        ChatroomMsgPack chatroomMsgPack = this.f300713m;
        if (chatroomMsgPack == null || (imageView = this.f300718r) == null) {
            return;
        }
        bu2.m mVar = (bu2.m) ((HashMap) this.T).get(chatroomMsgPack.from_username);
        if (mVar == null || x8.K0(mVar.f18072a)) {
            imageView.setVisibility(8);
            return;
        }
        aw2.y.a().e(imageView, mVar.f18072a, null, null);
        com.tencent.mm.plugin.game.autogen.chatroom.Color color = mVar.f18073b;
        if (color != null) {
            String str = color.dark_color;
            if (str == null) {
                str = "";
            }
            Integer numL = bu2.y.l(str);
            if (numL != null && (gradientDrawable = (GradientDrawable) imageView.getBackground()) != null) {
                gradientDrawable.setColor(numL.intValue());
            }
        }
        imageView.setVisibility(0);
    }

    public void i(VoteInfo voteInfo) {
        ViewGroup viewGroup = this.E;
        if (voteInfo == null) {
            viewGroup.setVisibility(8);
            return;
        }
        if (voteInfo.show_type != 2) {
            viewGroup.setVisibility(8);
            return;
        }
        viewGroup.setVisibility(0);
        boolean zL0 = x8.L0(voteInfo.latest_voter_username_list);
        Context context = this.f300710g;
        FrameLayout frameLayout = this.f300706J;
        if (zL0) {
            frameLayout.setVisibility(8);
        } else {
            frameLayout.setVisibility(0);
            frameLayout.removeAllViews();
            for (int i16 = 0; i16 < voteInfo.latest_voter_username_list.size(); i16++) {
                String str = voteInfo.latest_voter_username_list.get(i16);
                View viewInflate = LayoutInflater.from(context).inflate(R.layout.acg, (ViewGroup) frameLayout, false);
                x05.a.a((ImageView) viewInflate.findViewById(R.id.dy5), str);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                layoutParams.leftMargin = is4.a.b(context, 12) * i16;
                frameLayout.addView(viewInflate, 0, layoutParams);
            }
        }
        boolean z16 = voteInfo.voted_by_me;
        TextView textView = this.K;
        ImageView imageView = this.L;
        if (z16) {
            textView.setTextColor(context.getResources().getColor(R.color.al));
            imageView.setVisibility(0);
            imageView.setImageResource(R.raw.icons_filled_game_favour);
        } else {
            textView.setTextColor(context.getResources().getColor(R.color.BW_100_Alpha_0_3));
            imageView.setVisibility(0);
            imageView.setImageResource(R.raw.icons_filled_game_no_favour);
        }
        imageView.setTag(voteInfo);
        textView.setText(voteInfo.desc);
        imageView.setOnClickListener(new c0(this));
    }

    public void j(ChatroomMsgPack chatroomMsgPack) {
    }

    public void k(final TopicInfo topicInfo, final long j16, boolean z16) {
        ViewGroup viewGroup = this.F;
        if (topicInfo == null) {
            viewGroup.setVisibility(8);
            return;
        }
        viewGroup.setVisibility(0);
        boolean z17 = topicInfo.has_publish;
        TextView textView = this.G;
        ImageView imageView = this.I;
        TextView textView2 = this.H;
        if (!z17) {
            if (z16) {
                viewGroup.setClickable(true);
                viewGroup.setOnClickListener(new View.OnClickListener() { // from class: lu2.x$$f
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        x xVar = this.f300733d;
                        xVar.getClass();
                        ArrayList arrayList = new ArrayList();
                        long j17 = j16;
                        arrayList.add(Long.valueOf(j17));
                        arrayList.add(view);
                        Object[] array = arrayList.toArray();
                        arrayList.clear();
                        ie0.a.b("com/tencent/mm/plugin/game/chatroom/piece/GameChatItemVH", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", xVar, array);
                        j1.d().g(new eu2.r(xVar.S, j17));
                        com.tencent.mm.game.report.f fVar = com.tencent.mm.game.report.g.f64197a;
                        long j18 = xVar.f300712i;
                        long j19 = xVar.f300711h;
                        ChatroomMsgPack chatroomMsgPack = xVar.f300713m;
                        fVar.g(22L, 2L, j18, j19, chatroomMsgPack.seq, chatroomMsgPack.from_username, 0L, xVar.X);
                        ie0.a.h(xVar, "com/tencent/mm/plugin/game/chatroom/piece/GameChatItemVH", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                    }
                });
            } else {
                viewGroup.setClickable(false);
            }
            imageView.setVisibility(8);
            textView.setText(p(topicInfo.left_desc, z16, false));
            textView2.setVisibility(8);
            return;
        }
        viewGroup.setClickable(true);
        viewGroup.setOnClickListener(new View.OnClickListener() { // from class: lu2.x$$e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                x xVar = this.f300731d;
                xVar.getClass();
                ArrayList arrayList = new ArrayList();
                TopicInfo topicInfo2 = topicInfo;
                arrayList.add(topicInfo2);
                arrayList.add(view);
                Object[] array = arrayList.toArray();
                arrayList.clear();
                ie0.a.b("com/tencent/mm/plugin/game/chatroom/piece/GameChatItemVH", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", xVar, array);
                if (!x8.K0(topicInfo2.content_url)) {
                    com.tencent.mm.plugin.game.commlib.util.n.b(xVar.f300710g, topicInfo2.content_url, -1, false, "");
                    com.tencent.mm.game.report.f fVar = com.tencent.mm.game.report.g.f64197a;
                    long j17 = xVar.f300712i;
                    long j18 = xVar.f300711h;
                    ChatroomMsgPack chatroomMsgPack = xVar.f300713m;
                    fVar.g(22L, 2L, j17, j18, chatroomMsgPack.seq, chatroomMsgPack.from_username, 0L, xVar.X);
                }
                ie0.a.h(xVar, "com/tencent/mm/plugin/game/chatroom/piece/GameChatItemVH", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            }
        });
        if (x8.K0(topicInfo.right_desc)) {
            textView2.setVisibility(8);
        } else {
            textView2.setText(topicInfo.right_desc);
            textView2.setVisibility(0);
        }
        textView.setText(p(topicInfo.left_desc, z16, true));
        imageView.setVisibility(0);
    }

    public boolean l() {
        return this instanceof o;
    }

    public final void n(boolean z16) {
        ImageView view = this.f300716p;
        if (view == null) {
            return;
        }
        HashMap map = e1.f300638a;
        kotlin.jvm.internal.o.g(view, "view");
        view.performHapticFeedback(1, 3);
        view.setAlpha(0.5f);
        view.postDelayed(new o0(this, z16), 200L);
        view.postDelayed(new p0(this), 230L);
    }

    public View o(ViewGroup viewGroup) {
        return null;
    }

    public final SpannableString p(String str, boolean z16, boolean z17) {
        Context context = this.f300710g;
        if (z17) {
            if (x8.K0(str)) {
                str = context.getString(R.string.fl_);
            }
        } else {
            if (z16) {
                String string = context.getString(R.string.fl7);
                SpannableString spannableString = new SpannableString(string + ", " + context.getString(R.string.fl8));
                spannableString.setSpan(new ForegroundColorSpan(context.getColor(R.color.Link_100)), 0, string.length(), 18);
                return spannableString;
            }
            str = context.getString(R.string.fl6);
        }
        return new SpannableString(str);
    }

    public void q() {
        MsgOptions msgOptions;
        ChatroomMsgPack chatroomMsgPack = this.f300713m;
        if (chatroomMsgPack == null || chatroomMsgPack.seq != this.R || this.f300709f == 3) {
            return;
        }
        if (chatroomMsgPack == null || (msgOptions = chatroomMsgPack.msg_options) == null || msgOptions.bg_type != 2) {
            this.f300714n.setBackgroundColor(this.f300710g.getResources().getColor(R.color.BW_100_Alpha_0_1));
        } else {
            this.f300714n.setBackgroundColor(bu2.y.l("#665A33").intValue());
        }
        rd5.u0 u0Var = rd5.t0.f344539d;
        r0 r0Var = new r0(this);
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.z(r0Var, 3000L, false);
    }

    public boolean r() {
        return bu2.y.e(this.S).f18036a;
    }

    public void s(g4 g4Var) {
    }

    public void v(View view) {
    }

    public void w(int i16) {
    }

    public final void x(int i16, int i17) throws JSONException {
        if (this.f300713m != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                ViewGroup viewGroup = this.E;
                jSONObject.put("lightup", viewGroup != null && viewGroup.getVisibility() == 0);
            } catch (JSONException unused) {
            }
            long j16 = this.f300712i;
            long j17 = this.f300711h;
            ChatroomMsgPack chatroomMsgPack = this.f300713m;
            com.tencent.mm.game.report.g.f64197a.h(i16, 2L, j16, j17, chatroomMsgPack.seq, chatroomMsgPack.from_username, i17, this.X, jSONObject.toString());
        }
    }

    public final void y() {
        du2.h hVar;
        MsgOptions msgOptions;
        if (this.f300709f == 3) {
            return;
        }
        ChatroomMsgPack chatroomMsgPack = this.f300713m;
        ViewGroup viewGroup = this.f300714n;
        if (chatroomMsgPack != null && (msgOptions = chatroomMsgPack.msg_options) != null && msgOptions.bg_type == 2) {
            viewGroup.setBackgroundColor(bu2.y.l("#665A33").intValue());
            return;
        }
        Context context = this.f300710g;
        if (chatroomMsgPack != null && (hVar = this.N) != null) {
            String str = chatroomMsgPack.from_username;
            boolean z16 = x8.f182599a;
            if (str == null) {
                str = "";
            }
            String str2 = ((hu2.e) hVar).field_userName;
            if (str.equals(str2 != null ? str2 : "")) {
                viewGroup.setBackgroundColor(context.getResources().getColor(R.color.BW_100_Alpha_0_1));
                return;
            }
        }
        viewGroup.setBackgroundColor(context.getResources().getColor(R.color.UN_BW_0_Alpha_0_3));
    }

    public final void z(View view) {
        if (view == null) {
            return;
        }
        d0 d0Var = new d0(this, view.getContext(), view);
        d0Var.C = true;
        d0Var.i(view, new e0(this), new f0(this));
    }
}
