package fv4;

import android.app.Application;
import android.content.res.Resources;
import android.util.TypedValue;
import java.util.Map;

/* loaded from: classes11.dex */
public class h {

    /* renamed from: a, reason: collision with root package name */
    public final Application f233871a;

    /* renamed from: b, reason: collision with root package name */
    public final Resources f233872b;

    /* renamed from: c, reason: collision with root package name */
    public final TypedValue f233873c = new TypedValue();

    /* renamed from: d, reason: collision with root package name */
    public final Map f233874d;

    public h(Map map, Application application, Resources resources) {
        this.f233874d = map;
        this.f233871a = application;
        this.f233872b = resources;
    }

    public void a(Integer num, ev4.c cVar) throws Resources.NotFoundException {
        if (cVar != null) {
            this.f233874d.put(num, cVar);
        }
        k.b(this.f233871a, this.f233872b, num.intValue(), this.f233873c);
    }
}
