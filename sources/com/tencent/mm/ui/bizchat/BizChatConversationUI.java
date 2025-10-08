package com.tencent.mm.ui.bizchat;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.view.ContextMenu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.fragment.app.i2;
import bu0.d2;
import bu0.x2;
import bu0.z;
import com.tencent.mm.R;
import com.tencent.mm.booter.notification.x;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.pluginsdk.model.app.k1;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.c2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.q3;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.conversation.BaseConversationUI;
import com.tencent.mm.ui.conversation.presenter.BaseBizConversationUI;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.mm.ui.z3;
import cu0.a0;
import cu0.g0;
import ht4.t0;
import ht4.x0;
import ht4.y0;
import java.util.HashMap;
import nt0.b2;
import nt0.n8;
import qo4.l1;
import r53.i3;
import rg0.j1;
import tw4.c6;
import tw4.e1;
import tw4.t4;
import wq4.wc;

/* loaded from: classes7.dex */
public class BizChatConversationUI extends BaseBizConversationUI {

    /* renamed from: g */
    public View f186304g;

    public static class BizChatConversationFmUI extends BaseConversationUI.BaseConversationFmUI implements x0, d2 {

        /* renamed from: y */
        public static final /* synthetic */ int f186305y = 0;

        /* renamed from: d */
        public TextView f186306d;

        /* renamed from: e */
        public LinearLayout f186307e;

        /* renamed from: f */
        public ListView f186308f;

        /* renamed from: g */
        public r3 f186309g;

        /* renamed from: h */
        public xw4.m f186310h;

        /* renamed from: i */
        public t4 f186311i;

        /* renamed from: m */
        public String f186312m;

        /* renamed from: n */
        public String f186313n;

        /* renamed from: o */
        public a0 f186314o;

        /* renamed from: p */
        public boolean f186315p;

        /* renamed from: u */
        public long f186320u;

        /* renamed from: q */
        public boolean f186316q = false;

        /* renamed from: r */
        public int f186317r = 0;

        /* renamed from: s */
        public int f186318s = 0;

        /* renamed from: t */
        public int f186319t = 0;

        /* renamed from: v */
        public final cu0.f f186321v = new h(this);

        /* renamed from: w */
        public final cu0.l f186322w = new i(this);

        /* renamed from: x */
        public final bu0.p f186323x = new k(this);

        @Override // bu0.d2
        public void I1(int i16, n1 n1Var) {
            r3 r3Var = this.f186309g;
            if (r3Var != null) {
                r3Var.dismiss();
                this.f186309g = null;
            }
            if (n1Var.getType() == 1355) {
                cu0.h hVarO0 = x2.ya().O0(((g0) n1Var).K().f402114e.f402720d.f402388d);
                if (hVarO0 == null) {
                    co.a.makeText(a3.f181960a, getString(R.string.i48), 0).show();
                } else {
                    P(hVarO0.field_bizChatLocalId);
                }
            }
        }

        public final String O() {
            if (x8.K0(this.f186313n)) {
                this.f186313n = x2.Ka().g1(this.f186312m).G0();
            }
            return this.f186313n;
        }

        public final void P(long j16) {
            Bundle bundle = new Bundle();
            bundle.putLong("key_biz_chat_id", j16);
            bundle.putBoolean("finish_direct", false);
            bundle.putBoolean("key_need_send_video", false);
            bundle.putBoolean("key_is_biz_chat", true);
            this.f194346ui.startChatting(this.f186312m, bundle, true);
        }

