package a6;

import android.content.Context;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;
import t5.a0;

/* loaded from: classes11.dex */
public abstract class f {

    /* renamed from: f */
    public static final String f1340f = a0.e("ConstraintTracker");

    /* renamed from: a */
    public final f6.a f1341a;

    /* renamed from: b */
    public final Context f1342b;

    /* renamed from: c */
    public final Object f1343c = new Object();

    /* renamed from: d */
    public final Set f1344d = new LinkedHashSet();

    /* renamed from: e */
    public Object f1345e;

    public f(Context context, f6.a aVar) {
        this.f1342b = context.getApplicationContext();
        this.f1341a = aVar;
    }

    public abstract Object a();

    public void b(Object obj) {
        synchronized (this.f1343c) {
            Object obj2 = this.f1345e;
            if (obj2 != obj && (obj2 == null || !obj2.equals(obj))) {
                this.f1345e = obj;
                ArrayList arrayList = new ArrayList(this.f1344d);
                ((f6.b) ((f6.c) this.f1341a).f226060c).execute(new e(this, arrayList));
            }
        }
    }

    public abstract void c();

    public abstract void d();
}
