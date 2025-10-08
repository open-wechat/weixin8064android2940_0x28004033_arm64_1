package ix2;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import tw4.d5;

/* loaded from: classes7.dex */
public class f1 implements u0 {

    /* renamed from: b */
    public final Context f274904b;

    /* renamed from: c */
    public final oq4.h f274905c;

    /* renamed from: d */
    public View f274906d;

    /* renamed from: e */
    public d5 f274907e;

    /* renamed from: f */
    public View f274908f;

    /* renamed from: g */
    public final e1 f274909g;

    /* renamed from: h */
    public TextView f274910h;

    /* renamed from: m */
    public String f274915m;

    /* renamed from: n */
    public int f274916n;

    /* renamed from: o */
    public int f274917o;

    /* renamed from: p */
    public int f274918p;

    /* renamed from: q */
    public int[] f274919q;

    /* renamed from: s */
    public final b1 f274921s;

    /* renamed from: t */
    public final c1 f274922t;

    /* renamed from: v */
    public String f274924v;

    /* renamed from: w */
    public View f274925w;

    /* renamed from: x */
    public final q3 f274926x;

    /* renamed from: y */
    public boolean f274927y;

    /* renamed from: a */
    public ValueAnimator f274903a = null;

    /* renamed from: i */
    public boolean f274911i = false;

    /* renamed from: j */
    public String f274912j = "";

    /* renamed from: k */
    public String f274913k = "";

    /* renamed from: l */
    public hx2.a f274914l = null;

    /* renamed from: r */
    public hx2.a f274920r = null;

    /* renamed from: u */
    public d1 f274923u = null;

    public f1(Context context, oq4.h hVar, e1 e1Var) {
        this.f274915m = "";
        v0 v0Var = new v0(this);
        this.f274926x = v0Var;
        this.f274927y = false;
        m2.j("MicroMsg.groupsolitaire.SuggestSolitatireTips", "SuggestSolitatireTips()", null);
        this.f274904b = context;
        this.f274905c = hVar;
        this.f274909g = e1Var;
        this.f274921s = new b1(context, v0Var, this);
        this.f274922t = new c1(this, context, v0Var, this);
        this.f274915m = context.getString(R.string.fsk);
        View viewInflate = View.inflate(context, R.layout.cxe, null);
        this.f274906d = viewInflate;
        viewInflate.setOnClickListener(new x0(this));
        d5 d5Var = new d5(this.f274906d, is4.a.f(context, R.dimen.ac_), is4.a.f(context, R.dimen.ac9), true);
        this.f274907e = d5Var;
        d5Var.setBackgroundDrawable(new ColorDrawable(0));
        this.f274907e.setOutsideTouchable(false);
        this.f274907e.setFocusable(false);
        this.f274907e.setAnimationStyle(R.style.np);
        TextView textView = (TextView) this.f274906d.findViewById(R.id.nda);
        this.f274910h = textView;
        textView.setTextSize(0, is4.a.f(context, R.dimen.h2));
        ((TextView) this.f274906d.findViewById(R.id.nd8)).setTextSize(0, is4.a.f(context, R.dimen.k));
    }

    public void a() {
        m2.j("MicroMsg.groupsolitaire.SuggestSolitatireTips", "hideTips()", null);
        if (this.f274907e.isShowing()) {
            this.f274907e.dismiss();
        }
        q3 q3Var = this.f274926x;
        q3Var.removeCallbacksAndMessages(null);
        q3Var.removeMessages(20002);
    }
}
