package com.tencent.mm.plugin.backup.roambackup.ui.device;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import ih1.d;
import ih1.g;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import nt0.n8;
import q53.i;
import qh1.f;
import qh1.h;
import qh1.k;
import qh1.l;
import qh1.m;
import qh1.n;
import rg0.j1;
import yg1.b;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/backup/roambackup/ui/device/NewPcDeviceUI;", "Lcom/tencent/mm/ui/MMActivity;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class NewPcDeviceUI extends MMActivity {

    /* renamed from: u, reason: collision with root package name */
    public static final /* synthetic */ int f87349u = 0;

    /* renamed from: e, reason: collision with root package name */
    public final String f87350e = "MicroMsg.NewPcDeviceUI";

    /* renamed from: f, reason: collision with root package name */
    public final long f87351f = 2000;

    /* renamed from: g, reason: collision with root package name */
    public boolean f87352g;

    /* renamed from: h, reason: collision with root package name */
    public d f87353h;

    /* renamed from: i, reason: collision with root package name */
    public ProgressBar f87354i;

    /* renamed from: m, reason: collision with root package name */
    public ImageView f87355m;

    /* renamed from: n, reason: collision with root package name */
    public ImageView f87356n;

    /* renamed from: o, reason: collision with root package name */
    public TextView f87357o;

    /* renamed from: p, reason: collision with root package name */
    public TextView f87358p;

    /* renamed from: q, reason: collision with root package name */
    public TextView f87359q;

    /* renamed from: r, reason: collision with root package name */
    public Button f87360r;

    /* renamed from: s, reason: collision with root package name */
    public Button f87361s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f87362t;

    public final void K6() {
        n8.e().g(new i(j1.b().f345553k, 1, new b(new h(new WeakReference(this)))));
        m2.j("AutoBindHelper", "post NetSceneGetOnlineInfo into NetSceneQueue", null);
    }

    public final void L6(d dVar) {
        int i16;
        boolean z16 = this.f87352g;
        String str = this.f87350e;
        if (z16) {
            m2.j(str, "update view statue to binding.", null);
            ProgressBar progressBar = this.f87354i;
            if (progressBar == null) {
                o.o("loadingPb");
                throw null;
            }
            progressBar.setVisibility(0);
            TextView textView = this.f87358p;
            if (textView == null) {
                o.o("titleTv");
                throw null;
            }
            textView.setText(R.string.n0h);
            TextView textView2 = this.f87359q;
            if (textView2 == null) {
                o.o("hintTv");
                throw null;
            }
            textView2.setVisibility(8);
            ImageView imageView = this.f87355m;
            if (imageView == null) {
                o.o("deviceIcon");
                throw null;
            }
            imageView.setVisibility(8);
            ImageView imageView2 = this.f87356n;
            if (imageView2 == null) {
                o.o("infoIcon");
                throw null;
            }
            imageView2.setVisibility(8);
            TextView textView3 = this.f87357o;
            if (textView3 == null) {
                o.o("deviceNameTv");
                throw null;
            }
            textView3.setVisibility(8);
            Button button = this.f87360r;
            if (button == null) {
                o.o("greenBtn");
                throw null;
            }
            button.setVisibility(8);
            Button button2 = this.f87361s;
            if (button2 != null) {
                button2.setVisibility(8);
                return;
            } else {
                o.o("greyBtn");
                throw null;
            }
        }
        ProgressBar progressBar2 = this.f87354i;
        if (progressBar2 == null) {
            o.o("loadingPb");
            throw null;
        }
        progressBar2.setVisibility(8);
        ImageView imageView3 = this.f87355m;
        if (imageView3 == null) {
            o.o("deviceIcon");
            throw null;
        }
        imageView3.setVisibility(0);
        ImageView imageView4 = this.f87356n;
        if (imageView4 == null) {
            o.o("infoIcon");
            throw null;
        }
        imageView4.setVisibility(8);
        TextView textView4 = this.f87357o;
        if (textView4 == null) {
            o.o("deviceNameTv");
            throw null;
        }
        textView4.setVisibility(8);
        TextView textView5 = this.f87359q;
        if (textView5 == null) {
            o.o("hintTv");
            throw null;
        }
        textView5.setVisibility(8);
        Button button3 = this.f87361s;
        if (button3 == null) {
            o.o("greyBtn");
            throw null;
        }
        button3.setVisibility(8);
        Button button4 = this.f87360r;
        if (button4 == null) {
            o.o("greenBtn");
            throw null;
        }
        button4.setVisibility(0);
        long j16 = this.f87351f;
        if (dVar == null) {
            m2.j(str, "online device is null, need login before auto bind.", null);
            TextView textView6 = this.f87357o;
            if (textView6 == null) {
                o.o("deviceNameTv");
                throw null;
            }
            textView6.setVisibility(8);
            TextView textView7 = this.f87358p;
            if (textView7 == null) {
                o.o("titleTv");
                throw null;
            }
            textView7.setText(R.string.mxn);
            Button button5 = this.f87360r;
            if (button5 == null) {
                o.o("greenBtn");
                throw null;
            }
            button5.setText(R.string.mxm);
            Button button6 = this.f87360r;
            if (button6 == null) {
                o.o("greenBtn");
                throw null;
            }
            button6.setOnClickListener(new l(this));
        } else {
            yg1.d dVar2 = yg1.d.f436588a;
            if (!dVar2.b(dVar) || dVar2.c(dVar)) {
                m2.s(str, "online device is ready to bind automatically.", null);
                TextView textView8 = this.f87357o;
                if (textView8 == null) {
                    o.o("deviceNameTv");
                    throw null;
                }
                textView8.setVisibility(0);
                TextView textView9 = this.f87357o;
                if (textView9 == null) {
                    o.o("deviceNameTv");
                    throw null;
                }
                textView9.setText(dVar.b());
                TextView textView10 = this.f87358p;
                if (textView10 == null) {
                    o.o("titleTv");
                    throw null;
                }
                textView10.setText(R.string.mxo);
                Button button7 = this.f87360r;
                if (button7 == null) {
                    o.o("greenBtn");
                    throw null;
                }
                button7.setText(R.string.acg);
                Button button8 = this.f87360r;
                if (button8 == null) {
                    o.o("greenBtn");
                    throw null;
                }
                button8.setOnClickListener(new n(this, dVar));
                i16 = 5;
            } else {
                m2.s(str, "client version of online device is not satisfied, need upgrade before auto bind. deviceId=%s", dVar.f270021a);
                ImageView imageView5 = this.f87355m;
                if (imageView5 == null) {
                    o.o("deviceIcon");
                    throw null;
                }
                imageView5.setVisibility(8);
                ImageView imageView6 = this.f87356n;
                if (imageView6 == null) {
                    o.o("infoIcon");
                    throw null;
                }
                imageView6.setVisibility(0);
                TextView textView11 = this.f87359q;
                if (textView11 == null) {
                    o.o("hintTv");
                    throw null;
                }
                textView11.setVisibility(0);
                if (dVar.f270022b == g.f270035g) {
                    TextView textView12 = this.f87358p;
                    if (textView12 == null) {
                        o.o("titleTv");
                        throw null;
                    }
                    textView12.setText(R.string.o5g);
                    TextView textView13 = this.f87359q;
                    if (textView13 == null) {
                        o.o("hintTv");
                        throw null;
                    }
                    textView13.setText(R.string.o5e);
                } else {
                    TextView textView14 = this.f87358p;
                    if (textView14 == null) {
                        o.o("titleTv");
                        throw null;
                    }
                    textView14.setText(R.string.o5h);
                    TextView textView15 = this.f87359q;
                    if (textView15 == null) {
                        o.o("hintTv");
                        throw null;
                    }
                    textView15.setText(R.string.o5f);
                }
                Button button9 = this.f87360r;
                if (button9 == null) {
                    o.o("greenBtn");
                    throw null;
                }
                button9.setVisibility(8);
                Button button10 = this.f87361s;
                if (button10 == null) {
                    o.o("greyBtn");
                    throw null;
                }
                button10.setVisibility(0);
                Button button11 = this.f87361s;
                if (button11 == null) {
                    o.o("greyBtn");
                    throw null;
                }
                button11.setOnClickListener(new m(this));
                i16 = 3;
            }
            j16 *= i16;
        }
        this.f87353h = dVar;
        if (this.f87362t || isPaused()) {
            return;
        }
        TextView textView16 = this.f87358p;
        if (textView16 == null) {
            o.o("titleTv");
            throw null;
        }
        textView16.postDelayed(new k(this), j16);
        this.f87362t = true;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.dxi;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int color = getColor(R.color.f35332c);
        setActionbarColor(color);
        setNavigationbarColor(color);
        setMMTitle("");
        setBackBtn(new f(this));
        View viewFindViewById = findViewById(R.id.imb);
        o.f(viewFindViewById, "findViewById(...)");
        this.f87354i = (ProgressBar) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.ria);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f87355m = (ImageView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.rrp);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f87356n = (ImageView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.ric);
        o.f(viewFindViewById4, "findViewById(...)");
        this.f87357o = (TextView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.odf);
        o.f(viewFindViewById5, "findViewById(...)");
        this.f87358p = (TextView) viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.h0h);
        o.f(viewFindViewById6, "findViewById(...)");
        this.f87359q = (TextView) viewFindViewById6;
        View viewFindViewById7 = findViewById(R.id.rqq);
        o.f(viewFindViewById7, "findViewById(...)");
        this.f87360r = (Button) viewFindViewById7;
        View viewFindViewById8 = findViewById(R.id.rqr);
        o.f(viewFindViewById8, "findViewById(...)");
        this.f87361s = (Button) viewFindViewById8;
        String stringExtra = getIntent().getStringExtra("deviceInfo");
        if (stringExtra != null) {
            this.f87353h = d.f270020i.b(stringExtra);
        }
        K6();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        L6(this.f87353h);
    }
}
