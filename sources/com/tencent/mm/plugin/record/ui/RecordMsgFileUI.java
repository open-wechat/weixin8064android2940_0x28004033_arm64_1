package com.tencent.mm.plugin.record.ui;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.handoff.model.AbsHandOffFile;
import com.tencent.mm.pluginsdk.model.g3;
import com.tencent.mm.pluginsdk.ui.tools.w3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMImageView;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.r7;
import com.tencent.mm.vfs.w6;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import nt0.n8;
import nt0.p7;
import org.xml.sax.SAXException;
import vj.j8;
import wq4.cl0;
import wq4.zk0;

/* loaded from: classes7.dex */
public class RecordMsgFileUI extends MMActivity implements mh3.t {
    public static final long H = ho.c.j();
    public static final /* synthetic */ int I = 0;
    public oh3.b2 A;
    public boolean F;

    /* renamed from: e, reason: collision with root package name */
    public Button f146065e;

    /* renamed from: f, reason: collision with root package name */
    public Button f146066f;

    /* renamed from: g, reason: collision with root package name */
    public Button f146067g;

    /* renamed from: h, reason: collision with root package name */
    public MMImageView f146068h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f146069i;

    /* renamed from: m, reason: collision with root package name */
    public TextView f146070m;

    /* renamed from: n, reason: collision with root package name */
    public ProgressBar f146071n;

    /* renamed from: o, reason: collision with root package name */
    public TextView f146072o;

    /* renamed from: p, reason: collision with root package name */
    public View f146073p;

    /* renamed from: q, reason: collision with root package name */
    public View f146074q;

    /* renamed from: t, reason: collision with root package name */
    public long f146077t;

    /* renamed from: u, reason: collision with root package name */
    public String f146078u;

    /* renamed from: v, reason: collision with root package name */
    public String f146079v;

    /* renamed from: w, reason: collision with root package name */
    public zk0 f146080w;

    /* renamed from: y, reason: collision with root package name */
    public i8 f146082y;

    /* renamed from: z, reason: collision with root package name */
    public AbsHandOffFile f146083z;

    /* renamed from: r, reason: collision with root package name */
    public w3 f146075r = null;

    /* renamed from: s, reason: collision with root package name */
    public final q3 f146076s = new q3();

    /* renamed from: x, reason: collision with root package name */
    public boolean f146081x = false;
    public boolean B = false;
    public boolean C = false;
    public boolean D = false;
    public boolean E = false;
    public final hu0.d1 G = new hu0.d1() { // from class: com.tencent.mm.plugin.record.ui.RecordMsgFileUI$$a
        @Override // hu0.d1
        public final void a(int i16, hu0.e1 e1Var) {
            int i17 = RecordMsgFileUI.I;
            RecordMsgFileUI recordMsgFileUI = this.f146084d;
            recordMsgFileUI.getClass();
            if (e1Var.f264901d.equals(recordMsgFileUI.f146079v)) {
                m2.j("MicroMsg.RecordMsgFileUI", "CdnMediaListener %s %s %s", Long.valueOf(recordMsgFileUI.f146077t), Integer.valueOf(i16), e1Var.f264901d);
                mh3.y yVarZ = oh3.g2.z(e1Var);
                yVarZ.field_status = i16 != 1 ? i16 != 2 ? i16 != 3 ? 1 : 4 : 3 : 2;
                recordMsgFileUI.b1(0, yVarZ);
            }
        }
    };

    public final int K6() {
        int i16 = this.f146080w.I;
        if (i16 == 15) {
            return 4;
        }
        return i16;
    }

