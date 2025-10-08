package y45;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.kk;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes6.dex */
public class c4 extends Dialog {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f429800t = 0;

    /* renamed from: d, reason: collision with root package name */
    public b4 f429801d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f429802e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f429803f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f429804g;

    /* renamed from: h, reason: collision with root package name */
    public WeImageView f429805h;

    /* renamed from: i, reason: collision with root package name */
    public ProgressBar f429806i;

    /* renamed from: m, reason: collision with root package name */
    public View f429807m;

    /* renamed from: n, reason: collision with root package name */
    public ViewGroup f429808n;

    /* renamed from: o, reason: collision with root package name */
    public int f429809o;

    /* renamed from: p, reason: collision with root package name */
    public final int f429810p;

    /* renamed from: q, reason: collision with root package name */
    public int f429811q;

    /* renamed from: r, reason: collision with root package name */
    public final Context f429812r;

    /* renamed from: s, reason: collision with root package name */
    public com.tencent.mm.ui.widget.snackbar.h f429813s;

    public c4(Context context, int i16, int i17) {
        super(context, i16);
        this.f429809o = 0;
        this.f429810p = getContext().getResources().getDimensionPixelSize(R.dimen.f36506cn);
        this.f429811q = 0;
        this.f429809o = i17;
        this.f429812r = context;
        View viewInflate = View.inflate(getContext(), R.layout.dke, null);
        this.f429807m = viewInflate;
        this.f429802e = (TextView) viewInflate.findViewById(R.id.qpd);
        this.f429803f = (TextView) this.f429807m.findViewById(R.id.twb);
        this.f429804g = (TextView) this.f429807m.findViewById(R.id.qpa);
        this.f429805h = (WeImageView) this.f429807m.findViewById(R.id.qpb);
        this.f429808n = (ViewGroup) this.f429807m.findViewById(R.id.qp_);
        this.f429806i = (ProgressBar) this.f429807m.findViewById(R.id.qpc);
        g();
    }

    public void b(View view) {
        if (view == null) {
            kk.b("MicroMsg.WeSnackBar", "update view is null", new Object[0]);
            return;
        }
        try {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.setMarginStart(0);
                view.setLayoutParams(marginLayoutParams);
            } else {
                kk.b("MicroMsg.WeSnackBar", "view layout params is not MarginLayoutParams", new Object[0]);
            }
        } catch (Exception e16) {
            kk.b("MicroMsg.WeSnackBar", "update margin start error: " + e16.getMessage(), new Object[0]);
        }
    }

    public final void d(TextView textView, CharSequence charSequence, boolean z16) {
        if (TextUtils.isEmpty(charSequence) || textView == null) {
            return;
        }
        if (z16) {
            textView.setVisibility(0);
        }
        textView.setText(charSequence);
        textView.setMaxWidth(textView.getContext().getResources().getDimensionPixelSize((this.f429809o & 2) != 0 ? R.dimen.f36496ce : R.dimen.f36505cm));
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        com.tencent.mm.ui.widget.snackbar.h hVar = this.f429813s;
        if (hVar != null) {
            hVar.onHide();
        }
    }

    public final void e() {
        Context context;
        View viewFindViewById;
        try {
            WindowManager.LayoutParams attributes = getWindow().getAttributes();
            attributes.width = -1;
            attributes.height = -2;
            boolean z16 = true;
            if ((this.f429809o & 8) != 0) {
                attributes.flags &= -9;
            } else {
                attributes.flags |= 8;
            }
            attributes.gravity = 80;
            int i16 = this.f429811q;
            int i17 = this.f429810p;
            if (i16 == 0 && (context = this.f429812r) != null && (context instanceof Activity) && (viewFindViewById = ((Activity) context).findViewById(R.id.sjk)) != null) {
                this.f429811q = viewFindViewById.getHeight() + i17;
            }
            if (this.f429811q == 0) {
                this.f429811q = i17;
            }
            attributes.y = this.f429811q;
            onWindowAttributesChanged(attributes);
            if ((this.f429809o & 8) != 0) {
                z16 = false;
            }
            setCancelable(z16);
        } catch (Exception e16) {
            kk.b("MicroMsg.WeSnackBar", "updateLayoutParams Exception %s", e16);
        }
    }

    public final void g() {
        if ((this.f429809o & 2) != 0) {
            this.f429805h.setVisibility(0);
        } else {
            this.f429805h.setVisibility(8);
        }
        if ((this.f429809o & 16) != 0) {
            this.f429806i.setVisibility(0);
        } else {
            this.f429806i.setVisibility(8);
        }
        if ((this.f429809o & 4) != 0) {
            this.f429808n.setVisibility(0);
        } else {
            this.f429808n.setVisibility(4);
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(this.f429807m, new LinearLayout.LayoutParams(-1, -1));
        e();
        com.tencent.mm.ui.widget.snackbar.h hVar = this.f429813s;
        if (hVar != null) {
            hVar.onShow();
        }
    }

    @Override // android.app.Dialog
    public void setCancelable(boolean z16) {
        super.setCancelable(z16);
        setCanceledOnTouchOutside(z16);
    }

    @Override // android.app.Dialog
    public void setOnCancelListener(DialogInterface.OnCancelListener onCancelListener) {
        super.setOnCancelListener(onCancelListener);
    }

    @Override // android.app.Dialog
    public void setOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        super.setOnDismissListener(onDismissListener);
    }
}
