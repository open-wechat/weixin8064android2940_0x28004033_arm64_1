package qb2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class qc {

    /* renamed from: d, reason: collision with root package name */
    public static final qc f334830d;

    /* renamed from: e, reason: collision with root package name */
    public static final qc f334831e;

    /* renamed from: f, reason: collision with root package name */
    public static final qc f334832f;

    /* renamed from: g, reason: collision with root package name */
    public static final qc f334833g;

    /* renamed from: h, reason: collision with root package name */
    public static final qc f334834h;

    /* renamed from: i, reason: collision with root package name */
    public static final qc f334835i;

    /* renamed from: m, reason: collision with root package name */
    public static final qc f334836m;

    /* renamed from: n, reason: collision with root package name */
    public static final qc f334837n;

    /* renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ qc[] f334838o;

    static {
        qc qcVar = new qc("Default", 0);
        f334830d = qcVar;
        qc qcVar2 = new qc("Like", 1);
        f334831e = qcVar2;
        qc qcVar3 = new qc("Comment", 2);
        f334832f = qcVar3;
        qc qcVar4 = new qc("SendGift", 3);
        f334833g = qcVar4;
        qc qcVar5 = new qc("WatchTimeOver", 4);
        f334834h = qcVar5;
        qc qcVar6 = new qc("Lottery", 5);
        f334835i = qcVar6;
        qc qcVar7 = new qc("GameTeam", 6);
        f334836m = qcVar7;
        qc qcVar8 = new qc("POI", 7);
        f334837n = qcVar8;
        qc[] qcVarArr = {qcVar, qcVar2, qcVar3, qcVar4, qcVar5, qcVar6, qcVar7, qcVar8};
        f334838o = qcVarArr;
        wh5.b.a(qcVarArr);
    }

    public qc(String str, int i16) {
    }

    public static qc valueOf(String str) {
        return (qc) Enum.valueOf(qc.class, str);
    }

    public static qc[] values() {
        return (qc[]) f334838o.clone();
    }
}
