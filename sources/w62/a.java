package w62;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import d05.z;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import pp2.k9;
import wq4.al2;

/* loaded from: classes3.dex */
public final class a extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f389170d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar) {
        super(0);
        this.f389170d = bVar;
    }

    @Override // di5.a
    public Object invoke() {
        AppCompatActivity activity = this.f389170d.f389171b;
        o.g(activity, "activity");
        al2 al2VarJ3 = ((jz) ((k9) z.f207384a.a(activity).c(k9.class))).J3();
        al2VarJ3.set(5, 65);
        return al2VarJ3;
    }
}
