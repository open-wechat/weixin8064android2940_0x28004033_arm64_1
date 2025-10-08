package be3;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.VideoView;
import androidx.cardview.widget.CardView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.List;

/* loaded from: classes12.dex */
public final class f extends o9.i {

    /* renamed from: n, reason: collision with root package name */
    public final String f14731n;

    /* renamed from: o, reason: collision with root package name */
    public final TextView f14732o;

    /* renamed from: p, reason: collision with root package name */
    public final LinearLayout f14733p;

    /* renamed from: q, reason: collision with root package name */
    public final VideoView f14734q;

    /* renamed from: r, reason: collision with root package name */
    public final ImageView f14735r;

    /* renamed from: s, reason: collision with root package name */
    public final CardView f14736s;

    /* renamed from: t, reason: collision with root package name */
    public e4 f14737t;

    /* renamed from: u, reason: collision with root package name */
    public long f14738u;

    /* renamed from: v, reason: collision with root package name */
    public long f14739v;

    /* renamed from: w, reason: collision with root package name */
    public String f14740w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(Context context, String str) {
        super(context, 0);
        kotlin.jvm.internal.o.g(context, "context");
        this.f14731n = str;
        this.f14740w = "";
        View viewInflate = getLayoutInflater().inflate(R.layout.f45365ea3, (ViewGroup) null);
        if (viewInflate != null) {
            this.f14732o = (TextView) viewInflate.findViewById(R.id.tlz);
            this.f14733p = (LinearLayout) viewInflate.findViewById(R.id.tly);
            this.f14734q = (VideoView) viewInflate.findViewById(R.id.f42579tm0);
            this.f14735r = (ImageView) viewInflate.findViewById(R.id.f42581tm2);
            CardView cardView = (CardView) viewInflate.findViewById(R.id.f42580tm1);
            this.f14736s = cardView;
            if (cardView != null) {
                cardView.post(new a(this));
            }
            ((ImageView) viewInflate.findViewById(R.id.tlx)).setOnClickListener(new b(this));
            setContentView(viewInflate);
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        long jCurrentTimeMillis;
        if (isShowing()) {
            m2.j("MicroMsg.PalmGuideDialog", "[dismiss]", null);
            ae3.t tVar = ae3.t.f2739a;
            if (this.f14738u != 0) {
                boolean z16 = x8.f182599a;
                jCurrentTimeMillis = System.currentTimeMillis() - this.f14738u;
            } else {
                jCurrentTimeMillis = 0;
            }
            Long lValueOf = Long.valueOf(jCurrentTimeMillis);
            String str = this.f14740w;
            String str2 = str == null || str.length() == 0 ? "cancel" : this.f14740w;
            Long lValueOf2 = Long.valueOf(this.f14739v);
            StringBuilder sb6 = new StringBuilder("[doGuidePopUpInfoReport] sessionId:");
            String str3 = this.f14731n;
            sb6.append(str3);
            sb6.append(", showDuringMs:");
            sb6.append(lValueOf);
            sb6.append(", closeReason:");
            sb6.append(str2);
            sb6.append(", guideVideoLoadCostMs:");
            sb6.append(lValueOf2);
            m2.j("MicroMsg.PalmReportHelper", sb6.toString(), null);
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            Object[] objArr = new Object[8];
            if (str3 == null) {
                str3 = "";
            }
            objArr[0] = str3;
            objArr[1] = 0;
            objArr[2] = "";
            objArr[3] = "palm_guide_popup_info";
            objArr[4] = Long.valueOf(lValueOf != null ? lValueOf.longValue() : 0L);
            objArr[5] = Long.valueOf(lValueOf2 != null ? lValueOf2.longValue() : 0L);
            objArr[6] = 0;
            if (str2 == null) {
                str2 = "";
            }
            objArr[7] = str2;
            g0Var.c(31121, objArr);
            e4 e4Var = this.f14737t;
            if (e4Var != null) {
                e4Var.d();
            }
            VideoView videoView = this.f14734q;
            if (videoView != null) {
                if (videoView.isPlaying()) {
                    videoView.stopPlayback();
                }
                videoView.setOnPreparedListener(null);
                videoView.setOnInfoListener(null);
            }
            CardView cardView = this.f14736s;
            if (cardView != null) {
                cardView.removeAllViews();
            }
            super.dismiss();
        }
    }

    @Override // o9.i, androidx.appcompat.app.i0, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.setWindowAnimations(R.style.f49605dq);
        }
        Window window2 = getWindow();
        if (window2 == null) {
            return;
        }
        Context context = getContext();
        Object obj = u3.j.f369215a;
        window2.setNavigationBarColor(u3.f.a(context, R.color.f35335f));
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        if (isShowing()) {
            m2.j("MicroMsg.PalmGuideDialog", "[show]", null);
            this.f14740w = "";
            boolean z16 = x8.f182599a;
            this.f14738u = System.currentTimeMillis();
        }
    }

    public final void x(String str) {
        if (isShowing()) {
            this.f14740w = str;
            dismiss();
        }
    }

    public final void y(String str, String str2, String str3, String str4) {
        VideoView videoView;
        ImageView imageView;
        TextView textView;
        m2.j("MicroMsg.PalmGuideDialog", "[showGuideDialog] title:" + str + ", content:" + str2 + ", videoMaskUrl:" + str3 + ", videoUrl: " + str4, null);
        if (str == null || str.length() == 0) {
            str = getContext().getString(R.string.o2e);
        }
        if (!(str == null || str.length() == 0) && (textView = this.f14732o) != null) {
            textView.setText(str);
        }
        if (str2 == null || str2.length() == 0) {
            str2 = getContext().getString(R.string.o2d);
        }
        String str5 = str2;
        if (!(str5 == null || str5.length() == 0)) {
            LinearLayout linearLayout = this.f14733p;
            if (linearLayout != null) {
                linearLayout.removeAllViews();
            }
            List<String> listB0 = wk5.n0.b0(str5, new String[]{"\n"}, false, 0, 6, null);
            for (String str6 : listB0) {
                View viewInflate = getLayoutInflater().inflate(R.layout.f45366ea4, (ViewGroup) null);
                if (viewInflate != null) {
                    ImageView imageView2 = (ImageView) viewInflate.findViewById(R.id.tlv);
                    if (imageView2 != null) {
                        imageView2.setVisibility(listB0.size() > 1 ? 0 : 8);
                    }
                    TextView textView2 = (TextView) viewInflate.findViewById(R.id.tlw);
                    if (textView2 != null) {
                        textView2.setText(str6);
                    }
                    if (linearLayout != null) {
                        linearLayout.addView(viewInflate);
                    }
                }
            }
        }
        if (str4 == null || str4.length() == 0) {
            str3 = "https://cdn.palmda.com/static/img/palm_guide_img_right.jpg";
        }
        if (str4 == null || str4.length() == 0) {
            str4 = "https://cdn.palmda.com/static/video/right.mp4";
        }
        if (!(str3 == null || str3.length() == 0) && (imageView = this.f14735r) != null) {
            ((gj0.b) fj0.e.f229622b.a(str3)).c(imageView);
            imageView.setVisibility(0);
        }
        if (!(str4 == null || str4.length() == 0) && (videoView = this.f14734q) != null) {
            boolean z16 = x8.f182599a;
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.f14739v = 0L;
            if (videoView != null) {
                if (videoView.isPlaying()) {
                    videoView.stopPlayback();
                }
                videoView.setOnPreparedListener(null);
                videoView.setOnInfoListener(null);
            }
            videoView.setOnPreparedListener(d.f14724a);
            videoView.setOnInfoListener(new e(new kotlin.jvm.internal.c0(), this, jCurrentTimeMillis, videoView));
            videoView.setVideoURI(Uri.parse(str4));
        }
        show();
    }
}
