package j35;

import androidx.appcompat.app.AppCompatActivity;
import java.util.HashSet;
import java.util.List;

/* loaded from: classes.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ AppCompatActivity f276549d;

    /* renamed from: e */
    public final /* synthetic */ t f276550e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(AppCompatActivity appCompatActivity, t tVar) {
        super(0);
        this.f276549d = appCompatActivity;
        this.f276550e = tVar;
    }

    @Override // di5.a
    public Object invoke() {
        AppCompatActivity appCompatActivity = this.f276549d;
        t tVar = this.f276550e;
        HashSet hashSet = (HashSet) ((oh5.n) tVar.f276579m).getValue();
        List list = (List) ((oh5.n) tVar.f276576g).getValue();
        String str = (String) ((oh5.n) tVar.f276575f).getValue();
        kotlin.jvm.internal.o.f(str, "access$getSelectShowHeadDisplay(...)");
        String str2 = (String) ((oh5.n) tVar.f276574e).getValue();
        kotlin.jvm.internal.o.f(str2, "access$getChatroomSessionWord(...)");
        return new r25.x(appCompatActivity, hashSet, list, str, str2, ((Boolean) ((oh5.n) tVar.f276578i).getValue()).booleanValue());
    }
}
