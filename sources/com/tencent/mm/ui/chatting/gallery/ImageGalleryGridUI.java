package com.tencent.mm.ui.chatting.gallery;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.AdapterView;
import android.widget.GridView;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.DoFavoriteEvent;
import com.tencent.mm.autogen.events.GalleryPhotoInfoEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.MMActivity;
import dl.ie;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import wq4.km0;

@tw4.a(19)
/* loaded from: classes7.dex */
public class ImageGalleryGridUI extends MMActivity implements AdapterView.OnItemClickListener, ViewTreeObserver.OnPreDrawListener, MenuItem.OnMenuItemClickListener, View.OnClickListener, o3, rn0.i1 {
    public static final /* synthetic */ int F = 0;
    public Animation A;
    public View B;
    public View C;
    public View D;
    public View E;

    /* renamed from: e, reason: collision with root package name */
    public String f188595e;

    /* renamed from: f, reason: collision with root package name */
    public long f188596f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f188597g;

    /* renamed from: h, reason: collision with root package name */
    public int f188598h;

    /* renamed from: i, reason: collision with root package name */
    public GridView f188599i;

    /* renamed from: m, reason: collision with root package name */
    public n1 f188600m;

    /* renamed from: n, reason: collision with root package name */
    public com.tencent.mm.sdk.platformtools.q3 f188601n;

    /* renamed from: o, reason: collision with root package name */
    public Boolean f188602o;

    /* renamed from: p, reason: collision with root package name */
    public TextView f188603p;

    /* renamed from: q, reason: collision with root package name */
    public TextView f188604q;

    /* renamed from: y, reason: collision with root package name */
    public View f188612y;

    /* renamed from: r, reason: collision with root package name */
    public final Runnable f188605r = new p1(this);

    /* renamed from: s, reason: collision with root package name */
    public final IListener f188606s = new IListener<GalleryPhotoInfoEvent>(com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.ui.chatting.gallery.ImageGalleryGridUI.3
        {
            this.__eventId = 1036677180;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            View childAt;
            GalleryPhotoInfoEvent galleryPhotoInfoEvent = (GalleryPhotoInfoEvent) iEvent;
            int i16 = galleryPhotoInfoEvent.f51700g.f213027b;
            ImageGalleryGridUI imageGalleryGridUI = ImageGalleryGridUI.this;
            GridView gridView = imageGalleryGridUI.f188599i;
            if (gridView != null) {
                int firstVisiblePosition = gridView.getFirstVisiblePosition();
                int lastVisiblePosition = imageGalleryGridUI.f188599i.getLastVisiblePosition();
                if (i16 >= firstVisiblePosition && i16 <= lastVisiblePosition && (childAt = imageGalleryGridUI.f188599i.getChildAt(i16 - firstVisiblePosition)) != null) {
                    int[] iArr = new int[2];
                    childAt.getLocationInWindow(iArr);
                    int i17 = iArr[0];
                    ie ieVar = galleryPhotoInfoEvent.f51701h;
                    ieVar.f213147a = i17;
                    ieVar.f213148b = iArr[1];
                    ieVar.f213149c = childAt.getWidth();
                    ieVar.f213150d = childAt.getHeight();
                }
            }
            return false;
        }
    };

    /* renamed from: t, reason: collision with root package name */
    public boolean f188607t = false;

    /* renamed from: u, reason: collision with root package name */
    public boolean f188608u = false;

    /* renamed from: v, reason: collision with root package name */
    public long f188609v = 0;

    /* renamed from: w, reason: collision with root package name */
    public final Runnable f188610w = new t1(this);

    /* renamed from: x, reason: collision with root package name */
    public View f188611x = null;

    /* renamed from: z, reason: collision with root package name */
    public int f188613z = -1;

    @Override // rn0.i1
    public boolean C3() {
        return false;
    }

