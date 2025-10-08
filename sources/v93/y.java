package v93;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public class y implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f380432d;

    public y(a0 a0Var) {
        this.f380432d = a0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zI;
        this.f380432d.f380354e.getClass();
        if (y93.e.d()) {
            ((ea3.e) ((y93.c) ka3.b.c(y93.c.class))).getClass();
            zI = com.tencent.mm.plugin.music.model.cache.ipc.n.i();
        } else {
            m2.e("MicroMsg.Music.MusicDataStorageImpl", "IMusicDataStorage service not exist", null);
            zI = false;
        }
        if (zI) {
            Context context = a3.f181960a;
            co.a.makeText(context, context.getString(R.string.h3v), 0).show();
        }
    }
}
