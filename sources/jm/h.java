package jm;

import android.os.Message;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import rd5.t0;

/* loaded from: classes7.dex */
public class h extends q3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f280939a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(j jVar, String str) {
        super(str);
        this.f280939a = jVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        m2.j("MicroMsg.openIm.OpenImMigrateService", "handleMessage running, %s", Integer.valueOf(this.f280939a.f280942b.size()));
        if (this.f280939a.f280942b.isEmpty()) {
            return;
        }
        this.f280939a.f280941a = ((t0) t0.f344539d).h(this.f280939a.f280946f, "migrate_tag");
    }
}
