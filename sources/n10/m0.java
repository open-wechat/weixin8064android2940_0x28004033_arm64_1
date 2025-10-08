package n10;

import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public final class m0 extends ob3.n {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // ob3.n
    public ft4.a I3() {
        e15.a aVar = new e15.a();
        String stringExtra = getIntent().getStringExtra("Select_Conv_User");
        String str = stringExtra == null ? "" : stringExtra;
        List list = aVar.f217733f;
        List listB0 = wk5.n0.b0(str, new String[]{","}, false, 0, 6, null);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listB0) {
            if (!wk5.n0.K((String) obj)) {
                arrayList.add(obj);
            }
        }
        ((ArrayList) list).addAll(arrayList);
        String stringExtra2 = getIntent().getStringExtra("Retr_ForwardXmlContent");
        aVar.f217732e = stringExtra2 != null ? stringExtra2 : "";
        return aVar;
    }
}
