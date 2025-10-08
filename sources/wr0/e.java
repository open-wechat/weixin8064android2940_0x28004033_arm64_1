package wr0;

import com.google.android.gms.iid.InstanceID;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class e {

    /* renamed from: d, reason: collision with root package name */
    public static final e f416723d;

    /* renamed from: e, reason: collision with root package name */
    public static final e f416724e;

    /* renamed from: f, reason: collision with root package name */
    public static final e f416725f;

    /* renamed from: g, reason: collision with root package name */
    public static final e f416726g;

    /* renamed from: h, reason: collision with root package name */
    public static final e f416727h;

    /* renamed from: i, reason: collision with root package name */
    public static final e f416728i;

    /* renamed from: m, reason: collision with root package name */
    public static final e f416729m;

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ e[] f416730n;

    static {
        e eVar = new e("IDLE", 0);
        f416723d = eVar;
        e eVar2 = new e("SENDING_REQUEST", 1);
        f416724e = eVar2;
        e eVar3 = new e("WAITING_BYP_EVENT", 2);
        f416725f = eVar3;
        e eVar4 = new e("POLLING", 3);
        f416726g = eVar4;
        e eVar5 = new e("CANCELED", 4);
        f416727h = eVar5;
        e eVar6 = new e(InstanceID.ERROR_TIMEOUT, 5);
        e eVar7 = new e("ERROR", 6);
        f416728i = eVar7;
        e eVar8 = new e("SUCCESS", 7);
        f416729m = eVar8;
        e[] eVarArr = {eVar, eVar2, eVar3, eVar4, eVar5, eVar6, eVar7, eVar8};
        f416730n = eVarArr;
        wh5.b.a(eVarArr);
    }

    public e(String str, int i16) {
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) f416730n.clone();
    }
}
