package com.tencent.mm.ui.chatting.gallery;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.DoFavoriteEvent;
import com.tencent.mm.hardcoder.WXHardCoderJNI;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes7.dex */
public class MediaHistoryGalleryUI extends MMActivity implements ox4.d, View.OnClickListener {
    public View A;
    public View B;
    public View C;
    public View D;

    /* renamed from: e */
    public ox4.c f188758e;

    /* renamed from: f */
    public com.tencent.mm.ui.chatting.adapter.a0 f188759f;

    /* renamed from: g */
    public RecyclerView f188760g;

    /* renamed from: h */
    public TextView f188761h;

    /* renamed from: i */
    public String f188762i;

    /* renamed from: m */
    public long f188763m;

    /* renamed from: n */
    public TextView f188764n;

    /* renamed from: o */
    public ProgressDialog f188765o;

    /* renamed from: r */
    public boolean f188768r;

    /* renamed from: s */
    public int f188769s;

    /* renamed from: u */
    public yx4.o f188771u;

    /* renamed from: v */
    public int f188772v;

    /* renamed from: y */
    public int f188775y;

    /* renamed from: z */
    public View f188776z;

    /* renamed from: p */
    public boolean f188766p = false;

    /* renamed from: q */
    public int f188767q = -1;

    /* renamed from: t */
    public boolean f188770t = true;

    /* renamed from: w */
    public long f188773w = 0;

    /* renamed from: x */
    public long f188774x = 0;

    public final void K6(int i16) {
        ((com.tencent.mm.ui.chatting.presenter.u1) this.f188758e).getClass();
        if (!n3.f189191a.f189243b || i16 <= 0) {
            this.f188776z.setEnabled(false);
            this.A.setEnabled(false);
            this.B.setEnabled(false);
            this.C.setEnabled(false);
            return;
        }
        this.f188776z.setEnabled(true);
        this.A.setEnabled(true);
        this.B.setEnabled(true);
        this.C.setEnabled(true);
    }

    public void L6(int i16) {
        O6();
        N6(false, "");
        if (i16 == 0) {
            i16 = R.string.fjw;
        }
        if (this.f188768r) {
            tw4.e1.o(this, i16, R.string.yv, true, null);
        }
        this.f188768r = false;
    }

    public void M6() {
        this.f188768r = false;
        N6(false, "");
        O6();
        int iIndexOf = vj0.b.m().indexOf("/MicroMsg/");
        co.a.makeText(this, getString(R.string.b5f, iIndexOf >= 0 ? vj0.b.m().substring(iIndexOf) : vj0.b.m()), 1).show();
    }

    public final void N6(boolean z16, String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MediaHistoryGalleryUI", "[setProgress] isVisible:%s", Boolean.valueOf(z16));
        if (z16) {
            if (str == null) {
                str = getString(R.string.ggc);
            }
            this.f188765o = com.tencent.mm.ui.widget.dialog.r3.g(this, str, true, 0, null);
        } else {
            ProgressDialog progressDialog = this.f188765o;
            if (progressDialog == null || !progressDialog.isShowing()) {
                return;
            }
            this.f188765o.dismiss();
            this.f188765o = null;
        }
    }

    public void O6() {
        com.tencent.mm.ui.chatting.presenter.u1 u1Var = (com.tencent.mm.ui.chatting.presenter.u1) this.f188758e;
        u1Var.f190020i.f186751r = false;
        p3 p3Var = n3.f189191a;
        p3Var.b();
        p3Var.f189243b = false;
        u1Var.f190020i.notifyDataSetChanged();
        setMMTitle(((com.tencent.mm.ui.chatting.presenter.u1) this.f188758e).f190017f.getString(R.string.ht));
        View view = this.D;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/chatting/gallery/MediaHistoryGalleryUI", "toNormalMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/ui/chatting/gallery/MediaHistoryGalleryUI", "toNormalMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.D.startAnimation(AnimationUtils.loadAnimation(this, R.anim.dd));
        removeOptionMenu(0);
        addTextOptionMenu(0, getString(R.string.fik), new na(this));
    }

