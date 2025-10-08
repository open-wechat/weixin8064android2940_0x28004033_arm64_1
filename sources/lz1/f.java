package lz1;

import com.tencent.mm.plugin.facedetect.model.s0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class f {

    /* renamed from: l, reason: collision with root package name */
    public static final String f301475l = s0.h().concat("/fdv_v_");

    /* renamed from: d, reason: collision with root package name */
    public wk.w f301479d;

    /* renamed from: e, reason: collision with root package name */
    public bl.b f301480e;

    /* renamed from: f, reason: collision with root package name */
    public hw0.d f301481f;

    /* renamed from: a, reason: collision with root package name */
    public e f301476a = null;

    /* renamed from: b, reason: collision with root package name */
    public boolean f301477b = false;

    /* renamed from: c, reason: collision with root package name */
    public String f301478c = "";

    /* renamed from: g, reason: collision with root package name */
    public final ArrayList f301482g = new ArrayList(5);

    /* renamed from: h, reason: collision with root package name */
    public int f301483h = 0;

    /* renamed from: i, reason: collision with root package name */
    public final wk.v f301484i = new a(this);

    /* renamed from: j, reason: collision with root package name */
    public final wk.v f301485j = new b(this);

    /* renamed from: k, reason: collision with root package name */
    public final hw0.c f301486k = new c(this);

    static {
        eo.m.b().getAbsolutePath();
    }

    public void a(wk.c cVar) {
        synchronized (this.f301482g) {
            this.f301482g.add(cVar);
        }
    }

    public void b() {
        w6.h(this.f301478c);
    }

    public void c() {
        this.f301477b = true;
        m2.j("MicroMsg.FaceVoiceRecordLogic", "hy: face start reset", null);
        synchronized (this) {
            wk.w wVar = this.f301479d;
            if (wVar != null) {
                wVar.l();
                this.f301479d = null;
            }
            bl.b bVar = this.f301480e;
            if (bVar != null) {
                bVar.d();
                this.f301480e = null;
            }
            hw0.d dVar = this.f301481f;
            if (dVar != null) {
                try {
                    dVar.c();
                    this.f301481f = null;
                } catch (Exception e16) {
                    m2.n("MicroMsg.FaceVoiceRecordLogic", e16, "mVoiceSilentDetectAPI.release error", new Object[0]);
                }
            }
        }
    }
}
