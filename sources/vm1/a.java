package vm1;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import um1.g0;

/* loaded from: classes13.dex */
public abstract class a implements j {

    /* renamed from: a, reason: collision with root package name */
    public cm1.j f384581a;

    /* renamed from: b, reason: collision with root package name */
    public Context f384582b;

    /* renamed from: c, reason: collision with root package name */
    public View f384583c;

    /* renamed from: d, reason: collision with root package name */
    public ImageView f384584d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f384585e;

    /* renamed from: f, reason: collision with root package name */
    public View.OnClickListener f384586f;

    public a(Context context) {
        this.f384582b = context;
    }

    @Override // vm1.j
    public void a(ShapeDrawable shapeDrawable) {
    }

    @Override // vm1.j
    public void b(boolean z16) {
    }

    @Override // vm1.j
    public void c(boolean z16) {
    }

    @Override // vm1.j
    public void d(boolean z16, boolean z17) {
    }

    @Override // vm1.j
    public void e(int i16) {
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View f() {
        /*
            r3 = this;
            cm1.j r0 = r3.f384581a
            r1 = 0
            if (r0 == 0) goto L79
            wq4.ds r0 = r0.x0()
            if (r0 != 0) goto Lc
            goto L79
        Lc:
            android.content.Context r0 = r3.f384582b
            java.lang.String r2 = "layout_inflater"
            java.lang.Object r0 = r0.getSystemService(r2)
            android.view.LayoutInflater r0 = (android.view.LayoutInflater) r0
            cm1.j r2 = r3.f384581a
            boolean r2 = r2.d()
            if (r2 == 0) goto L1f
            goto L4f
        L1f:
            cm1.j r2 = r3.f384581a
            boolean r2 = r2.W()
            if (r2 == 0) goto L2b
            r2 = 2131493532(0x7f0c029c, float:1.8610547E38)
            goto L52
        L2b:
            cm1.j r2 = r3.f384581a
            boolean r2 = r2.o()
            if (r2 == 0) goto L37
            r2 = 2131493502(0x7f0c027e, float:1.8610486E38)
            goto L52
        L37:
            cm1.j r2 = r3.f384581a
            boolean r2 = r2.O()
            if (r2 == 0) goto L43
            r2 = 2131493456(0x7f0c0250, float:1.8610393E38)
            goto L52
        L43:
            cm1.j r2 = r3.f384581a
            boolean r2 = r2.v0()
            if (r2 == 0) goto L4f
            r2 = 2131493491(0x7f0c0273, float:1.8610464E38)
            goto L52
        L4f:
            r2 = 2131493449(0x7f0c0249, float:1.8610378E38)
        L52:
            android.view.View r0 = r0.inflate(r2, r1)
            r3.f384583c = r0
            r1 = 2131297548(0x7f09050c, float:1.8213044E38)
            android.view.View r0 = r0.findViewById(r1)
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            r3.f384584d = r0
            android.view.View r0 = r3.f384583c
            r1 = 2131297559(0x7f090517, float:1.8213066E38)
            android.view.View r0 = r0.findViewById(r1)
            android.widget.TextView r0 = (android.widget.TextView) r0
            r3.f384585e = r0
            r3.g()
            r3.i()
            android.view.View r0 = r3.f384583c
            return r0
        L79:
            java.lang.String r0 = "MicroMsg.CardWidgetCouponBase"
            java.lang.String r2 = "mCardInfo == null or mCardInfo.getCardTpInfo() == null"
            com.tencent.mm.sdk.platformtools.m2.e(r0, r2, r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vm1.a.f():android.view.View");
    }

    public abstract void g();

    public abstract void h();

    public final void i() {
        cm1.j jVar = this.f384581a;
        if (jVar == null || jVar.x0() == null) {
            m2.e("MicroMsg.CardWidgetCouponBase", "mCardInfo == null or mCardInfo.getCardTpInfo() == null", null);
            return;
        }
        if (!x8.K0(this.f384581a.x0().f397562e)) {
            int dimensionPixelSize = this.f384582b.getResources().getDimensionPixelSize(R.dimen.f36988qf);
            if (this.f384581a.z() && this.f384581a.d()) {
                dimensionPixelSize = this.f384582b.getResources().getDimensionPixelSize(R.dimen.f37007qz);
            } else if (this.f384581a.z() && this.f384581a.o()) {
                dimensionPixelSize = this.f384582b.getResources().getDimensionPixelSize(R.dimen.f37007qz);
            } else if (this.f384581a.z() && this.f384581a.W()) {
                dimensionPixelSize = this.f384582b.getResources().getDimensionPixelSize(R.dimen.f37017r9);
            } else if (this.f384581a.v0()) {
                dimensionPixelSize = 0;
            }
            if (dimensionPixelSize > 0) {
                g0.b(this.f384584d, this.f384581a.x0().f397562e, dimensionPixelSize, R.drawable.cbt, true);
            }
        } else if (this.f384581a.d()) {
            this.f384584d.setVisibility(8);
        }
        if (!x8.K0(this.f384581a.x0().f397568m)) {
            this.f384585e.setText(this.f384581a.x0().f397568m);
        }
        h();
    }

    @Override // vm1.j
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f384586f = onClickListener;
    }
}
