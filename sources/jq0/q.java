package jq0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class q {

    /* renamed from: d, reason: collision with root package name */
    public static final q f282082d;

    /* renamed from: e, reason: collision with root package name */
    public static final q f282083e;

    /* renamed from: f, reason: collision with root package name */
    public static final q f282084f;

    /* renamed from: g, reason: collision with root package name */
    public static final q f282085g;

    /* renamed from: h, reason: collision with root package name */
    public static final q f282086h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ q[] f282087i;

    static {
        q qVar = new q("HANDLE_BOX", 0);
        f282082d = qVar;
        q qVar2 = new q("SAFE_PLACE", 1);
        f282083e = qVar2;
        q qVar3 = new q("CROP_MATERIAL", 2);
        f282084f = qVar3;
        q qVar4 = new q("EDIT_CANVAS", 3);
        f282085g = qVar4;
        q qVar5 = new q("COVER", 4);
        f282086h = qVar5;
        q[] qVarArr = {qVar, qVar2, qVar3, qVar4, qVar5};
        f282087i = qVarArr;
        wh5.b.a(qVarArr);
    }

    public q(String str, int i16) {
    }

    public static q valueOf(String str) {
        return (q) Enum.valueOf(q.class, str);
    }

    public static q[] values() {
        return (q[]) f282087i.clone();
    }
}
