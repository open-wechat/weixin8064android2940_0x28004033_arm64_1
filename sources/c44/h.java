package c44;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public abstract class h extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public final b f19547d;

    /* renamed from: e, reason: collision with root package name */
    public final int f19548e;

    /* renamed from: f, reason: collision with root package name */
    public final ViewGroup f19549f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f19550g;

    /* renamed from: h, reason: collision with root package name */
    public k f19551h;

    /* renamed from: i, reason: collision with root package name */
    public final FrameLayout f19552i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Context context, b callback, int i16, AttributeSet attributeSet, int i17) {
        super(context, attributeSet, i17);
        o.g(context, "context");
        o.g(callback, "callback");
        this.f19547d = callback;
        this.f19548e = i16;
        j jVar = k.f19554e;
        this.f19551h = k.f19555f;
        int i18 = R.layout.f45545cy1;
        switch (i16) {
            case 1:
            case 2:
            case 7:
                i18 = R.layout.f45547cy3;
                break;
            case 3:
                i18 = R.layout.f45544cy0;
                break;
            case 4:
            default:
                i18 = R.layout.cxz;
                break;
            case 5:
                i18 = R.layout.f45546cy2;
                break;
            case 6:
            case 8:
                break;
        }
        View viewInflate = LayoutInflater.from(context).inflate(i18, (ViewGroup) this, false);
        o.e(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewInflate;
        this.f19549f = viewGroup;
        View viewFindViewById = viewGroup.findViewById(R.id.cg7);
        o.f(viewFindViewById, "findViewById(...)");
        this.f19552i = (FrameLayout) viewFindViewById;
        if (e().length() > 0) {
            TextView textView = (TextView) viewGroup.findViewById(R.id.obc);
            this.f19550g = textView;
            textView.setText(e());
        } else {
            this.f19550g = null;
        }
        c();
        setImportantForAccessibility(2);
        addView(viewGroup);
    }

    public boolean a(int i16) {
        return true;
    }

    public void b() {
    }

    public void c() {
    }

    public void d(int i16) {
    }

    public abstract String e();

    public boolean f(int i16) {
        return false;
    }

    public void g(int i16) {
        TextView textView;
        ViewGroup viewGroup = this.f19549f;
        if (viewGroup == null || (textView = this.f19550g) == null) {
            return;
        }
        TextView textView2 = (TextView) viewGroup.findViewById(R.id.jrt);
        if (textView2 != null) {
            textView2.setTextSize(0, i16);
        }
        textView.setTextSize(0, i16);
    }

    public final b getCallback() {
        return this.f19547d;
    }

    public final FrameLayout getContainerView() {
        return this.f19552i;
    }

    public final ViewGroup getRoot() {
        return this.f19549f;
    }

    public final int getSectionType() {
        return this.f19548e;
    }

    public final TextView getTitle() {
        return this.f19550g;
    }

    public final k getViewModel() {
        return this.f19551h;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    public final void setViewModel(k kVar) {
        o.g(kVar, "<set-?>");
        this.f19551h = kVar;
    }
}
