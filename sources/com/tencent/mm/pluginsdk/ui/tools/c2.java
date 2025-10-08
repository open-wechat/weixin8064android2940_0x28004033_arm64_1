package com.tencent.mm.pluginsdk.ui.tools;

/* loaded from: classes10.dex */
public class c2 extends e2 {

    /* renamed from: d, reason: collision with root package name */
    public long f181098d;

    /* renamed from: e, reason: collision with root package name */
    public String f181099e;

    /* renamed from: f, reason: collision with root package name */
    public long f181100f;

    /* renamed from: g, reason: collision with root package name */
    public CharSequence f181101g;

    /* renamed from: h, reason: collision with root package name */
    public CharSequence f181102h;

    /* renamed from: i, reason: collision with root package name */
    public String f181103i;

    /* renamed from: j, reason: collision with root package name */
    public long f181104j;

    /* renamed from: k, reason: collision with root package name */
    public int f181105k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f181106l;

    /* renamed from: m, reason: collision with root package name */
    public String f181107m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f181108n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f181109o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c2(long j16, String str, long j17, CharSequence charSequence, CharSequence charSequence2, String str2, long j18, int i16, boolean z16, String str3, boolean z17, boolean z18, int i17, kotlin.jvm.internal.i iVar) {
        super(0, 0, null, 7, null);
        long j19 = (i17 & 1) != 0 ? 0L : j16;
        String str4 = (i17 & 2) != 0 ? "" : str;
        long j26 = (i17 & 4) != 0 ? 0L : j17;
        CharSequence charSequence3 = (i17 & 8) != 0 ? null : charSequence;
        CharSequence fileName = (i17 & 16) != 0 ? "" : charSequence2;
        String str5 = (i17 & 32) == 0 ? str2 : null;
        long j27 = (i17 & 64) == 0 ? j18 : 0L;
        int i18 = (i17 & 128) != 0 ? 0 : i16;
        boolean z19 = (i17 & 256) != 0 ? false : z16;
        String fileExt = (i17 & 512) == 0 ? str3 : "";
        boolean z26 = (i17 & 1024) != 0 ? false : z17;
        boolean z27 = (i17 & 2048) != 0 ? false : z18;
        kotlin.jvm.internal.o.g(fileName, "fileName");
        kotlin.jvm.internal.o.g(fileExt, "fileExt");
        this.f181098d = j19;
        this.f181099e = str4;
        this.f181100f = j26;
        this.f181101g = charSequence3;
        this.f181102h = fileName;
        this.f181103i = str5;
        this.f181104j = j27;
        this.f181105k = i18;
        this.f181106l = z19;
        this.f181107m = fileExt;
        this.f181108n = z26;
        this.f181109o = z27;
    }

    public c2 a() {
        c2 c2Var = new c2(0L, null, 0L, null, null, null, 0L, 0, false, null, false, false, 4095, null);
        b(c2Var);
        return c2Var;
    }

    public final void b(c2 des) {
        kotlin.jvm.internal.o.g(des, "des");
        des.f181141a = this.f181141a;
        des.f181143c = this.f181143c;
        des.f181142b = this.f181142b;
        des.f181098d = this.f181098d;
        des.f181099e = this.f181099e;
        des.f181100f = this.f181100f;
        des.f181101g = this.f181101g;
        des.f181102h = this.f181102h;
        des.f181103i = this.f181103i;
        des.f181104j = this.f181104j;
        des.f181105k = this.f181105k;
        des.f181106l = this.f181106l;
        des.f181108n = this.f181108n;
        des.f181109o = this.f181109o;
    }
}
