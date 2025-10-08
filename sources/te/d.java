package te;

import android.content.Context;
import android.content.res.Resources;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;

/* loaded from: classes11.dex */
public abstract class d extends ContextThemeWrapper {

    /* renamed from: d, reason: collision with root package name */
    public static final c f363795d = new a();

    /* renamed from: a, reason: collision with root package name */
    public Resources f363796a;

    /* renamed from: b, reason: collision with root package name */
    public LayoutInflater f363797b;

    /* renamed from: c, reason: collision with root package name */
    public final c f363798c;

    public d(Context context, c cVar) {
        super.attachBaseContext(context);
        this.f363798c = cVar == null ? f363795d : cVar;
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        if (getAssets() == null) {
            return super.getResources();
        }
        if (this.f363796a == null) {
            Resources resources = super.getResources();
            this.f363796a = new b(this, resources, this.f363798c.a(resources.getDisplayMetrics(), resources.getConfiguration()));
            getTheme().getResources().getDisplayMetrics().setTo(this.f363796a.getDisplayMetrics());
        }
        return this.f363796a;
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String str) {
        if (!"layout_inflater".equals(str)) {
            return super.getSystemService(str);
        }
        LayoutInflater layoutInflater = this.f363797b;
        if (layoutInflater != null) {
            return layoutInflater;
        }
        LayoutInflater layoutInflater2 = (LayoutInflater) super.getSystemService("layout_inflater");
        this.f363797b = layoutInflater2;
        return layoutInflater2;
    }
}
