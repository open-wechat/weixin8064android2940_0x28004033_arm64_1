package c35;

import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f19421d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f19422e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(z zVar, AppCompatActivity appCompatActivity) {
        super(0);
        this.f19421d = zVar;
        this.f19422e = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        z zVar = this.f19421d;
        String stringExtra = zVar.getIntent().getStringExtra("chatroomName");
        if (stringExtra == null) {
            stringExtra = "";
        }
        String str = (String) ((oh5.n) zVar.f19461h).getValue();
        kotlin.jvm.internal.o.f(str, "access$getAtSomeoneRecentDisplay(...)");
        return new q25.f(this.f19422e, stringExtra, str);
    }
}
