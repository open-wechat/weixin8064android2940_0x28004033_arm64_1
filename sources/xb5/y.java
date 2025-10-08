package xb5;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class y {

    /* renamed from: d, reason: collision with root package name */
    public static final y f422317d;

    /* renamed from: e, reason: collision with root package name */
    public static final y f422318e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ y[] f422319f;

    static {
        y yVar = new y("TORCH_CERT_ANIM", 0);
        y yVar2 = new y("TORCH_LIGHT_ANIM", 1);
        y yVar3 = new y("TORCH", 2);
        y yVar4 = new y("TORCH_LIGHTED", 3);
        y yVar5 = new y("ROOM_TORCH", 4);
        y yVar6 = new y("DIALOG_BG", 5);
        y yVar7 = new y("ROOM_BG_STAR", 6);
        y yVar8 = new y("ROOM_BG_STAR_LIGHTED", 7);
        y yVar9 = new y("CERT_BG", 8);
        y yVar10 = new y("CERT_STATE_BG", 9);
        y yVar11 = new y("CERT_FONT", 10);
        y yVar12 = new y("CERT_BACK_COVER", 11);
        y yVar13 = new y("CERT_BUTTON", 12);
        y yVar14 = new y("CERT_COVER", 13);
        y yVar15 = new y("CERT_LOGO", 14);
        y yVar16 = new y("CERT_SEAL", 15);
        y yVar17 = new y("CERT_TORCH", 16);
        y yVar18 = new y("CERT_TORCH_LIGHT", 17);
        y yVar19 = new y("CERT_TORCH_LIGHT_BLOCK", 18);
        y yVar20 = new y("CERT_SHADOW", 19);
        y yVar21 = new y("SHARE_BG", 20);
        f422317d = yVar21;
        y yVar22 = new y("SHARE_ICON", 21);
        f422318e = yVar22;
        y[] yVarArr = {yVar, yVar2, yVar3, yVar4, yVar5, yVar6, yVar7, yVar8, yVar9, yVar10, yVar11, yVar12, yVar13, yVar14, yVar15, yVar16, yVar17, yVar18, yVar19, yVar20, yVar21, yVar22};
        f422319f = yVarArr;
        wh5.b.a(yVarArr);
    }

    public y(String str, int i16) {
    }

    public static y valueOf(String str) {
        return (y) Enum.valueOf(y.class, str);
    }

    public static y[] values() {
        return (y[]) f422319f.clone();
    }
}
