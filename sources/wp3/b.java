package wp3;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import ph5.b1;
import ph5.d0;
import ph5.e;
import ph5.h;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class b {

    /* renamed from: e, reason: collision with root package name */
    public static final a f394243e;

    /* renamed from: f, reason: collision with root package name */
    public static final Map f394244f;

    /* renamed from: g, reason: collision with root package name */
    public static final b f394245g;

    /* renamed from: h, reason: collision with root package name */
    public static final b f394246h;

    /* renamed from: i, reason: collision with root package name */
    public static final b f394247i;

    /* renamed from: m, reason: collision with root package name */
    public static final b f394248m;

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ b[] f394249n;

    /* renamed from: d, reason: collision with root package name */
    public final int f394250d;

    static {
        b bVar = new b("HAS_NOT_SET", 0, 0);
        f394245g = bVar;
        b bVar2 = new b("FRIEND_CHATROOM_AND_CONTENT", 1, 1);
        f394246h = bVar2;
        b bVar3 = new b("FRIEND_AND_CHATROOM", 2, 2);
        f394247i = bVar3;
        b bVar4 = new b("CONTENT_DEFAULT_WORDING", 3, 3);
        f394248m = bVar4;
        b[] bVarArr = {bVar, bVar2, bVar3, bVar4};
        f394249n = bVarArr;
        List listA = wh5.b.a(bVarArr);
        f394243e = new a(null);
        int iC = b1.c(d0.q(listA, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(iC < 16 ? 16 : iC);
        e eVar = new e((h) listA);
        while (eVar.hasNext()) {
            Object next = eVar.next();
            linkedHashMap.put(Integer.valueOf(((b) next).f394250d), next);
        }
        f394244f = linkedHashMap;
    }

    public b(String str, int i16, int i17) {
        this.f394250d = i17;
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f394249n.clone();
    }
}
