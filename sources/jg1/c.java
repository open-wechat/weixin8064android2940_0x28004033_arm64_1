package jg1;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes14.dex */
public class c implements zf1.b {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f279788a;

    public c(d dVar) {
        this.f279788a = new WeakReference(dVar);
    }

    public void a(int i16) {
        d dVar = (d) this.f279788a.get();
        if (dVar == null) {
            m2.e("MicroMsg.BackupChatBanner", "BackupChatBanner WeakReference is null!", null);
            return;
        }
        int i17 = zf1.f.f444530g;
        if (i17 != 1 ? i17 != 22 ? false : dVar.q(i16) : dVar.r(i16)) {
            dVar.g();
        } else if (!dVar.f438414i) {
            return;
        }
        if (i17 == 1) {
            dVar.p(i16);
            return;
        }
        if (i17 == 22) {
            dVar.o(i16);
            return;
        }
        View view = dVar.f279789m;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/backup/backupui/BackupChatBanner", "refreshState", "(I)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/backup/backupui/BackupChatBanner", "refreshState", "(I)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
