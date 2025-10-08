package com.tencent.mm.plugin.emoji.ui.v2;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.ListAdapter;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.EmojiSyncTaskEvent;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.emoji.model.EmojiLogic;
import com.tencent.mm.plugin.emoji.ui.v3.EmojiStoreV3SingleProductAlbumUI;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.r4;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.base.MMPullDownView;
import com.tencent.mm.ui.base.MMTagPanel;
import com.tencent.mm.ui.contact.LabelContainerView;
import gl.d4;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import rd5.t0;
import rg0.j1;
import tw4.e1;
import tw4.j5;
import tw4.l5;
import wq4.b53;
import wq4.d53;
import wq4.gf0;
import wq4.zv4;

/* loaded from: classes10.dex */
public class EmojiStoreV2SingleProductUI extends MMActivity implements u0, AbsListView.OnScrollListener {
    public static final /* synthetic */ int V = 0;
    public TextView A;
    public View B;
    public ProgressDialog D;
    public b53 E;
    public byte[] F;
    public String I;

    /* renamed from: J, reason: collision with root package name */
    public LabelContainerView f92769J;
    public MMTagPanel K;
    public ArrayList M;
    public du1.o N;

    /* renamed from: f, reason: collision with root package name */
    public String f92771f;

    /* renamed from: g, reason: collision with root package name */
    public int f92772g;

    /* renamed from: h, reason: collision with root package name */
    public String f92773h;

    /* renamed from: i, reason: collision with root package name */
    public String f92774i;

    /* renamed from: n, reason: collision with root package name */
    public String f92776n;

    /* renamed from: o, reason: collision with root package name */
    public String f92777o;

    /* renamed from: p, reason: collision with root package name */
    public String f92778p;

    /* renamed from: q, reason: collision with root package name */
    public String f92779q;

    /* renamed from: r, reason: collision with root package name */
    public String f92780r;

    /* renamed from: t, reason: collision with root package name */
    public int f92782t;

    /* renamed from: u, reason: collision with root package name */
    public long f92783u;

    /* renamed from: v, reason: collision with root package name */
    public PreViewListGridView f92784v;

    /* renamed from: w, reason: collision with root package name */
    public MMPullDownView f92785w;

    /* renamed from: x, reason: collision with root package name */
    public s0 f92786x;

    /* renamed from: y, reason: collision with root package name */
    public View f92787y;

    /* renamed from: z, reason: collision with root package name */
    public View f92788z;

    /* renamed from: e, reason: collision with root package name */
    public int f92770e = 0;

    /* renamed from: m, reason: collision with root package name */
    public int f92775m = -1;

    /* renamed from: s, reason: collision with root package name */
    public int f92781s = 0;
    public boolean C = true;
    public int G = -1;
    public boolean H = false;
    public HashMap L = new HashMap();
    public boolean P = false;
    public boolean Q = false;
    public final q3 R = new v(this);
    public final IListener S = new AnonymousClass2(com.tencent.mm.app.b0.f50648d);
    public final l5 T = new x(this);
    public final j5 U = new y(this);

