package am4;

import android.view.View;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageButton;
import java.lang.ref.WeakReference;

/* loaded from: classes13.dex */
public class t implements sl4.c {

    /* renamed from: a, reason: collision with root package name */
    public View f4518a;

    /* renamed from: b, reason: collision with root package name */
    public LinearLayout f4519b;

    /* renamed from: c, reason: collision with root package name */
    public h f4520c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f4521d = false;

    /* renamed from: e, reason: collision with root package name */
    public WeakReference f4522e;

    /* renamed from: f, reason: collision with root package name */
    public WeImageButton f4523f;

    /* renamed from: g, reason: collision with root package name */
    public WeImageButton f4524g;

    /* renamed from: h, reason: collision with root package name */
    public WeImageButton f4525h;

    /* renamed from: i, reason: collision with root package name */
    public WeImageButton f4526i;

    /* renamed from: j, reason: collision with root package name */
    public WeImageButton f4527j;

    /* renamed from: k, reason: collision with root package name */
    public WeImageButton f4528k;

    public final void a(s sVar, boolean z16) {
        WeImageButton weImageButton = sVar == s.Recording ? this.f4527j : (WeImageButton) this.f4520c.f4492d.get(sVar);
        if (weImageButton != null) {
            weImageButton.setIconColor(is4.a.d(weImageButton.getContext(), z16 ? R.color.Brand_100 : R.color.FG_0));
        }
    }
}
