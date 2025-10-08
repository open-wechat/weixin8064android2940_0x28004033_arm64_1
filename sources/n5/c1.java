package n5;

import android.content.Context;
import android.util.AttributeSet;
import android.view.InflateException;
import java.lang.reflect.Constructor;

/* loaded from: classes12.dex */
public class c1 {

    /* renamed from: b, reason: collision with root package name */
    public static final Class[] f308751b = {Context.class, AttributeSet.class};

    /* renamed from: c, reason: collision with root package name */
    public static final t0.b f308752c = new t0.b();

    /* renamed from: a, reason: collision with root package name */
    public final Context f308753a;

    public c1(Context context) {
        this.f308753a = context;
    }

    public final Object a(AttributeSet attributeSet, Class cls, String str) {
        Object objNewInstance;
        Class<? extends U> clsAsSubclass;
        String attributeValue = attributeSet.getAttributeValue(null, "class");
        if (attributeValue == null) {
            throw new InflateException(str + " tag must have a 'class' attribute");
        }
        try {
            t0.b bVar = f308752c;
            synchronized (bVar) {
                Constructor constructor = (Constructor) bVar.getOrDefault(attributeValue, null);
                if (constructor == null && (clsAsSubclass = this.f308753a.getClassLoader().loadClass(attributeValue).asSubclass(cls)) != 0) {
                    constructor = clsAsSubclass.getConstructor(f308751b);
                    constructor.setAccessible(true);
                    bVar.put(attributeValue, constructor);
                }
                objNewInstance = constructor.newInstance(this.f308753a, attributeSet);
            }
            return objNewInstance;
        } catch (Exception e16) {
            throw new InflateException("Could not instantiate " + cls + " class " + attributeValue, e16);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:115:0x0215, code lost:
    
        return r7;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final androidx.transition.Transition b(org.xmlpull.v1.XmlPullParser r17, android.util.AttributeSet r18, androidx.transition.Transition r19) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 534
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: n5.c1.b(org.xmlpull.v1.XmlPullParser, android.util.AttributeSet, androidx.transition.Transition):androidx.transition.Transition");
    }
}
