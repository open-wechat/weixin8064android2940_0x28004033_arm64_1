package kj2;

import com.tencent.mm.plugin.finder.feed.model.internal.r0;
import di5.l;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import sf2.j5;

/* loaded from: classes2.dex */
public final class b implements j5 {

    /* renamed from: d, reason: collision with root package name */
    public final int f290569d;

    /* renamed from: e, reason: collision with root package name */
    public final String f290570e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f290571f;

    /* renamed from: g, reason: collision with root package name */
    public final int f290572g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f290573h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f290574i;

    /* renamed from: m, reason: collision with root package name */
    public final di5.a f290575m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f290576n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f290577o;

    /* renamed from: p, reason: collision with root package name */
    public String f290578p;

    /* renamed from: q, reason: collision with root package name */
    public String f290579q;

    /* renamed from: r, reason: collision with root package name */
    public l f290580r;

    public b(int i16, String wording, boolean z16, int i17, boolean z17, boolean z18, di5.a aVar, boolean z19, boolean z26, String str, String str2, l lVar, int i18, i iVar) {
        boolean z27 = (i18 & 16) != 0 ? true : z17;
        boolean z28 = (i18 & 32) != 0 ? false : z18;
        di5.a aVar2 = (i18 & 64) != 0 ? null : aVar;
        boolean z29 = (i18 & 128) != 0 ? false : z19;
        boolean z36 = (i18 & 256) == 0 ? z26 : false;
        String str3 = (i18 & 512) != 0 ? "" : str;
        String str4 = (i18 & 1024) == 0 ? str2 : "";
        l lVar2 = (i18 & 2048) == 0 ? lVar : null;
        o.g(wording, "wording");
        this.f290569d = i16;
        this.f290570e = wording;
        this.f290571f = z16;
        this.f290572g = i17;
        this.f290573h = z27;
        this.f290574i = z28;
        this.f290575m = aVar2;
        this.f290576n = z29;
        this.f290577o = z36;
        this.f290578p = str3;
        this.f290579q = str4;
        this.f290580r = lVar2;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(r0 obj) {
        o.g(obj, "obj");
        return 1;
    }

    @Override // c75.c
    public long getItemId() {
        return hashCode();
    }

    @Override // c75.c
    public int h() {
        return b.class.hashCode();
    }
}
