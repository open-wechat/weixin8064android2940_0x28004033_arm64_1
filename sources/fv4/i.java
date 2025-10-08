package fv4;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.Log;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes11.dex */
public class i extends Drawable.ConstantState {

    /* renamed from: a, reason: collision with root package name */
    public final int f233875a;

    /* renamed from: b, reason: collision with root package name */
    public final long f233876b;

    /* renamed from: c, reason: collision with root package name */
    public final Resources f233877c;

    /* renamed from: d, reason: collision with root package name */
    public final int f233878d;

    public i(int i16, Resources resources, long j16, int i17) {
        this.f233875a = 0;
        this.f233876b = 0L;
        this.f233878d = 0;
        if (i16 == 0) {
            gv4.d.a("MicroMsg.SVGResourceLoader", "SVGConstantState Why this id is %d. TypedValue %s", Integer.valueOf(i16));
            gv4.d.b("MicroMsg.SVGResourceLoader", Log.getStackTraceString(new Throwable()), new Object[0]);
        }
        this.f233875a = i16;
        this.f233877c = resources;
        this.f233876b = j16;
        this.f233878d = i17;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public int getChangingConfigurations() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable(Resources resources) {
        Map map;
        try {
            HashMap map2 = (HashMap) k.f233892m;
            Iterator it = map2.keySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    map = null;
                    break;
                }
                WeakReference weakReference = (WeakReference) it.next();
                Resources resources2 = (Resources) weakReference.get();
                if (resources2 != null && resources2 == resources) {
                    map = (Map) map2.get(weakReference);
                    break;
                }
            }
            if (map != null) {
                int iIntValue = ((Integer) map.get(Long.valueOf(this.f233876b))).intValue();
                Drawable drawableF = k.f(resources, iIntValue);
                gv4.d.b("MicroMsg.SVGResourceLoader", "loadDrawableSkipCache id:" + Integer.toHexString(iIntValue) + ",drawable:" + drawableF, new Object[0]);
                return drawableF;
            }
        } catch (Exception e16) {
            gv4.d.b("MicroMsg.SVGResourceLoader", "newDrawable loadDrawableSkipCache error:" + e16.getMessage(), new Object[0]);
        }
        return newDrawable();
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable() {
        int i16 = this.f233875a;
        Integer numValueOf = Integer.valueOf(i16);
        Long lValueOf = Long.valueOf(this.f233876b);
        Integer numValueOf2 = Integer.valueOf(this.f233878d);
        Resources resources = this.f233877c;
        gv4.d.b("MicroMsg.SVGResourceLoader", "newDrawable mResources %s %s %s %s", resources, numValueOf, lValueOf, numValueOf2);
        return a.e(resources, i16, 0.0f);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable(Resources resources, Resources.Theme theme) {
        return newDrawable(resources);
    }
}