        public final void S() {
            String strO = O();
            int iA = z3.a(getContext(), strO);
            this.f186317r = iA;
            if (iA == 2 && this.f186307e == null) {
                LinearLayout linearLayout = (LinearLayout) findViewById(R.id.atj);
                this.f186307e = linearLayout;
                ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
                layoutParams.height = is4.a.h(getContext(), R.dimen.b2);
                this.f186307e.setLayoutParams(layoutParams);
                View viewInflate = ad.b(getContext()).inflate(R.layout.a9a, (ViewGroup) this.f186307e, false);
                float fQ = is4.a.q(getContext());
                CdnImageView cdnImageView = (CdnImageView) viewInflate.findViewById(R.id.h6y);
                int i16 = (int) (fQ * cdnImageView.getLayoutParams().height);
                cdnImageView.getLayoutParams().height = i16;
                cdnImageView.getLayoutParams().width = i16;
                cdnImageView.requestLayout();
                TextView textView = (TextView) viewInflate.findViewById(R.id.odf);
                bu0.q qVarIa = x2.Ia();
                x2.Ia();
                String strG0 = qVarIa.G0(0);
                if (strG0 == null || strG0.length() <= 0) {
                    textView.setText(R.string.c1o);
                } else {
                    textView.setText(strG0);
                }
                int iO0 = x2.Ia().O0();
                if (iO0 != 0) {
                    textView.setTextColor(iO0);
                }
                x2.Ia().getClass();
                if (bu0.q.f17916g == null) {
                    bu0.q.f17916g = new wc();
                }
                String str = bu0.q.f17916g.f413282g;
                if (str != null && str.length() > 0) {
                    cdnImageView.setUrl(str);
                }
                this.f186307e.addView(viewInflate);
                viewInflate.setOnClickListener(new l(this));
                Activity context = getContext();
                String str2 = this.f186312m;
                if (k1.f(context, "com.tencent.wework")) {
                    z3.f(str2, 4, 4);
                } else {
                    z3.f(str2, 5, 4);
                }
                z3.d(getContext(), strO);
            }
            LinearLayout linearLayout2 = this.f186307e;
            if (linearLayout2 != null) {
                if (this.f186317r == 2) {
                    linearLayout2.setVisibility(0);
                } else {
                    linearLayout2.setVisibility(8);
                }
            }
        }

        @Override // ht4.x0
        public void g(int i16, y0 y0Var, Object obj) {
        }

        @Override // com.tencent.mm.ui.conversation.BaseConversationUI.BaseConversationFmUI, com.tencent.mm.ui.MMFragment
        public int getLayoutId() {
            return R.layout.a9_;
        }

        @Override // com.tencent.mm.ui.conversation.BaseConversationUI.BaseConversationFmUI
        /* renamed from: getUserName */
        public String getF194479d() {
            return x8.K0(this.f186313n) ? this.f186312m : this.f186313n;
        }

