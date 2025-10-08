package po2;

import android.content.Context;
import android.content.res.Resources;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.oj;

/* loaded from: classes2.dex */
public class k extends i {

    /* renamed from: c, reason: collision with root package name */
    public boolean f329208c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f329209d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f329210e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f329211f;

    /* renamed from: g, reason: collision with root package name */
    public final CharSequence f329212g;

    /* renamed from: h, reason: collision with root package name */
    public String f329213h;

    /* renamed from: i, reason: collision with root package name */
    public final int f329214i;

    /* renamed from: j, reason: collision with root package name */
    public TextView f329215j;

    public k(CharSequence title) {
        kotlin.jvm.internal.o.g(title, "title");
        this.f329212g = "";
        this.f329213h = "";
        this.f329212g = title;
    }

    @Override // po2.i
    public int a() {
        return R.layout.b3x;
    }

    @Override // po2.i
    public void c(ViewGroup viewGroup) {
        if (viewGroup != null) {
            this.f329215j = (TextView) viewGroup.findViewById(R.id.nuw);
        }
    }

    @Override // po2.i
    public void d(boolean z16, ViewGroup tabView) {
        kotlin.jvm.internal.o.g(tabView, "tabView");
        e(z16);
        if (z16) {
            if (this.f329208c) {
                return;
            }
            if (!this.f329209d) {
                if (z16) {
                    this.f329209d = true;
                } else {
                    this.f329211f = true;
                }
                if (!(h() == 0 || this.f329203a != 0)) {
                    return;
                }
            }
            f(tabView);
            this.f329208c = true;
            return;
        }
        if (this.f329210e) {
            return;
        }
        if (!this.f329211f) {
            if (z16) {
                this.f329209d = true;
            } else {
                this.f329211f = true;
            }
            if (!(h() == 0 || this.f329203a != 0)) {
                return;
            }
        }
        g(tabView);
        this.f329210e = true;
    }

    @Override // po2.i
    public void e(boolean z16) {
        TextView textView = this.f329215j;
        if (textView != null) {
            Context context = textView.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            textView.setText(i(context));
            k(z16);
            j(z16);
        }
    }

    public void f(ViewGroup tabView) {
        kotlin.jvm.internal.o.g(tabView, "tabView");
        m2.j("Finder.FinderTab", "firstValidSelected", null);
    }

    public void g(ViewGroup tabView) {
        kotlin.jvm.internal.o.g(tabView, "tabView");
        m2.j("Finder.FinderTab", "firstValidUnSelected", null);
    }

    public int h() {
        return 0;
    }

    public final CharSequence i(Context context) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(context, "context");
        CharSequence charSequence = this.f329212g;
        if (!x8.J0(charSequence)) {
            return charSequence;
        }
        int i16 = this.f329214i;
        if (i16 <= 0) {
            return "";
        }
        String string = context.getResources().getString(i16);
        kotlin.jvm.internal.o.d(string);
        return string;
    }

    public final void j(boolean z16) {
        TextView textView = this.f329215j;
        if (textView != null) {
            if (z16) {
                oj.o0(textView.getPaint(), 0.8f);
            } else {
                oj.q0(textView.getPaint());
            }
        }
    }

    public void k(boolean z16) {
        TextView textView = this.f329215j;
        if (textView != null) {
            if (z16) {
                textView.setTextColor(textView.getContext().getResources().getColor(R.color.a0c));
            } else {
                textView.setTextColor(textView.getContext().getResources().getColor(R.color.f35705jj));
            }
        }
    }

    public k(int i16) {
        this.f329212g = "";
        this.f329213h = "";
        this.f329214i = i16;
    }

    public k(String title, int i16) {
        kotlin.jvm.internal.o.g(title, "title");
        this.f329212g = "";
        this.f329213h = "";
        this.f329212g = title;
        this.f329214i = i16;
    }
}
