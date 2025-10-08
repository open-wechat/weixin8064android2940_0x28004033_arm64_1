package d25;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import java.util.List;
import jo1.l;
import k43.k;
import k43.y;
import kotlin.jvm.internal.o;
import l43.f;

/* loaded from: classes3.dex */
public final class c extends k implements o43.b {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
    }

    @Override // o43.b
    public boolean x(Intent intent, o43.a listener) {
        o.g(intent, "intent");
        o.g(listener, "listener");
        f fVar = new f();
        List list = b.f207644f;
        int size = -1;
        String strValueOf = "";
        for (l analyseItem : b.f207644f) {
            o.g(analyseItem, "analyseItem");
            fVar.add(new d(analyseItem));
            long j16 = analyseItem.f281575f;
            List list2 = b.f207644f;
            if (j16 == b.f207645g.f281575f) {
                size = fVar.size() - 1;
                strValueOf = String.valueOf(analyseItem.f281575f);
            }
        }
        y yVar = (y) listener;
        yVar.N3(strValueOf);
        yVar.M3(fVar, false);
        yVar.L3(size);
        return true;
    }
}
