package rv2;

import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes6.dex */
public class o implements com.tencent.mm.ipcinvoker.wx_extension.v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f349915a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ IPCString f349916b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ t f349917c;

    public o(t tVar, int i16, IPCString iPCString) {
        this.f349917c = tVar;
        this.f349915a = i16;
        this.f349916b = iPCString;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public void a(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameHaowanDataCenter", "checkNewVideo errType = %d, errCode = %d", Integer.valueOf(i16), Integer.valueOf(i17));
        if (i16 == 0 && i17 == 0) {
            yt2.h hVar = (yt2.h) oVar.f66621b.f66604a;
            String str2 = hVar.f439422i;
            boolean z16 = x8.f182599a;
            if (str2 == null) {
                str2 = "";
            }
            if (str2.contains("[count]")) {
                int i18 = this.f349915a + hVar.f439421h;
                if (i18 > 0) {
                    this.f349916b.f64406d = str2.replace("[count]", String.valueOf(i18));
                }
            } else {
                this.f349916b.f64406d = str2;
            }
        }
        synchronized (this.f349917c.f349951a) {
            this.f349917c.f349951a.notifyAll();
        }
    }
}