    public void P6() {
        com.tencent.mm.ui.chatting.presenter.u1 u1Var = (com.tencent.mm.ui.chatting.presenter.u1) this.f188758e;
        u1Var.f190020i.f186751r = true;
        p3 p3Var = n3.f189191a;
        p3Var.f189243b = true;
        GridLayoutManager gridLayoutManager = (GridLayoutManager) u1Var.d(u1Var.f190017f);
        int iW = gridLayoutManager.w();
        u1Var.f190020i.notifyItemRangeChanged(iW, (gridLayoutManager.y() - iW) + 1, 0);
        ((com.tencent.mm.ui.chatting.presenter.u1) this.f188758e).getClass();
        setMMTitle(getString(R.string.fjy, Integer.valueOf(p3Var.f())));
        View view = this.D;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/chatting/gallery/MediaHistoryGalleryUI", "toSelectedMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/ui/chatting/gallery/MediaHistoryGalleryUI", "toSelectedMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.D.startAnimation(AnimationUtils.loadAnimation(this, R.anim.df));
        ((com.tencent.mm.ui.chatting.presenter.u1) this.f188758e).getClass();
        K6(p3Var.f());
        removeOptionMenu(0);
        addTextOptionMenu(0, getString(R.string.fij), new ma(this));
        ((dz0.ua) ((vj.a8) bv4.n0.c(vj.a8.class))).fa(3);
    }

