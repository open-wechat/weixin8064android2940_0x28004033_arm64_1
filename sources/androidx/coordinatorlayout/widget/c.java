package androidx.coordinatorlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.lang.reflect.Constructor;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes12.dex */
public class c extends ViewGroup.MarginLayoutParams {

    /* renamed from: a */
    public CoordinatorLayout.Behavior f6681a;

    /* renamed from: b */
    public boolean f6682b;

    /* renamed from: c */
    public int f6683c;

    /* renamed from: d */
    public int f6684d;

    /* renamed from: e */
    public final int f6685e;

    /* renamed from: f */
    public final int f6686f;

    /* renamed from: g */
    public final int f6687g;

    /* renamed from: h */
    public int f6688h;

    /* renamed from: i */
    public int f6689i;

    /* renamed from: j */
    public int f6690j;

    /* renamed from: k */
    public View f6691k;

    /* renamed from: l */
    public View f6692l;

    /* renamed from: m */
    public boolean f6693m;

    /* renamed from: n */
    public boolean f6694n;

    /* renamed from: o */
    public boolean f6695o;

    /* renamed from: p */
    public boolean f6696p;

    /* renamed from: q */
    public final Rect f6697q;

    public c(int i16, int i17) {
        super(i16, i17);
        this.f6682b = false;
        this.f6683c = 0;
        this.f6684d = 0;
        this.f6685e = -1;
        this.f6686f = -1;
        this.f6687g = 0;
        this.f6688h = 0;
        this.f6697q = new Rect();
    }

    public boolean a(int i16) {
        if (i16 == 0) {
            return this.f6694n;
        }
        if (i16 != 1) {
            return false;
        }
        return this.f6695o;
    }

    public void b(CoordinatorLayout.Behavior behavior) {
        CoordinatorLayout.Behavior behavior2 = this.f6681a;
        if (behavior2 != behavior) {
            if (behavior2 != null) {
                behavior2.getClass();
            }
            this.f6681a = behavior;
            this.f6682b = true;
            if (behavior != null) {
                behavior.c(this);
            }
        }
    }

    public c(Context context, AttributeSet attributeSet) throws NoSuchMethodException, SecurityException {
        CoordinatorLayout.Behavior behavior;
        super(context, attributeSet);
        this.f6682b = false;
        this.f6683c = 0;
        this.f6684d = 0;
        this.f6685e = -1;
        this.f6686f = -1;
        this.f6687g = 0;
        this.f6688h = 0;
        this.f6697q = new Rect();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p3.a.f323976b);
        this.f6683c = typedArrayObtainStyledAttributes.getInteger(0, 0);
        this.f6686f = typedArrayObtainStyledAttributes.getResourceId(1, -1);
        this.f6684d = typedArrayObtainStyledAttributes.getInteger(2, 0);
        this.f6685e = typedArrayObtainStyledAttributes.getInteger(6, -1);
        this.f6687g = typedArrayObtainStyledAttributes.getInt(5, 0);
        this.f6688h = typedArrayObtainStyledAttributes.getInt(4, 0);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(3);
        this.f6682b = zHasValue;
        if (zHasValue) {
            String string = typedArrayObtainStyledAttributes.getString(3);
            String str = CoordinatorLayout.f6660y;
            if (TextUtils.isEmpty(string)) {
                behavior = null;
            } else {
                if (string.startsWith(".")) {
                    string = context.getPackageName() + string;
                } else if (string.indexOf(46) < 0) {
                    String str2 = CoordinatorLayout.f6660y;
                    if (!TextUtils.isEmpty(str2)) {
                        string = str2 + '.' + string;
                    }
                }
                try {
                    ThreadLocal threadLocal = CoordinatorLayout.A;
                    Map map = (Map) threadLocal.get();
                    if (map == null) {
                        map = new HashMap();
                        threadLocal.set(map);
                    }
                    Constructor<?> constructor = (Constructor) map.get(string);
                    if (constructor == null) {
                        constructor = context.getClassLoader().loadClass(string).getConstructor(CoordinatorLayout.f6661z);
                        constructor.setAccessible(true);
                        map.put(string, constructor);
                    }
                    behavior = (CoordinatorLayout.Behavior) constructor.newInstance(context, attributeSet);
                } catch (Exception e16) {
                    throw new RuntimeException("Could not inflate Behavior subclass " + string, e16);
                }
            }
            this.f6681a = behavior;
        }
        typedArrayObtainStyledAttributes.recycle();
        CoordinatorLayout.Behavior behavior2 = this.f6681a;
        if (behavior2 != null) {
            behavior2.c(this);
        }
    }

    public c(c cVar) {
        super((ViewGroup.MarginLayoutParams) cVar);
        this.f6682b = false;
        this.f6683c = 0;
        this.f6684d = 0;
        this.f6685e = -1;
        this.f6686f = -1;
        this.f6687g = 0;
        this.f6688h = 0;
        this.f6697q = new Rect();
    }

    public c(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.f6682b = false;
        this.f6683c = 0;
        this.f6684d = 0;
        this.f6685e = -1;
        this.f6686f = -1;
        this.f6687g = 0;
        this.f6688h = 0;
        this.f6697q = new Rect();
    }

    public c(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.f6682b = false;
        this.f6683c = 0;
        this.f6684d = 0;
        this.f6685e = -1;
        this.f6686f = -1;
        this.f6687g = 0;
        this.f6688h = 0;
        this.f6697q = new Rect();
    }
}
