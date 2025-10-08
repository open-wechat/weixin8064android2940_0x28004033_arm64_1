package e35;

import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes.dex */
public final class l extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ p f218336d;

    /* renamed from: e */
    public final /* synthetic */ AppCompatActivity f218337e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(p pVar, AppCompatActivity appCompatActivity) {
        super(0);
        this.f218336d = pVar;
        this.f218337e = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        String stringExtra = this.f218336d.getIntent().getStringExtra("chatroomName");
        if (stringExtra == null) {
            stringExtra = "";
        }
        return new q25.v(this.f218337e, stringExtra, false, 4, null);
    }
}
