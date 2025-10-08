package x94;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import wq4.ma6;

/* loaded from: classes14.dex */
public abstract class g extends RelativeLayout {
    public static final wu0.g F;
    public final b A;
    public TextView B;
    public f C;
    public String D;
    public ma6 E;

    /* renamed from: d */
    public FrameLayout f421648d;

    /* renamed from: e */
    public TextView f421649e;

    /* renamed from: f */
    public View f421650f;

    /* renamed from: g */
    public ImageView f421651g;

    /* renamed from: h */
    public TextView f421652h;

    /* renamed from: i */
    public TextView f421653i;

    /* renamed from: m */
    public ImageView f421654m;

    /* renamed from: n */
    public ImageView f421655n;

    /* renamed from: o */
    public Button f421656o;

    /* renamed from: p */
    public TextView f421657p;

    /* renamed from: q */
    public TextView f421658q;

    /* renamed from: r */
    public View f421659r;

    /* renamed from: s */
    public View f421660s;

    /* renamed from: t */
    public View f421661t;

    /* renamed from: u */
    public View f421662u;

    /* renamed from: v */
    public View f421663v;

    /* renamed from: w */
    public FrameLayout f421664w;

    /* renamed from: x */
    public ImageView f421665x;

    /* renamed from: y */
    public ImageView f421666y;

    /* renamed from: z */
    public final a f421667z;

    static {
        wu0.f fVar = new wu0.f();
        fVar.f417281b = true;
        fVar.f417282c = true;
        F = fVar.a();
    }

    public g(Context context, b bVar, a aVar) {
        super(context);
        this.C = f.UNKNOWN;
        this.D = "";
        this.A = bVar;
        this.f421667z = aVar;
        d();
    }

    public abstract void a();

    public abstract com.tencent.mm.pluginsdk.ui.k1 b(ma6 ma6Var);

    public abstract void c();

    public void d() {
        LayoutInflater.from(getContext()).inflate(getLayoutId(), this);
        this.f421648d = (FrameLayout) findViewById(R.id.p0z);
        this.f421649e = (TextView) findViewById(R.id.lc3);
        this.f421659r = findViewById(R.id.oa5);
        this.f421660s = findViewById(R.id.oxu);
        this.f421661t = findViewById(R.id.p0q);
        this.f421662u = findViewById(R.id.oxv);
        this.f421663v = findViewById(R.id.oz9);
        this.f421650f = findViewById(R.id.ozd);
        this.f421651g = (ImageView) findViewById(R.id.cl7);
        this.f421652h = (TextView) findViewById(R.id.p0a);
        this.f421653i = (TextView) findViewById(R.id.odf);
        this.f421654m = (ImageView) findViewById(R.id.cko);
        this.f421655n = (ImageView) findViewById(R.id.ckp);
        this.f421658q = (TextView) findViewById(R.id.lyg);
        this.f421656o = (Button) findViewById(R.id.o_c);
        this.f421657p = (TextView) findViewById(R.id.o_d);
        this.f421665x = (ImageView) findViewById(R.id.kxe);
        this.f421666y = (ImageView) findViewById(R.id.kxd);
        this.f421664w = (FrameLayout) findViewById(R.id.kxf);
        this.B = (TextView) findViewById(R.id.k6u);
    }

    public abstract boolean e();

    public void f(int i16) {
        b bVar = this.A;
        c1 c1Var = bVar.B2().f421712b;
        m2.j("MicroMsg.TopStory.TopStoryBaseVideoContainer", "seek to position=%d current=%d", Integer.valueOf(i16), Integer.valueOf(c1Var != null ? c1Var.getCurrPosSec() : 0));
        c1 c1Var2 = bVar.B2().f421712b;
        if (c1Var2 != null) {
            c1Var2.j0(i16, true);
        }
        j94.d dVar = bVar.q4().f421618f;
        if (dVar != null) {
            dVar.f278705f = 1L;
        }
    }

    public abstract void g();

    public abstract h getControlBar();

    public a getItemUIComponent() {
        return this.f421667z;
    }

    public abstract int getLayoutId();

    public String getMobileNetTip() {
        return this.E.f404801J == 0 ? getContext().getString(R.string.k0c) : getContext().getString(R.string.k0b, x8.h0(this.E.f404801J, 100.0d));
    }

    public String getNoNetTip() {
        return getContext().getString(R.string.k7r);
    }

    public f getPauseReason() {
        return this.C;
    }

    public abstract com.tencent.mm.pluginsdk.ui.h1 getVideoViewCallback();

    public FrameLayout getVideoViewParent() {
        return this.f421648d;
    }

    public abstract void h();

    public void i() {
        this.C = f.MOBILE_NET;
        c();
        m(getMobileNetTip(), getContext().getString(R.string.jzw));
    }

    public void j() {
        m(getNoNetTip(), this.A.B().getString(R.string.k80));
        getContext().getString(R.string.k0b, x8.h0(this.E.f404801J, 100.0d));
    }

    public void k() {
        m2.j("MicroMsg.TopStory.TopStoryBaseVideoContainer", "setPlayingContainerStatus, pos:%d", Integer.valueOf(this.f421667z.u()));
        View view = this.f421660s;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/topstory/ui/video/TopStoryBaseVideoContainer", "setPlayingContainerStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/topstory/ui/video/TopStoryBaseVideoContainer", "setPlayingContainerStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f421651g.setVisibility(8);
        this.f421649e.setVisibility(8);
        View view2 = this.f421659r;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/topstory/ui/video/TopStoryBaseVideoContainer", "setPlayingContainerStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/topstory/ui/video/TopStoryBaseVideoContainer", "setPlayingContainerStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f421648d.setVisibility(0);
        this.f421648d.setAlpha(1.0f);
    }