    @Override // com.tencent.mm.ui.chatting.view.a
    public void f2(com.tencent.mm.ui.chatting.presenter.t tVar) {
        this.f188758e = (ox4.c) tVar;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bxc;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        super.initView();
        this.D = findViewById(R.id.jqp);
        this.A = findViewById(R.id.oio);
        this.C = findViewById(R.id.crz);
        this.B = findViewById(R.id.m9n);
        View viewFindViewById = findViewById(R.id.dth);
        this.f188776z = viewFindViewById;
        viewFindViewById.setTag(1);
        this.A.setTag(0);
        this.B.setTag(3);
        this.C.setTag(2);
        this.f188776z.setOnClickListener(this);
        this.A.setOnClickListener(this);
        this.B.setOnClickListener(this);
        this.C.setOnClickListener(this);
        this.f188761h = (TextView) findViewById(R.id.rq);
        this.f188764n = (TextView) findViewById(R.id.mf6);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.h0u);
        this.f188760g = recyclerView;
        recyclerView.setBackgroundColor(getResources().getColor(R.color.cf));
        findViewById(R.id.ch8).setBackgroundColor(getResources().getColor(R.color.cf));
        this.f188760g.setLayoutManager(((com.tencent.mm.ui.chatting.presenter.u1) this.f188758e).d(this));
        RecyclerView recyclerView2 = this.f188760g;
        com.tencent.mm.ui.chatting.presenter.u1 u1Var = (com.tencent.mm.ui.chatting.presenter.u1) this.f188758e;
        u1Var.getClass();
        recyclerView2.N(new com.tencent.mm.ui.chatting.presenter.m1(u1Var, this));
        ox4.c cVar = this.f188758e;
        String str = this.f188762i;
        long j16 = this.f188763m;
        com.tencent.mm.ui.chatting.presenter.u1 u1Var2 = (com.tencent.mm.ui.chatting.presenter.u1) cVar;
        u1Var2.f190018g = str;
        u1Var2.f190019h = j16;
        ArrayList arrayList = u1Var2.f190016e;
        if (j16 == -1) {
            u1Var2.f190020i = new com.tencent.mm.ui.chatting.adapter.a0(u1Var2.f190017f, arrayList, 4, str);
        } else {
            u1Var2.f190020i = new com.tencent.mm.ui.chatting.adapter.a0(u1Var2.f190017f, arrayList, 4, str, j16);
        }
        com.tencent.mm.ui.chatting.adapter.a0 a0Var = u1Var2.f190020i;
        a0Var.f186749p = new com.tencent.mm.ui.chatting.presenter.n1(u1Var2);
        this.f188759f = a0Var;
        this.f188760g.setAdapter(a0Var);
        this.f188760g.setHasFixedSize(true);
        this.f188760g.setOnScrollListener(new ia(this));
        if (this.f188771u == null) {
            this.f188771u = new yx4.o(this, this.f188762i, this.f188772v);
        }
        this.f188760g.f(new ka(this));
        setMMTitle(((com.tencent.mm.ui.chatting.presenter.u1) this.f188758e).f190017f.getString(R.string.ht));
        setBackBtn(new la(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        yx4.o oVar = this.f188771u;
        if (oVar != null) {
            oVar.b();
        }
        super.onBackPressed();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MediaHistoryGalleryUI", "[onBackPressed] ", null);
        if (this.f188768r) {
            ((com.tencent.mm.ui.chatting.presenter.u1) this.f188758e).j();
        } else {
            finish();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/gallery/MediaHistoryGalleryUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ox4.c cVar = this.f188758e;
        int iIntValue = ((Integer) view.getTag()).intValue();
        com.tencent.mm.ui.chatting.presenter.u1 u1Var = (com.tencent.mm.ui.chatting.presenter.u1) cVar;
        u1Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MediaHistoryGalleryPresenter", "[handleSelectedItem] type:%s", Integer.valueOf(iIntValue));
        ArrayList arrayList2 = n3.f189191a.f189242a;
        Context context = u1Var.f190017f;
        if (iIntValue == 0) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(219L, 19L, 1L, true);
            com.tencent.mm.ui.chatting.t3.d(context, arrayList2, com.tencent.mm.storage.d3.E4(u1Var.f190018g), u1Var.f190018g, new com.tencent.mm.ui.chatting.presenter.i1(u1Var));
            ((MediaHistoryGalleryUI) u1Var.f190015d).O6();
        } else if (iIntValue == 1) {
            Iterator it = arrayList2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(219L, 18L, 1L, true);
                    DoFavoriteEvent doFavoriteEvent = new DoFavoriteEvent();
                    if (com.tencent.mm.pluginsdk.model.b2.h(u1Var.f190017f, doFavoriteEvent, u1Var.f190018g, arrayList2, false, false)) {
                        u1Var.c(doFavoriteEvent);
                        Iterator it5 = arrayList2.iterator();
                        while (it5.hasNext()) {
                            com.tencent.mm.ui.chatting.e.c(com.tencent.mm.ui.chatting.c.Fav, com.tencent.mm.ui.chatting.d.Samll, (com.tencent.mm.storage.i8) it5.next(), 0);
                        }
                    } else {
                        int size = arrayList2.size();
                        dl.d4 d4Var = doFavoriteEvent.f51437g;
                        if (size > 1) {
                            tw4.e1.z(context, context.getString(d4Var.f212568l >= 0 ? R.string.caq : R.string.cap), "", context.getString(d4Var.f212568l >= 0 ? R.string.bb1 : R.string.hjg), context.getString(R.string.baz), new com.tencent.mm.ui.chatting.presenter.f1(u1Var, doFavoriteEvent, arrayList2), null);
                        } else {
                            tw4.e1.i(context, d4Var.f212568l, 0);
                        }
                    }
                    ((MediaHistoryGalleryUI) u1Var.f190015d).O6();
                } else if (!com.tencent.mm.ui.chatting.q9.c((com.tencent.mm.storage.i8) it.next())) {
                    tw4.u7.makeText(context, R.string.cal, 0).show();
                    break;
                }
            }
        } else if (iIntValue == 2) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11627, 5);
            CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
            Iterator it6 = arrayList2.iterator();
            while (it6.hasNext()) {
                copyOnWriteArraySet.add(p53.k1.a((com.tencent.mm.storage.i8) it6.next()));
            }
            tw4.e1.z(context, context.getString(R.string.bav), "", context.getString(R.string.boo), context.getString(R.string.sg), new com.tencent.mm.ui.chatting.presenter.h1(u1Var, copyOnWriteArraySet, arrayList2), null);
        } else if (iIntValue == 3) {
            ((m70.g) ((n70.b0) bv4.n0.c(n70.b0.class))).ma(context, new com.tencent.mm.ui.chatting.presenter.t1(u1Var, arrayList2), new com.tencent.mm.ui.chatting.presenter.t0(u1Var));
        }
        ie0.a.h(this, "com/tencent/mm/ui/chatting/gallery/MediaHistoryGalleryUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        qo4.l1.f(this);
        super.onCreate(bundle);
        this.f188766p = true;
        Intent intent = getIntent();
        intent.getIntExtra("kintent_intent_source", 0);
        this.f188762i = intent.getStringExtra("kintent_talker");
        this.f188767q = intent.getIntExtra("kintent_image_index", -1);
        intent.getBooleanExtra("key_is_biz_chat", false);
        this.f188763m = getIntent().getLongExtra("key_biz_chat_id", -1L);
        this.f188772v = intent.getIntExtra("key_gallery_enter_scene", -1);
        com.tencent.mm.ui.chatting.presenter.u1 u1Var = getIntent().getIntExtra("key_media_type", -1) != 1 ? new com.tencent.mm.ui.chatting.presenter.u1(this) : new com.tencent.mm.ui.chatting.presenter.u1(this);
        u1Var.f190015d = this;
        this.f188758e = u1Var;
        u1Var.f190022n.alive();
        ArrayList arrayList = n3.f189191a.f189244c;
        arrayList.remove(u1Var);
        arrayList.add(u1Var);
        setActionbarColor(getContext().getResources().getColor(R.color.j7));
        setNavigationbarColor(getContext().getResources().getColor(R.color.j7));
        initView();
        ((com.tencent.mm.ui.chatting.presenter.u1) this.f188758e).i(true, this.f188767q);
        qo4.l1.c(this);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.MediaHistoryGalleryUI);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        com.tencent.mm.ui.chatting.presenter.u1 u1Var = (com.tencent.mm.ui.chatting.presenter.u1) this.f188758e;
        u1Var.f190022n.dead();
        MediaHistoryGalleryUI mediaHistoryGalleryUI = (MediaHistoryGalleryUI) u1Var.f190015d;
        mediaHistoryGalleryUI.getClass();
        mediaHistoryGalleryUI.f188758e = null;
        u1Var.f190015d = null;
        ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
        com.tencent.mm.modelimage.c2.ga().d(u1Var);
        ((gb0.g1) ((hb0.o0) bv4.n0.c(hb0.o0.class))).getClass();
        aw0.m2.ya().y(u1Var);
        p3 p3Var = n3.f189191a;
        p3Var.f189244c.clear();
        p3Var.b();
        p3Var.f189243b = false;
        com.tencent.mm.ui.chatting.t3.a();
        yx4.o oVar = this.f188771u;
        if (oVar != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MediaHistoryQueryHeaderUI", "destroy, " + oVar.f440303d + ", " + oVar.f440302c + ", " + oVar.f440308i, null);
            kotlinx.coroutines.q2 q2Var = oVar.f440310k;
            if (q2Var != null) {
                kotlinx.coroutines.o2.a(q2Var, null, 1, null);
            }
            kotlinx.coroutines.y0.e(oVar.f440309j, null, 1, null);
            if (oVar.f440303d && !oVar.a() && oVar.f440311l) {
                ((dz0.ua) ((vj.a8) bv4.n0.c(vj.a8.class))).Ba();
            }
            ((dz0.ua) ((vj.a8) bv4.n0.c(vj.a8.class))).fa(6);
            this.f188771u = null;
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        ri.m mVar;
        super.onPause();
        WXHardCoderJNI.getInstance().stopPerformance(WXHardCoderJNI.getInstance().getHcMediaGalleryScrollEnable(), this.f188769s);
        this.f188769s = 0;
        if (pg.d.c() && pg.d.d().a(ki.b.class) != null && (mVar = ((ki.b) pg.d.d().a(ki.b.class)).f289571n) != null) {
            this.f188773w = Math.max(0L, ((int) mVar.f346064e) - this.f188773w);
        }
        this.f188774x = com.tencent.mm.sdk.platformtools.x8.i1() > this.f188774x ? com.tencent.mm.sdk.platformtools.x8.i1() - this.f188774x : 1L;
        WXHardCoderJNI.getInstance().reportFPS(703, WXHardCoderJNI.getInstance().getHcMediaGalleryScrollAction(), 1, this.f188773w, this.f188774x);
        this.f188773w = 0L;
        this.f188774x = 0L;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        ri.m mVar;
        this.f188774x = com.tencent.mm.sdk.platformtools.x8.i1();
        if (pg.d.c() && pg.d.d().a(ki.b.class) != null && (mVar = ((ki.b) pg.d.d().a(ki.b.class)).f289571n) != null) {
            this.f188773w = (int) mVar.f346064e;
        }
        super.onResume();
        com.tencent.mm.ui.chatting.presenter.u1 u1Var = (com.tencent.mm.ui.chatting.presenter.u1) this.f188758e;
        if (u1Var.f190023o) {
            p3 p3Var = n3.f189191a;
            if (p3Var.f189243b) {
                ox4.d dVar = u1Var.f190015d;
                int iF = p3Var.f();
                MediaHistoryGalleryUI mediaHistoryGalleryUI = (MediaHistoryGalleryUI) dVar;
                mediaHistoryGalleryUI.setMMTitle(mediaHistoryGalleryUI.getString(R.string.fjy, Integer.valueOf(iF)));
                mediaHistoryGalleryUI.K6(iF);
                u1Var.f190020i.notifyDataSetChanged();
            }
        }
        if (this.f188766p) {
            ((com.tencent.mm.ui.chatting.presenter.u1) this.f188758e).getClass();
            if (n3.f189191a.f189243b) {
                P6();
            } else {
                O6();
            }
        }
        yx4.o oVar = this.f188771u;
        if (oVar != null && !this.f188766p) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MediaHistoryQueryHeaderUI", "onActivityResumeToUpdateSug", null);
            if (((dz0.ua) ((vj.a8) bv4.n0.c(vj.a8.class))).sa() && oVar.f440303d) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MediaHistoryQueryHeaderUI", "onActivityResultToUpdateSug", null);
                ((dz0.ua) ((vj.a8) bv4.n0.c(vj.a8.class))).aa(oVar.f440301b);
                yx4.u uVar = oVar.f440306g;
                if (uVar != null) {
                    uVar.a(new yx4.g(oVar), null);
                }
            }
        }
        this.f188766p = false;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(dw4.b1.class);
    }
}
