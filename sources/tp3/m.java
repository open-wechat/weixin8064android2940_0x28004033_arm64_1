package tp3;

import androidx.appcompat.app.AppCompatActivity;
import wk5.n0;

/* loaded from: classes6.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ p f366479d;

    /* renamed from: e */
    public final /* synthetic */ AppCompatActivity f366480e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(p pVar, AppCompatActivity appCompatActivity) {
        super(0);
        this.f366479d = pVar;
        this.f366480e = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        String stringExtra = this.f366479d.getIntent().getStringExtra("KEY_CUSTOM_PAGE_NAME");
        return !(stringExtra == null || n0.K(stringExtra)) ? stringExtra : this.f366480e.getClass().getSimpleName();
    }
}
