package bd5;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.view.LayoutInflater;

/* loaded from: classes6.dex */
public class c extends ContextWrapper {

    /* renamed from: a, reason: collision with root package name */
    public final Resources f14670a;

    /* renamed from: b, reason: collision with root package name */
    public LayoutInflater f14671b;

    /* renamed from: c, reason: collision with root package name */
    public final ClassLoader f14672c;

    public c(Context context, String str, ClassLoader classLoader) {
        super(context);
        this.f14672c = classLoader;
        PackageManager packageManager = context.getPackageManager();
        ApplicationInfo applicationInfo = packageManager.getPackageArchiveInfo(str, 128).applicationInfo;
        applicationInfo.publicSourceDir = str;
        applicationInfo.sourceDir = str;
        try {
            this.f14670a = packageManager.getResourcesForApplication(applicationInfo);
        } catch (PackageManager.NameNotFoundException e16) {
            throw new RuntimeException(e16);
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return this.f14670a.getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public ClassLoader getClassLoader() {
        return this.f14672c;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return this.f14670a;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String str) {
        if (!"layout_inflater".equals(str)) {
            return super.getSystemService(str);
        }
        if (this.f14671b == null) {
            this.f14671b = ((LayoutInflater) super.getSystemService(str)).cloneInContext(this);
        }
        return this.f14671b;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        return this.f14670a.newTheme();
    }
}
