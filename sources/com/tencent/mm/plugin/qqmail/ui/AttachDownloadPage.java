package com.tencent.mm.plugin.qqmail.ui;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import as.a;
import as.s;
import bh3.e;
import bh3.f;
import bh3.g;
import bh3.h;
import bh3.i;
import bh3.j;
import bs.a0;
import bs.v;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.model.g3;
import com.tencent.mm.sdk.platformtools.g1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMImageView;
import com.tencent.mm.ui.lk;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import java.util.Collections;
import vg3.c;
import vg3.d;
import vr.v1;
import xg3.k0;
import xg3.t;

/* loaded from: classes6.dex */
public class AttachDownloadPage extends MMActivity {
    public static final /* synthetic */ int E = 0;
    public long C;

    /* renamed from: e, reason: collision with root package name */
    public MMImageView f145598e;

    /* renamed from: f, reason: collision with root package name */
    public View f145599f;

    /* renamed from: g, reason: collision with root package name */
    public ProgressBar f145600g;

    /* renamed from: h, reason: collision with root package name */
    public ImageView f145601h;

    /* renamed from: i, reason: collision with root package name */
    public ImageView f145602i;

    /* renamed from: m, reason: collision with root package name */
    public TextView f145603m;

    /* renamed from: n, reason: collision with root package name */
    public Button f145604n;

    /* renamed from: o, reason: collision with root package name */
    public Button f145605o;

    /* renamed from: p, reason: collision with root package name */
    public LinearLayout f145606p;

    /* renamed from: q, reason: collision with root package name */
    public TextView f145607q;

    /* renamed from: r, reason: collision with root package name */
    public TextView f145608r;

    /* renamed from: s, reason: collision with root package name */
    public String f145609s;

    /* renamed from: t, reason: collision with root package name */
    public int f145610t;

    /* renamed from: v, reason: collision with root package name */
    public String f145612v;

    /* renamed from: w, reason: collision with root package name */
    public String f145613w;

    /* renamed from: x, reason: collision with root package name */
    public String f145614x;

    /* renamed from: y, reason: collision with root package name */
    public String f145615y;

    /* renamed from: z, reason: collision with root package name */
    public long f145616z;

    /* renamed from: u, reason: collision with root package name */
    public boolean f145611u = false;
    public boolean A = true;
    public int B = 0;
    public int D = 0;

    public static void K6(AttachDownloadPage attachDownloadPage, String str) {
        attachDownloadPage.getClass();
        String strO = w6.o(str);
        if (strO == null || strO.length() == 0) {
            return;
        }
        ((a) ((v) n0.c(v.class))).fa(attachDownloadPage, str, strO, 3);
    }

    public final void L6() {
        if (w6.k(P6(true))) {
            w6.l(P6(true));
            this.B = 2;
            return;
        }
        if (w6.k(P6(false))) {
            this.B = 3;
            return;
        }
        if (!w6.k(O6())) {
            this.B = 0;
            return;
        }
        if (w6.l(O6()) == this.f145616z) {
            w6.Q(this.f145609s, this.f145612v, N6());
            this.B = 3;
        } else if (w6.l(O6()) <= this.f145616z) {
            this.B = 0;
        } else {
            w6.h(O6());
            this.B = 4;
        }
    }

    public final void M6() {
        L6();
        int i16 = this.B;
        if (i16 == 4) {
            int i17 = this.D;
            if (i17 < 5) {
                this.D = i17 + 1;
                M6();
            } else {
                R6();
            }
        } else if (i16 == 3) {
            w6.Q(this.f145609s, N6() + ".temp", N6());
            this.B = 3;
            R6();
        }
        String strP6 = P6(true);
        m2.j("MicroMsg.AttachDownloadPage", "download attach url %s", this.f145615y);
        String str = this.f145615y;
        String stringExtra = getIntent().getStringExtra("qqmail_cookie");
        j jVar = new j(this);
        String str2 = d.f381541a;
        c cVar = new c(str, strP6, jVar);
        Bundle bundle = new Bundle();
        bundle.putString("param_cookie", stringExtra);
        cVar.f(bundle);
    }

    public final String N6() {
        String strSubstring;
        String strSubstring2;
        int iHashCode = this.f145614x.hashCode() & 65535;
        int iLastIndexOf = this.f145612v.lastIndexOf(".");
        if (iLastIndexOf != -1) {
            strSubstring = this.f145612v.substring(0, iLastIndexOf);
            String str = this.f145612v;
            strSubstring2 = str.substring(iLastIndexOf, str.length());
        } else {
            strSubstring = this.f145612v;
            strSubstring2 = "";
        }
        return String.format("%s_%d%s", strSubstring, Integer.valueOf(iHashCode), strSubstring2);
    }

    public final String O6() {
        return this.f145609s + this.f145612v;
    }

    public final String P6(boolean z16) {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(this.f145609s);
        sb6.append(N6());
        sb6.append(!z16 ? "" : ".temp");
        return sb6.toString();
    }

    public final void Q6() {
        View view = this.f145599f;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/qqmail/ui/AttachDownloadPage", "renderDownloadingView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/qqmail/ui/AttachDownloadPage", "renderDownloadingView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f145604n.setVisibility(8);
        this.f145605o.setVisibility(8);
        this.f145601h.setVisibility(0);
        this.f145602i.setVisibility(8);
        this.f145603m.setVisibility(8);
        this.f145607q.setVisibility(8);
        this.f145608r.setVisibility(8);
        this.f145601h.setOnClickListener(new bh3.d(this));
        this.f145602i.setOnClickListener(new e(this));
    }

