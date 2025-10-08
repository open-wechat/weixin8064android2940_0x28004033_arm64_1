package ai4;

import ah0.v;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.i0;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.WCTopicSearchShareActionReportStruct;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.widget.dialog.r3;
import mh4.e3;
import nt0.kc;
import wq4.be3;
import wq4.u66;
import wq4.xk5;

/* loaded from: classes9.dex */
public final class l extends i0 {

    /* renamed from: f, reason: collision with root package name */
    public final u66 f3679f;

    /* renamed from: g, reason: collision with root package name */
    public final a f3680g;

    /* renamed from: h, reason: collision with root package name */
    public final String f3681h;

    /* renamed from: i, reason: collision with root package name */
    public View f3682i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f3683m;

    /* renamed from: n, reason: collision with root package name */
    public n f3684n;

    /* renamed from: o, reason: collision with root package name */
    public o f3685o;

    /* renamed from: p, reason: collision with root package name */
    public r3 f3686p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(Context context, u66 homeContext, a listener) {
        super(context, R.style.f50076pz);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(homeContext, "homeContext");
        kotlin.jvm.internal.o.g(listener, "listener");
        this.f3679f = homeContext;
        this.f3680g = listener;
        this.f3681h = "MicroMsg.WebSearch.TagSearchDialog";
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        View viewFindViewById;
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorRotation;
        ViewPropertyAnimator duration;
        TextView textView;
        if (!this.f3683m) {
            dismiss();
            return;
        }
        View view = this.f3682i;
        if (view != null && (textView = (TextView) view.findViewById(R.id.odf)) != null) {
            textView.setText(R.string.jo6);
        }
        View view2 = this.f3682i;
        if (view2 != null && (viewFindViewById = view2.findViewById(R.id.f40426bz2)) != null && (viewPropertyAnimatorAnimate = viewFindViewById.animate()) != null && (viewPropertyAnimatorRotation = viewPropertyAnimatorAnimate.rotation(0.0f)) != null && (duration = viewPropertyAnimatorRotation.setDuration(200L)) != null) {
            duration.start();
        }
        o oVar = this.f3685o;
        if (oVar != null) {
            oVar.f3700g.animate().translationX(is4.a.B(oVar.I())).setDuration(300L).start();
        }
        this.f3683m = false;
    }

    @Override // androidx.appcompat.app.i0, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.setLayout(-1, -1);
        }
        Window window2 = getWindow();
        if (window2 != null) {
            window2.addFlags(67108864);
        }
        Window window3 = getWindow();
        if (window3 != null) {
            window3.setDimAmount(0.5f);
        }
        Window window4 = getWindow();
        if (window4 != null) {
            window4.setWindowAnimations(R.style.f49605dq);
        }
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.cxl, (ViewGroup) null);
        setContentView(viewInflate, new ViewGroup.LayoutParams(-1, -1));
        viewInflate.findViewById(R.id.f40812df2).setOnTouchListener(new c(this));
        viewInflate.findViewById(R.id.f40426bz2).setOnClickListener(new d(this));
        ((ImageView) viewInflate.findViewById(R.id.meb)).setOnClickListener(new e(viewInflate));
        ((TextView) viewInflate.findViewById(R.id.odf)).setTextSize(0, is4.a.f(getContext(), R.dimen.f36662gz) * is4.a.m(getContext()));
        this.f3684n = new n(this, this.f3679f, this.f3680g, viewInflate);
        setOnDismissListener(new f(this));
        setCancelable(true);
        this.f3682i = viewInflate;
    }

    public final void w(be3 shareContent, Bitmap bitmap, String str) {
        kotlin.jvm.internal.o.g(shareContent, "shareContent");
        StringBuilder sb6 = new StringBuilder("onSearchShare BusinessType:");
        sb6.append(shareContent.f395493d.f414433g);
        sb6.append(" SubType:");
        sb6.append(shareContent.f395493d.f414434h);
        sb6.append(" BrandFeed:");
        sb6.append(shareContent.f395494e != null);
        sb6.append(" WeappFeed:");
        sb6.append(shareContent.f395496g != null);
        sb6.append(" WeappProfile:");
        sb6.append(shareContent.f395497h != null);
        sb6.append(" BrandProfile:");
        sb6.append(shareContent.f395495f != null);
        sb6.append(" FinderFeed:");
        sb6.append(shareContent.f395499m != null);
        sb6.append(" FinderProfile:");
        sb6.append(shareContent.f395498i != null);
        sb6.append(" Emoticon:");
        sb6.append(shareContent.f395500n != null);
        m2.j(this.f3681h, sb6.toString(), null);
        v.V(new g(this, shareContent, bitmap, str));
    }

    public final void x(be3 shareContent, String str) {
        kotlin.jvm.internal.o.g(shareContent, "shareContent");
        r3 r3Var = this.f3686p;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        this.f3680g.b(shareContent);
        dismiss();
        WCTopicSearchShareActionReportStruct wCTopicSearchShareActionReportStruct = new WCTopicSearchShareActionReportStruct();
        wCTopicSearchShareActionReportStruct.f59235e = kc.e();
        wCTopicSearchShareActionReportStruct.f59234d = 2L;
        wCTopicSearchShareActionReportStruct.f59236f = 2L;
        if (str == null) {
            str = "";
        }
        wCTopicSearchShareActionReportStruct.f59237g = wCTopicSearchShareActionReportStruct.b("ResultQuery", str, true);
        u66 u66Var = this.f3679f;
        wCTopicSearchShareActionReportStruct.f59238h = d3.E4(u66Var.f411380o) ? 2L : 1L;
        wCTopicSearchShareActionReportStruct.f59239i = wCTopicSearchShareActionReportStruct.b("ShareSceneId", u66Var.f411380o, true);
        String str2 = shareContent.f395493d.f414430d;
        if (str2 == null) {
            str2 = "";
        }
        wCTopicSearchShareActionReportStruct.f59240j = wCTopicSearchShareActionReportStruct.b("ShareSessionId", str2, true);
        String str3 = shareContent.f395493d.f414431e;
        if (str3 == null) {
            str3 = "";
        }
        wCTopicSearchShareActionReportStruct.f59241k = wCTopicSearchShareActionReportStruct.b("ShareSearchId", str3, true);
        String str4 = shareContent.f395493d.f414432f;
        if (str4 == null) {
            str4 = "";
        }
        wCTopicSearchShareActionReportStruct.f59242l = wCTopicSearchShareActionReportStruct.b("ShareRequestId", str4, true);
        String str5 = shareContent.f395493d.f414435i;
        wCTopicSearchShareActionReportStruct.f59243m = wCTopicSearchShareActionReportStruct.b("ShareDocId", str5 != null ? str5 : "", true);
        xk5 xk5Var = shareContent.f395493d;
        wCTopicSearchShareActionReportStruct.f59245o = xk5Var.f414434h;
        wCTopicSearchShareActionReportStruct.f59244n = xk5Var.f414433g;
        wCTopicSearchShareActionReportStruct.k();
        e3.m(wCTopicSearchShareActionReportStruct);
    }

    public final void y(String id6) {
        kotlin.jvm.internal.o.g(id6, "id");
        if (this.f3686p == null) {
            this.f3686p = r3.g(getContext(), getContext().getString(R.string.ggc), true, 0, new h(this));
        }
        r3 r3Var = this.f3686p;
        if (r3Var == null || r3Var.isShowing()) {
            return;
        }
        r3Var.show();
    }
}
