package cu1;

import com.tencent.mm.storage.y2;
import rg0.j1;

/* loaded from: classes5.dex */
public class d implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f206113d;

    /* renamed from: e */
    public final /* synthetic */ e f206114e;

    public d(e eVar, String str) {
        this.f206114e = eVar;
        this.f206113d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str = this.f206113d;
        e eVar = this.f206114e;
        eVar.c(str);
        if (eVar.f206116a) {
            j1.u().d().x(y2.USERINFO_EMOJI_CLEAN_TEMP_FILE_TASK_LONG, Long.valueOf(System.currentTimeMillis()));
        }
    }
}
