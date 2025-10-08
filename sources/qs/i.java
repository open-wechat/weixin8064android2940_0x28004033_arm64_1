package qs;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class i {

    /* renamed from: d, reason: collision with root package name */
    public static final i f339428d;

    /* renamed from: e, reason: collision with root package name */
    public static final i f339429e;

    /* renamed from: f, reason: collision with root package name */
    public static final i f339430f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ i[] f339431g;

    static {
        i iVar = new i("Success", 0);
        f339428d = iVar;
        i iVar2 = new i("Fail", 1);
        i iVar3 = new i("EmptyMsgList", 2);
        f339429e = iVar3;
        i iVar4 = new i("BuildRecordXmlFail", 3);
        f339430f = iVar4;
        i[] iVarArr = {iVar, iVar2, iVar3, iVar4};
        f339431g = iVarArr;
        wh5.b.a(iVarArr);
    }

    public i(String str, int i16) {
    }

    public static i valueOf(String str) {
        return (i) Enum.valueOf(i.class, str);
    }

    public static i[] values() {
        return (i[]) f339431g.clone();
    }
}
