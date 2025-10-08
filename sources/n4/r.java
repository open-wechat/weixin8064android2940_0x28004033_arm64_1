package n4;

import java.util.ArrayList;

/* loaded from: classes15.dex */
public abstract class r implements b {

    /* renamed from: l */
    public static final q f308615l = new h("translationX");

    /* renamed from: m */
    public static final q f308616m = new i("scaleX");

    /* renamed from: n */
    public static final q f308617n = new j("scaleY");

    /* renamed from: o */
    public static final q f308618o = new k("rotation");

    /* renamed from: p */
    public static final q f308619p = new l("rotationX");

    /* renamed from: q */
    public static final q f308620q = new m("rotationY");

    /* renamed from: r */
    public static final q f308621r = new g("alpha");

    /* renamed from: d */
    public final Object f308625d;

    /* renamed from: e */
    public final s f308626e;

    /* renamed from: i */
    public float f308630i;

    /* renamed from: a */
    public float f308622a = 0.0f;

    /* renamed from: b */
    public float f308623b = Float.MAX_VALUE;

    /* renamed from: c */
    public boolean f308624c = false;

    /* renamed from: f */
    public boolean f308627f = false;

    /* renamed from: g */
    public final float f308628g = -3.4028235E38f;

    /* renamed from: h */
    public long f308629h = 0;

    /* renamed from: j */
    public final ArrayList f308631j = new ArrayList();

    /* renamed from: k */
    public final ArrayList f308632k = new ArrayList();

    public r(Object obj, s sVar) {
        this.f308625d = obj;
        this.f308626e = sVar;
        if (sVar == f308618o || sVar == f308619p || sVar == f308620q) {
            this.f308630i = 0.1f;
            return;
        }
        if (sVar == f308621r) {
            this.f308630i = 0.00390625f;
        } else if (sVar == f308616m || sVar == f308617n) {
            this.f308630i = 0.00390625f;
        } else {
            this.f308630i = 1.0f;
        }
    }

    public final void a(boolean z16) {
        ArrayList arrayList;
        int i16 = 0;
        this.f308627f = false;
        ThreadLocal threadLocal = f.f308607f;
        if (threadLocal.get() == null) {
            threadLocal.set(new f());
        }
        f fVar = (f) threadLocal.get();
        fVar.f308608a.remove(this);
        ArrayList arrayList2 = fVar.f308609b;
        int iIndexOf = arrayList2.indexOf(this);
        if (iIndexOf >= 0) {
            arrayList2.set(iIndexOf, null);
            fVar.f308612e = true;
        }
        this.f308629h = 0L;
        this.f308624c = false;
        while (true) {
            arrayList = this.f308631j;
            if (i16 >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i16) != null) {
                ia2.j jVar = (ia2.j) ((o) arrayList.get(i16));
                kotlinx.coroutines.l.d(jVar.f268913a, null, null, new ia2.i(jVar.f268914b, null), 3, null);
            }
            i16++;
        }
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                return;
            }
            if (arrayList.get(size) == null) {
                arrayList.remove(size);
            }
        }
    }

    public void b(float f16) {
        ArrayList arrayList;
        this.f308626e.b(this.f308625d, f16);
        int i16 = 0;
        while (true) {
            arrayList = this.f308632k;
            if (i16 >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i16) != null) {
                ((p) arrayList.get(i16)).a(this, this.f308623b, this.f308622a);
            }
            i16++;
        }
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                return;
            }
            if (arrayList.get(size) == null) {
                arrayList.remove(size);
            }
        }
    }
}
