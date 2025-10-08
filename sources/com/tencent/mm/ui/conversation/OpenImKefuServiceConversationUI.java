package com.tencent.mm.ui.conversation;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.tencent.mm.R;
import com.tencent.mm.openim.api.OpenIMKefuStartConversationRequest;
import com.tencent.mm.pluginsdk.ui.chat.ChatFooter;
import com.tencent.mm.ui.LauncherUI;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.chatting.ChattingUIFragment;
import com.tencent.mm.ui.conversation.BaseConversationUI;
import com.tencent.mm.ui.nc;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import kotlin.Metadata;
import wq4.mp4;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/mm/ui/conversation/OpenImKefuServiceConversationUI;", "Lcom/tencent/mm/ui/conversation/BaseConversationUI;", "<init>", "()V", "com/tencent/mm/ui/conversation/l9", "OpenImKefuChattingUIFragment", "OpenImKefuServiceConversationFmUI", "app_release"}, k = 1, mv = {1, 9, 0})
@p55.d(0)
/* loaded from: classes7.dex */
public final class OpenImKefuServiceConversationUI extends BaseConversationUI {

    /* renamed from: o, reason: collision with root package name */
    public static final l9 f194472o = new l9(null);

    /* renamed from: f, reason: collision with root package name */
    public View f194473f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f194474g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f194475h = oh5.h.a(new ja(this));

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f194476i = oh5.h.a(new ia(this));

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f194477m = oh5.h.a(new fa(this));

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f194478n = oh5.h.a(new ga(this));

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/ui/conversation/OpenImKefuServiceConversationUI$OpenImKefuServiceConversationFmUI;", "Lcom/tencent/mm/ui/conversation/BaseConversationUI$BaseConversationFmUI;", "Lht4/x0;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
    public static final class OpenImKefuServiceConversationFmUI extends BaseConversationUI.BaseConversationFmUI implements ht4.x0 {

        /* renamed from: d, reason: collision with root package name */
        public String f194479d;

        /* renamed from: e, reason: collision with root package name */
        public TextView f194480e;

        /* renamed from: f, reason: collision with root package name */
        public ListView f194481f;

        /* renamed from: g, reason: collision with root package name */
        public y8 f194482g;

        /* renamed from: i, reason: collision with root package name */
        public com.tencent.mm.storage.p3 f194484i;

        /* renamed from: m, reason: collision with root package name */
        public boolean f194485m;

        /* renamed from: n, reason: collision with root package name */
        public o55.r f194486n;

        /* renamed from: o, reason: collision with root package name */
        public int f194487o;

        /* renamed from: p, reason: collision with root package name */
        public int f194488p;

        /* renamed from: h, reason: collision with root package name */
        public String f194483h = "";

        /* renamed from: q, reason: collision with root package name */
        public boolean f194489q = true;

        /* renamed from: r, reason: collision with root package name */
        public final tw4.t4 f194490r = new ea(this);

        @Override // ht4.x0
        public void g(int i16, ht4.y0 y0Var, Object obj) {
        }

        @Override // com.tencent.mm.ui.conversation.BaseConversationUI.BaseConversationFmUI, com.tencent.mm.ui.MMFragment
        public int getLayoutId() {
            return R.layout.bok;
        }

        @Override // com.tencent.mm.ui.conversation.BaseConversationUI.BaseConversationFmUI
        /* renamed from: getUserName, reason: from getter */
        public String getF194479d() {
            return this.f194479d;
        }

        @Override // androidx.fragment.app.Fragment
        public void onActivityCreated(Bundle bundle) {
            Intent intent;
            super.onActivityCreated(bundle);
            FragmentActivity fragmentActivityThisActivity = thisActivity();
            this.f194479d = (fragmentActivityThisActivity == null || (intent = fragmentActivityThisActivity.getIntent()) == null) ? null : intent.getStringExtra("Contact_User");
            setMMTitle(getString(R.string.her));
            this.f194481f = (ListView) findViewById(R.id.f40575cj2);
            TextView textView = (TextView) findViewById(R.id.dfo);
            this.f194480e = textView;
            if (textView != null) {
                textView.setText(R.string.hes);
            }
            setBackBtn(new ca(this));
            addIconOptionMenu(1, R.string.f45786ch, R.raw.icons_outlined_search, new da(this));
            y8 y8Var = new y8(this.f194479d, thisActivity(), new x9(this));
            this.f194482g = y8Var;
            ListView listView = this.f194481f;
            if (listView != null) {
                listView.setAdapter((ListAdapter) y8Var);
            }
            ListView listView2 = this.f194481f;
            if (listView2 != null) {
                listView2.setOnItemClickListener(new z9(this));
            }
            ListView listView3 = this.f194481f;
            if (listView3 != null) {
                listView3.setOnTouchListener(new aa(this));
            }
            this.f194486n = new o55.r(thisActivity());
            ListView listView4 = this.f194481f;
            if (listView4 != null) {
                listView4.setOnItemLongClickListener(new ba(this));
            }
            ts2.j.f366822a.a(2L);
        }

