package com.google.android.gms.internal.measurement;

/* loaded from: classes15.dex */
public class zzabp extends Enum<zzabp> {
    public static final zzabp zzbvj;
    public static final zzabp zzbvk;
    public static final zzabp zzbvl;
    public static final zzabp zzbvm;
    public static final zzabp zzbvn;
    public static final zzabp zzbvo;
    public static final zzabp zzbvp;
    public static final zzabp zzbvq;
    public static final zzabp zzbvr;
    public static final zzabp zzbvs;
    public static final zzabp zzbvt;
    public static final zzabp zzbvu;
    public static final zzabp zzbvv;
    public static final zzabp zzbvw;
    public static final zzabp zzbvx;
    public static final zzabp zzbvy;
    public static final zzabp zzbvz;
    public static final zzabp zzbwa;
    private static final /* synthetic */ zzabp[] zzbwd;
    private final zzabu zzbwb;
    private final int zzbwc;

    static {
        zzabp zzabpVar = new zzabp("DOUBLE", 0, zzabu.DOUBLE, 1);
        zzbvj = zzabpVar;
        zzabp zzabpVar2 = new zzabp("FLOAT", 1, zzabu.FLOAT, 5);
        zzbvk = zzabpVar2;
        zzabu zzabuVar = zzabu.LONG;
        final int i16 = 2;
        zzabp zzabpVar3 = new zzabp("INT64", 2, zzabuVar, 0);
        zzbvl = zzabpVar3;
        final int i17 = 3;
        zzabp zzabpVar4 = new zzabp("UINT64", 3, zzabuVar, 0);
        zzbvm = zzabpVar4;
        zzabu zzabuVar2 = zzabu.INT;
        zzabp zzabpVar5 = new zzabp("INT32", 4, zzabuVar2, 0);
        zzbvn = zzabpVar5;
        zzabp zzabpVar6 = new zzabp("FIXED64", 5, zzabuVar, 1);
        zzbvo = zzabpVar6;
        zzabp zzabpVar7 = new zzabp("FIXED32", 6, zzabuVar2, 5);
        zzbvp = zzabpVar7;
        zzabp zzabpVar8 = new zzabp("BOOL", 7, zzabu.BOOLEAN, 0);
        zzbvq = zzabpVar8;
        final zzabu zzabuVar3 = zzabu.STRING;
        final String str = "STRING";
        final int i18 = 8;
        zzabp zzabpVar9 = new zzabp(str, i18, zzabuVar3, i16) { // from class: com.google.android.gms.internal.measurement.zzabq
        };
        zzbvr = zzabpVar9;
        final zzabu zzabuVar4 = zzabu.MESSAGE;
        final String str2 = "GROUP";
        final int i19 = 9;
        zzabp zzabpVar10 = new zzabp(str2, i19, zzabuVar4, i17) { // from class: com.google.android.gms.internal.measurement.zzabr
        };
        zzbvs = zzabpVar10;
        final String str3 = "MESSAGE";
        final int i26 = 10;
        final int i27 = 2;
        zzabp zzabpVar11 = new zzabp(str3, i26, zzabuVar4, i27) { // from class: com.google.android.gms.internal.measurement.zzabs
        };
        zzbvt = zzabpVar11;
        final zzabu zzabuVar5 = zzabu.BYTE_STRING;
        final String str4 = "BYTES";
        final int i28 = 11;
        zzabp zzabpVar12 = new zzabp(str4, i28, zzabuVar5, i27) { // from class: com.google.android.gms.internal.measurement.zzabt
        };
        zzbvu = zzabpVar12;
        zzabp zzabpVar13 = new zzabp("UINT32", 12, zzabuVar2, 0);
        zzbvv = zzabpVar13;
        zzabp zzabpVar14 = new zzabp("ENUM", 13, zzabu.ENUM, 0);
        zzbvw = zzabpVar14;
        zzabp zzabpVar15 = new zzabp("SFIXED32", 14, zzabuVar2, 5);
        zzbvx = zzabpVar15;
        zzabp zzabpVar16 = new zzabp("SFIXED64", 15, zzabuVar, 1);
        zzbvy = zzabpVar16;
        zzabp zzabpVar17 = new zzabp("SINT32", 16, zzabuVar2, 0);
        zzbvz = zzabpVar17;
        zzabp zzabpVar18 = new zzabp("SINT64", 17, zzabuVar, 0);
        zzbwa = zzabpVar18;
        zzbwd = new zzabp[]{zzabpVar, zzabpVar2, zzabpVar3, zzabpVar4, zzabpVar5, zzabpVar6, zzabpVar7, zzabpVar8, zzabpVar9, zzabpVar10, zzabpVar11, zzabpVar12, zzabpVar13, zzabpVar14, zzabpVar15, zzabpVar16, zzabpVar17, zzabpVar18};
    }

    private zzabp(String str, int i16, zzabu zzabuVar, int i17) {
        super(str, i16);
        this.zzbwb = zzabuVar;
        this.zzbwc = i17;
    }

    public static zzabp[] values() {
        return (zzabp[]) zzbwd.clone();
    }

    public final zzabu zzuv() {
        return this.zzbwb;
    }

    public /* synthetic */ zzabp(String str, int i16, zzabu zzabuVar, int i17, zzabo zzaboVar) {
        this(str, i16, zzabuVar, i17);
    }
}
