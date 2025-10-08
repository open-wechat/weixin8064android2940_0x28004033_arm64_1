package nz4;

import com.tencent.mm.ui.chatting.uic.file.FileQBUIC;

/* loaded from: classes6.dex */
public final class s1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FileQBUIC f315749d;

    /* renamed from: e */
    public final /* synthetic */ boolean f315750e;

    /* renamed from: f */
    public final /* synthetic */ String f315751f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s1(FileQBUIC fileQBUIC, boolean z16, String str) {
        super(0);
        this.f315749d = fileQBUIC;
        this.f315750e = z16;
        this.f315751f = str;
    }

    @Override // di5.a
    public Object invoke() {
        FileQBUIC fileQBUIC = this.f315749d;
        return new lw.g0(false, fileQBUIC.J3().g().getText().toString(), fileQBUIC.J3().f().getText().toString(), this.f315750e ? this.f315751f : "", fileQBUIC.J3().g().getVisibility() == 0, fileQBUIC.J3().f().getVisibility() == 0);
    }
}
