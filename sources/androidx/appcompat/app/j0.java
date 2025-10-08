package androidx.appcompat.app;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes10.dex */
public class j0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final View f5006d;

    /* renamed from: e, reason: collision with root package name */
    public final String f5007e;

    /* renamed from: f, reason: collision with root package name */
    public Method f5008f;

    /* renamed from: g, reason: collision with root package name */
    public Context f5009g;

    public j0(View view, String str) {
        this.f5006d = view;
        this.f5007e = str;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        String str;
        Method method;
        if (this.f5008f == null) {
            View view2 = this.f5006d;
            Context context = view2.getContext();
            while (true) {
                String str2 = this.f5007e;
                if (context == null) {
                    int id6 = view2.getId();
                    if (id6 == -1) {
                        str = "";
                    } else {
                        str = " with id '" + view2.getContext().getResources().getResourceEntryName(id6) + "'";
                    }
                    throw new IllegalStateException("Could not find method " + str2 + "(View) in a parent or ancestor Context for android:onClick attribute defined on view " + view2.getClass() + str);
                }
                try {
                    if (!context.isRestricted() && (method = context.getClass().getMethod(str2, View.class)) != null) {
                        this.f5008f = method;
                        this.f5009g = context;
                    }
                } catch (NoSuchMethodException unused) {
                }
                context = context instanceof ContextWrapper ? ((ContextWrapper) context).getBaseContext() : null;
            }
        }
        try {
            this.f5008f.invoke(this.f5009g, view);
        } catch (IllegalAccessException e16) {
            throw new IllegalStateException("Could not execute non-public method for android:onClick", e16);
        } catch (InvocationTargetException e17) {
            throw new IllegalStateException("Could not execute method for android:onClick", e17);
        }
    }
}
