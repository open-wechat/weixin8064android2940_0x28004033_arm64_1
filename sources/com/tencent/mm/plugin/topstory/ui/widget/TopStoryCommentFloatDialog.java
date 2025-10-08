package com.tencent.mm.plugin.topstory.ui.widget;

import aa4.a0;
import aa4.s;
import aa4.t;
import aa4.u;
import aa4.v;
import aa4.w;
import aa4.x;
import aa4.y;
import aa4.z;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.HaoKanActionEvent;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.sns.ui.SnsEditText;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.tools.w3;
import com.tencent.mm.ui.tools.z3;
import com.tencent.mm.ui.widget.dialog.r3;
import dl.hh;
import gl.d4;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import k94.f;
import lf0.g;
import tw4.e1;
import tw4.u7;
import wq4.aa6;
import wq4.z96;

/* loaded from: classes9.dex */
public class TopStoryCommentFloatDialog extends RelativeLayout implements w3, u0 {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f165279t = 0;

    /* renamed from: d, reason: collision with root package name */
    public View f165280d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f165281e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f165282f;

    /* renamed from: g, reason: collision with root package name */
    public SnsEditText f165283g;

    /* renamed from: h, reason: collision with root package name */
    public z3 f165284h;

    /* renamed from: i, reason: collision with root package name */
    public MMActivity f165285i;

    /* renamed from: m, reason: collision with root package name */
    public r3 f165286m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f165287n;

    /* renamed from: o, reason: collision with root package name */
    public long f165288o;

    /* renamed from: p, reason: collision with root package name */
    public f f165289p;

    /* renamed from: q, reason: collision with root package name */
    public a0 f165290q;

    /* renamed from: r, reason: collision with root package name */
    public TextView f165291r;

    /* renamed from: s, reason: collision with root package name */
    public final View.OnClickListener f165292s;

    public TopStoryCommentFloatDialog(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f165286m = null;
        this.f165287n = false;
        this.f165288o = 0L;
        this.f165292s = new z(this);
        c();
    }

    public void a() {
        this.f165283g.setText("");
        setVisibility(8);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f165280d.getLayoutParams();
        layoutParams.bottomMargin = 0;
        this.f165280d.setLayoutParams(layoutParams);
        this.f165285i.hideVKB();
        this.f165287n = false;
        a0 a0Var = this.f165290q;
        if (a0Var != null) {
            a0Var.onDismiss();
        }
    }

    public void b() {
        if (this.f165283g.getText().toString().length() > 0) {
            e1.l(this.f165285i, R.string.k0g, 0, R.string.f46580zu, R.string.f46474wx, true, new x(this), new y(this), R.color.f35572fp);
        } else {
            a();
        }
    }

    public final void c() {
        View.inflate(getContext(), R.layout.d1l, this);
        this.f165280d = findViewById(R.id.c6u);
        this.f165283g = (SnsEditText) findViewById(R.id.c86);
        this.f165281e = (TextView) findViewById(R.id.f40429c00);
        this.f165282f = (TextView) findViewById(R.id.f40430c01);
    }

    public void d(MMActivity mMActivity) {
        this.f165285i = mMActivity;
        this.f165284h = new z3(mMActivity);
        setOnClickListener(this.f165292s);
        findViewById(R.id.b5k).setOnClickListener(new s(this));
        TextView textView = (TextView) findViewById(R.id.f42682l04);
        this.f165291r = textView;
        textView.setOnClickListener(new t(this, mMActivity));
        f();
        g();
        this.f165283g.addTextChangedListener(new u(this));
        post(new v(this));
    }

    public void e(f fVar, a0 a0Var, int i16, int i17) {
        this.f165287n = true;
        this.f165289p = fVar;
        setVisibility(0);
        this.f165283g.requestFocus();
        this.f165285i.showVKB();
        this.f165290q = a0Var;
        z96 z96Var = (z96) fVar.f287853e.f66620a.f66594a;
        g0.INSTANCE.c(17080, 7, 2, "action=14&channelId=" + i16 + "&mpScene=0&kykScene=" + z96Var.f415869o + "&kykSubScene=0&itemType=" + i17 + "&searchId=" + z96Var.f415868n + "&docId=" + z96Var.f415862e + "&byPass=" + z96Var.f415871q);
    }

