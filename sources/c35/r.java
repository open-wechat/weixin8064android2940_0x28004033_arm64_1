package c35;

import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes.dex */
public final class r extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f19428d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f19429e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(z zVar, AppCompatActivity appCompatActivity) {
        super(0);
        this.f19428d = zVar;
        this.f19429e = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        z zVar = this.f19428d;
        String stringExtra = zVar.getIntent().getStringExtra("chatroomName");
        if (stringExtra == null) {
            stringExtra = "";
        }
        return new q25.d(this.f19429e, stringExtra, zVar.f19464n);
    }
}