    public final void K6() {
        p3 p3Var = n3.f189191a;
        if (!p3Var.f189242a.isEmpty() && p3Var.f189243b) {
            this.B.setEnabled(true);
            this.C.setEnabled(true);
            this.D.setEnabled(true);
            this.E.setEnabled(true);
            return;
        }
        this.B.setEnabled(false);
        this.C.setEnabled(false);
        this.D.setEnabled(false);
        this.E.setEnabled(false);
    }

    public final void L6(DoFavoriteEvent doFavoriteEvent) {
        dl.d4 d4Var = doFavoriteEvent.f51437g;
        d4Var.f212565i = this;
        d4Var.f212569m = 45;
        doFavoriteEvent.e();
        int i16 = doFavoriteEvent.f51438h.f212683a;
        if (i16 == -2 || i16 > 0 || i16 > 0) {
            return;
        }
        R6();
        dl.d4 d4Var2 = doFavoriteEvent.f51437g;
        if (14 != d4Var2.f212559c) {
            return;
        }
        km0 km0Var = d4Var2.f212558b;
        if (km0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GalleryGridUI", "want to report record fav, but type count is null", null);
        } else {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11142, Integer.valueOf(km0Var.f403240d), Integer.valueOf(d4Var2.f212558b.f403241e), Integer.valueOf(d4Var2.f212558b.f403242f), Integer.valueOf(d4Var2.f212558b.f403243g), Integer.valueOf(d4Var2.f212558b.f403244h), Integer.valueOf(d4Var2.f212558b.f403245i), Integer.valueOf(d4Var2.f212558b.f403246m), Integer.valueOf(d4Var2.f212558b.f403247n), Integer.valueOf(d4Var2.f212558b.f403248o), Integer.valueOf(d4Var2.f212558b.f403249p), Integer.valueOf(d4Var2.f212558b.f403250q), Integer.valueOf(d4Var2.f212558b.f403251r), Integer.valueOf(d4Var2.f212558b.f403252s), Integer.valueOf(d4Var2.f212558b.f403253t), Integer.valueOf(d4Var2.f212558b.f403254u));
        }
    }

    public final void M6(com.tencent.mm.storage.i8 i8Var) {
        long j16 = this.f188609v + 30000;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f188609v = jCurrentTimeMillis;
        if (j16 < jCurrentTimeMillis) {
            this.f188608u = nt0.n8.b().F();
        }
        if (!this.f188608u) {
            tw4.u7.k(getContext(), null);
            return;
        }
        Intent intent = new Intent();
        intent.setClassName(getContext(), "com.tencent.mm.ui.chatting.AppAttachNewDownloadUI");
        intent.putExtra("app_msg_id", i8Var.getMsgId());
        intent.putExtra("msg_talker", i8Var.V0());
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/ui/chatting/gallery/ImageGalleryGridUI", "enterAppMsgShow", "(Lcom/tencent/mm/storage/MsgInfo;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        startActivity((Intent) arrayList.get(0));
        ie0.a.f(this, "com/tencent/mm/ui/chatting/gallery/ImageGalleryGridUI", "enterAppMsgShow", "(Lcom/tencent/mm/storage/MsgInfo;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void N6(View view, int i16) {
        int width;
        int height;
        if (this.f188600m == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GalleryGridUI", "[ImageGalleryUI] enter", null);
        Intent intent = new Intent(this, (Class<?>) ImageGalleryUI.class);
        intent.putExtra("key_biz_chat_id", this.f188596f);
        intent.putExtra("key_is_biz_chat", this.f188597g);
        intent.putExtra("intent.key.with.footer", true);
        com.tencent.mm.storage.i8 i8Var = (com.tencent.mm.storage.i8) this.f188600m.getItem(i16);
        if (i8Var == null) {
            return;
        }
        int i17 = getResources().getConfiguration().orientation;
        int[] iArr = new int[2];
        if (view != null) {
            width = view.getWidth();
            height = view.getHeight();
            view.getLocationInWindow(iArr);
        } else {
            width = 0;
            height = 0;
        }
        intent.addFlags(536870912);
        intent.putExtra("img_gallery_msg_id", i8Var.getMsgId()).putExtra("img_gallery_msg_svr_id", i8Var.P0()).putExtra("img_gallery_talker", i8Var.V0()).putExtra("img_gallery_chatroom_name", i8Var.V0()).putExtra("img_gallery_orientation", i17);
        if (view != null) {
            intent.putExtra("img_gallery_width", width).putExtra("img_gallery_height", height).putExtra("img_gallery_left", iArr[0]).putExtra("img_gallery_top", iArr[1]).putExtra("img_gallery_enter_from_grid", true);
        } else {
            intent.putExtra("img_gallery_back_from_grid", true);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/ui/chatting/gallery/ImageGalleryGridUI", "enterGallery", "(Landroid/view/View;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        startActivity((Intent) arrayList.get(0));
        ie0.a.f(this, "com/tencent/mm/ui/chatting/gallery/ImageGalleryGridUI", "enterGallery", "(Landroid/view/View;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        overridePendingTransition(0, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.content.pm.PackageInfo O6(android.content.Context r4, java.lang.String r5) {
        /*
            r3 = this;
            r0 = 0
            if (r5 == 0) goto L21
            int r1 = r5.length()
            if (r1 != 0) goto La
            goto L21
        La:
            java.lang.Class<ds.i0> r1 = ds.i0.class
            bv4.m r1 = bv4.n0.c(r1)
            ds.i0 r1 = (ds.i0) r1
            cs.c r1 = (cs.c) r1
            r1.getClass()
            com.tencent.mm.pluginsdk.model.app.m r5 = com.tencent.mm.pluginsdk.model.app.w.g(r5)
            if (r5 != 0) goto L1e
            goto L21
        L1e:
            java.lang.String r5 = r5.field_packageName
            goto L22
        L21:
            r5 = r0
        L22:
            if (r5 != 0) goto L25
            return r0
        L25:
            r1 = 0
            android.content.pm.PackageManager r4 = r4.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L2f
            android.content.pm.PackageInfo r4 = r4.getPackageInfo(r5, r1)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L2f
            return r4
        L2f:
            r4 = move-exception
            java.lang.String r5 = ""
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.String r2 = "MicroMsg.GalleryGridUI"
            com.tencent.mm.sdk.platformtools.m2.n(r2, r4, r5, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.gallery.ImageGalleryGridUI.O6(android.content.Context, java.lang.String):android.content.pm.PackageInfo");
    }

    public String P6(com.tencent.mm.storage.i8 i8Var) {
        String strS;
        String str = this.f188595e;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        String str2 = str == null ? "" : str;
        boolean zE4 = com.tencent.mm.storage.d3.E4(str);
        return (zE4 && zE4 && (strS = nt0.g9.s(i8Var.j())) != null && strS.length() > 0) ? strS : str2;
    }

    public void Q6(int i16) {
        Intent intent = getIntent();
        this.f188602o = Boolean.valueOf(intent.getIntExtra("kintent_intent_source", 0) == 1);
        this.f188595e = intent.getStringExtra("kintent_talker");
        this.f188598h = intent.getIntExtra("kintent_image_index", 0);
        this.f188597g = intent.getBooleanExtra("key_is_biz_chat", false);
        this.f188596f = getIntent().getLongExtra("key_biz_chat_id", -1L);
        setMMTitle(getString(R.string.f45964hs));
        setBackBtn(new q1(this));
        this.f188612y = findViewById(R.id.jqp);
        View viewFindViewById = findViewById(R.id.dth);
        this.B = viewFindViewById;
        viewFindViewById.setOnClickListener(this);
        View viewFindViewById2 = findViewById(R.id.oio);
        this.C = viewFindViewById2;
        viewFindViewById2.setOnClickListener(this);
        View viewFindViewById3 = findViewById(R.id.m9n);
        this.D = viewFindViewById3;
        viewFindViewById3.setOnClickListener(this);
        View viewFindViewById4 = findViewById(R.id.crz);
        this.E = viewFindViewById4;
        viewFindViewById4.setOnClickListener(this);
        this.f188603p = (TextView) findViewById(R.id.f39658rq);
        this.f188604q = (TextView) findViewById(R.id.f39623qp);
        if (i16 == 0) {
            GridView gridView = (GridView) findViewById(R.id.h9h);
            this.f188599i = gridView;
            gridView.setOnItemClickListener(this);
            this.f188599i.setNumColumns(3);
            com.tencent.mm.storage.i8 i8Var = new com.tencent.mm.storage.i8();
            if (this.f188597g) {
                i8Var.d1(this.f188596f);
            }
            n1 n1Var = new n1(this, i8Var, this.f188596f, this.f188595e);
            this.f188600m = n1Var;
            if (n1Var.getCount() == 0) {
                this.f188604q.setVisibility(0);
                return;
            }
            this.f188604q.setVisibility(8);
            this.f188599i.setAdapter((ListAdapter) this.f188600m);
            int firstVisiblePosition = this.f188599i.getFirstVisiblePosition();
            int lastVisiblePosition = this.f188599i.getLastVisiblePosition();
            int i17 = this.f188598h;
            if (i17 < firstVisiblePosition || i17 > lastVisiblePosition) {
                this.f188599i.setSelection(i17);
            }
        } else {
            n1 n1Var2 = this.f188600m;
            if (n1Var2 != null) {
                n1Var2.notifyDataSetChanged();
                int firstVisiblePosition2 = this.f188599i.getFirstVisiblePosition();
                int lastVisiblePosition2 = this.f188599i.getLastVisiblePosition();
                int i18 = this.f188598h;
                if (i18 < firstVisiblePosition2 || i18 > lastVisiblePosition2) {
                    this.f188599i.setSelection(i18);
                }
            }
        }
        this.f188599i.setOnScrollListener(new s1(this));
    }

    public void R6() {
        n3.f189191a.f189243b = false;
        setMMTitle(getString(R.string.f45964hs));
        n1 n1Var = this.f188600m;
        if (n1Var == null) {
            return;
        }
        n1Var.notifyDataSetChanged();
        if (this.f188613z >= 0) {
            GridView gridView = this.f188599i;
            gridView.setPadding(gridView.getPaddingLeft(), this.f188599i.getPaddingTop(), this.f188599i.getPaddingRight(), this.f188613z);
        }
        View view = this.f188612y;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/chatting/gallery/ImageGalleryGridUI", "toNormalMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/ui/chatting/gallery/ImageGalleryGridUI", "toNormalMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        removeOptionMenu(0);
        addTextOptionMenu(0, getString(R.string.fik), this);
    }

    public void S6() {
        p3 p3Var = n3.f189191a;
        setMMTitle(getString(R.string.fjy, Integer.valueOf(p3Var.f())));
        p3Var.f189243b = true;
        if (this.f188600m == null) {
            return;
        }
        if (this.A == null) {
            this.A = AnimationUtils.loadAnimation(this, R.anim.f34704df);
        }
        n1 n1Var = this.f188600m;
        n1Var.f189170v = false;
        n1Var.notifyDataSetChanged();
        View view = this.f188612y;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/chatting/gallery/ImageGalleryGridUI", "toSelectedMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/ui/chatting/gallery/ImageGalleryGridUI", "toSelectedMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f188612y.startAnimation(this.A);
        this.B.setEnabled(false);
        this.C.setEnabled(false);
        this.D.setEnabled(false);
        this.E.setEnabled(false);
        this.f188613z = this.f188599i.getPaddingBottom();
        GridView gridView = this.f188599i;
        gridView.setPadding(gridView.getPaddingLeft(), this.f188599i.getPaddingTop(), this.f188599i.getPaddingRight(), is4.a.h(getContext(), R.dimen.f36734j2));
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11627, 2);
        removeOptionMenu(0);
        addTextOptionMenu(0, getString(R.string.fij), this);
    }

    @Override // com.tencent.mm.ui.chatting.gallery.o3
    public void clear() {
        n1 n1Var = this.f188600m;
        K6();
    }

    @Override // rn0.i1
    public void d2(rn0.h1 h1Var) {
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
        p3 p3Var = n3.f189191a;
        p3Var.f189244c.clear();
        p3Var.b();
        p3Var.f189243b = false;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public boolean fromFullScreenActivity() {
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bk_;
    }

    @Override // com.tencent.mm.ui.chatting.gallery.o3
    public void o0(com.tencent.mm.storage.i8 i8Var, boolean z16) {
        n1 n1Var = this.f188600m;
        setMMTitle(getString(R.string.fjy, Integer.valueOf(n3.f189191a.f())));
        K6();
    }

    @Override // rn0.i1
    public void o6(rn0.h1 h1Var) {
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (n3.f189191a.f189243b) {
            R6();
            return;
        }
        if (this.f188602o.booleanValue()) {
            super.onBackPressed();
            return;
        }
        int i16 = this.f188598h;
        if (i16 >= 0) {
            N6(null, i16);
        }
        finish();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        AppCompatActivity context;
        int i16;
        AppCompatActivity context2;
        int i17;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/gallery/ImageGalleryGridUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        p3 p3Var = n3.f189191a;
        if (p3Var.f189242a.isEmpty()) {
            ie0.a.h(this, "com/tencent/mm/ui/chatting/gallery/ImageGalleryGridUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        boolean zE4 = com.tencent.mm.storage.d3.E4(this.f188595e);
        ArrayList arrayList2 = p3Var.f189242a;
        if (arrayList2 == null || arrayList2.isEmpty()) {
            ie0.a.h(this, "com/tencent/mm/ui/chatting/gallery/ImageGalleryGridUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        if (view.getId() == R.id.crz) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11627, 5);
            CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                copyOnWriteArraySet.add(p53.k1.a((com.tencent.mm.storage.i8) it.next()));
            }
            tw4.e1.z(this, getString(R.string.bav), "", getString(R.string.boo), getString(R.string.f46319sg), new u1(this, copyOnWriteArraySet), null);
        } else if (view.getId() == R.id.dth) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(219L, 18L, 1L, true);
            DoFavoriteEvent doFavoriteEvent = new DoFavoriteEvent();
            if (com.tencent.mm.pluginsdk.model.b2.h(getContext(), doFavoriteEvent, this.f188595e, arrayList2, false, false)) {
                L6(doFavoriteEvent);
                Iterator it5 = arrayList2.iterator();
                while (it5.hasNext()) {
                    com.tencent.mm.ui.chatting.e.c(com.tencent.mm.ui.chatting.c.Fav, com.tencent.mm.ui.chatting.d.Samll, (com.tencent.mm.storage.i8) it5.next(), 0);
                }
            } else {
                int size = arrayList2.size();
                dl.d4 d4Var = doFavoriteEvent.f51437g;
                if (size > 1) {
                    AppCompatActivity context3 = getContext();
                    if (d4Var.f212568l >= 0) {
                        context = getContext();
                        i16 = R.string.caq;
                    } else {
                        context = getContext();
                        i16 = R.string.cap;
                    }
                    String string = context.getString(i16);
                    if (d4Var.f212568l >= 0) {
                        context2 = getContext();
                        i17 = R.string.f46912bb1;
                    } else {
                        context2 = getContext();
                        i17 = R.string.hjg;
                    }
                    tw4.e1.z(context3, string, "", context2.getString(i17), getContext().getString(R.string.baz), new v1(this, doFavoriteEvent, arrayList2), null);
                } else {
                    tw4.e1.i(getContext(), d4Var.f212568l, 0);
                }
            }
        } else if (view.getId() == R.id.oio) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(219L, 19L, 1L, true);
            com.tencent.mm.ui.chatting.t3.d(this, arrayList2, zE4, this.f188595e, this);
            R6();
        } else {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11627, 3);
            ArrayList arrayList3 = new ArrayList();
            Iterator it6 = arrayList2.iterator();
            while (it6.hasNext()) {
                com.tencent.mm.storage.i8 i8Var = (com.tencent.mm.storage.i8) it6.next();
                if (!n0.N(i8Var) && !n0.G(i8Var)) {
                    if (!(i8Var == null ? false : i8Var.P2())) {
                        arrayList3.add(i8Var);
                    }
                }
            }
            if (arrayList3.size() != arrayList2.size()) {
                tw4.e1.n(getContext(), R.string.fjf, R.string.f46545yv, new o1(this, arrayList3), null);
            } else {
                com.tencent.mm.storage.i8 i8Var2 = (com.tencent.mm.storage.i8) arrayList3.get(0);
                if (arrayList2.size() == 1 && i8Var2 != null && i8Var2.n2()) {
                    rn0.q qVarU = rn0.q.u(i8Var2.X1());
                    if (qVarU != null && qVarU.f347435i == 6) {
                        M6(i8Var2);
                    }
                } else {
                    n0.i(this, arrayList2);
                    R6();
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/ui/chatting/gallery/ImageGalleryGridUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f188607t = true;
        this.f188601n = new com.tencent.mm.sdk.platformtools.q3();
        Q6(0);
        this.f188606s.alive();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        this.f188601n.removeCallbacks(this.f188605r);
        this.f188601n = null;
        vu0.a.b().n(0);
        this.f188606s.dead();
        super.onDestroy();
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x047a  */
    @Override // android.widget.AdapterView.OnItemClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onItemClick(android.widget.AdapterView r47, android.view.View r48, int r49, long r50) throws android.content.pm.PackageManager.NameNotFoundException, java.lang.ClassNotFoundException, java.io.UnsupportedEncodingException {
        /*
            Method dump skipped, instructions count: 2973
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.gallery.ImageGalleryGridUI.onItemClick(android.widget.AdapterView, android.view.View, int, long):void");
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        if (!menuItem.getTitle().equals(getString(R.string.fik))) {
            R6();
            return false;
        }
        n3.f189191a.b();
        S6();
        return false;
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        setIntent(intent);
        super.onNewIntent(intent);
        Q6(1);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        n3.f189191a.f189244c.remove(this);
        super.onPause();
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        throw null;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        p3 p3Var = n3.f189191a;
        ArrayList arrayList = p3Var.f189244c;
        arrayList.remove(this);
        arrayList.add(this);
        if (this.f188607t) {
            if (p3Var.f189243b) {
                S6();
            } else {
                R6();
            }
        }
        this.f188601n.postDelayed(this.f188605r, 300L);
        super.onResume();
        n1 n1Var = this.f188600m;
        if (n1Var != null) {
            n1Var.notifyDataSetChanged();
            if (p3Var.f189243b) {
                setMMTitle(getString(R.string.fjy, Integer.valueOf(p3Var.f())));
            }
        }
        this.f188607t = false;
        K6();
    }

    @Override // rn0.i1
    public boolean w1() {
        return false;
    }

    @Override // rn0.i1
    public boolean x6() {
        return true;
    }

    @Override // rn0.i1
    public void z1(Bundle bundle) {
    }

    @Override // rn0.i1
    public void z6(rn0.h1 h1Var) {
        if (h1Var == rn0.h1.del) {
            this.f188600m.q();
            this.f188600m.notifyDataSetChanged();
        }
        R6();
    }
}
