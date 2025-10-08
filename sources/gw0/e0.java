package gw0;

import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import wk5.i0;

/* loaded from: classes7.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f256481d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f256482e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f0 f256483f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f256484g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f256485h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(int i16, int i17, f0 f0Var, String str, int i18) {
        super(0);
        this.f256481d = i16;
        this.f256482e = i17;
        this.f256483f = f0Var;
        this.f256484g = str;
        this.f256485h = i18;
    }

    @Override // di5.a
    public Object invoke() {
        b bVar;
        int i16 = this.f256482e;
        f0 f0Var = this.f256483f;
        int i17 = this.f256481d;
        if (i17 == 0 && i16 == 0) {
            b bVar2 = f0Var.f256489c;
            if (bVar2 != null) {
                String[] strArr = {f0Var.f256496j};
                z zVar = f0Var.f256487a;
                bVar2.a(strArr, zVar != null ? zVar.e() : null);
            }
            if (f0Var.c() && (bVar = f0Var.f256489c) != null) {
                bVar.e(f0Var.f256497k);
            }
        } else {
            if (i17 == 3 && i16 == -1) {
                boolean z16 = x8.f182599a;
                m2.j("MicroMsg.VoiceInputController", "getStack([ %s ]), ThreadID: %s", new c4(), Long.valueOf(Thread.currentThread().getId()));
            }
            String str = this.f256484g;
            if (str != null && i0.n(str, "SecurityCheckError", true)) {
                b bVar3 = f0Var.f256489c;
                if (bVar3 != null) {
                    bVar3.f(13, 132, -1, -1L);
                }
            } else if (str == null || !i0.n(str, "ReadFileLengthError", true)) {
                int i18 = this.f256485h;
                if (i18 != 0) {
                    b bVar4 = f0Var.f256489c;
                    if (bVar4 != null) {
                        bVar4.f(11, this.f256481d, this.f256482e, -1L);
                    }
                } else {
                    b bVar5 = f0Var.f256489c;
                    if (bVar5 != null) {
                        bVar5.f(11, this.f256481d, this.f256482e, i18);
                    }
                }
            } else {
                b bVar6 = f0Var.f256489c;
                if (bVar6 != null) {
                    bVar6.f(13, 133, -1, -1L);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
