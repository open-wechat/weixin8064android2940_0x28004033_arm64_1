package fl3;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.rc;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class b1 implements rc {

    /* renamed from: a, reason: collision with root package name */
    public static final b1 f231322a = new b1();

    @Override // com.tencent.mm.ui.rc
    public final void a(int i16, Intent intent) {
        String stringExtra;
        if (intent == null || (stringExtra = intent.getStringExtra("select_chatrooms")) == null) {
            stringExtra = "";
        }
        List listB0 = wk5.n0.b0(stringExtra, new String[]{","}, false, 0, 6, null);
        if (!(!listB0.isEmpty())) {
            listB0 = null;
        }
        if (listB0 != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : listB0) {
                if (!x8.K0((String) obj)) {
                    arrayList2.add(obj);
                }
            }
            arrayList.addAll(arrayList2);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RepairerChooseChatroomMemberUI", "selectUsername " + ((String) it.next()), null);
            }
        }
    }
}
