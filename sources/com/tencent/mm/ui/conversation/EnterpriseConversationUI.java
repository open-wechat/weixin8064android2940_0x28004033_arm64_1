package com.tencent.mm.ui.conversation;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Point;
import android.os.Bundle;
import android.text.format.Time;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.conversation.BaseConversationUI;
import com.tencent.mm.ui.conversation.presenter.BaseBizConversationUI;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import wq4.wc;

/* loaded from: classes7.dex */
public class EnterpriseConversationUI extends BaseBizConversationUI {

    /* renamed from: g, reason: collision with root package name */
    public View f194404g;

    public static class EnterpriseConversationFmUI extends BaseConversationUI.BaseConversationFmUI implements ht4.x0 {

        /* renamed from: d, reason: collision with root package name */
        public String f194405d;

        /* renamed from: g, reason: collision with root package name */
        public TextView f194408g;

        /* renamed from: h, reason: collision with root package name */
        public ListView f194409h;

        /* renamed from: i, reason: collision with root package name */
        public q7 f194410i;

        /* renamed from: n, reason: collision with root package name */
        public String f194412n;

        /* renamed from: p, reason: collision with root package name */
        public com.tencent.mm.sdk.platformtools.q3 f194414p;

        /* renamed from: w, reason: collision with root package name */
        public int f194421w;

        /* renamed from: x, reason: collision with root package name */
        public p05.i f194422x;

        /* renamed from: y, reason: collision with root package name */
        public p05.u f194423y;

        /* renamed from: e, reason: collision with root package name */
        public LinearLayout f194406e = null;

        /* renamed from: f, reason: collision with root package name */
        public View f194407f = null;

        /* renamed from: m, reason: collision with root package name */
        public String f194411m = null;

        /* renamed from: o, reason: collision with root package name */
        public int f194413o = 0;

        /* renamed from: q, reason: collision with root package name */
        public boolean f194415q = false;

        /* renamed from: r, reason: collision with root package name */
        public long f194416r = 0;

        /* renamed from: s, reason: collision with root package name */
        public long f194417s = 0;

        /* renamed from: t, reason: collision with root package name */
        public int f194418t = -2;

        /* renamed from: u, reason: collision with root package name */
        public long f194419u = 0;

        /* renamed from: v, reason: collision with root package name */
        public String f194420v = null;

        /* renamed from: z, reason: collision with root package name */
        public final bu0.p f194424z = new n4(this);

        public static p05.v O(EnterpriseConversationFmUI enterpriseConversationFmUI, p7 p7Var) {
            enterpriseConversationFmUI.getClass();
            if (p7Var == null) {
                return null;
            }
            int i16 = p7Var.f195084a;
            if (i16 == 0 && p7Var.f195087d != null) {
                if (enterpriseConversationFmUI.f194422x == null) {
                    enterpriseConversationFmUI.f194422x = new p05.i(enterpriseConversationFmUI.f194346ui, new j4(enterpriseConversationFmUI));
                }
                return enterpriseConversationFmUI.f194422x;
            }
            if (i16 != 1 || p7Var.f195086c == null) {
                return null;
            }
            if (enterpriseConversationFmUI.f194423y == null) {
                enterpriseConversationFmUI.f194423y = new p05.u(enterpriseConversationFmUI.f194346ui, enterpriseConversationFmUI.f194412n);
            }
            return enterpriseConversationFmUI.f194423y;
        }

