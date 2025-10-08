package com.tencent.mm.plugin.clean.ui.fileindexui;

import android.os.Bundle;
import android.os.CancellationSignal;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.listview.AnimatedExpandableListView;
import di5.a;
import java.util.Arrays;
import java.util.List;
import ko1.f0;
import ko1.g2;
import ko1.m1;
import ko1.n1;
import ko1.o1;
import ko1.p1;
import ko1.s1;
import ko1.t1;
import ko1.u1;
import ko1.v1;
import ko1.w1;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import p55.d;
import ph5.p0;
import rd5.t0;
import rd5.u0;
import rg0.a2;
import vl1.x;

@a2
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/clean/ui/fileindexui/CleanCacheUI;", "Lcom/tencent/mm/ui/MMActivity;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
@d(0)
/* loaded from: classes10.dex */
public final class CleanCacheUI extends MMActivity {

    /* renamed from: q */
    public static final /* synthetic */ int f90295q = 0;

    /* renamed from: e */
    public AnimatedExpandableListView f90296e;

    /* renamed from: f */
    public f0 f90297f;

    /* renamed from: g */
    public CancellationSignal f90298g;

    /* renamed from: h */
    public List f90299h = p0.f327427d;

    /* renamed from: i */
    public long[] f90300i = new long[21];

    /* renamed from: m */
    public a f90301m = g2.f292016d;

    /* renamed from: n */
    public long f90302n = -1;

    /* renamed from: o */
    public int f90303o;

    /* renamed from: p */
    public long f90304p;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.yn;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle(R.string.b8_);
        setBackBtn(new v1(this));
        long[] longArrayExtra = getIntent().getLongArrayExtra("tagsResult");
        if (longArrayExtra == null) {
            longArrayExtra = new long[21];
        }
        this.f90300i = longArrayExtra;
        this.f90296e = (AnimatedExpandableListView) findViewById(R.id.bxa);
        f0 f0Var = new f0(this);
        f0Var.h(longArrayExtra);
        this.f90297f = f0Var;
        View viewFindViewById = findViewById(R.id.mi1);
        o.f(viewFindViewById, "findViewById(...)");
        Button button = (Button) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.ctb);
        o.f(viewFindViewById2, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.crz);
        o.f(viewFindViewById3, "findViewById(...)");
        Button button2 = (Button) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.dft);
        o.f(viewFindViewById4, "findViewById(...)");
        this.f90301m = new m1(f0Var, textView, this, button, button2, viewFindViewById4);
        f0Var.d(true);
        AnimatedExpandableListView animatedExpandableListView = this.f90296e;
        o.d(animatedExpandableListView);
        animatedExpandableListView.setAdapter(f0Var);
        animatedExpandableListView.setOnGroupClickListener(new n1(f0Var, this));
        animatedExpandableListView.setOnChildClickListener(new o1(f0Var, this));
        button.setOnClickListener(new p1(button, f0Var, this));
        button2.setOnClickListener(new s1(this));
        u0 u0Var = t0.f344539d;
        t1 t1Var = new t1(this);
        t0 t0Var = (t0) u0Var;
        t0Var.getClass();
        t0Var.z(t1Var, 50L, false);
        long[] jArr = f0Var.f291979e;
        o.g(jArr, "<this>");
        int length = jArr.length;
        Long[] lArr = new Long[length];
        int length2 = jArr.length;
        for (int i16 = 0; i16 < length2; i16++) {
            lArr[i16] = Long.valueOf(jArr[i16]);
        }
        x.q(11, 0L, (Long[]) Arrays.copyOf(lArr, length));
        AnimatedExpandableListView animatedExpandableListView2 = this.f90296e;
        o.d(animatedExpandableListView2);
        animatedExpandableListView2.setOnGroupExpandListener(new u1(f0Var, this));
        CancellationSignal cancellationSignal = new CancellationSignal();
        cancellationSignal.setOnCancelListener(w1.f292507a);
        this.f90298g = cancellationSignal;
        long j16 = this.f90300i[6];
        ((t0) t0.f344539d).g(new ko1.a2(cancellationSignal, this, j16));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        CancellationSignal cancellationSignal = this.f90298g;
        if (cancellationSignal != null) {
            cancellationSignal.cancel();
        }
        this.f90298g = null;
        super.onDestroy();
    }
}