    public final void R6() {
        int i16 = this.f145610t;
        if (i16 != 1) {
            if (i16 == 0) {
                View view = this.f145599f;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/qqmail/ui/AttachDownloadPage", "renderNotDownloadingView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/qqmail/ui/AttachDownloadPage", "renderNotDownloadingView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                this.f145604n.setVisibility(8);
                this.f145605o.setVisibility(0);
                this.f145603m.setVisibility(8);
                this.f145607q.setVisibility(0);
                this.f145608r.setVisibility(8);
                int i17 = this.B;
                if (i17 == 3) {
                    this.f145605o.setText(R.string.gpk);
                    enableOptionMenu(true);
                } else if (i17 == 2) {
                    this.f145605o.setText(R.string.gpr);
                } else {
                    this.f145605o.setText(R.string.gph);
                }
                this.f145607q.setText(R.string.gpj);
                this.f145605o.setOnClickListener(new i(this));
                return;
            }
            return;
        }
        if (g1.a(this.f145612v)) {
            int i18 = this.B;
            if (i18 == 3) {
                Intent intent = new Intent();
                intent.putExtra("key_favorite", true);
                intent.putExtra("key_favorite_source_type", 9);
                intent.putExtra("key_image_path", P6(false));
                ((ur.d) ((v1) n0.c(v1.class))).f375172d.x(getContext(), intent);
                finish();
                return;
            }
            if (i18 == 0 || this.A) {
                this.D = 0;
                this.A = false;
                M6();
                Q6();
                return;
            }
        }
        View view2 = this.f145599f;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/qqmail/ui/AttachDownloadPage", "renderNotDownloadingView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/qqmail/ui/AttachDownloadPage", "renderNotDownloadingView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f145607q.setVisibility(0);
        this.f145603m.setVisibility(8);
        this.f145604n.setVisibility(0);
        this.f145605o.setVisibility(8);
        this.f145608r.setVisibility(0);
        this.f145604n.setOnClickListener(new f(this));
        if (this.B == 3) {
            this.f145607q.setText(R.string.gpq);
            this.f145608r.setText(R.string.gpn);
            this.f145608r.setOnClickListener(new g(this));
            enableOptionMenu(true);
            return;
        }
        this.f145607q.setText(R.string.gpq);
        if (this.B == 2) {
            this.f145608r.setText(R.string.gpp);
        } else {
            this.f145608r.setText(R.string.gpo);
        }
        this.f145608r.setOnClickListener(new h(this));
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f44253is;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f145598e = (MMImageView) findViewById(R.id.f40734d45);
        this.f145599f = findViewById(R.id.d3v);
        this.f145600g = (ProgressBar) findViewById(R.id.d3t);
        this.f145601h = (ImageView) findViewById(R.id.f40729d40);
        this.f145602i = (ImageView) findViewById(R.id.d3z);
        this.f145603m = (TextView) findViewById(R.id.a68);
        this.f145604n = (Button) findViewById(R.id.a6_);
        this.f145605o = (Button) findViewById(R.id.a67);
        this.f145606p = (LinearLayout) findViewById(R.id.a66);
        this.f145607q = (TextView) findViewById(R.id.a69);
        this.f145608r = (TextView) findViewById(R.id.a6a);
        if (g1.a(this.f145612v)) {
            this.f145598e.setBackgroundResource(R.raw.download_image_icon);
        } else {
            String str = this.f145612v;
            boolean z16 = x8.f182599a;
            if (str == null) {
                str = "";
            }
            String lowerCase = str.toLowerCase();
            if (lowerCase.endsWith(".mp3") || lowerCase.endsWith(".wma") || lowerCase.endsWith(".mp4") || lowerCase.endsWith(".rm")) {
                this.f145598e.setImageResource(R.raw.app_attach_file_icon_video);
            } else {
                String strO = w6.o(this.f145612v);
                ((s) ((a0) n0.c(a0.class))).getClass();
                int iN = g3.n(strO, false);
                if (iN > 0) {
                    this.f145598e.setImageResource(iN);
                } else {
                    this.f145598e.setImageResource(R.raw.app_attach_file_icon_unknow);
                }
            }
        }
        setBackBtn(new bh3.a(this));
        addIconOptionMenu(0, R.raw.icons_outlined_share, new bh3.c(this));
        enableOptionMenu(false);
        L6();
        if (this.B == 1) {
            Q6();
        } else {
            R6();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        ((a) ((v) n0.c(v.class))).getClass();
        com.tencent.mm.pluginsdk.ui.tools.f.h(this, i16, i17, intent, true, R.string.brq, R.string.brr, 3);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        int i16 = getResources().getConfiguration().orientation;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f145606p.getLayoutParams();
        if (i16 == 2) {
            layoutParams.bottomMargin = lk.a(getContext(), 60);
        } else if (i16 == 1) {
            layoutParams.bottomMargin = lk.a(getContext(), 120);
        }
        this.f145606p.setLayoutParams(layoutParams);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f145610t = getIntent().getIntExtra("is_preview", 0);
        this.f145611u = getIntent().getBooleanExtra("is_compress", false);
        this.f145612v = getIntent().getStringExtra("attach_name");
        this.f145613w = getIntent().getStringExtra("mail_id");
        this.f145614x = getIntent().getStringExtra("attach_id");
        this.f145615y = k0.c() + getIntent().getStringExtra("attach_url");
        this.f145616z = (long) getIntent().getIntExtra("total_size", 0);
        this.f145609s = ((ug3.s) ((t) n0.c(t.class))).aa().d();
        setMMTitle(this.f145612v);
        initView();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ((ug3.s) ((t) n0.c(t.class))).aa().b(this.C);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }
}