        public final void P() {
            int iA = com.tencent.mm.ui.z3.a(getContext(), this.f194412n);
            this.f194413o = iA;
            if (iA == 2 && this.f194406e == null) {
                LinearLayout linearLayout = (LinearLayout) findViewById(R.id.atj);
                this.f194406e = linearLayout;
                ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
                layoutParams.height = is4.a.h(getContext(), R.dimen.f36442b2);
                this.f194406e.setLayoutParams(layoutParams);
                this.f194407f = ad.b(getContext()).inflate(R.layout.a9a, (ViewGroup) this.f194406e, false);
                float fQ = is4.a.q(getContext());
                CdnImageView cdnImageView = (CdnImageView) this.f194407f.findViewById(R.id.h6y);
                int i16 = (int) (fQ * cdnImageView.getLayoutParams().height);
                cdnImageView.getLayoutParams().height = i16;
                cdnImageView.getLayoutParams().width = i16;
                cdnImageView.requestLayout();
                TextView textView = (TextView) this.f194407f.findViewById(R.id.odf);
                bu0.q qVarIa = bu0.x2.Ia();
                bu0.x2.Ia();
                String strG0 = qVarIa.G0(0);
                if (strG0 == null || strG0.length() <= 0) {
                    textView.setText(R.string.c1o);
                } else {
                    textView.setText(strG0);
                }
                int iO0 = bu0.x2.Ia().O0();
                if (iO0 != 0) {
                    textView.setTextColor(iO0);
                }
                bu0.x2.Ia().getClass();
                if (bu0.q.f17916g == null) {
                    bu0.q.f17916g = new wc();
                }
                String str = bu0.q.f17916g.f413282g;
                if (str != null && str.length() > 0) {
                    cdnImageView.setUrl(str);
                }
                com.tencent.mm.ui.z3.e(this.f194412n, 1, 2);
                this.f194406e.addView(this.f194407f);
                this.f194407f.setOnClickListener(new r4(this));
                Activity context = getContext();
                String str2 = this.f194412n;
                if (com.tencent.mm.pluginsdk.model.app.k1.f(context, "com.tencent.wework")) {
                    com.tencent.mm.ui.z3.f(str2, 4, 3);
                } else {
                    com.tencent.mm.ui.z3.f(str2, 5, 3);
                }
                com.tencent.mm.ui.z3.d(getContext(), this.f194412n);
            }
            LinearLayout linearLayout2 = this.f194406e;
            if (linearLayout2 != null) {
                if (this.f194413o != 2) {
                    linearLayout2.setVisibility(8);
                    return;
                }
                linearLayout2.setVisibility(0);
                bu0.m mVarX0 = bu0.x2.Ia().x0(this.f194412n);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13656, Integer.valueOf(mVarX0 != null ? mVarX0.field_qyUin : 0), Integer.valueOf(mVarX0 != null ? mVarX0.field_userUin : 0), 6, 3, Long.valueOf(mVarX0 != null ? mVarX0.field_wwCorpId : 0L), Long.valueOf(mVarX0 != null ? mVarX0.field_wwUserVid : 0L));
            }
        }

        public final void S() {
            if (this.f194410i == null) {
                return;
            }
            com.tencent.mm.sdk.platformtools.q3 q3Var = this.f194414p;
            if (q3Var == null) {
                this.f194414p = new m4(this);
            } else {
                q3Var.removeMessages(1);
            }
            this.f194414p.sendEmptyMessageDelayed(1, 500L);
        }

        @Override // ht4.x0
        public void g(int i16, ht4.y0 y0Var, Object obj) {
        }

        @Override // com.tencent.mm.ui.conversation.BaseConversationUI.BaseConversationFmUI, com.tencent.mm.ui.MMFragment
        public int getLayoutId() {
            return R.layout.a9_;
        }

        @Override // com.tencent.mm.ui.conversation.BaseConversationUI.BaseConversationFmUI
        public String getUserName() {
            return this.f194412n;
        }