        @Override // androidx.fragment.app.Fragment
        public void onActivityCreated(Bundle bundle) {
            a0 a0Var;
            super.onActivityCreated(bundle);
            this.f186312m = thisActivity().getIntent().getStringExtra("Contact_User");
            m2.j("MicroMsg.BizChatConversationFmUI", "[registerListener]", null);
            x2.Fa().f206035e.a(this.f186321v, thisActivity().getMainLooper());
            x2.ya().f206064e.a(this.f186322w, thisActivity().getMainLooper());
            x2.Ia().f17918e.a(this.f186323x, thisActivity().getMainLooper());
            ((y0) n8.b().s()).a(this);
            TextView textView = (TextView) findViewById(R.id.dfo);
            this.f186306d = textView;
            textView.setText(R.string.gql);
            this.f186308f = (ListView) findViewById(R.id.odk);
            try {
                S();
            } catch (NullPointerException unused) {
            }
            xw4.m mVar = new xw4.m(thisActivity(), new r(this), this.f186312m);
            this.f186310h = mVar;
            this.f186308f.setAdapter((ListAdapter) mVar);
            this.f186311i = new n(this);
            o55.r rVar = new o55.r(thisActivity());
            this.f186308f.setOnTouchListener(new o(this));
            this.f186308f.setOnItemLongClickListener(new p(this, rVar));
            this.f186308f.setOnItemClickListener(new q(this));
            setBackBtn(new a(this));
            addIconOptionMenu(1, R.string.jzr, R.raw.actionbar_icon_dark_search, new b(this));
            addIconOptionMenu(2, R.string.cl, R.raw.actionbar_icon_dark_add, new p05.n(this.f194346ui, O()));
            String strG0 = x2.Ba().G0(this.f186312m);
            a0 a0VarX0 = x2.Ba().x0(strG0);
            this.f186314o = a0VarX0;
            Object[] objArr = new Object[3];
            objArr[0] = this.f186312m;
            objArr[1] = strG0;
            objArr[2] = Boolean.valueOf(a0VarX0 == null);
            m2.j("MicroMsg.BizChatConversationFmUI", "updateBizChatMyUserInfo: %s:%s,myBizChatUserInfo is null:%s", objArr);
            if (x8.K0(strG0) || (a0Var = this.f186314o) == null || a0Var.D0() || x8.K0(this.f186314o.field_addMemberUrl)) {
                x2.ma().h(this.f186312m, this);
                this.f186309g = e1.P(thisActivity(), getString(R.string.yv), getString(R.string.zq), true, true, new f(this));
            }
            j1.e().k(new g(this), 300L);
            String strO = O();
            if (strO != null) {
                x2.Ia().g1(strO, null);
                m2.e("MicroMsg.BizChatConversationFmUI", "update father attr from svr mainBizName:%s", strO);
            } else {
                m2.e("MicroMsg.BizChatConversationFmUI", "mainBizName is null!!!", null);
            }
            x2.Ia().x0(O());
            Looper.myQueue().addIdleHandler(new j(this));
            Intent intent = thisActivity().getIntent();
            if (c2.c(intent, "biz_chat_need_to_jump_to_chatting_ui", false)) {
                long longExtra = intent.getLongExtra("biz_chat_chat_id", -1L);
                if (longExtra != -1) {
                    P(longExtra);
                }
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:45:0x0076  */
        @Override // androidx.fragment.app.Fragment
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void onActivityResult(int r7, int r8, android.content.Intent r9) {
            /*
                r6 = this;
                super.onActivityResult(r7, r8, r9)
                r0 = -1
                if (r8 == r0) goto L7
                return
            L7:
                r8 = 1
                if (r7 == r8) goto Lb
                return
            Lb:
                java.lang.String r7 = "result_data"
                android.os.Bundle r7 = r9.getBundleExtra(r7)
                r9 = 0
                if (r7 == 0) goto L76
                java.lang.String r0 = "MicroMsg.BizChatConversationFmUI"
                java.lang.String r1 = "bundle != null"
                r2 = 0
                com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r2)
                java.lang.String r0 = "enterprise_members"
                java.lang.String r7 = r7.getString(r0)
                wq4.jw2 r0 = new wq4.jw2
                r0.<init>()
                cu0.h r1 = new cu0.h
                r1.<init>()
                cu0.a0 r3 = r6.f186314o
                if (r3 == 0) goto L33
                java.lang.String r3 = r3.field_addMemberUrl
                goto L34
            L33:
                r3 = r2
            L34:
                r1.field_addMemberUrl = r3
                java.lang.String r3 = r6.f186312m
                r1.field_brandUserName = r3
                boolean r7 = cu0.r.a(r1, r7, r2, r0)
                if (r7 == 0) goto L76
                long r1 = r1.field_bizChatLocalId
                r3 = -1
                int r7 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                if (r7 == 0) goto L4c
                r6.P(r1)
                goto L77
            L4c:
                cu0.y r7 = bu0.x2.ma()
                java.lang.String r1 = r6.f186312m
                cu0.g0 r7 = r7.e(r1, r0, r6)
                androidx.fragment.app.FragmentActivity r0 = r6.thisActivity()
                r1 = 2131756318(0x7f10051e, float:1.914354E38)
                java.lang.String r1 = r6.getString(r1)
                r2 = 2131756357(0x7f100545, float:1.914362E38)
                java.lang.String r2 = r6.getString(r2)
                r3 = 1
                r4 = 1
                com.tencent.mm.ui.bizchat.c r5 = new com.tencent.mm.ui.bizchat.c
                r5.<init>(r6, r7)
                com.tencent.mm.ui.widget.dialog.r3 r7 = tw4.e1.P(r0, r1, r2, r3, r4, r5)
                r6.f186309g = r7
                goto L77
            L76:
                r8 = r9
            L77:
                if (r8 != 0) goto L8b
                androidx.fragment.app.FragmentActivity r7 = r6.thisActivity()
                r8 = 2131774533(0x7f104c45, float:1.9180485E38)
                java.lang.String r8 = r6.getString(r8)
                android.widget.Toast r7 = co.a.makeText(r7, r8, r9)
                r7.show()
            L8b:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.bizchat.BizChatConversationUI.BizChatConversationFmUI.onActivityResult(int, int, android.content.Intent):void");
        }

        @Override // androidx.fragment.app.Fragment, android.view.View.OnCreateContextMenuListener
        public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
            AdapterView.AdapterContextMenuInfo adapterContextMenuInfo = (AdapterView.AdapterContextMenuInfo) contextMenuInfo;
            cu0.b bVar = (cu0.b) this.f186310h.getItem(adapterContextMenuInfo.position);
            this.f186320u = bVar.field_bizChatId;
            if (bVar.field_unReadCount <= 0) {
                contextMenu.add(adapterContextMenuInfo.position, 1, 1, R.string.gqe);
            } else {
                contextMenu.add(adapterContextMenuInfo.position, 2, 1, R.string.gqc);
            }
            if (x2.Fa().r1(bVar)) {
                contextMenu.add(adapterContextMenuInfo.position, 3, 2, R.string.gqf);
            } else {
                contextMenu.add(adapterContextMenuInfo.position, 3, 2, R.string.gqd);
            }
            contextMenu.add(adapterContextMenuInfo.position, 0, 3, R.string.gqi);
        }

        @Override // com.tencent.mm.ui.conversation.BaseConversationUI.BaseConversationFmUI, com.tencent.mm.ui.MMFragment, com.tencent.mm.ui.FragmentActivitySupport, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
        public void onDestroy() {
            m2.j("MicroMsg.BizChatConversationFmUI", "[unRegitListener]", null);
            cu0.g gVarFa = x2.Fa();
            cu0.f fVar = this.f186321v;
            t0 t0Var = gVarFa.f206035e;
            if (t0Var != null) {
                t0Var.j(fVar);
            }
            cu0.m mVarYa = x2.ya();
            cu0.l lVar = this.f186322w;
            t0 t0Var2 = mVarYa.f206064e;
            if (t0Var2 != null) {
                t0Var2.j(lVar);
            }
            bu0.q qVarIa = x2.Ia();
            bu0.p pVar = this.f186323x;
            t0 t0Var3 = qVarIa.f17918e;
            if (t0Var3 != null) {
                t0Var3.j(pVar);
            }
            if (j1.a()) {
                ((y0) n8.b().s()).e(this);
            }
            this.f186310h.c();
            xw4.m mVar = this.f186310h;
            HashMap map = mVar.f428097z;
            if (map != null) {
                map.clear();
                mVar.f428097z = null;
            }
            x2.Fa().remove(mVar);
            t0 t0Var4 = x2.Fa().f206035e;
            if (t0Var4 != null) {
                t0Var4.j(mVar);
            }
            super.onDestroy();
        }

        @Override // com.tencent.mm.ui.conversation.BaseConversationUI.BaseConversationFmUI, com.tencent.mm.ui.MMFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
        public void onPause() {
            m2.j("MicroMsg.BizChatConversationFmUI", "on pause", null);
            ((q3) n8.b().s()).d0(this.f186312m);
            cu0.g gVarFa = x2.Fa();
            String str = this.f186312m;
            gVarFa.getClass();
            if (x8.K0(str)) {
                m2.e("MicroMsg.BizConversationStorage", "brandUserName is null", null);
            } else {
                gVarFa.f206034d.i("BizChatConversation", "update BizChatConversation set newUnReadCount = 0 where newUnReadCount != 0 and brandUserName = '" + str + "'");
            }
            xw4.m mVar = this.f186310h;
            if (mVar != null) {
                c6 c6Var = mVar.f428088q;
                if (c6Var != null) {
                    c6Var.c();
                }
                mVar.A = false;
            }
            this.f186315p = false;
            ((x) n8.f()).f60610b = "";
            super.onPause();
        }

        @Override // com.tencent.mm.ui.conversation.BaseConversationUI.BaseConversationFmUI, com.tencent.mm.ui.MMFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
        public void onResume() {
            String str;
            super.onResume();
            d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(this.f186312m, true);
            if (d3VarN == null || !d3VarN.u2()) {
                m2.s("MicroMsg.BizChatConversationFmUI", "onResume is not contact now", null);
                finish();
                return;
            }
            vj.o oVarB = z.b(this.f186312m);
            if (oVarB == null || (str = oVarB.field_enterpriseFather) == null || !b2.H(str)) {
                m2.s("MicroMsg.BizChatConversationFmUI", "onResume enterpriseFather is invalid", null);
                finish();
                return;
            }
            if (b2.N(d3VarN)) {
                setTitleMuteIconVisibility(0);
            } else {
                setTitleMuteIconVisibility(8);
            }
            this.f186315p = true;
            xw4.m mVar = this.f186310h;
            if (mVar.A) {
                mVar.f();
            } else {
                mVar.B = true;
            }
            ((x) n8.f()).f60610b = this.f186312m;
        }
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        l1.d(this, this.f186304g);
    }

    @Override // com.tencent.mm.ui.conversation.BaseConversationUI, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        View viewInflate = ad.b(this).inflate(R.layout.nn, (ViewGroup) null);
        this.f186304g = viewInflate;
        setContentView(viewInflate);
        this.conversationFm = new BizChatConversationFmUI();
        i2 i2VarBeginTransaction = getSupportFragmentManager().beginTransaction();
        i2VarBeginTransaction.h(R.id.jmc, this.conversationFm, null, 1);
        i2VarBeginTransaction.d();
        l1.d(this, this.f186304g);
    }
}
