package ax4;

import androidx.appcompat.app.AppCompatActivity;
import kotlin.jvm.internal.q;
import q25.v;

/* loaded from: classes.dex */
public final class g extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f10283d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f10284e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(k kVar, AppCompatActivity appCompatActivity) {
        super(0);
        this.f10283d = kVar;
        this.f10284e = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        String stringExtra = this.f10283d.getIntent().getStringExtra("chatroomName");
        if (stringExtra == null) {
            stringExtra = "";
        }
        return new v(this.f10284e, stringExtra, true);
    }
}
