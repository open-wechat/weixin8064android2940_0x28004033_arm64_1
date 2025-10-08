package j84;

import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;
import urgen.ur_0025.UR_9CE7;

/* loaded from: classes9.dex */
public final class a extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f278539d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f278540e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ byte[] f278541f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(i iVar, int i16, byte[] bArr) {
        super(0);
        this.f278539d = iVar;
        this.f278540e = i16;
        this.f278541f = bArr;
    }

    @Override // di5.a
    public Object invoke() {
        b94.g gVar = this.f278539d.f278556h;
        if (gVar != null) {
            byte[] context = this.f278541f;
            o.g(context, "context");
            UR_9CE7.UR_7756(((b94.h) gVar).getCppPointer(), this.f278540e, context);
        }
        return f0.f319900a;
    }
}
