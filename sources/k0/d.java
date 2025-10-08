package k0;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.view.LayoutInflater;
import com.tencent.mm.R;

/* loaded from: classes11.dex */
public class d extends ContextWrapper {

    /* renamed from: a, reason: collision with root package name */
    public int f285263a;

    /* renamed from: b, reason: collision with root package name */
    public Resources.Theme f285264b;

    /* renamed from: c, reason: collision with root package name */
    public LayoutInflater f285265c;

    /* renamed from: d, reason: collision with root package name */
    public Resources f285266d;

    public d(Context context, int i16) {
        super(context);
        this.f285263a = i16;
    }

    public final void a() {
        if (this.f285264b == null) {
            this.f285264b = getResources().newTheme();
            Resources.Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.f285264b.setTo(theme);
            }
        }
        this.f285264b.applyStyle(this.f285263a, true);
    }

    @Override // android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return getResources().getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        if (this.f285266d == null) {
            this.f285266d = super.getResources();
        }
        return this.f285266d;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String str) {
        if (!"layout_inflater".equals(str)) {
            return getBaseContext().getSystemService(str);
        }
        if (this.f285265c == null) {
            this.f285265c = LayoutInflater.from(getBaseContext()).cloneInContext(this);
        }
        return this.f285265c;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.f285264b;
        if (theme != null) {
            return theme;
        }
        if (this.f285263a == 0) {
            this.f285263a = R.style.f50122ra;
        }
        a();
        return this.f285264b;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i16) {
        if (this.f285263a != i16) {
            this.f285263a = i16;
            a();
        }
    }
}
