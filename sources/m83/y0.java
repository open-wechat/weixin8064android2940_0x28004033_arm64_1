package m83;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes13.dex */
public final class y0 {

    /* renamed from: a */
    public final b f303539a;

    /* renamed from: b */
    public TextView f303540b;

    /* renamed from: c */
    public FrameLayout f303541c;

    /* renamed from: d */
    public FrameLayout f303542d;

    /* renamed from: e */
    public FrameLayout f303543e;

    /* renamed from: f */
    public WeImageView f303544f;

    /* renamed from: g */
    public WeImageView f303545g;

    /* renamed from: h */
    public int f303546h;

    /* renamed from: i */
    public int f303547i;

    /* renamed from: j */
    public String f303548j;

    public y0(b statusManager) {
        kotlin.jvm.internal.o.g(statusManager, "statusManager");
        this.f303539a = statusManager;
        this.f303546h = -1;
        this.f303547i = -1;
    }

    public final void a() {
        FrameLayout frameLayout = this.f303541c;
        if (frameLayout != null) {
            TextView textView = (TextView) frameLayout.findViewById(R.id.mbu);
            this.f303540b = textView;
            if (textView != null) {
                textView.setVisibility(4);
            }
            FrameLayout frameLayout2 = this.f303541c;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(4);
            }
            this.f303544f = (WeImageView) frameLayout.findViewById(R.id.mbx);
            this.f303545g = (WeImageView) frameLayout.findViewById(R.id.mbz);
            this.f303542d = (FrameLayout) frameLayout.findViewById(R.id.mby);
            this.f303543e = (FrameLayout) frameLayout.findViewById(R.id.mc0);
            WeImageView weImageView = this.f303544f;
            if (weImageView != null) {
                weImageView.setRotation(180.0f);
            }
            WeImageView weImageView2 = this.f303544f;
            if (weImageView2 != null) {
                weImageView2.setImageDrawable(gk.e(frameLayout.getContext(), R.raw.icons_filled_arrow, b(true)));
            }
            WeImageView weImageView3 = this.f303544f;
            if (weImageView3 != null) {
                weImageView3.setIconColor(frameLayout.getContext().getResources().getColor(b(true)));
            }
            WeImageView weImageView4 = this.f303545g;
            if (weImageView4 != null) {
                weImageView4.setImageDrawable(gk.e(frameLayout.getContext(), R.raw.icons_filled_arrow, b(false)));
            }
            WeImageView weImageView5 = this.f303545g;
            if (weImageView5 != null) {
                weImageView5.setIconColor(frameLayout.getContext().getResources().getColor(b(false)));
            }
            FrameLayout frameLayout3 = this.f303542d;
            if (frameLayout3 != null) {
                frameLayout3.setOnClickListener(new w0(this));
            }
            FrameLayout frameLayout4 = this.f303543e;
            if (frameLayout4 != null) {
                frameLayout4.setOnClickListener(new x0(this));
            }
            String str = this.f303548j;
            if (str != null) {
                e(str);
            }
        }
    }

    public final int b(boolean z16) {
        if (z16) {
            if (this.f303546h == 0) {
                return R.color.sy;
            }
        } else if (this.f303546h == this.f303547i - 1) {
            return R.color.sy;
        }
        return R.color.an;
    }

    public final View c(Context context, FrameLayout viewGroup) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(viewGroup, "viewGroup");
        if (this.f303539a.b()) {
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.c3q, viewGroup);
            kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type android.widget.FrameLayout");
            this.f303541c = (FrameLayout) viewInflate;
            a();
        } else {
            View viewInflate2 = LayoutInflater.from(context).inflate(R.layout.c3p, viewGroup);
            kotlin.jvm.internal.o.e(viewInflate2, "null cannot be cast to non-null type android.widget.FrameLayout");
            this.f303541c = (FrameLayout) viewInflate2;
            a();
        }
        return this.f303541c;
    }

    public final void d() {
        TextView textView = this.f303540b;
        if (textView != null) {
            WeImageView weImageView = this.f303544f;
            if (weImageView != null) {
                weImageView.setIconColor(textView.getContext().getResources().getColor(b(true)));
            }
            WeImageView weImageView2 = this.f303545g;
            if (weImageView2 != null) {
                weImageView2.setIconColor(textView.getContext().getResources().getColor(b(false)));
            }
        }
    }

    public final void e(String str) {
        kotlin.jvm.internal.o.g(str, "str");
        TextView textView = this.f303540b;
        if (textView != null) {
            textView.setVisibility(0);
        }
        FrameLayout frameLayout = this.f303541c;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
        }
        this.f303548j = str;
        TextView textView2 = this.f303540b;
        if (textView2 != null) {
            textView2.setText(str);
        }
        TextView textView3 = this.f303540b;
        if (textView3 != null) {
            WeImageView weImageView = this.f303544f;
            if (weImageView != null) {
                weImageView.setIconColor(textView3.getContext().getResources().getColor(b(true)));
            }
            WeImageView weImageView2 = this.f303545g;
            if (weImageView2 != null) {
                weImageView2.setIconColor(textView3.getContext().getResources().getColor(b(false)));
            }
        }
    }
}