        @Override // com.tencent.mm.ui.MMFragment, com.tencent.mm.ui.FragmentActivitySupport, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
        public void onCreate(Bundle bundle) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenImKefuServiceConversationUI", "onCreate", null);
            super.onCreate(bundle);
        }

        @Override // androidx.fragment.app.Fragment, android.view.View.OnCreateContextMenuListener
        public void onCreateContextMenu(ContextMenu menu, View v16, ContextMenu.ContextMenuInfo contextMenuInfo) {
            kotlin.jvm.internal.o.g(menu, "menu");
            kotlin.jvm.internal.o.g(v16, "v");
            super.onCreateContextMenu(menu, v16, contextMenuInfo);
            com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.storage.o3) nt0.n8.b().r()).n(this.f194483h, true);
            if (d3VarN == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OpenImKefuServiceConversationUI", "onCreateContextMenu, contact is null, talker = " + this.f194483h, null);
            } else {
                kotlin.jvm.internal.o.e(contextMenuInfo, "null cannot be cast to non-null type android.widget.AdapterView.AdapterContextMenuInfo");
                AdapterView.AdapterContextMenuInfo adapterContextMenuInfo = (AdapterView.AdapterContextMenuInfo) contextMenuInfo;
                if (d3VarN.f61774x2 >= 0) {
                    menu.add(adapterContextMenuInfo.position, 1, 0, R.string.heq);
                }
                menu.add(adapterContextMenuInfo.position, 2, 0, R.string.gqi);
            }
        }

        @Override // com.tencent.mm.ui.conversation.BaseConversationUI.BaseConversationFmUI, com.tencent.mm.ui.MMFragment, com.tencent.mm.ui.FragmentActivitySupport, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
        public void onDestroy() {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenImKefuServiceConversationUI", "onDestroy", null);
            super.onDestroy();
            y8 y8Var = this.f194482g;
            if (y8Var != null) {
                y8Var.E();
            }
        }

        @Override // com.tencent.mm.ui.conversation.BaseConversationUI.BaseConversationFmUI, com.tencent.mm.ui.MMFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
        public void onPause() {
            super.onPause();
            y8 y8Var = this.f194482g;
            if (y8Var != null) {
                y8Var.F();
            }
            ((rd5.t0) rd5.t0.f344539d).a(new s9(this));
        }

        @Override // com.tencent.mm.ui.conversation.BaseConversationUI.BaseConversationFmUI, com.tencent.mm.ui.MMFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
        public void onResume() {
            y8 y8Var;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenImKefuServiceConversationUI", "onResume chattingClosed: %s", Boolean.valueOf(this.f194346ui.mChattingClosed));
            super.onResume();
            if (this.f194346ui.mChattingClosed && (y8Var = this.f194482g) != null) {
                y8Var.G();
            }
            if (this.f194489q) {
                this.f194489q = false;
                ListView listView = this.f194481f;
                if (listView != null) {
                    listView.requestFocus();
                }
            }
        }
    }

    public final int N6() {
        return ((Number) ((oh5.n) this.f194478n).getValue()).intValue();
    }

    public final OpenIMKefuStartConversationRequest O6() {
        return (OpenIMKefuStartConversationRequest) ((oh5.n) this.f194475h).getValue();
    }

    @Override // com.tencent.mm.ui.conversation.BaseConversationUI
    public ChattingUIFragment getChattingUIFragment() {
        return new OpenImKefuChattingUIFragment();
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        boolean z16 = false;
        if (((Boolean) ((oh5.n) this.f194477m).getValue()).booleanValue()) {
            Intent intent = new Intent(this, (Class<?>) LauncherUI.class);
            intent.addFlags(67108864);
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/ui/conversation/OpenImKefuServiceConversationUI", "handleBack", "()Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            startActivity((Intent) arrayList.get(0));
            ie0.a.f(this, "com/tencent/mm/ui/conversation/OpenImKefuServiceConversationUI", "handleBack", "()Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            overridePendingTransition(nc.f196247c, nc.f196248d);
            finish();
            z16 = true;
        }
        if (z16) {
            return;
        }
        super.onBackPressed();
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        kotlin.jvm.internal.o.g(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        qo4.l1.d(this, this.f194473f);
    }

    @Override // com.tencent.mm.ui.conversation.BaseConversationUI, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        View viewInflate = ad.b(this).inflate(R.layout.f44336nn, (ViewGroup) null);
        this.f194473f = viewInflate;
        setContentView(viewInflate);
        this.conversationFm = new OpenImKefuServiceConversationFmUI();
        androidx.fragment.app.i2 i2VarBeginTransaction = getSupportFragmentManager().beginTransaction();
        kotlin.jvm.internal.o.f(i2VarBeginTransaction, "beginTransaction(...)");
        i2VarBeginTransaction.h(R.id.jmc, this.conversationFm, null, 1);
        i2VarBeginTransaction.d();
        qo4.l1.d(this, this.f194473f);
        this.f194474g = false;
        sx0.f.d(2);
        if (N6() == 1) {
            sx0.f.d(1);
        }
        ((kq1.a) ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.OpenImKefuServiceConversationUI)).sd(this, qq1.a.KFSession);
    }

    @Override // com.tencent.mm.ui.conversation.BaseConversationUI, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        String stringExtra;
        wq4.k4 k4Var;
        super.onResume();
        OpenIMKefuStartConversationRequest openIMKefuStartConversationRequestO6 = O6();
        l9 l9Var = f194472o;
        if (openIMKefuStartConversationRequestO6 != null) {
            if (this.f194474g) {
                return;
            }
            this.f194474g = true;
            OpenIMKefuStartConversationRequest openIMKefuStartConversationRequestO62 = O6();
            kotlin.jvm.internal.o.d(openIMKefuStartConversationRequestO62);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenImKefuServiceConversationUI", "handleJump from startConversationRequest getContactScene: %s, hasJumped: %b, isConfirmPageShown: %s", Integer.valueOf(openIMKefuStartConversationRequestO62.f68087f), Boolean.valueOf(this.f194474g), Boolean.valueOf(((Boolean) ((oh5.n) this.f194476i).getValue()).booleanValue()));
            OpenIMKefuStartConversationRequest openIMKefuStartConversationRequestO63 = O6();
            String str = (openIMKefuStartConversationRequestO63 == null || (k4Var = openIMKefuStartConversationRequestO63.f68090i) == null) ? null : k4Var.f402871h;
            String str2 = str == null ? "" : str;
            OpenIMKefuStartConversationRequest openIMKefuStartConversationRequestO64 = O6();
            kotlin.jvm.internal.o.d(openIMKefuStartConversationRequestO64);
            l9Var.a(this, str2, openIMKefuStartConversationRequestO64.f68097s, false, new ha(this));
            return;
        }
        Intent intent = getIntent();
        boolean booleanExtra = intent != null ? intent.getBooleanExtra("open_im_kefu_jump_chatting", false) : false;
        if (!booleanExtra || this.f194474g) {
            return;
        }
        this.f194474g = true;
        Intent intent2 = getIntent();
        String str3 = (intent2 == null || (stringExtra = intent2.getStringExtra("open_im_kefu_chatting_username")) == null) ? "" : stringExtra;
        boolean z16 = N6() != 2;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenImKefuServiceConversationUI", "handleJump fromScene: %s, needJump: %b, hasJumped: %b, neeChattingAnim: %b", Integer.valueOf(N6()), Boolean.valueOf(booleanExtra), Boolean.valueOf(this.f194474g), Boolean.valueOf(z16));
        l9Var.a(this, str3, z16, false, i9.f194869d);
        if (N6() == 2) {
            sx0.f.a(str3, 25, 0);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0016\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/ui/conversation/OpenImKefuServiceConversationUI$OpenImKefuChattingUIFragment;", "Lcom/tencent/mm/ui/chatting/ChattingUIFragment;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
    public static final class OpenImKefuChattingUIFragment extends ChattingUIFragment {
        public static final /* synthetic */ int U = 0;
        public final String M;
        public qw4.i0 N;
        public final mp4 P;
        public byte[] Q;
        public final oh5.g R;
        public hx4.t S;
        public final oh5.g T;

        public OpenImKefuChattingUIFragment() {
            this.M = "MicroMsg.OpenImKefuChattingUIFragment";
            this.P = new mp4();
            this.R = oh5.h.a(new p9(this));
            this.T = oh5.h.a(new o9(this));
        }

        @Override // com.tencent.mm.ui.chatting.ChattingUIFragment, com.tencent.mm.ui.chatting.BaseChattingUIFragment
        public void W(Context context) {
            kotlin.jvm.internal.o.g(context, "context");
            super.W(context);
            gt1.s sVar = (gt1.s) ((gt1.k) bv4.n0.c(gt1.k.class));
            if (sVar.f255739i == 0) {
                sVar.da();
            }
            sVar.f255739i++;
        }

        @Override // com.tencent.mm.ui.chatting.ChattingUIFragment, com.tencent.mm.ui.chatting.BaseChattingUIFragment
        public void X() throws Resources.NotFoundException {
            byte[] bArrA;
            String str = this.M;
            super.X();
            try {
                byte[] byteArrayExtra = getByteArrayExtra("key_appbrand_chat_info");
                if (byteArrayExtra != null) {
                    this.P.parseFrom(byteArrayExtra);
                }
                try {
                    Bitmap bitmapK = com.tencent.mm.sdk.platformtools.x.k(1, 1, Bitmap.Config.ARGB_8888, false);
                    new Canvas(bitmapK).drawColor(-1);
                    bArrA = com.tencent.mm.sdk.platformtools.x.a(bitmapK);
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.n(str, e16, "obtainMessageDefaultImg fail", new Object[0]);
                    bArrA = new byte[0];
                }
                this.Q = bArrA;
            } catch (Exception e17) {
                com.tencent.mm.sdk.platformtools.m2.n(str, e17, "parse OpenIMStartChattingExtraInfo exception", new Object[0]);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x0031  */
        @Override // com.tencent.mm.ui.chatting.ChattingUIFragment, com.tencent.mm.ui.chatting.BaseChattingUIFragment
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void Z() {
            /*
                r5 = this;
                super.Z()
                java.lang.Class<gt1.k> r0 = gt1.k.class
                bv4.m r0 = bv4.n0.c(r0)
                gt1.k r0 = (gt1.k) r0
                gt1.s r0 = (gt1.s) r0
                int r1 = r0.f255739i
                int r1 = r1 + (-1)
                r0.f255739i = r1
                if (r1 != 0) goto L79
                java.lang.String r1 = "MicroMsg.MagicEcsKFDynamicCardService"
                java.lang.String r2 = "deactiveBiz"
                r3 = 0
                com.tencent.mm.sdk.platformtools.m2.j(r1, r2, r3)
                java.lang.ref.WeakReference r2 = r0.f255736f
                if (r2 == 0) goto L31
                java.lang.Object r2 = r2.get()
                gt1.j r2 = (gt1.j) r2
                if (r2 == 0) goto L31
                com.tencent.mm.ui.chatting.component.j r2 = (com.tencent.mm.ui.chatting.component.j) r2
                boolean r2 = r2.f187558f
                r4 = 1
                if (r2 != r4) goto L31
                goto L32
            L31:
                r4 = 0
            L32:
                if (r4 == 0) goto L3a
                java.lang.String r0 = "destroyBiz, ignore, isInChattingRoom"
                com.tencent.mm.sdk.platformtools.m2.s(r1, r0, r3)
                goto L79
            L3a:
                qk0.c r1 = r0.fa()
                java.lang.Class<ok0.t> r2 = ok0.t.class
                bv4.m r2 = bv4.n0.c(r2)
                ok0.t r2 = (ok0.t) r2
                uk0.m r2 = (uk0.m) r2
                r2.fa(r1)
                r0.ma()
                java.lang.ref.WeakReference r1 = r0.f255736f
                if (r1 == 0) goto L5f
                java.lang.Object r1 = r1.get()
                gt1.j r1 = (gt1.j) r1
                if (r1 == 0) goto L5f
                com.tencent.mm.ui.chatting.component.j r1 = (com.tencent.mm.ui.chatting.component.j) r1
                r1.j0()
            L5f:
                java.lang.ref.WeakReference r0 = r0.f255736f
                if (r0 == 0) goto L79
                java.lang.Object r0 = r0.get()
                gt1.j r0 = (gt1.j) r0
                if (r0 == 0) goto L79
                com.tencent.mm.ui.chatting.component.j r0 = (com.tencent.mm.ui.chatting.component.j) r0
                java.lang.String r1 = "MicroMsg.AppMsgEcsKFDynamicCardComponent"
                java.lang.String r2 = "onDestroyBiz"
                com.tencent.mm.sdk.platformtools.m2.j(r1, r2, r3)
                java.util.HashMap r0 = r0.f187557e
                r0.clear()
            L79:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.conversation.OpenImKefuServiceConversationUI.OpenImKefuChattingUIFragment.Z():void");
        }

        @Override // com.tencent.mm.ui.MMFragment, android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View v16) {
            kotlin.jvm.internal.o.g(v16, "v");
            super.onViewAttachedToWindow(v16);
            mp4 mp4Var = this.P;
            if (mp4Var.f405075d) {
                qw4.i0 i0Var = this.N;
                nx4.c cVar = this.f186525f;
                if (i0Var == null) {
                    ChatFooter chatFooter = ((com.tencent.mm.ui.chatting.component.n8) ((hx4.k0) cVar.f315255c.a(hx4.k0.class))).f187816e;
                    qw4.i0 i0Var2 = new qw4.i0(getActivity(), chatFooter, chatFooter);
                    this.N = i0Var2;
                    i0Var2.f340747q = false;
                }
                com.tencent.mm.sdk.platformtools.m2.j(this.M, "appBrandServiceImageBubble %s, %s", mp4Var.f405080i, mp4Var.f405078g);
                String str = mp4Var.f405091w;
                if (!(str == null || str.length() == 0)) {
                    qw4.i0 i0Var3 = this.N;
                    kotlin.jvm.internal.o.d(i0Var3);
                    i0Var3.f340741h.setText(mp4Var.f405091w);
                }
                String str2 = mp4Var.f405080i;
                if (str2 == null || str2.length() == 0) {
                    String str3 = mp4Var.f405078g;
                    if (!(str3 == null || str3.length() == 0)) {
                        wt0.b bVar = wt0.d0.f417016a;
                        qw4.i0 i0Var4 = this.N;
                        kotlin.jvm.internal.o.d(i0Var4);
                        bVar.n(i0Var4, mp4Var.f405078g, null, ((yb1.j) ((vt0.n0) bv4.n0.c(vt0.n0.class))).fa(is4.a.b(getContext(), 75), is4.a.b(getContext(), 60)));
                    }
                } else {
                    wt0.b bVar2 = wt0.d0.f417016a;
                    qw4.i0 i0Var5 = this.N;
                    kotlin.jvm.internal.o.d(i0Var5);
                    bVar2.n(i0Var5, "file://" + mp4Var.f405080i, null, ((yb1.j) ((vt0.n0) bv4.n0.c(vt0.n0.class))).fa(is4.a.b(getContext(), 75), is4.a.b(getContext(), 60)));
                }
                qw4.i0 i0Var6 = this.N;
                kotlin.jvm.internal.o.d(i0Var6);
                i0Var6.f340748r = new m9(this);
                qw4.i0 i0Var7 = this.N;
                kotlin.jvm.internal.o.d(i0Var7);
                rg0.j1.e().j(new qw4.g0(i0Var7));
                this.S = new n9(this);
                hx4.u uVar = (hx4.u) cVar.f315255c.a(hx4.u.class);
                hx4.t tVar = this.S;
                com.tencent.mm.ui.chatting.component.l3 l3Var = (com.tencent.mm.ui.chatting.component.l3) uVar;
                if (tVar == null) {
                    l3Var.getClass();
                    return;
                }
                if (l3Var.f187705h == null) {
                    l3Var.f187705h = new HashSet();
                }
                ((HashSet) l3Var.f187705h).add(tVar);
            }
        }

        @Override // com.tencent.mm.ui.MMFragment, android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View v16) {
            kotlin.jvm.internal.o.g(v16, "v");
            super.onViewDetachedFromWindow(v16);
            hx4.u uVar = (hx4.u) this.f186525f.f315255c.a(hx4.u.class);
            hx4.t tVar = this.S;
            com.tencent.mm.ui.chatting.component.l3 l3Var = (com.tencent.mm.ui.chatting.component.l3) uVar;
            if (tVar == null) {
                l3Var.getClass();
            } else {
                ((HashSet) l3Var.f187705h).remove(tVar);
            }
        }

        @Override // com.tencent.mm.ui.chatting.BaseChattingUIFragment
        public void r0() {
            super.r0();
            com.tencent.mm.sdk.platformtools.m2.j(this.M, "[onEnterEnd]: UI: %s#0x%x Fg: %s#0x%x", thisActivity().getClass().getSimpleName(), Integer.valueOf(thisActivity().hashCode()), OpenImKefuChattingUIFragment.class.getSimpleName(), Integer.valueOf(hashCode()));
            ((oh5.n) this.T).getValue();
        }

        public OpenImKefuChattingUIFragment(boolean z16) {
            super(z16);
            this.M = "MicroMsg.OpenImKefuChattingUIFragment";
            this.P = new mp4();
            this.R = oh5.h.a(new p9(this));
            this.T = oh5.h.a(new o9(this));
        }
    }
}
