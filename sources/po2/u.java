package po2;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.tencent.mm.plugin.finder.view.tabcomp.FinderTabLayout;

/* loaded from: classes2.dex */
public class u {

    /* renamed from: a, reason: collision with root package name */
    public Object f329244a;

    /* renamed from: b, reason: collision with root package name */
    public Drawable f329245b;

    /* renamed from: c, reason: collision with root package name */
    public CharSequence f329246c;

    /* renamed from: d, reason: collision with root package name */
    public CharSequence f329247d;

    /* renamed from: e, reason: collision with root package name */
    public int f329248e = -1;

    /* renamed from: f, reason: collision with root package name */
    public View f329249f;

    /* renamed from: g, reason: collision with root package name */
    public FinderTabLayout f329250g;

    /* renamed from: h, reason: collision with root package name */
    public w f329251h;

    public void a() {
        FinderTabLayout finderTabLayout = this.f329250g;
        if (finderTabLayout == null) {
            throw new IllegalArgumentException("Tab not attached to a CustomTabLayout");
        }
        finderTabLayout.l(this, true);
    }
}
