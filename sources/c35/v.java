package c35;

import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes.dex */
public final class v extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f19448d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f19449e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(z zVar, AppCompatActivity appCompatActivity) {
        super(0);
        this.f19448d = zVar;
        this.f19449e = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        z zVar = this.f19448d;
        String stringExtra = zVar.getIntent().getStringExtra("chatroomName");
        if (stringExtra == null) {
            stringExtra = "";
        }
        String str = zVar.f19457d;
        String str2 = (String) ((oh5.n) zVar.f19460g).getValue();
        kotlin.jvm.internal.o.f(str2, "access$getQuoteShowHeadDisplay(...)");
        return new q25.r(this.f19449e, stringExtra, str, str2);
    }
}
