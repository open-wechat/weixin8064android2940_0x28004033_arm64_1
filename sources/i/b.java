package i;

import android.app.Activity;
import android.content.Context;

/* loaded from: classes15.dex */
public class b extends e {

    /* renamed from: c */
    public static final Class f265966c;

    /* renamed from: b */
    public Activity f265967b;

    static {
        try {
            f265966c = Class.forName("org.cocos2dx.lib.Cocos2dxActivity");
        } catch (Throwable unused) {
            f265966c = null;
        }
    }

    public b() {
        super(null);
        this.f265967b = null;
    }

    @Override // i.e
    public Activity a() {
        Activity activity = this.f265967b;
        if (activity != null) {
            return activity;
        }
        try {
            Context context = (Context) f265966c.getMethod("getContext", new Class[0]).invoke(null, new Object[0]);
            if (context instanceof Activity) {
                this.f265967b = (Activity) context;
            }
        } catch (Throwable th6) {
            g.b.a(3, th6, "Get Activity failed", new Object[0]);
        }
        return this.f265967b;
    }
}
