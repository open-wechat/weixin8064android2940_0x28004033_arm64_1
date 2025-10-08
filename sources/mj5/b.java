package mj5;

import java.util.LinkedHashMap;
import java.util.Map;
import ph5.b1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class b {

    /* renamed from: e, reason: collision with root package name */
    public static final a f305631e;

    /* renamed from: f, reason: collision with root package name */
    public static final Map f305632f;

    /* renamed from: g, reason: collision with root package name */
    public static final b f305633g;

    /* renamed from: h, reason: collision with root package name */
    public static final b f305634h;

    /* renamed from: i, reason: collision with root package name */
    public static final b f305635i;

    /* renamed from: m, reason: collision with root package name */
    public static final b f305636m;

    /* renamed from: n, reason: collision with root package name */
    public static final b f305637n;

    /* renamed from: o, reason: collision with root package name */
    public static final b f305638o;

    /* renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ b[] f305639p;

    /* renamed from: d, reason: collision with root package name */
    public final int f305640d;

    static {
        b bVar = new b("UNKNOWN", 0, 0);
        f305633g = bVar;
        b bVar2 = new b("CLASS", 1, 1);
        f305634h = bVar2;
        b bVar3 = new b("FILE_FACADE", 2, 2);
        f305635i = bVar3;
        b bVar4 = new b("SYNTHETIC_CLASS", 3, 3);
        f305636m = bVar4;
        b bVar5 = new b("MULTIFILE_CLASS", 4, 4);
        f305637n = bVar5;
        b bVar6 = new b("MULTIFILE_CLASS_PART", 5, 5);
        f305638o = bVar6;
        b[] bVarArr = {bVar, bVar2, bVar3, bVar4, bVar5, bVar6};
        f305639p = bVarArr;
        wh5.b.a(bVarArr);
        f305631e = new a(null);
        b[] bVarArrValues = values();
        int iC = b1.c(bVarArrValues.length);
        LinkedHashMap linkedHashMap = new LinkedHashMap(iC < 16 ? 16 : iC);
        for (b bVar7 : bVarArrValues) {
            linkedHashMap.put(Integer.valueOf(bVar7.f305640d), bVar7);
        }
        f305632f = linkedHashMap;
    }

    public b(String str, int i16, int i17) {
        this.f305640d = i17;
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f305639p.clone();
    }
}
