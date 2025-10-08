package fo0;

import java.io.IOException;
import java.util.concurrent.ExecutionException;
import kotlin.jvm.internal.o;

/* loaded from: classes11.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public b f232265a;

    /* renamed from: b, reason: collision with root package name */
    public g f232266b;

    public d(a audioEncodeFormat, String filePath, int i16, int i17, int i18) {
        o.g(audioEncodeFormat, "audioEncodeFormat");
        o.g(filePath, "filePath");
        int iOrdinal = audioEncodeFormat.ordinal();
        if (iOrdinal == 0) {
            h hVar = new h();
            hVar.init(filePath, i16, i17, i18);
            this.f232265a = hVar;
        } else if (iOrdinal == 1) {
            i iVar = new i();
            iVar.init(filePath, i16, i17, i18);
            this.f232265a = iVar;
        } else if (iOrdinal == 2) {
            g gVar = new g(i16, i18);
            gVar.b(filePath);
            this.f232266b = gVar;
        }
        b bVar = this.f232265a;
        if (bVar != null) {
            bVar.f232260a = new c();
        }
    }

    public final void a() throws ExecutionException, InterruptedException, IOException {
        b bVar = this.f232265a;
        if (bVar != null) {
            ((h) bVar).a(new byte[0], 0, true);
        }
        b bVar2 = this.f232265a;
        if (bVar2 != null) {
            bVar2.close();
        }
        this.f232265a = null;
        g gVar = this.f232266b;
        if (gVar != null) {
            gVar.d();
        }
        this.f232266b = null;
    }
}
