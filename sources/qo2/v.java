package qo2;

import android.app.Activity;
import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import fk2.x1;
import ph5.c1;

/* loaded from: classes2.dex */
public final class v extends Dialog {

    /* renamed from: d, reason: collision with root package name */
    public final Activity f338423d;

    /* renamed from: e, reason: collision with root package name */
    public final String f338424e;

    /* renamed from: f, reason: collision with root package name */
    public final View f338425f;

    /* renamed from: g, reason: collision with root package name */
    public final Button f338426g;

    /* renamed from: h, reason: collision with root package name */
    public final WeImageView f338427h;

    /* renamed from: i, reason: collision with root package name */
    public final TextView f338428i;

    /* renamed from: m, reason: collision with root package name */
    public r f338429m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(Activity activity, String feedID) {
        super(activity, R.style.f50319wi);
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(feedID, "feedID");
        this.f338423d = activity;
        this.f338424e = feedID;
        View viewInflate = View.inflate(getContext(), R.layout.e77, null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        this.f338425f = viewInflate;
        View viewFindViewById = viewInflate.findViewById(R.id.si8);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f338426g = (Button) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.pnq);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f338427h = (WeImageView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.f43636u32);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f338428i = (TextView) viewFindViewById3;
        this.f338429m = r.f338415e;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        x1.h(x1.f230685a, this.f338423d, "eye_care_reminder", "view_clk", false, c1.j(new oh5.l("feed_id", this.f338424e), new oh5.l("toast_action", Integer.valueOf(this.f338429m.f338419d))), 8, null);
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
        View view = this.f338425f;
        setContentView(view);
        view.setOnClickListener(new s(this));
        this.f338426g.setOnClickListener(new t(this));
        this.f338427h.setOnClickListener(new u(this));
    }
}
