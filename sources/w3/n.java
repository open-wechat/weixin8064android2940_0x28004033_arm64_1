package w3;

import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;

/* loaded from: classes11.dex */
public class n {

    /* renamed from: a, reason: collision with root package name */
    public final ColorStateList f388717a;

    /* renamed from: b, reason: collision with root package name */
    public final Configuration f388718b;

    /* renamed from: c, reason: collision with root package name */
    public final int f388719c;

    public n(ColorStateList colorStateList, Configuration configuration, Resources.Theme theme) {
        this.f388717a = colorStateList;
        this.f388718b = configuration;
        this.f388719c = theme == null ? 0 : theme.hashCode();
    }
}
