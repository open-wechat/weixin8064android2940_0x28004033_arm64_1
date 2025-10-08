package e35;

import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes.dex */
public final class s extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ z f218344d;

    /* renamed from: e */
    public final /* synthetic */ AppCompatActivity f218345e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(z zVar, AppCompatActivity appCompatActivity) {
        super(0);
        this.f218344d = zVar;
        this.f218345e = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        String stringExtra = this.f218344d.getIntent().getStringExtra("chatroomName");
        if (stringExtra == null) {
            stringExtra = "";
        }
        return new q25.v(this.f218345e, stringExtra, false, 4, null);
    }
}
