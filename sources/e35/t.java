package e35;

import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes.dex */
public final class t extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ z f218346d;

    /* renamed from: e */
    public final /* synthetic */ AppCompatActivity f218347e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(z zVar, AppCompatActivity appCompatActivity) {
        super(0);
        this.f218346d = zVar;
        this.f218347e = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        z zVar = this.f218346d;
        String stringExtra = zVar.getIntent().getStringExtra("chatroomName");
        if (stringExtra == null) {
            stringExtra = "";
        }
        String str = (String) ((oh5.n) zVar.f218357f).getValue();
        kotlin.jvm.internal.o.f(str, "access$getOwnerHeadDisplay(...)");
        return new q25.l(this.f218347e, stringExtra, str);
    }
}
