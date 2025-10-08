package com.tencent.mm.plugin.websearch;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class f1 {

    /* renamed from: e, reason: collision with root package name */
    public static final f1 f171521e;

    /* renamed from: f, reason: collision with root package name */
    public static final f1 f171522f;

    /* renamed from: g, reason: collision with root package name */
    public static final f1 f171523g;

    /* renamed from: h, reason: collision with root package name */
    public static final f1 f171524h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ f1[] f171525i;

    /* renamed from: d, reason: collision with root package name */
    public final int f171526d;

    static {
        f1 f1Var = new f1("WSStreamVoiceInputErrCode_Success", 0, 0);
        f1 f1Var2 = new f1("WSStreamVoiceInputErrCode_AudioConflict", 1, 1);
        f171521e = f1Var2;
        f1 f1Var3 = new f1("WSStreamVoiceInputErrCode_SystemDenied", 2, 2);
        f171522f = f1Var3;
        f1 f1Var4 = new f1("WSStreamVoiceInputErrCode_NoNetwork", 3, 3);
        f171523g = f1Var4;
        f1 f1Var5 = new f1("WSStreamVoiceInputErrCode_VoiceInputError", 4, 4);
        f171524h = f1Var5;
        f1[] f1VarArr = {f1Var, f1Var2, f1Var3, f1Var4, f1Var5, new f1("WSStreamVoiceInputErrCode_AlreadyRunning", 5, 5)};
        f171525i = f1VarArr;
        wh5.b.a(f1VarArr);
    }

    public f1(String str, int i16, int i17) {
        this.f171526d = i17;
    }

    public static f1 valueOf(String str) {
        return (f1) Enum.valueOf(f1.class, str);
    }

    public static f1[] values() {
        return (f1[]) f171525i.clone();
    }
}
