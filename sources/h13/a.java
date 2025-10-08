package h13;

import androidx.appcompat.app.AppCompatActivity;
import kotlin.jvm.internal.q;

/* loaded from: classes.dex */
public final class a extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f258048d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f258049e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar, AppCompatActivity appCompatActivity) {
        super(0);
        this.f258048d = bVar;
        this.f258049e = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        b bVar = this.f258048d;
        f13.c cVar = new f13.c(this.f258049e, bVar.getIntent().getBooleanExtra("QSRPRecentConversationDataSourceIsBlockOpenIM", false));
        ft4.f fVarD3 = bVar.D3();
        if (fVarD3 != null) {
        }
        return cVar;
    }
}
