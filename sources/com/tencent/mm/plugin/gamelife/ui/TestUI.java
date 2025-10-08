package com.tencent.mm.plugin.gamelife.ui;

import android.os.Bundle;
import android.widget.Button;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import jw2.a;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import oh5.n;
import pw2.a1;
import pw2.b1;
import pw2.c1;
import pw2.d1;
import pw2.e1;
import pw2.f1;
import pw2.g1;
import pw2.h1;
import pw2.i1;
import pw2.k1;
import pw2.u0;
import pw2.v0;
import pw2.w0;
import pw2.x0;
import pw2.y0;
import pw2.z0;
import rg0.j1;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/gamelife/ui/TestUI;", "Lcom/tencent/mm/ui/MMActivity;", "<init>", "()V", "plugin-gamelife_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class TestUI extends MMActivity {

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f133544i = 0;

    /* renamed from: e, reason: collision with root package name */
    public String f133545e = "U1_BgAAHED13WDGBipLzICG_mkIR7gtkryaxyn7Ed4@gamelife";

    /* renamed from: f, reason: collision with root package name */
    public String f133546f = "U1_BgAAHED13WDGBipLsjCl-jj_DtzKiu7ntwVX5oE@gamelife";

    /* renamed from: g, reason: collision with root package name */
    public boolean f133547g = true;

    /* renamed from: h, reason: collision with root package name */
    public final g f133548h = h.a(new u0(this));

    public final a K6() {
        return (a) ((n) this.f133548h).getValue();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f45214bi5;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        String strJ = j1.b().j();
        if (o.b(strJ, "3193176932")) {
            this.f133546f = "U1_BgAAHED13WDGBipLzICG_mkIR7gtkryaxyn7Ed4@gamelife";
            this.f133545e = "U1_BgAAHED13WDGBipLsjCl-jj_DtzKiu7ntwVX5oE@gamelife";
        } else if (o.b(strJ, "3191137690")) {
            this.f133546f = "U1_BgAAHED13WDGBipLsjCl-jj_DtzKiu7ntwVX5oE@gamelife";
            this.f133545e = "U1_BgAAHED13WDGBipLzICG_mkIR7gtkryaxyn7Ed4@gamelife";
        }
        ((Button) findViewById(R.id.f41640gr4)).setOnClickListener(new c1(this));
        ((Button) findViewById(R.id.gqv)).setOnClickListener(new d1(this));
        ((Button) findViewById(R.id.gqt)).setOnClickListener(new e1(this));
        ((Button) findViewById(R.id.mne)).setOnClickListener(new f1(this));
        ((Button) findViewById(R.id.mnf)).setOnClickListener(new g1(this));
        ((Button) findViewById(R.id.gqu)).setOnClickListener(h1.f331288d);
        ((Button) findViewById(R.id.mno)).setOnClickListener(i1.f331292d);
        ((Button) findViewById(R.id.orw)).setOnClickListener(pw2.j1.f331298d);
        ((Button) findViewById(R.id.f40721d25)).setOnClickListener(k1.f331302d);
        ((Button) findViewById(R.id.b5m)).setOnClickListener(v0.f331344d);
        ((Button) findViewById(R.id.f43099mm5)).setOnClickListener(new w0(this));
        K6().f284428c.setOnClickListener(new x0(this));
        K6().f284427b.setOnClickListener(y0.f331350d);
        K6().f284430e.setOnClickListener(new z0(this));
        K6().f284431f.setOnClickListener(new a1(this));
        K6().f284429d.setOnClickListener(b1.f331261d);
    }
}