    /* renamed from: com.tencent.mm.plugin.emoji.ui.v2.EmojiStoreV2SingleProductUI$2, reason: invalid class name */
    public class AnonymousClass2 extends IListener<EmojiSyncTaskEvent> {
        public AnonymousClass2(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 1273581380;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            q3 q3Var;
            EmojiStoreV2SingleProductUI emojiStoreV2SingleProductUI = EmojiStoreV2SingleProductUI.this;
            if (emojiStoreV2SingleProductUI.f92786x == null || (q3Var = emojiStoreV2SingleProductUI.R) == null) {
                return false;
            }
            q3Var.post(new w(this));
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0100 A[PHI: r3 r4
  0x0100: PHI (r3v3 wq4.b53) = (r3v16 wq4.b53), (r3v5 wq4.b53) binds: [B:40:0x00fe, B:33:0x00ea] A[DONT_GENERATE, DONT_INLINE]
  0x0100: PHI (r4v9 android.database.Cursor) = (r4v8 android.database.Cursor), (r4v10 android.database.Cursor) binds: [B:40:0x00fe, B:33:0x00ea] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x014b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void K6() {
        /*
            Method dump skipped, instructions count: 360
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.emoji.ui.v2.EmojiStoreV2SingleProductUI.K6():void");
    }

    public final void L6(byte[] bArr) {
        this.F = null;
        switch (this.f92781s) {
            case 1:
                j1.n().f345592b.g(new du1.n(1, this.f92770e, this.f92772g, this.f92774i, this.f92775m, bArr));
                break;
            case 2:
            case 3:
                j1.n().f345592b.g(new du1.n(2, this.f92770e, this.f92772g, this.f92774i, this.f92775m, bArr));
                break;
            case 4:
                j1.n().f345592b.g(new du1.n(3, this.f92770e, this.f92772g, this.f92774i, this.f92775m, bArr));
                break;
            case 5:
                j1.n().f345592b.g(new du1.n(4, this.f92770e, this.f92772g, this.f92774i, this.f92775m, bArr));
                break;
            case 6:
                j1.n().f345592b.g(new du1.n(5, this.f92770e, this.f92772g, this.f92774i, this.f92775m, bArr));
                break;
        }
    }

    public final void M6(String str) {
        if (isFinishing()) {
            m2.j("MicroMsg.emoji.EmojiStoreV2SingleProductUI", "[showLoadingDialog] acitivity is finished.", null);
        } else {
            this.D = e1.P(this, getString(R.string.f46545yv), str, true, true, new s(this));
        }
    }

    public final void N6(LinkedList linkedList) {
        s0 s0Var = this.f92786x;
        if (s0Var == null || linkedList == null) {
            return;
        }
        if (this.G != -1) {
            if (s0Var.f92886f == null) {
                s0Var.f92886f = new ArrayList();
            }
            s0Var.f92886f.addAll(linkedList);
            s0Var.notifyDataSetChanged();
            return;
        }
        List list = s0Var.f92886f;
        if (list == null) {
            s0Var.f92886f = new ArrayList();
        } else {
            list.clear();
        }
        s0Var.f92886f = linkedList;
        s0Var.notifyDataSetChanged();
    }

    public final void O6(b53 b53Var) {
        LinkedList linkedList;
        if (b53Var == null || (linkedList = b53Var.f395316f) == null || linkedList.size() <= 0) {
            showOptionMenu(1001, false);
            return;
        }
        showOptionMenu(1001, this.C);
        if (this.K != null) {
            ArrayList arrayList = this.M;
            if (arrayList == null) {
                this.M = new ArrayList();
            } else {
                arrayList.clear();
            }
            if (this.L == null) {
                this.L = new HashMap();
            }
            this.L.clear();
            this.M.add(getString(R.string.bzs));
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                gf0 gf0Var = (gf0) it.next();
                if (gf0Var != null && !x8.K0(gf0Var.f399853e)) {
                    this.M.add(gf0Var.f399853e);
                    this.L.put(gf0Var.f399853e, Integer.valueOf(gf0Var.f399852d));
                }
            }
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(this.I);
            this.K.r(arrayList2, this.M);
        }
    }

    public final void P6(String str) {
        if (this.f92788z == null || this.A == null) {
            return;
        }
        int i16 = this.f92781s;
        if (i16 != 4) {
            if (i16 == 5 && !x8.K0(str)) {
                this.A.setText(getString(R.string.bzn, str));
                this.A.setVisibility(0);
                View view = this.f92788z;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/emoji/ui/v2/EmojiStoreV2SingleProductUI", "updateTagTip", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/emoji/ui/v2/EmojiStoreV2SingleProductUI", "updateTagTip", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        } else if (!x8.K0(str)) {
            this.A.setText(getString(R.string.bzt, str));
            this.A.setVisibility(0);
            View view2 = this.f92788z;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/emoji/ui/v2/EmojiStoreV2SingleProductUI", "updateTagTip", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/emoji/ui/v2/EmojiStoreV2SingleProductUI", "updateTagTip", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (x8.K0(str)) {
            this.A.setText("");
            this.A.setVisibility(8);
            View view3 = this.f92788z;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/emoji/ui/v2/EmojiStoreV2SingleProductUI", "updateTagTip", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/emoji/ui/v2/EmojiStoreV2SingleProductUI", "updateTagTip", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.a86;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        if (this.f92781s != 6 || x8.K0(this.f92776n)) {
            setMMTitle(R.string.f47060bz4);
        } else {
            setMMTitle(this.f92776n);
        }
        setBackBtn(new z(this));
        s0 s0Var = new s0(getContext(), 3);
        this.f92786x = s0Var;
        s0Var.f92891n = new a0(this);
        this.f92784v = (PreViewListGridView) findViewById(R.id.i38);
        View viewInflate = ad.b(getContext()).inflate(R.layout.a7v, (ViewGroup) null);
        this.f92787y = viewInflate;
        this.f92788z = viewInflate.findViewById(R.id.dby);
        this.A = (TextView) this.f92787y.findViewById(R.id.deo);
        this.f92784v.addHeaderView(this.f92787y);
        View viewInflate2 = ad.b(getContext()).inflate(R.layout.a7p, (ViewGroup) null);
        this.B = viewInflate2;
        this.f92784v.addFooterView(viewInflate2);
        View view = this.B;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/emoji/ui/v2/EmojiStoreV2SingleProductUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/emoji/ui/v2/EmojiStoreV2SingleProductUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f92784v.setAdapter((ListAdapter) this.f92786x);
        this.f92784v.setOnScrollListener(this);
        MMPullDownView mMPullDownView = (MMPullDownView) findViewById(R.id.ilm);
        this.f92785w = mMPullDownView;
        mMPullDownView.setTopViewVisible(false);
        this.f92785w.setOnBottomLoadDataListener(this.T);
        this.f92785w.setAtBottomCallBack(this.U);
        this.f92785w.setBottomViewVisible(false);
        this.f92785w.setIsBottomShowAll(false);
        this.f92785w.setIsReturnSuperDispatchWhenCancel(true);
        LabelContainerView labelContainerView = (LabelContainerView) findViewById(R.id.mik);
        this.f92769J = labelContainerView;
        ((TextView) labelContainerView.findViewById(android.R.id.title)).setText(R.string.g9i);
        MMTagPanel mMTagPanel = (MMTagPanel) this.f92769J.findViewById(R.id.cee);
        this.K = mMTagPanel;
        mMTagPanel.setTagSelectedBG(R.drawable.b4t);
        this.K.setTagSelectedTextColorRes(R.color.aaq);
        this.I = getString(R.string.bzs);
        this.f92769J.setOnLabelContainerListener(new b0(this));
        this.K.setCallBack(new c0(this));
        addIconOptionMenu(1001, R.drawable.f37535bu4, new d0(this));
        addIconOptionMenu(1002, R.raw.icons_outlined_share, new r(this));
        showOptionMenu(1001, false);
        showOptionMenu(1002, false);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        LabelContainerView labelContainerView = this.f92769J;
        if (labelContainerView == null || labelContainerView.getVisibility() != 0) {
            super.onBackPressed();
            return;
        }
        this.f92769J.setVisibility(8);
        showOptionMenu(1001, this.C);
        setMMTitle(R.string.f47060bz4);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Throwable {
        uu4.r rVar;
        zv4 zv4Var;
        super.onCreate(bundle);
        boolean z16 = false;
        this.f92770e = getIntent().getIntExtra("uin", 0);
        getIntent().getStringExtra("Select_Conv_User");
        this.f92783u = getIntent().getLongExtra("searchID", 0L);
        this.f92771f = getIntent().getStringExtra(d4.COL_ID);
        String stringExtra = getIntent().getStringExtra("tag_id");
        if (!x8.K0(stringExtra)) {
            try {
                this.f92772g = Integer.valueOf(stringExtra).intValue();
            } catch (Exception e16) {
                m2.e("MicroMsg.emoji.EmojiStoreV2SingleProductUI", c4.c(e16), null);
            }
        }
        this.f92773h = getIntent().getStringExtra("tag_desc");
        this.f92774i = getIntent().getStringExtra("keyword");
        this.f92775m = getIntent().getIntExtra("set_id", 0);
        this.f92776n = getIntent().getStringExtra("set_title");
        this.f92777o = getIntent().getStringExtra("set_iconURL");
        this.f92778p = getIntent().getStringExtra("set_desc");
        this.f92779q = getIntent().getStringExtra("headurl");
        this.f92780r = getIntent().getStringExtra("sns_object_data");
        this.f92781s = getIntent().getIntExtra("pageType", 0);
        if (!x8.K0(this.f92780r)) {
            this.f92775m = EmojiLogic.i(this.f92780r);
            this.f92776n = EmojiLogic.j(this.f92780r);
            this.f92777o = EmojiLogic.g(this.f92780r);
            this.f92778p = EmojiLogic.f(this.f92780r);
            this.f92779q = EmojiLogic.h(this.f92780r);
            this.f92781s = EmojiLogic.k(this.f92780r);
        }
        switch (this.f92781s) {
            case 0:
                if (!x8.K0(this.f92774i)) {
                    this.f92781s = 5;
                    this.C = false;
                    this.f92782t = 2;
                    break;
                } else if (!x8.K0(this.f92771f)) {
                    this.f92781s = 2;
                    this.f92782t = 1;
                    break;
                } else if (this.f92770e == 0) {
                    if (this.f92772g == 0) {
                        if (this.f92775m <= 0) {
                            this.f92781s = 1;
                            this.f92782t = 0;
                            break;
                        } else {
                            this.f92781s = 6;
                            this.f92782t = 4;
                            break;
                        }
                    } else {
                        this.f92782t = 3;
                        this.f92781s = 4;
                        break;
                    }
                } else {
                    this.f92781s = 3;
                    this.f92782t = 1;
                    break;
                }
            case 1:
                this.f92782t = 0;
                break;
            case 2:
                if (x8.K0(this.f92771f)) {
                    this.P = true;
                    break;
                }
                break;
            case 3:
                if (this.f92770e == 0) {
                    this.P = true;
                    break;
                }
                break;
            case 4:
                if (this.f92772g == 0) {
                    this.P = true;
                    break;
                }
                break;
            case 5:
                if (x8.K0(this.f92774i)) {
                    this.P = true;
                    break;
                }
                break;
            case 6:
                if (this.f92775m == 0) {
                    this.P = true;
                }
                this.Q = true;
                break;
            default:
                this.P = true;
                break;
        }
        if (this.P) {
            Intent intent = new Intent();
            intent.putExtra("rawUrl", ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).ma().S());
            intent.putExtra("showShare", false);
            oq4.l.j(this, "webview", "com.tencent.mm.plugin.webview.ui.tools.WebViewUI", intent, null);
            finish();
        }
        if (this.Q) {
            int i16 = this.f92775m;
            String str = this.f92776n;
            String str2 = this.f92778p;
            String str3 = this.f92777o;
            String str4 = this.f92779q;
            if (EmojiLogic.t().booleanValue()) {
                Intent intent2 = new Intent();
                intent2.setClass(this, EmojiStoreV3SingleProductAlbumUI.class);
                intent2.putExtra("set_id", i16);
                intent2.putExtra("set_title", str);
                intent2.putExtra("set_desc", str2);
                intent2.putExtra("set_iconURL", str3);
                intent2.putExtra("headurl", str4);
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent2);
                Collections.reverse(arrayList);
                ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/emoji/mgr/EmojiUINavigatorMgr", "startV3SingleProductAlbumUI", "(Landroid/content/Context;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                startActivity((Intent) arrayList.get(0));
                ie0.a.f(this, "com/tencent/mm/plugin/emoji/mgr/EmojiUINavigatorMgr", "startV3SingleProductAlbumUI", "(Landroid/content/Context;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            } else {
                ((l44.a0) bv4.n0.c(l44.a0.class)).b8(this);
            }
            ((t0) t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.plugin.emoji.ui.v2.EmojiStoreV2SingleProductUI$$a
                @Override // java.lang.Runnable
                public final void run() {
                    this.f92789d.finish();
                }
            });
        }
        initView();
        if (this.f92770e == 0 && this.f92781s == 2) {
            ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).getClass();
            r4 r4VarF = r4.f();
            synchronized (r4VarF.f183736a) {
                rVar = r4VarF.f183745j;
            }
            d53 d53VarX0 = rVar.x0(this.f92771f);
            if (d53VarX0 == null || (zv4Var = d53VarX0.f397131d) == null || zv4Var.f416409d == 0 || x8.K0(zv4Var.f416410e)) {
                z16 = true;
            } else {
                int i17 = d53VarX0.f397131d.f416409d;
                this.f92770e = i17;
                m2.j("MicroMsg.emoji.EmojiStoreV2SingleProductUI", "uin:%s ", Integer.valueOf(i17));
            }
        }
        if (z16) {
            this.N = new du1.o(this.f92771f);
            j1.n().f345592b.g(this.N);
            M6(getString(R.string.f46576zq));
        } else {
            K6();
        }
        j1.u().d().x(y2.USERINFO_EMOJI_STORE_NEW_DESIGNER_EMOJI_BOOLEAN, Boolean.FALSE);
        j1.n().f345592b.a(c61.h.CTRL_INDEX, this);
        j1.n().f345592b.a(239, this);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        j1.n().f345592b.s(239, this);
        j1.n().f345592b.s(c61.h.CTRL_INDEX, this);
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.S.dead();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.S.alive();
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        zv4 zv4Var;
        byte[] bArr;
        int type = n1Var.getType();
        q3 q3Var = this.R;
        if (type != 821) {
            if (type == 239) {
                ProgressDialog progressDialog = this.D;
                if (progressDialog != null && progressDialog.isShowing()) {
                    this.D.dismiss();
                }
                if (i17 != 0 || i16 != 0) {
                    showOptionMenu(1001, false);
                    e1.E(getContext(), getString(R.string.bvw), null, true);
                    m2.e("MicroMsg.emoji.EmojiStoreV2SingleProductUI", "open single product ui failed.", null);
                    return;
                }
                d53 d53VarK = ((du1.o) n1Var).K();
                if (d53VarK == null || (zv4Var = d53VarK.f397131d) == null) {
                    return;
                }
                this.f92770e = zv4Var.f416409d;
                if (q3Var != null) {
                    q3Var.sendEmptyMessage(1004);
                    return;
                }
                return;
            }
            return;
        }
        ProgressDialog progressDialog2 = this.D;
        if (progressDialog2 != null && progressDialog2.isShowing()) {
            this.D.dismiss();
        }
        du1.n nVar = (du1.n) n1Var;
        b53 b53VarK = nVar.K();
        this.H = false;
        View view = this.B;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/emoji/ui/v2/EmojiStoreV2SingleProductUI", "loadMoreFinish", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/emoji/ui/v2/EmojiStoreV2SingleProductUI", "loadMoreFinish", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            q3Var.removeMessages(1002);
            q3Var.sendEmptyMessageDelayed(1001, 200L);
        }
        if (((i16 == 0 && i17 == 0) || (i16 == 4 && (i17 == 2 || i17 == 3))) && (((bArr = this.F) == null || bArr.length <= 0) && nVar.f216114f != 3)) {
            O6(b53VarK);
        }
        if (i16 != 0 && i16 != 4) {
            co.a.makeText(getContext(), getString(R.string.c0f), 0).show();
            return;
        }
        this.F = nVar.f216116h;
        if (i17 == 0) {
            N6(b53VarK.f395314d);
            this.G = 0;
        } else if (i17 == 2) {
            N6(b53VarK.f395314d);
            this.G = 2;
        } else if (i17 != 3) {
            co.a.makeText(getContext(), getString(R.string.c0f), 0).show();
        } else {
            this.G = -1;
            N6(b53VarK.f395314d);
        }
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i16, int i17, int i18) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(absListView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        arrayList.add(Integer.valueOf(i18));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/emoji/ui/v2/EmojiStoreV2SingleProductUI", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/emoji/ui/v2/EmojiStoreV2SingleProductUI", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V");
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i16) {
        boolean z16;
        ArrayList arrayList = new ArrayList();
        arrayList.add(absListView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/emoji/ui/v2/EmojiStoreV2SingleProductUI", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V", this, array);
        if (i16 == 0 && absListView.getLastVisiblePosition() == absListView.getCount() - 1 && this.G == 2 && !(z16 = this.H)) {
            if (!z16) {
                L6(this.F);
                this.H = true;
                this.R.sendEmptyMessageDelayed(1002, 200L);
            }
            m2.j("MicroMsg.emoji.EmojiStoreV2SingleProductUI", "[onScrollStateChanged] startLoadRemoteEmoji.", null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/emoji/ui/v2/EmojiStoreV2SingleProductUI", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V");
    }
}
