package com.tencent.mm.plugin.emoji.ui.v2;

import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.r4;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.ad;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import rg0.j1;
import wq4.t53;
import wq4.w53;

/* loaded from: classes4.dex */
public class EmojiStoreV2RewardDetailUI extends MMActivity implements u0, AbsListView.OnScrollListener {

    /* renamed from: e, reason: collision with root package name */
    public String f92750e;

    /* renamed from: f, reason: collision with root package name */
    public String f92751f;

    /* renamed from: g, reason: collision with root package name */
    public String f92752g;

    /* renamed from: h, reason: collision with root package name */
    public String f92753h;

    /* renamed from: i, reason: collision with root package name */
    public View f92754i;

    /* renamed from: m, reason: collision with root package name */
    public ImageView f92755m;

    /* renamed from: n, reason: collision with root package name */
    public TextView f92756n;

    /* renamed from: o, reason: collision with root package name */
    public TextView f92757o;

    /* renamed from: p, reason: collision with root package name */
    public TextView f92758p;

    /* renamed from: q, reason: collision with root package name */
    public View f92759q;

    /* renamed from: r, reason: collision with root package name */
    public ListView f92760r;

    /* renamed from: s, reason: collision with root package name */
    public View f92761s;

    /* renamed from: t, reason: collision with root package name */
    public p f92762t;

    /* renamed from: u, reason: collision with root package name */
    public w53 f92763u;

    /* renamed from: v, reason: collision with root package name */
    public byte[] f92764v;

    /* renamed from: w, reason: collision with root package name */
    public du1.r f92765w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f92766x = false;

    /* renamed from: y, reason: collision with root package name */
    public int f92767y = -1;

    /* renamed from: z, reason: collision with root package name */
    public final q3 f92768z = new n(this);