    public final void f() {
        int length = this.f165283g.getText().toString().length();
        if (length < 180) {
            this.f165281e.setVisibility(8);
            this.f165282f.setVisibility(8);
            return;
        }
        this.f165281e.setVisibility(0);
        this.f165282f.setVisibility(0);
        int color = length <= 200 ? getResources().getColor(R.color.a96) : getResources().getColor(R.color.a2y);
        this.f165281e.setText("" + length);
        this.f165281e.setTextColor(color);
    }

    public final void g() {
        int length = this.f165283g.getText().toString().length();
        int length2 = this.f165283g.getText().toString().trim().length();
        if (length > 200 || length <= 0 || length2 <= 0) {
            this.f165291r.setBackgroundResource(R.drawable.b7u);
        } else {
            this.f165291r.setBackgroundResource(R.drawable.b7t);
        }
    }

    @Override // com.tencent.mm.ui.tools.w3
    public void n2(int i16, boolean z16) {
        m2.j("MicroMsg.TopStoryCommentFloatDialog", "onKeyboardHeightChanged in pixels: " + i16, null);
        if (this.f165287n) {
            View view = this.f165280d;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/topstory/ui/widget/TopStoryCommentFloatDialog", "show", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            a.f(view, "com/tencent/mm/plugin/topstory/ui/widget/TopStoryCommentFloatDialog", "show", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (((RelativeLayout.LayoutParams) this.f165280d.getLayoutParams()).bottomMargin != i16) {
                w wVar = new w(this, i16);
                if (i16 != 0) {
                    wVar.setDuration(200L);
                } else {
                    wVar.setDuration(300L);
                }
                this.f165280d.startAnimation(wVar);
            }
            this.f165283g.requestFocus();
            setVisibility(0);
        }
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        r3 r3Var = this.f165286m;
        if (r3Var != null) {
            r3Var.dismiss();
            this.f165286m = null;
        }
        if (!(i16 == 0 && i17 == 0)) {
            MMActivity mMActivity = this.f165285i;
            e1.r(mMActivity, mMActivity.getString(R.string.f46362to), "");
            return;
        }
        a();
        a0 a0Var = this.f165290q;
        if (a0Var != null) {
            a0Var.a();
        }
        if (n1Var instanceof f) {
            f fVar = (f) n1Var;
            g gVar = new g();
            try {
                o oVar = fVar.f287853e;
                o oVar2 = fVar.f287853e;
                z96 z96Var = (z96) oVar.f66620a.f66594a;
                gVar.h("content", z96Var != null ? z96Var.f415863f : "");
                gVar.h(d4.COL_ID, ((aa6) oVar2.f66621b.f66604a).f394570d);
                z96 z96Var2 = (z96) oVar2.f66620a.f66594a;
                gVar.h("docId", z96Var2 != null ? z96Var2.f415862e : "");
                gVar.h("opType", "REPLY_ARTICLE_BY_ME");
                HaoKanActionEvent haoKanActionEvent = new HaoKanActionEvent();
                hh hhVar = haoKanActionEvent.f51778g;
                hhVar.f213034a = gVar.toString();
                hhVar.f213035b = "";
                haoKanActionEvent.e();
            } catch (lf0.f unused) {
                m2.e("MicroMsg.TopStoryCommentFloatDialog", "notify tl failed", null);
            }
        }
        u7.makeText(this.f165285i, R.string.k0i, 0).show();
    }

    public TopStoryCommentFloatDialog(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f165286m = null;
        this.f165287n = false;
        this.f165288o = 0L;
        this.f165292s = new z(this);
        c();
    }
}
