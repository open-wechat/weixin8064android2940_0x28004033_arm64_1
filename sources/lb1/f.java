package lb1;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.text.TextPaint;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;

/* loaded from: classes8.dex */
public abstract class f extends Dialog implements wd1.b2, wd1.e2 {

    /* renamed from: d */
    public final nb1.g f297116d;

    /* renamed from: e */
    public final View f297117e;

    /* renamed from: f */
    public final wd1.s f297118f;

    /* renamed from: g */
    public final ImageView f297119g;

    /* renamed from: h */
    public final TextView f297120h;

    /* renamed from: i */
    public final TextView f297121i;

    /* renamed from: m */
    public final TextView f297122m;

    /* renamed from: n */
    public final ImageView f297123n;

    /* renamed from: o */
    public final TextView f297124o;

    /* renamed from: p */
    public final LinearLayout f297125p;

    /* renamed from: q */
    public final RecyclerView f297126q;

    /* renamed from: r */
    public final TextView f297127r;

    /* renamed from: s */
    public final View f297128s;

    /* renamed from: t */
    public final View f297129t;

    /* renamed from: u */
    public wd1.g2 f297130u;

    /* renamed from: v */
    public c f297131v;

    /* renamed from: w */
    public Drawable f297132w;

    /* renamed from: x */
    public int f297133x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(Context context, nb1.g windowAndroid) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(windowAndroid, "windowAndroid");
        this.f297116d = windowAndroid;
        View viewInflate = View.inflate(context, R.layout.gu, null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        this.f297117e = viewInflate;
        View viewFindViewById = viewInflate.findViewById(R.id.oud);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f297118f = new wd1.s(context, viewFindViewById);
        View viewFindViewById2 = viewInflate.findViewById(R.id.lzs);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f297119g = (ImageView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.lzw);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f297120h = (TextView) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R.id.lzn);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        ((Button) viewFindViewById4).setOnClickListener(new a(this));
        View viewFindViewById5 = viewInflate.findViewById(R.id.lzx);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        Button button = (Button) viewFindViewById5;
        TextPaint paint = button.getPaint();
        ue.z zVar = ue.y.f372556b;
        if (zVar != null) {
            zVar.g(paint);
        } else {
            if (paint != null) {
                paint.setStyle(Paint.Style.FILL_AND_STROKE);
            }
            if (paint != null) {
                paint.setStrokeWidth(0.8f);
            }
        }
        button.setOnClickListener(new b(this));
        View viewFindViewById6 = viewInflate.findViewById(R.id.lzq);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f297121i = (TextView) viewFindViewById6;
        View viewFindViewById7 = viewInflate.findViewById(R.id.mwy);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        this.f297122m = (TextView) viewFindViewById7;
        View viewFindViewById8 = viewInflate.findViewById(R.id.lzp);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        this.f297125p = (LinearLayout) viewFindViewById8;
        View viewFindViewById9 = viewInflate.findViewById(R.id.lzz);
        kotlin.jvm.internal.o.f(viewFindViewById9, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById9;
        this.f297123n = imageView;
        qd1.j jVar = qd1.m.f335553l;
        jVar.a(imageView, (4090 & 2) != 0 ? null : null, (4090 & 4) != 0 ? null : null, (4090 & 8) != 0 ? false : false, (4090 & 16) != 0 ? null : null, (4090 & 32) != 0 ? null : null, (4090 & 64) != 0 ? null : null, (4090 & 128) != 0 ? null : null, (4090 & 256) != 0 ? null : null, (4090 & 512) != 0 ? null : null, (4090 & 1024) != 0 ? null : null, (4090 & 2048) != 0 ? null : null, (4090 & 4096) == 0 ? Integer.valueOf(R.dimen.c9) : null);
        View viewFindViewById10 = viewInflate.findViewById(R.id.lzm);
        kotlin.jvm.internal.o.f(viewFindViewById10, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById10;
        this.f297124o = textView;
        TextPaint paint2 = textView.getPaint();
        ue.z zVar2 = ue.y.f372556b;
        if (zVar2 != null) {
            zVar2.g(paint2);
        } else {
            if (paint2 != null) {
                paint2.setStyle(Paint.Style.FILL_AND_STROKE);
            }
            if (paint2 != null) {
                paint2.setStrokeWidth(0.8f);
            }
        }
        View viewFindViewById11 = viewInflate.findViewById(R.id.lzy);
        kotlin.jvm.internal.o.f(viewFindViewById11, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById11;
        this.f297126q = recyclerView;
        jVar.a(recyclerView, (4090 & 2) != 0 ? null : null, (4090 & 4) != 0 ? null : null, (4090 & 8) != 0 ? false : true, (4090 & 16) != 0 ? null : null, (4090 & 32) != 0 ? null : null, (4090 & 64) != 0 ? null : null, (4090 & 128) != 0 ? null : null, (4090 & 256) != 0 ? null : null, (4090 & 512) != 0 ? null : null, (4090 & 1024) != 0 ? null : null, (4090 & 2048) != 0 ? null : null, (4090 & 4096) == 0 ? null : null);
        recyclerView.setLayoutManager(new LinearLayoutManager(context));
        recyclerView.setItemAnimator(null);
        View viewFindViewById12 = viewInflate.findViewById(R.id.lzt);
        kotlin.jvm.internal.o.f(viewFindViewById12, "findViewById(...)");
        this.f297129t = viewFindViewById12;
        View viewFindViewById13 = viewInflate.findViewById(R.id.b3v);
        kotlin.jvm.internal.o.f(viewFindViewById13, "findViewById(...)");
        this.f297128s = viewFindViewById13;
        View viewFindViewById14 = viewInflate.findViewById(R.id.lzr);
        kotlin.jvm.internal.o.f(viewFindViewById14, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById14;
        this.f297127r = textView2;
        jVar.a(textView2, (4090 & 2) != 0 ? null : Button.class, (4090 & 4) != 0 ? null : null, (4090 & 8) != 0 ? false : false, (4090 & 16) != 0 ? null : null, (4090 & 32) != 0 ? null : null, (4090 & 64) != 0 ? null : null, (4090 & 128) != 0 ? null : null, (4090 & 256) != 0 ? null : null, (4090 & 512) != 0 ? null : null, (4090 & 1024) != 0 ? null : null, (4090 & 2048) != 0 ? null : null, (4090 & 4096) == 0 ? Integer.valueOf(R.dimen.c9) : null);
        this.f297133x = 2;
    }

    public final void b(int i16) {
        this.f297133x = i16;
        View view = this.f297117e;
        if (i16 == 1) {
            Context context = getContext();
            Object obj = u3.j.f369215a;
            view.setBackground(u3.e.b(context, R.drawable.ea));
        } else {
            if (i16 != 2) {
                return;
            }
            Context context2 = getContext();
            Object obj2 = u3.j.f369215a;
            view.setBackground(u3.e.b(context2, R.drawable.e_));
        }
    }

    @Override // wd1.b2
    public boolean c() {
        return false;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        if (!kotlin.jvm.internal.o.b(Looper.getMainLooper(), Looper.myLooper())) {
            new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper()).post(new d(this));
            return;
        }
        try {
            super.dismiss();
        } finally {
            ((y1) this).onCancel();
            new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper()).post(new e(this));
        }
    }

    @Override // wd1.b2
    public boolean f() {
        return true;
    }

    @Override // wd1.b2
    public View getContentView() {
        return this.f297117e;
    }

    @Override // wd1.b2
    public int getPosition() {
        return this.f297133x;
    }

    @Override // wd1.b2
    public void m() {
        qd1.a.a(this.f297117e);
    }

    @Override // wd1.b2
    public void n(wd1.g2 g2Var) {
        this.f297130u = g2Var;
        Object systemService = getContext().getSystemService("window");
        WindowManager windowManager = systemService instanceof WindowManager ? (WindowManager) systemService : null;
        if (windowManager != null) {
            wd1.i2 i2Var = wd1.i2.f390674a;
            Context context = this.f297117e.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            i2Var.a(context, this.f297117e, this.f297128s, windowManager.getDefaultDisplay().getRotation(), this.f297116d, this.f297118f.b());
        }
    }

    @Override // wd1.b2
    public void onCancel() {
        c cVar = this.f297131v;
        if (cVar != null) {
            c.a(cVar, 3, false, 2, null);
        }
    }

    @Override // wd1.b2
    public void r(int i16) {
        wd1.i2 i2Var = wd1.i2.f390674a;
        Context context = this.f297117e.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        i2Var.a(context, this.f297117e, this.f297128s, i16, this.f297116d, this.f297118f.b());
    }

    public final void setAppBrandName(String str) {
        if (str == null) {
            str = "";
        }
        this.f297120h.setText(str);
    }

    @Override // wd1.e2
    public void setIExternalToolsHelper(com.tencent.mm.plugin.appbrand.jsapi.q1 q1Var) {
        this.f297118f.f390742m = q1Var;
    }

    public final void setIconUrl(String str) {
        wt0.d0.f417016a.a(this.f297119g, str, R.drawable.cbh, wt0.q0.f417042d);
    }

    @Override // wd1.e2
    public void setUserAgreementCheckBoxWording(String wording) {
        kotlin.jvm.internal.o.g(wording, "wording");
        this.f297118f.setUserAgreementCheckBoxWording(wording);
    }
}