    public final void K6(boolean z16) {
        if (this.f92766x || this.f92767y == 0) {
            return;
        }
        this.f92765w = new du1.r(this.f92750e, this.f92764v);
        j1.n().f345592b.g(this.f92765w);
        this.f92766x = true;
        if (z16) {
            this.f92768z.sendEmptyMessageDelayed(1002, 200L);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.a7z;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(R.string.bz9);
        setBackBtn(new o(this));
        View viewInflate = ad.b(getContext()).inflate(R.layout.f44835a80, (ViewGroup) null);
        this.f92754i = viewInflate;
        this.f92755m = (ImageView) viewInflate.findViewById(R.id.cvb);
        this.f92756n = (TextView) this.f92754i.findViewById(R.id.l7a);
        this.f92757o = (TextView) this.f92754i.findViewById(R.id.cvc);
        this.f92758p = (TextView) this.f92754i.findViewById(R.id.m2n);
        this.f92759q = findViewById(R.id.m7g);
        this.f92760r = (ListView) findViewById(R.id.gyj);
        View viewInflate2 = ad.b(getContext()).inflate(R.layout.a7p, (ViewGroup) null);
        this.f92761s = viewInflate2;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewInflate2, arrayList.toArray(), "com/tencent/mm/plugin/emoji/ui/v2/EmojiStoreV2RewardDetailUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewInflate2.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewInflate2, "com/tencent/mm/plugin/emoji/ui/v2/EmojiStoreV2RewardDetailUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f92760r.addHeaderView(this.f92754i);
        this.f92760r.addFooterView(this.f92761s);
        p pVar = new p(this, this);
        this.f92762t = pVar;
        this.f92760r.setAdapter((ListAdapter) pVar);
        this.f92760r.setOnScrollListener(this);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        uu4.v vVar;
        super.onCreate(bundle);
        this.f92750e = getIntent().getStringExtra("extra_id");
        this.f92751f = getIntent().getStringExtra("extra_name");
        this.f92752g = getIntent().getStringExtra("extra_iconurl");
        this.f92753h = getIntent().getStringExtra(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
        initView();
        ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).getClass();
        r4 r4VarF = r4.f();
        synchronized (r4VarF.f183736a) {
            vVar = r4VarF.f183744i;
        }
        String str = this.f92750e;
        vVar.getClass();
        w53 w53Var = null;
        if (x8.K0(str)) {
            m2.s("MicroMsg.emoji.EmotionRewardInfoStorage", "getEmotionRewardResponseByPID failed. productID is null.", null);
        } else {
            Cursor cursorK = vVar.f376154d.k("EmotionRewardInfo", new String[]{"content"}, "productID=?", new String[]{str}, null, null, null, 2);
            if (cursorK != null && cursorK.moveToFirst()) {
                try {
                    w53 w53Var2 = new w53();
                    w53Var2.parseFrom(cursorK.getBlob(0));
                    w53Var = w53Var2;
                } catch (IOException e16) {
                    m2.e("MicroMsg.emoji.EmotionRewardInfoStorage", "exception:%s", c4.c(e16));
                }
            }
            if (cursorK != null) {
                cursorK.close();
            }
        }
        this.f92763u = w53Var;
        this.f92765w = new du1.r(this.f92750e, this.f92764v);
        j1.n().f345592b.g(this.f92765w);
        vu0.a aVarB = vu0.a.b();
        String str2 = this.f92752g;
        aVarB.h(str2, this.f92755m, cu1.f.b(this.f92750e, str2));
        this.f92756n.setText(this.f92751f);
        this.f92757o.setText(this.f92753h);
        w53 w53Var3 = this.f92763u;
        if (w53Var3 != null) {
            this.f92758p.setText(getString(R.string.bz_, Integer.valueOf(w53Var3.f413170e)));
        }
        j1.n().f345592b.a(299, this);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        j1.n().f345592b.s(299, this);
        vu0.a.b().n(0);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        View view;
        this.f92766x = false;
        View view2 = this.f92761s;
        if (view2 != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/emoji/ui/v2/EmojiStoreV2RewardDetailUI", "loadMoreFinish", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/emoji/ui/v2/EmojiStoreV2RewardDetailUI", "loadMoreFinish", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            q3 q3Var = this.f92768z;
            q3Var.removeMessages(1002);
            q3Var.sendEmptyMessageDelayed(1001, 200L);
        }
        if (n1Var.getType() != 299) {
            return;
        }
        du1.r rVar = (du1.r) n1Var;
        if (i16 != 0 && i16 != 4) {
            m2.s("MicroMsg.emoji.EmojiStoreV2RewardDetailUI", "unknow errType:%d", Integer.valueOf(i16));
            return;
        }
        this.f92764v = rVar.f216136f;
        com.tencent.mm.modelbase.o oVar = rVar.f216134d;
        if (i17 == 0) {
            this.f92767y = 0;
            com.tencent.mm.protobuf.f fVar = oVar.f66621b.f66604a;
            if (((t53) fVar) != null) {
                this.f92762t.a(((t53) fVar).f410509e);
                return;
            }
            return;
        }
        boolean z16 = true;
        if (i17 != 2) {
            if (i17 == 3) {
                this.f92767y = 1;
                this.f92764v = null;
                this.f92762t.f92871e = true;
                K6(false);
                return;
            }
            return;
        }
        this.f92767y = 2;
        com.tencent.mm.protobuf.f fVar2 = oVar.f66621b.f66604a;
        if (((t53) fVar2) != null) {
            this.f92762t.a(((t53) fVar2).f410509e);
        }
        p pVar = this.f92762t;
        if (pVar != null && (view = this.f92754i) != null) {
            int i18 = pVar.f92875i + pVar.f92874h;
            int height = view.getHeight();
            int iK = is4.a.k(this);
            m2.j("MicroMsg.emoji.EmojiStoreV2RewardDetailUI", "item:%d header:%d window:%d", Integer.valueOf(i18), Integer.valueOf(height), Integer.valueOf(iK));
            if (iK > (i18 * this.f92762t.getCount()) + height) {
                z16 = false;
            }
        }
        if (z16) {
            return;
        }
        K6(false);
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
        ie0.a.b("com/tencent/mm/plugin/emoji/ui/v2/EmojiStoreV2RewardDetailUI", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/emoji/ui/v2/EmojiStoreV2RewardDetailUI", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V");
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(absListView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/emoji/ui/v2/EmojiStoreV2RewardDetailUI", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V", this, array);
        if (i16 == 0 && absListView.getLastVisiblePosition() == absListView.getCount() - 1) {
            if (this.f92767y == 0 || this.f92766x) {
                ie0.a.h(this, "com/tencent/mm/plugin/emoji/ui/v2/EmojiStoreV2RewardDetailUI", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V");
                return;
            } else {
                K6(true);
                m2.j("MicroMsg.emoji.EmojiStoreV2RewardDetailUI", "[onScrollStateChanged] loadMoreData.", null);
                vu0.a.b().n(i16);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/emoji/ui/v2/EmojiStoreV2RewardDetailUI", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V");
    }
}
