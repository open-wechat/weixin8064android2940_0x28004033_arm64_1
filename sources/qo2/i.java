package qo2;

import android.app.Activity;
import android.app.Dialog;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import d05.z;
import ph5.c1;
import wq4.al2;

/* loaded from: classes3.dex */
public final class i extends Dialog {

    /* renamed from: d, reason: collision with root package name */
    public final Activity f338389d;

    /* renamed from: e, reason: collision with root package name */
    public final View f338390e;

    /* renamed from: f, reason: collision with root package name */
    public final LinearLayout f338391f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f338392g;

    /* renamed from: h, reason: collision with root package name */
    public final Button f338393h;

    /* renamed from: i, reason: collision with root package name */
    public final WeImageView f338394i;

    /* renamed from: m, reason: collision with root package name */
    public final LinearLayout f338395m;

    /* renamed from: n, reason: collision with root package name */
    public final Button f338396n;

    /* renamed from: o, reason: collision with root package name */
    public final Button f338397o;

    /* renamed from: p, reason: collision with root package name */
    public String f338398p;

    /* renamed from: q, reason: collision with root package name */
    public long f338399q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f338400r;

    /* renamed from: s, reason: collision with root package name */
    public final String f338401s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(Activity activity) {
        super(activity, R.style.f50319wi);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f338389d = activity;
        View viewInflate = View.inflate(getContext(), R.layout.b_1, null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        this.f338390e = viewInflate;
        View viewFindViewById = viewInflate.findViewById(R.id.ii8);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f338391f = (LinearLayout) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.f43635oq4);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f338392g = (TextView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.b1k);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f338393h = (Button) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R.id.pnq);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f338394i = (WeImageView) viewFindViewById4;
        this.f338395m = (LinearLayout) viewInflate.findViewById(R.id.tey);
        this.f338396n = (Button) viewInflate.findViewById(R.id.ter);
        this.f338397o = (Button) viewInflate.findViewById(R.id.teq);
        this.f338398p = "";
        this.f338401s = "Finder.FinderTeensGuideBtmDialog";
    }

    public final void b(int i16) {
        d(i16);
        dismiss();
    }

    public final void d(int i16) {
        if (this.f338399q >= 0) {
            Activity context = this.f338389d;
            kotlin.jvm.internal.o.g(context, "context");
            z zVar = z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            al2 al2VarJ3 = ((jz) zVar.a((AppCompatActivity) context).a(jz.class)).J3();
            lq1.v vVar = (lq1.v) n0.c(lq1.v.class);
            ((kq1.a) vVar).gc("teen_mode_guide_describe", "view_unexp", c1.j(new oh5.l("finder_tab_context_id", al2VarJ3.getString(2)), new oh5.l("finder_context_id", al2VarJ3.getString(1)), new oh5.l("comment_scene", Integer.valueOf(al2VarJ3.getInteger(5))), new oh5.l("teen_guide_out_type", Integer.valueOf(i16)), new oh5.l("stay_time_ms", Long.valueOf(SystemClock.uptimeMillis() - this.f338399q))), 1, false);
        }
        this.f338399q = 0L;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent ev5) {
        View view;
        kotlin.jvm.internal.o.g(ev5, "ev");
        if (ev5.getAction() == 0 && isShowing() && (view = this.f338390e) != null) {
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            int i16 = iArr[0];
            int i17 = iArr[1];
            this.f338400r = ev5.getRawX() < ((float) i16) || ev5.getRawX() > ((float) (view.getWidth() + i16)) || ev5.getRawY() < ((float) i17) || ev5.getRawY() > ((float) (view.getHeight() + i17));
            m2.j(this.f338401s, "isOutsideClick: " + this.f338400r, null);
        }
        return super.dispatchTouchEvent(ev5);
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.setGravity(80);
            window.setWindowAnimations(R.style.f49726gv);
            window.getDecorView().setPadding(0, 0, 0, 0);
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (attributes != null) {
                attributes.width = -1;
                attributes.height = -2;
                window.setAttributes(attributes);
            }
        }
        View view = this.f338390e;
        setContentView(view);
        a20 a20Var = a20.f118939a;
        boolean zBooleanValue = ((Boolean) ((o32.g) ((oh5.n) a20.Y4).getValue()).p()).booleanValue();
        LinearLayout linearLayout = this.f338395m;
        Button button = this.f338393h;
        if (zBooleanValue) {
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
            }
            if (button != null) {
                button.setVisibility(8);
            }
        } else {
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
            }
            if (button != null) {
                button.setVisibility(0);
            }
        }
        setCanceledOnTouchOutside(true);
        setOnDismissListener(new b(this));
        view.setOnClickListener(new c(this));
        this.f338391f.setOnClickListener(new d(this));
        button.setOnClickListener(new e(this));
        this.f338394i.setOnClickListener(new f(this));
        this.f338396n.setOnClickListener(new g(this));
        this.f338397o.setOnClickListener(new h(this));
        this.f338392g.setText(this.f338398p);
    }
}