    public final String L6() throws NoSuchAlgorithmException {
        r6 r6Var = new r6(oh3.g2.H(this.f146080w, this.f146078u, this.f146077t, 1));
        if (r6Var.m()) {
            return r6Var.o();
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(n8.b().f());
        sb6.append("web/");
        String str = this.f146080w.G;
        if (str == null) {
            str = "";
        }
        sb6.append(rj.k.g(str.getBytes()));
        return sb6.toString();
    }

    public final void M6() {
        this.f146067g.setVisibility(8);
        this.f146065e.setVisibility(8);
        this.f146066f.setVisibility(8);
        this.f146070m.setVisibility(8);
        View view = this.f146073p;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/record/ui/RecordMsgFileUI", "initDownloadingStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/record/ui/RecordMsgFileUI", "initDownloadingStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        T6(((oh3.t1) ((lh3.i) ((mh3.q) bv4.n0.c(mh3.q.class))).Ia()).O0(this.f146079v));
    }

    public final void N6() {
        cl0 cl0Var;
        if (this.f146083z.getFileStatus() != 1) {
            this.f146083z.setFileStatus(1);
            AbsHandOffFile absHandOffFile = this.f146083z;
            String strT = oh3.g2.t(this.f146080w, this.f146078u, this.f146077t, 1);
            if (strT == null) {
                strT = "";
            }
            absHandOffFile.setFullPath(strT);
            ((mx2.i) bv4.n0.c(mx2.i.class)).B9(this.f146083z);
            ((mx2.i) bv4.n0.c(mx2.i.class)).qb(this.f146083z);
        }
        if (K6() == 15 && (cl0Var = this.f146080w.F1) != null && !x8.K0(cl0Var.f396531d) && !x8.K0(this.f146080w.F1.f396534g)) {
            this.C = true;
            this.f146068h.setVisibility(8);
            View view = this.f146073p;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/record/ui/RecordMsgFileUI", "initOpenFileStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/record/ui/RecordMsgFileUI", "initOpenFileStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f146067g.setVisibility(8);
            this.f146065e.setVisibility(8);
            this.f146066f.setVisibility(8);
            this.f146070m.setVisibility(8);
            String strT2 = oh3.g2.t(this.f146080w, this.f146078u, this.f146077t, 1);
            eo.k.b();
            ViewGroup viewGroup = (ViewGroup) findViewById(R.id.oy7);
            this.f146075r = com.tencent.mm.pluginsdk.ui.tools.i8.a(getContext());
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
            layoutParams.addRule(13);
            viewGroup.addView((View) this.f146075r, 0, layoutParams);
            this.f146075r.setVideoCallback(new j1(this));
            eo.k.b();
            if (strT2 != null) {
                this.f146075r.stop();
                this.f146075r.setVideoPath(strT2);
            }
            eo.k.b();
            if (n8.c() != null) {
                ((com.tencent.mm.booter.b) n8.c()).a();
            }
        }
        if (K6() == 15 || K6() == 4) {
            if (this.C) {
                return;
            }
            View view2 = this.f146073p;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/record/ui/RecordMsgFileUI", "initOpenFileStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/record/ui/RecordMsgFileUI", "initOpenFileStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f146067g.setVisibility(8);
            this.f146065e.setVisibility(8);
            this.f146066f.setVisibility(0);
            this.f146066f.setText(R.string.cb9);
            this.f146070m.setVisibility(8);
            R6();
            return;
        }
        if (this.f146081x) {
            this.f146066f.setText(R.string.f46479x2);
            this.f146070m.setVisibility(8);
            View view3 = this.f146073p;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/record/ui/RecordMsgFileUI", "initOpenFileStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/record/ui/RecordMsgFileUI", "initOpenFileStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f146067g.setVisibility(8);
            this.f146066f.setVisibility(0);
            return;
        }
        View view4 = this.f146073p;
        ArrayList arrayList4 = new ArrayList();
        ThreadLocal threadLocal4 = je0.c.f279565a;
        arrayList4.add(8);
        Collections.reverse(arrayList4);
        ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/record/ui/RecordMsgFileUI", "initOpenFileStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(view4, "com/tencent/mm/plugin/record/ui/RecordMsgFileUI", "initOpenFileStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f146067g.setVisibility(4);
        if (x8.K0(this.f146080w.A)) {
            this.f146065e.setVisibility(8);
        } else {
            this.f146065e.setVisibility(0);
        }
        this.f146066f.setVisibility(0);
        this.f146070m.setVisibility(0);
    }

    public final void O6() {
        this.f146067g.setVisibility(8);
        this.f146065e.setVisibility(8);
        this.f146066f.setVisibility(8);
        View view = this.f146073p;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/record/ui/RecordMsgFileUI", "initOutOfDateStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/record/ui/RecordMsgFileUI", "initOutOfDateStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f146070m.setVisibility(0);
        if (this.f146080w.I == 4) {
            this.f146070m.setGravity(17);
            this.f146070m.setText(R.string.cbv);
            return;
        }
        this.f146070m.setGravity(17);
        this.f146070m.setText(R.string.cbu);
        if (this.F) {
            return;
        }
        this.F = true;
        S6(8, 6);
    }

    public final void P6() {
        View view = this.f146073p;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/record/ui/RecordMsgFileUI", "initWaitDownloadStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/record/ui/RecordMsgFileUI", "initWaitDownloadStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f146066f.setVisibility(8);
        if (x8.K0(this.f146080w.A)) {
            this.f146065e.setVisibility(8);
        } else {
            this.f146065e.setVisibility(0);
        }
        this.f146067g.setVisibility(0);
        this.f146067g.setText(R.string.cb7);
        this.f146070m.setVisibility(8);
    }

    public final void Q6(mh3.y yVar, boolean z16) {
        if (1 == yVar.field_type) {
            int i16 = yVar.field_fileType;
            if ((i16 == 7 || i16 == 5) && this.E) {
                try {
                    i8 i8VarCh = sn0.g0.ch(this.f146078u, Long.valueOf(yVar.field_mediaId.split("@")[2]).longValue());
                    ((we3.x) ((jp1.t) bv4.n0.c(jp1.t.class))).aa(false, yVar.field_dataId, i8VarCh.P0(), z16, false, i8VarCh.V0());
                } catch (Exception unused) {
                }
            }
        }
    }

    public final void R6() {
        if (this.D) {
            return;
        }
        this.D = true;
        Intent intent = new Intent();
        intent.putExtra("key_detail_fav_path", oh3.g2.t(this.f146080w, this.f146078u, this.f146077t, 1));
        intent.putExtra("key_detail_fav_thumb_path", oh3.g2.H(this.f146080w, this.f146078u, this.f146077t, 1));
        intent.putExtra("key_detail_fav_video_duration", this.f146080w.f416120y);
        intent.putExtra("key_detail_statExtStr", this.f146080w.I1);
        intent.putExtra("key_detail_fav_video_scene_from", 1);
        intent.putExtra("key_detail_msg_uuid", this.f146080w.f416086h2);
        ((yz.q) ((zz.u) bv4.n0.c(zz.u.class))).getClass();
        vz1.o1.C0(this, ".ui.detail.FavoriteVideoPlayUI", intent, null);
        finish();
    }

    public final void S6(int i16, int i17) {
        if (8 == K6()) {
            int i18 = this.f146080w.R > 26214400 ? 7 : 5;
            ql3.f.INSTANCE.idkeyStat(1203L, i17, 1L, false);
            ph3.a.f327337a.b(this.f146082y, this.f146080w, 4, i18);
        }
    }

    public final void T6(mh3.y yVar) {
        int i16;
        int iMax;
        int i17;
        if (yVar != null) {
            iMax = (int) ((yVar.field_offset / Math.max(1, yVar.field_totalLen)) * 100.0f);
            i17 = yVar.field_offset;
            i16 = yVar.field_totalLen;
        } else {
            i16 = (int) this.f146080w.R;
            iMax = 0;
            i17 = 0;
        }
        this.f146076s.post(new w0(this, iMax, i17, i16));
    }

    @Override // mh3.t
    public void b1(int i16, mh3.y yVar) {
        if (yVar == null) {
            m2.s("MicroMsg.RecordMsgFileUI", "on cdn info changed, but cdn info is null", null);
            return;
        }
        if (this.f146079v.equals(yVar.field_mediaId)) {
            int i17 = yVar.field_status;
            q3 q3Var = this.f146076s;
            if (i17 == 2) {
                q3Var.post(new x0(this));
                Q6(yVar, true);
                S6(0, 2);
                ql3.f.INSTANCE.idkeyStat(1203L, 5L, this.f146080w.R, false);
                return;
            }
            if (i17 == 3) {
                q3Var.post(new z0(this));
                Q6(yVar, false);
                S6(1, 4);
            } else {
                if (i17 != 4) {
                    T6(yVar);
                    return;
                }
                Q6(yVar, false);
                q3Var.post(new y0(this));
                S6(1, 3);
            }
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.acx;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        ((as.a) ((bs.v) bv4.n0.c(bs.v.class))).getClass();
        com.tencent.mm.pluginsdk.ui.tools.f.h(this, i16, i17, intent, true, R.string.brq, R.string.brr, 5);
        if (i17 == -1 && i16 == 1001) {
            String stringExtra = intent == null ? null : intent.getStringExtra("Select_Conv_User");
            String stringExtra2 = intent != null ? intent.getStringExtra("custom_send_text") : null;
            r3 r3VarP = tw4.e1.P(getContext(), "", getString(R.string.cax), true, false, null);
            K6();
            k1 k1Var = new k1(this, r3VarP);
            if (x8.K0(stringExtra)) {
                return;
            }
            ArrayList arrayListP1 = x8.P1(stringExtra.split(","));
            if (K6() == 4 || K6() == 15) {
                rg0.j1.e().j(new l1(this, arrayListP1, stringExtra2, k1Var));
            } else {
                rg0.j1.e().j(new v0(this, arrayListP1, stringExtra2, k1Var));
            }
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws SAXException, IOException {
        boolean z16;
        int i16;
        super.onCreate(bundle);
        this.A = new oh3.b2();
        this.f146077t = getIntent().getLongExtra("message_id", -1L);
        String stringExtra = getIntent().getStringExtra("message_talker");
        this.f146078u = stringExtra;
        this.f146082y = sn0.g0.ch(stringExtra, this.f146077t);
        String stringExtra2 = getIntent().getStringExtra("record_data_id");
        if (this.f146082y == null) {
            m2.s("MicroMsg.RecordMsgFileUI", "get record msg data error, msg null", null);
            finish();
            return;
        }
        zk0 zk0VarN = oh3.g2.n(getIntent().getStringExtra("record_xml"), stringExtra2);
        this.f146080w = zk0VarN;
        if (zk0VarN == null) {
            rn0.q qVarU = rn0.q.u(this.f146082y.X1());
            if (qVarU == null) {
                m2.s("MicroMsg.RecordMsgFileUI", "get record msg data error, content null", null);
                finish();
                return;
            }
            this.f146080w = oh3.g2.n(qVarU.f347428g0, stringExtra2);
        }
        if (this.f146080w == null) {
            m2.s("MicroMsg.RecordMsgFileUI", "get data error, empty", null);
            finish();
            return;
        }
        final Bundle bundleExtra = getIntent().getBundleExtra("jumpChat");
        if (bundleExtra == null || !bundleExtra.containsKey("u")) {
            z16 = true;
        } else {
            String str = this.f146080w.K;
            ((as.s) ((bs.a0) bv4.n0.c(bs.a0.class))).getClass();
            if (g3.l(str)) {
                bundleExtra.putString("dn", ((ho1.f0) ((p7) bv4.n0.c(p7.class))).fa(this, bundleExtra));
                Parcel parcelObtain = Parcel.obtain();
                parcelObtain.writeBundle(bundleExtra);
                byte[] bArrMarshall = parcelObtain.marshall();
                parcelObtain.recycle();
                r7 r7Var = q7.f199827a;
                w6.S(vj0.b.i0("miniQBArg").t() + "/jumpChat", bArrMarshall);
                if (!((as.a) ((bs.v) bv4.n0.c(bs.v.class))).ga(oh3.g2.t(this.f146080w, this.f146078u, this.f146077t, 1), str, 2)) {
                    z16 = false;
                }
            }
            p7 p7Var = (p7) bv4.n0.c(p7.class);
            TextView textView = (TextView) findViewById(R.id.taw);
            textView.setVisibility(0);
            final ho1.f0 f0Var = (ho1.f0) p7Var;
            textView.setText(f0Var.ga(this, bundleExtra, textView.getTextSize()));
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.plugin.record.ui.RecordMsgFileUI$$b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i17 = RecordMsgFileUI.I;
                    RecordMsgFileUI recordMsgFileUI = this.f146085d;
                    recordMsgFileUI.getClass();
                    ArrayList arrayList = new ArrayList();
                    p7 p7Var2 = f0Var;
                    arrayList.add(p7Var2);
                    Bundle bundle2 = bundleExtra;
                    arrayList.add(bundle2);
                    arrayList.add(view);
                    Object[] array = arrayList.toArray();
                    arrayList.clear();
                    ie0.a.b("com/tencent/mm/plugin/record/ui/RecordMsgFileUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", recordMsgFileUI, array);
                    ((ho1.f0) p7Var2).aa(recordMsgFileUI, bundle2);
                    ie0.a.h(recordMsgFileUI, "com/tencent/mm/plugin/record/ui/RecordMsgFileUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                }
            });
            z16 = true;
        }
        if (!z16) {
            finish();
            return;
        }
        this.f146081x = ((pa0.f2) ((j8) bv4.n0.c(j8.class))).da(this.f146080w.K);
        this.f146079v = oh3.g2.y(this.f146080w.T, this.f146078u, this.f146077t, true);
        this.f146065e = (Button) findViewById(R.id.l3u);
        this.f146066f = (Button) findViewById(R.id.kio);
        this.f146067g = (Button) findViewById(R.id.f40723d31);
        this.f146068h = (MMImageView) findViewById(R.id.h6y);
        this.f146069i = (TextView) findViewById(R.id.k3s);
        this.f146070m = (TextView) findViewById(R.id.f43513ob5);
        this.f146074q = findViewById(R.id.f40729d40);
        this.f146073p = findViewById(R.id.d3v);
        this.f146071n = (ProgressBar) findViewById(R.id.d3t);
        this.f146072o = (TextView) findViewById(R.id.d3x);
        if (4 == K6()) {
            setMMTitle(R.string.cdy);
        } else if (15 == K6()) {
            setMMTitle(R.string.ccx);
            findViewById(R.id.oy7).setBackgroundResource(R.color.f35550f3);
        } else {
            setMMTitle(R.string.cav);
        }
        if (K6() == 4) {
            this.f146068h.setImageResource(R.raw.app_attach_file_icon_video);
        } else {
            this.f146068h.setImageResource(qo4.w.a(this.f146080w.K));
        }
        this.f146069i.setText(this.f146080w.f416077d);
        setBackBtn(new a1(this));
        this.f146066f.setOnClickListener(new b1(this));
        String str2 = this.f146080w.A;
        if (!x8.K0(str2)) {
            this.f146065e.setOnClickListener(new c1(this, str2));
        }
        this.f146067g.setOnClickListener(new d1(this));
        this.f146074q.setOnClickListener(new e1(this));
        i8 i8VarCh = sn0.g0.ch(this.f146078u, this.f146077t);
        v20.e eVar = (v20.e) bv4.n0.c(v20.e.class);
        zk0 zk0Var = this.f146080w;
        ((yz.q) ((zz.u) bv4.n0.c(zz.u.class))).getClass();
        AbsHandOffFile absHandOffFileDa = ((u20.e) eVar).da(zk0Var, null, i8VarCh, vz1.o1.x(null));
        this.f146083z = absHandOffFileDa;
        absHandOffFileDa.setSource(1);
        this.f146083z.setFileStatus(oh3.g2.K(this.f146080w, this.f146078u, this.f146077t) ? 1 : 2);
        ((mx2.i) bv4.n0.c(mx2.i.class)).B9(this.f146083z);
        ((mx2.i) bv4.n0.c(mx2.i.class)).D9(this.f146083z);
        if (K6() != 15 || x8.D1(((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("SightForwardEnable"), 0) == 1) {
            addIconOptionMenu(0, R.raw.icons_outlined_more, new h1(this));
        } else {
            m2.s("MicroMsg.RecordMsgFileUI", "can not retransmit sight msg", null);
        }
        boolean z17 = x8.K0(this.f146080w.f416107s) || x8.K0(this.f146080w.f416111u);
        boolean z18 = x8.K0(this.f146080w.X1) || x8.K0(this.f146080w.V1);
        if (z17 && z18) {
            O6();
        } else if (oh3.g2.K(this.f146080w, this.f146078u, this.f146077t)) {
            enableOptionMenu(true);
            N6();
        } else {
            mh3.y yVarO0 = ((oh3.t1) ((lh3.i) ((mh3.q) bv4.n0.c(mh3.q.class))).Ia()).O0(this.f146079v);
            if (yVarO0 == null || 2 == (i16 = yVarO0.field_status)) {
                P6();
            } else if (4 == i16) {
                O6();
            } else if (i16 == 0 || 1 == i16) {
                M6();
            } else {
                m2.s("MicroMsg.RecordMsgFileUI", "other status, not done, downloading, uploading, downloadfail, uploadfail", null);
                P6();
            }
            enableOptionMenu(false);
        }
        ((oh3.t1) ((lh3.i) ((mh3.q) bv4.n0.c(mh3.q.class))).Ia()).x0(this);
        ((wv.j) ((xv.y) bv4.n0.c(xv.y.class))).aa(this.G);
        if (8 == K6()) {
            ((we3.x) ((jp1.t) bv4.n0.c(jp1.t.class))).da(stringExtra2, this.f146082y.P0(), this.E, this.f146082y.V0());
        }
        S6(4, 0);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        w3 w3Var = this.f146075r;
        if (w3Var != null) {
            w3Var.setVideoCallback(null);
            this.f146075r.stop();
            this.f146075r.onDetach();
            if (n8.c() != null) {
                ((com.tencent.mm.booter.b) n8.c()).b();
            }
        }
        super.onDestroy();
        ((oh3.t1) ((lh3.i) ((mh3.q) bv4.n0.c(mh3.q.class))).Ia()).d1(this);
        ((wv.j) ((xv.y) bv4.n0.c(xv.y.class))).fa(this.G);
        if (this.f146083z != null) {
            ((mx2.i) bv4.n0.c(mx2.i.class)).j8(this.f146083z);
        }
        this.A.g();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        w3 w3Var = this.f146075r;
        if (w3Var != null) {
            w3Var.stop();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        w3 w3Var = this.f146075r;
        if (w3Var != null) {
            w3Var.start();
        }
    }
}