        @Override // androidx.fragment.app.Fragment
        public void onActivityCreated(Bundle bundle) {
            super.onActivityCreated(bundle);
            this.f194412n = thisActivity().getIntent().getStringExtra("enterprise_biz_name");
            this.f194405d = thisActivity().getIntent().getStringExtra("enterprise_biz_display_name");
            this.f194421w = thisActivity().getIntent().getIntExtra("enterprise_from_scene", 5);
            setMMTitle(this.f194405d);
            this.f194409h = (ListView) findViewById(R.id.odk);
            TextView textView = (TextView) findViewById(R.id.dfo);
            this.f194408g = textView;
            textView.setText(R.string.c1a);
            setBackBtn(new o4(this));
            setToTop(new p4(this));
            if (bu0.z.b(this.f194412n) != null) {
                P();
                if (this.f194412n != null) {
                    bu0.x2.Ia().g1(this.f194412n, new q4(this));
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.EnterpriseConversationUI", "update father attr from svr bizName:%s", this.f194412n);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.EnterpriseConversationUI", "bizName is null!!!", null);
                }
                addIconOptionMenu(1, R.string.jzr, R.raw.actionbar_icon_dark_search, new s4(this));
                addIconOptionMenu(2, R.string.f45790cl, R.raw.actionbar_icon_dark_add, new p05.n(this.f194346ui, this.f194412n));
                q7 q7Var = new q7(thisActivity(), this.f194412n, new t4(this));
                this.f194410i = q7Var;
                q7Var.f195148q.getClass();
                q7Var.f195149r.getClass();
                q7 q7Var2 = this.f194410i;
                q7Var2.f195148q.getClass();
                q7Var2.f195149r.getClass();
                q7 q7Var3 = this.f194410i;
                q7Var3.f195148q.getClass();
                q7Var3.f195149r.getClass();
                this.f194409h.setAdapter((ListAdapter) this.f194410i);
                this.f194409h.setOnItemClickListener(new i4(this));
                Point point = new Point();
                this.f194409h.setOnTouchListener(new k4(this, point));
                this.f194409h.setOnItemLongClickListener(new l4(this, point));
            }
            this.f194416r = System.currentTimeMillis() / 1000;
            com.tencent.mm.storage.p3 p3VarP = ((com.tencent.mm.storage.q3) nt0.n8.b().s()).p(this.f194412n);
            if (p3VarP != null) {
                int iG1 = p3VarP.g1();
                this.f194418t = iG1;
                if (iG1 == 0 && p3VarP.i1() > 0) {
                    this.f194418t = -1;
                }
                this.f194419u = p3VarP.F0() / 1000;
                this.f194420v = p3VarP.S0() != 1 ? p3VarP.I0() : null;
            }
            bu0.x2.Ia().f17918e.a(this.f194424z, thisActivity().getMainLooper());
            ((ht4.y0) nt0.n8.b().s()).a(this);
            ((ht4.y0) nt0.n8.b().r()).a(this);
            S();
        }

        @Override // androidx.fragment.app.Fragment
        public void onActivityResult(int i16, int i17, Intent intent) {
            super.onActivityResult(i16, i17, intent);
            if (i16 == 1 && i17 == -1 && intent != null) {
                String stringExtra = intent.getStringExtra("be_send_card_name");
                String stringExtra2 = intent.getStringExtra("received_card_name");
                boolean booleanExtra = intent.getBooleanExtra("Is_Chatroom", false);
                String stringExtra3 = intent.getStringExtra("custom_send_text");
                ((b45.u5) p53.s1.a()).ga(stringExtra, stringExtra2, booleanExtra, null);
                ((b45.u5) p53.s1.a()).ma(stringExtra3, stringExtra2);
                com.tencent.mm.ui.widget.snackbar.j.b(getContext().getString(R.string.f_p), null, thisActivity(), null, null);
            }
        }

        @Override // com.tencent.mm.ui.conversation.BaseConversationUI.BaseConversationFmUI, com.tencent.mm.ui.MMFragment, com.tencent.mm.ui.FragmentActivitySupport, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
        public void onDestroy() {
            bu0.q qVarIa = bu0.x2.Ia();
            bu0.p pVar = this.f194424z;
            ht4.t0 t0Var = qVarIa.f17918e;
            if (t0Var != null) {
                t0Var.j(pVar);
            }
            if (rg0.j1.a()) {
                ((ht4.y0) nt0.n8.b().s()).e(this);
                ((ht4.y0) nt0.n8.b().r()).e(this);
            }
            q7 q7Var = this.f194410i;
            if (q7Var != null) {
                h4 h4Var = q7Var.f195148q;
                h4Var.C.d();
                HashMap map = h4Var.f194837r;
                if (map != null) {
                    map.clear();
                    h4Var.f194837r = null;
                }
                h4Var.c();
                h4Var.f196428h = null;
                ((ht4.y0) nt0.n8.b().s()).e(h4Var);
                xw4.m mVar = q7Var.f195149r;
                HashMap map2 = mVar.f428097z;
                if (map2 != null) {
                    map2.clear();
                    mVar.f428097z = null;
                }
                bu0.x2.Fa().remove(mVar);
                ht4.t0 t0Var2 = bu0.x2.Fa().f206035e;
                if (t0Var2 != null) {
                    t0Var2.j(mVar);
                }
            }
            p05.u uVar = this.f194423y;
            if (uVar != null) {
                nt0.n8.e().s(com.tencent.mm.plugin.appbrand.jsapi.finder.p0.CTRL_INDEX, uVar);
            }
            long j16 = this.f194416r;
            if (j16 > 0) {
                long j17 = this.f194417s;
                if (j17 > 0) {
                    long j18 = j17 - j16;
                    bu0.m mVarX0 = bu0.x2.Ia().x0(this.f194412n);
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13465, "", Integer.valueOf(mVarX0 != null ? mVarX0.field_qyUin : 0), 0, Integer.valueOf(mVarX0 != null ? mVarX0.field_userUin : 0), 1, Long.valueOf(j18));
                }
            }
            super.onDestroy();
        }

        @Override // com.tencent.mm.ui.conversation.BaseConversationUI.BaseConversationFmUI, com.tencent.mm.ui.MMFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
        public void onPause() {
            ((com.tencent.mm.storage.q3) nt0.n8.b().s()).d0(this.f194412n);
            q7 q7Var = this.f194410i;
            if (q7Var != null) {
                h4 h4Var = q7Var.f195148q;
                tw4.c6 c6Var = h4Var.f194838s;
                if (c6Var != null) {
                    c6Var.c();
                }
                h4Var.f194842w = false;
                xw4.m mVar = q7Var.f195149r;
                tw4.c6 c6Var2 = mVar.f428088q;
                if (c6Var2 != null) {
                    c6Var2.c();
                }
                mVar.A = false;
            }
            super.onPause();
            this.f194415q = true;
        }

        @Override // com.tencent.mm.ui.conversation.BaseConversationUI.BaseConversationFmUI, com.tencent.mm.ui.MMFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
        public void onResume() {
            HashMap map;
            p05.i iVar = this.f194422x;
            if (iVar != null) {
                long j16 = iVar.f323606f;
                if (0 != j16) {
                    p05.h hVar = iVar.f323605e;
                    if (hVar != null) {
                        try {
                            ((j4) hVar).f194880a.f194410i.f195149r.u(j16);
                        } catch (Throwable unused) {
                        }
                    }
                    iVar.f323606f = 0L;
                }
            }
            p05.u uVar = this.f194423y;
            if (uVar != null) {
                uVar.getClass();
            }
            q7 q7Var = this.f194410i;
            if (q7Var != null) {
                h4 h4Var = q7Var.f195148q;
                h4Var.f194842w = true;
                Time time = new Time();
                time.setToNow();
                String string = qp4.s.a("MM/dd", time).toString();
                boolean z16 = !h4Var.f194844y.equals(string);
                h4Var.f194844y = string;
                if (z16 && (map = h4Var.f194837r) != null) {
                    Iterator it = map.entrySet().iterator();
                    while (it.hasNext()) {
                        ((f4) ((Map.Entry) it.next()).getValue()).f194782b = null;
                    }
                }
                if (h4Var.f194843x) {
                    h4Var.f();
                    h4Var.f194843x = false;
                }
                xw4.m mVar = q7Var.f195149r;
                mVar.A = true;
                if (mVar.B) {
                    mVar.f();
                    mVar.B = false;
                }
            }
            super.onResume();
            if (!nt0.b2.H(this.f194412n)) {
                finish();
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EnterpriseConversationUI", "onResume needCheck:%s", Boolean.valueOf(this.f194415q));
            if (this.f194415q) {
                S();
            }
        }
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        BaseConversationUI.BaseConversationFmUI baseConversationFmUI = this.conversationFm;
        if (baseConversationFmUI != null && (baseConversationFmUI instanceof EnterpriseConversationFmUI)) {
            EnterpriseConversationFmUI enterpriseConversationFmUI = (EnterpriseConversationFmUI) baseConversationFmUI;
            enterpriseConversationFmUI.getClass();
            enterpriseConversationFmUI.f194417s = System.currentTimeMillis() / 1000;
        }
        super.finish();
    }

    @Override // com.tencent.mm.ui.conversation.BaseConversationUI, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        View viewInflate = ad.b(this).inflate(R.layout.f44336nn, (ViewGroup) null);
        this.f194404g = viewInflate;
        setContentView(viewInflate);
        this.conversationFm = new EnterpriseConversationFmUI();
        androidx.fragment.app.i2 i2VarBeginTransaction = getSupportFragmentManager().beginTransaction();
        i2VarBeginTransaction.h(R.id.jmc, this.conversationFm, null, 1);
        i2VarBeginTransaction.d();
        qo4.l1.d(this, this.f194404g);
    }
}