    public void l() {
        m2.j("MicroMsg.TopStory.TopStoryBaseVideoContainer", "setStopContainerStatus, pos:%d", Integer.valueOf(this.f421667z.u()));
        this.f421651g.setVisibility(0);
        View view = this.f421660s;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/topstory/ui/video/TopStoryBaseVideoContainer", "setStopContainerStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/topstory/ui/video/TopStoryBaseVideoContainer", "setStopContainerStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f421664w.setVisibility(8);
        View view2 = this.f421661t;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/topstory/ui/video/TopStoryBaseVideoContainer", "setStopContainerStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/topstory/ui/video/TopStoryBaseVideoContainer", "setStopContainerStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view3 = this.f421659r;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/topstory/ui/video/TopStoryBaseVideoContainer", "setStopContainerStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/topstory/ui/video/TopStoryBaseVideoContainer", "setStopContainerStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view4 = this.f421662u;
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(0);
        Collections.reverse(arrayList4);
        ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/topstory/ui/video/TopStoryBaseVideoContainer", "setStopContainerStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(view4, "com/tencent/mm/plugin/topstory/ui/video/TopStoryBaseVideoContainer", "setStopContainerStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f421654m.setVisibility(0);
        this.f421655n.setVisibility(8);
        this.f421658q.setVisibility(8);
        this.f421652h.setVisibility(8);
    }

    public void m(String str, String str2) {
        m2.j("MicroMsg.TopStory.TopStoryBaseVideoContainer", "setWarningTipContainerStatus %s %s", str, str2);
        this.f421651g.setVisibility(0);
        View view = this.f421660s;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/topstory/ui/video/TopStoryBaseVideoContainer", "setWarningTipContainerStatus", "(Ljava/lang/String;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/topstory/ui/video/TopStoryBaseVideoContainer", "setWarningTipContainerStatus", "(Ljava/lang/String;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.f421661t;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/topstory/ui/video/TopStoryBaseVideoContainer", "setWarningTipContainerStatus", "(Ljava/lang/String;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/topstory/ui/video/TopStoryBaseVideoContainer", "setWarningTipContainerStatus", "(Ljava/lang/String;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view3 = this.f421659r;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/topstory/ui/video/TopStoryBaseVideoContainer", "setWarningTipContainerStatus", "(Ljava/lang/String;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/topstory/ui/video/TopStoryBaseVideoContainer", "setWarningTipContainerStatus", "(Ljava/lang/String;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view4 = this.f421662u;
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(8);
        Collections.reverse(arrayList4);
        ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/topstory/ui/video/TopStoryBaseVideoContainer", "setWarningTipContainerStatus", "(Ljava/lang/String;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(view4, "com/tencent/mm/plugin/topstory/ui/video/TopStoryBaseVideoContainer", "setWarningTipContainerStatus", "(Ljava/lang/String;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view5 = this.f421663v;
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add(0);
        Collections.reverse(arrayList5);
        ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/plugin/topstory/ui/video/TopStoryBaseVideoContainer", "setWarningTipContainerStatus", "(Ljava/lang/String;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
        ie0.a.f(view5, "com/tencent/mm/plugin/topstory/ui/video/TopStoryBaseVideoContainer", "setWarningTipContainerStatus", "(Ljava/lang/String;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view6 = this.f421650f;
        ArrayList arrayList6 = new ArrayList();
        arrayList6.add(8);
        Collections.reverse(arrayList6);
        ie0.a.d(view6, arrayList6.toArray(), "com/tencent/mm/plugin/topstory/ui/video/TopStoryBaseVideoContainer", "setWarningTipContainerStatus", "(Ljava/lang/String;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view6.setVisibility(((Integer) arrayList6.get(0)).intValue());
        ie0.a.f(view6, "com/tencent/mm/plugin/topstory/ui/video/TopStoryBaseVideoContainer", "setWarningTipContainerStatus", "(Ljava/lang/String;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (TextUtils.isEmpty(str)) {
            this.f421657p.setVisibility(8);
        } else {
            this.f421657p.setText(str);
            this.f421657p.setVisibility(0);
        }
        if (TextUtils.isEmpty(str2)) {
            this.f421656o.setVisibility(8);
        } else {
            this.f421656o.setText(str2);
            this.f421656o.setVisibility(0);
        }
    }

    public void n() {
    }

    public abstract void o();

    /* JADX WARN: Removed duplicated region for block: B:125:0x0413  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0422  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean p(boolean r27, boolean r28) {
        /*
            Method dump skipped, instructions count: 1131
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: x94.g.p(boolean, boolean):boolean");
    }

    public abstract void q();

    public void r() {
        this.f421651g.setImageDrawable(null);
        vu0.a.b().h(this.E.f404804f, this.f421651g, F);
        TextView textView = this.B;
        if (textView != null) {
            textView.animate().cancel();
            this.B.setVisibility(8);
        }
    }

    public void s(ma6 ma6Var, int i16) {
        m2.j("MicroMsg.TopStory.TopStoryBaseVideoContainer", "updateView position:%s", Integer.valueOf(i16));
        this.E = ma6Var;
        r();
    }
}
