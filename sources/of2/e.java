package of2;

import kotlin.jvm.internal.q;

/* loaded from: classes3.dex */
public final class e extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Exception f319303d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(Exception exc) {
        super(0);
        this.f319303d = exc;
    }

    @Override // di5.a
    public Object invoke() {
        String message = this.f319303d.getMessage();
        return message == null ? "" : message;
    }
}
