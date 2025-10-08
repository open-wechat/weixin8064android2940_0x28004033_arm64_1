package j01;

import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import di5.l;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes9.dex */
public final class d extends q implements l {

    /* renamed from: d */
    public final /* synthetic */ AppCompatActivity f275266d;

    /* renamed from: e */
    public final /* synthetic */ i f275267e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(AppCompatActivity appCompatActivity, i iVar) {
        super(1);
        this.f275266d = appCompatActivity;
        this.f275267e = iVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Button it = (Button) obj;
        o.g(it, "it");
        h.a(h.f275271a, this.f275266d, this.f275267e.f275277d);
        return f0.f319900a;
    }
}
