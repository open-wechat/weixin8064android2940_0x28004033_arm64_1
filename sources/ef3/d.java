package ef3;

import bv4.n0;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.modelbase.v0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.storage.i8;
import com.tencent.thumbplayer.api.TPOptionalID;
import java.util.Calendar;
import lh3.i;
import mh3.q;
import mh3.t;
import mh3.y;
import oh3.l0;
import oh3.t1;
import rg0.j1;
import sn0.g0;
import we3.n;
import we3.x;

/* loaded from: classes7.dex */
public class d implements u0, v0, t {

    /* renamed from: d, reason: collision with root package name */
    public String f220876d = "";

    /* renamed from: e, reason: collision with root package name */
    public l0 f220877e;

    @Override // com.tencent.mm.modelbase.v0
    public void S(long j16, long j17, n1 n1Var) {
        m2.j("MicroMsg.Priority.C2CFileAutoDownloader", "onSceneProgressEnd %s %s %s", this.f220876d, Long.valueOf(j17), Long.valueOf(j16));
    }

    public boolean a() {
        if (!w4.y(a3.f181960a)) {
            return false;
        }
        Calendar calendar = Calendar.getInstance();
        int i16 = calendar.get(11);
        int i17 = calendar.get(12);
        return (i16 != 1 || i17 < 30) ? i16 >= 2 && i16 <= 6 : i17 >= (Math.abs(j1.b().h()) % 30) + 30;
    }

    public final void b(y yVar, boolean z16) {
        if (1 == yVar.field_type) {
            int i16 = yVar.field_fileType;
            if (i16 == 7 || i16 == 5) {
                try {
                    i8 i8VarCh = g0.ch(yVar.field_toUser, Long.valueOf(yVar.field_mediaId.split("@")[2]).longValue());
                    ((x) ((jp1.t) n0.c(jp1.t.class))).aa(true, yVar.field_dataId, i8VarCh.P0(), z16, false, i8VarCh.V0());
                } catch (Exception unused) {
                }
            }
        }
    }

    @Override // mh3.t
    public void b1(int i16, y yVar) {
        if (yVar.field_dataId.equals(this.f220876d)) {
            int i17 = yVar.field_status;
            if (i17 == 2) {
                b(yVar, true);
                ql3.f.INSTANCE.idkeyStat(1241L, 3L, 1L, false);
            } else if (i17 == 3 || i17 == 4) {
                b(yVar, false);
                ql3.f.INSTANCE.idkeyStat(1241L, 5L, 1L, false);
            }
            ((t1) ((i) ((q) n0.c(q.class))).Ia()).d1(this);
            this.f220876d = "";
            c();
        }
    }

    public void c() {
        m2.j("MicroMsg.Priority.C2CFileAutoDownloader", "start to download next file", null);
        n nVar = (n) n0.c(n.class);
        nVar.requireAccountInitialized();
        nVar.f391484u.a(new c(this, null));
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (n1Var.equals(this.f220877e) && this.f220876d.equals(String.valueOf(this.f220877e.f319741m))) {
            j1.d().s(TPOptionalID.OPTION_ID_BEFORE_BOOL_VIDEO_ENABLE_MEDIA_CODEC_RELEASE_OUTPUT_BUFFER_WITH_TIMESTAMP, this);
            this.f220876d = "";
            c();
            if (i16 == 0 && i17 == 0) {
                ql3.f.INSTANCE.idkeyStat(1241L, 2L, 1L, false);
            } else {
                ql3.f.INSTANCE.idkeyStat(1241L, 4L, 1L, false);
            }
        }
    }
}
