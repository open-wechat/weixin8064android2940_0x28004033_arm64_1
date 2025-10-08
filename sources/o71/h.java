package o71;

import android.os.SystemClock;
import android.view.Surface;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.emsg.EventMessage;
import com.google.android.exoplayer2.metadata.id3.ApicFrame;
import com.google.android.exoplayer2.metadata.id3.CommentFrame;
import com.google.android.exoplayer2.metadata.id3.GeobFrame;
import com.google.android.exoplayer2.metadata.id3.Id3Frame;
import com.google.android.exoplayer2.metadata.id3.PrivFrame;
import com.google.android.exoplayer2.metadata.id3.TextInformationFrame;
import com.google.android.exoplayer2.metadata.id3.UrlLinkFrame;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import java.text.NumberFormat;
import java.util.Arrays;
import java.util.Locale;
import t8.q0;

/* loaded from: classes15.dex */
public final class h implements c8.z, d8.n, k9.t, t8.i, t8.v, p8.f {

    /* renamed from: h */
    public static final NumberFormat f317017h;

    /* renamed from: d */
    public final g9.k f317018d;

    /* renamed from: e */
    public final c8.k0 f317019e = new c8.k0();

    /* renamed from: f */
    public final c8.j0 f317020f = new c8.j0();

    /* renamed from: g */
    public final long f317021g = SystemClock.elapsedRealtime();

    static {
        NumberFormat numberFormat = NumberFormat.getInstance(Locale.US);
        f317017h = numberFormat;
        numberFormat.setMinimumFractionDigits(2);
        numberFormat.setMaximumFractionDigits(2);
        numberFormat.setGroupingUsed(false);
    }

    public h(g9.k kVar) {
        this.f317018d = kVar;
    }

    public static String D(long j16) {
        if (j16 == -9223372036854775807L) {
            return "?";
        }
        return f317017h.format(j16 / 1000.0f);
    }

    @Override // d8.n
    public void A(Format format) {
        m2.j("MicroMsg.Video.Exo.EventLogger", "audioFormatChanged [" + C() + ", " + Format.q(format) + "]", null);
    }

    @Override // t8.i
    public void B(h9.n nVar, int i16, int i17, Format format, int i18, Object obj, long j16, long j17, long j18) {
    }

    public final String C() {
        return D(SystemClock.elapsedRealtime() - this.f317021g);
    }

    public final void E(String str, Exception exc) {
        m2.n("MicroMsg.Video.Exo.EventLogger", exc, "internalError [" + C() + ", " + str + "]", new Object[0]);
    }

    public final void F(Metadata metadata, String str) {
        int i16 = 0;
        while (true) {
            Metadata.Entry[] entryArr = metadata.f25733d;
            if (i16 >= entryArr.length) {
                return;
            }
            Metadata.Entry entry = entryArr[i16];
            if (entry instanceof TextInformationFrame) {
                TextInformationFrame textInformationFrame = (TextInformationFrame) entry;
                String.format("%s: value=%s", textInformationFrame.f25763d, textInformationFrame.f25767f);
            } else if (entry instanceof UrlLinkFrame) {
                UrlLinkFrame urlLinkFrame = (UrlLinkFrame) entry;
                String.format("%s: url=%s", urlLinkFrame.f25763d, urlLinkFrame.f25769f);
            } else if (entry instanceof PrivFrame) {
                PrivFrame privFrame = (PrivFrame) entry;
                String.format("%s: owner=%s", privFrame.f25763d, privFrame.f25764e);
            } else if (entry instanceof GeobFrame) {
                GeobFrame geobFrame = (GeobFrame) entry;
                String.format("%s: mimeType=%s, filename=%s, description=%s", geobFrame.f25763d, geobFrame.f25759e, geobFrame.f25760f, geobFrame.f25761g);
            } else if (entry instanceof ApicFrame) {
                ApicFrame apicFrame = (ApicFrame) entry;
                String.format("%s: mimeType=%s, description=%s", apicFrame.f25763d, apicFrame.f25740e, apicFrame.f25741f);
            } else if (entry instanceof CommentFrame) {
                CommentFrame commentFrame = (CommentFrame) entry;
                String.format("%s: language=%s, description=%s", commentFrame.f25763d, commentFrame.f25756e, commentFrame.f25757f);
            } else if (entry instanceof Id3Frame) {
                String.format("%s", ((Id3Frame) entry).f25763d);
            } else if (entry instanceof EventMessage) {
                EventMessage eventMessage = (EventMessage) entry;
                String.format("EMSG: scheme=%s, id=%d, value=%s", eventMessage.f25734d, Long.valueOf(eventMessage.f25737g), eventMessage.f25735e);
            }
            i16++;
        }
    }

    @Override // t8.i
    public void a(int i16, Format format, int i17, Object obj, long j16) {
    }

    @Override // c8.z
    public void b(boolean z16) {
    }

    @Override // t8.i
    public void c(h9.n nVar, int i16, int i17, Format format, int i18, Object obj, long j16, long j17, long j18, long j19, long j26) {
    }

    @Override // d8.n
    public void d(String str, long j16, long j17) {
        m2.j("MicroMsg.Video.Exo.EventLogger", "audioDecoderInitialized [" + C() + ", " + str + ", " + j17 + "]", null);
    }

    @Override // d8.n
    public void e(e8.f fVar) {
        C();
    }

    @Override // k9.t
    public void f(e8.f fVar) {
        C();
    }

    @Override // d8.n
    public void g(e8.f fVar) {
        m2.j("MicroMsg.Video.Exo.EventLogger", "audioDisabled [" + C() + ", " + z.c(fVar) + "]", null);
    }

    @Override // k9.t
    public void h(int i16, long j16) {
        C();
    }

    @Override // c8.z
    public void i(c8.l0 l0Var, Object obj) {
        int iF = l0Var.f();
        int iJ = l0Var.j();
        for (int i16 = 0; i16 < Math.min(iF, 3); i16++) {
            c8.j0 j0Var = this.f317020f;
            l0Var.d(i16, j0Var);
            D(c8.b.b(j0Var.f20517d));
        }
        for (int i17 = 0; i17 < Math.min(iJ, 3); i17++) {
            c8.k0 k0Var = this.f317019e;
            l0Var.h(i17, k0Var);
            D(c8.b.b(k0Var.f20552f));
        }
    }

    @Override // k9.t
    public void j(e8.f fVar) {
        C();
        z.c(fVar);
    }

    @Override // c8.z
    public void k(q0 q0Var, g9.n nVar) {
        int[][][] iArr;
        g9.j jVar = this.f317018d.f236829c;
        if (jVar == null) {
            return;
        }
        for (int i16 = 0; i16 < jVar.f236822a; i16++) {
            q0[] q0VarArr = jVar.f236823b;
            q0 q0Var2 = q0VarArr[i16];
            g9.m mVar = nVar.f236831b[i16];
            if (q0Var2.f362218a > 0) {
                int i17 = 0;
                while (i17 < q0Var2.f362218a) {
                    t8.p0 p0Var = q0Var2.f362219b[i17];
                    int i18 = p0Var.f362204a;
                    int i19 = q0VarArr[i16].f362219b[i17].f362204a;
                    int[] iArr2 = new int[i19];
                    int i26 = 0;
                    int i27 = 0;
                    while (true) {
                        iArr = jVar.f236825d;
                        if (i26 >= i19) {
                            break;
                        }
                        if ((iArr[i16][i17][i26] & 7) == 4) {
                            iArr2[i27] = i26;
                            i27++;
                        }
                        i26++;
                    }
                    int[] iArrCopyOf = Arrays.copyOf(iArr2, i27);
                    int iMin = 16;
                    String str = null;
                    q0 q0Var3 = q0Var2;
                    int i28 = 0;
                    boolean z16 = false;
                    int i29 = 0;
                    while (i28 < iArrCopyOf.length) {
                        int[] iArr3 = iArrCopyOf;
                        String str2 = q0VarArr[i16].f362219b[i17].f362205b[iArrCopyOf[i28]].f25709i;
                        int i36 = i29 + 1;
                        if (i29 == 0) {
                            str = str2;
                        } else {
                            z16 |= !j9.d0.a(str, str2);
                        }
                        iMin = Math.min(iMin, iArr[i16][i17][i28] & 24);
                        i28++;
                        i29 = i36;
                        iArrCopyOf = iArr3;
                    }
                    if (z16) {
                        Math.min(iMin, jVar.f236824c[i16]);
                    }
                    for (int i37 = 0; i37 < p0Var.f362204a; i37++) {
                        if (mVar != null) {
                            g9.e eVar = (g9.e) mVar;
                            if (eVar.f236810a == p0Var) {
                                eVar.e(i37);
                            }
                        }
                        int i38 = iArr[i16][i17][i37];
                        Format.q(p0Var.f362205b[i37]);
                    }
                    i17++;
                    q0Var2 = q0Var3;
                }
                if (mVar != null) {
                    int i39 = 0;
                    while (true) {
                        g9.e eVar2 = (g9.e) mVar;
                        if (i39 >= eVar2.f236812c.length) {
                            break;
                        }
                        Metadata metadata = eVar2.f236813d[i39].f25707g;
                        if (metadata != null) {
                            F(metadata, "      ");
                            break;
                        }
                        i39++;
                    }
                }
            }
        }
        q0 q0Var4 = jVar.f236826e;
        if (q0Var4.f362218a > 0) {
            for (int i46 = 0; i46 < q0Var4.f362218a; i46++) {
                t8.p0 p0Var2 = q0Var4.f362219b[i46];
                for (int i47 = 0; i47 < p0Var2.f362204a; i47++) {
                    Format.q(p0Var2.f362205b[i47]);
                }
            }
        }
    }

    @Override // k9.t
    public void l(int i16, int i17, int i18, float f16) {
        m2.j("MicroMsg.Video.Exo.EventLogger", "videoSizeChanged [" + i16 + ", " + i17 + ", " + i18 + ", " + f16 + "]", null);
    }

    @Override // c8.z
    public void m(c8.e eVar) {
        m2.n("MicroMsg.Video.Exo.EventLogger", eVar, "playerFailed [" + C() + "]", new Object[0]);
    }

    @Override // t8.i
    public void n(h9.n nVar, int i16, int i17, Format format, int i18, Object obj, long j16, long j17, long j18, long j19, long j26, IOException iOException, boolean z16) {
        E("loadError", iOException);
    }

    @Override // t8.i
    public void o() {
    }

    @Override // t8.v
    public void onLoadError(IOException iOException) {
        E("loadError", iOException);
    }

    @Override // k9.t
    public void p(String str, long j16, long j17) {
        C();
    }

    @Override // d8.n
    public void q(int i16) {
    }

    @Override // k9.t
    public void r(Surface surface) {
        m2.j("MicroMsg.Video.Exo.EventLogger", "renderedFirstFrame [" + surface + "]", null);
    }

    @Override // p8.f
    public void s(Metadata metadata) {
        F(metadata, "  ");
    }

    @Override // k9.t
    public void t(Format format) {
        m2.j("MicroMsg.Video.Exo.EventLogger", "videoFormatChanged [" + C() + ", " + Format.q(format) + "]", null);
    }

    @Override // t8.i
    public void u(h9.n nVar, int i16, int i17, Format format, int i18, Object obj, long j16, long j17, long j18, long j19, long j26) {
    }

    @Override // d8.n
    public void v(int i16, long j16, long j17) {
        E("audioTrackUnderrun [" + i16 + ", " + j16 + ", " + j17 + "]", null);
    }

    @Override // c8.z
    public void w(boolean z16, int i16) {
        StringBuilder sb6 = new StringBuilder("state [");
        sb6.append(C());
        sb6.append(", ");
        sb6.append(z16);
        sb6.append(", ");
        sb6.append(i16 != 1 ? i16 != 2 ? i16 != 3 ? i16 != 4 ? "?" : ExifInterface.LONGITUDE_EAST : "R" : "B" : "I");
        sb6.append("]");
        m2.j("MicroMsg.Video.Exo.EventLogger", sb6.toString(), null);
    }

    @Override // c8.z
    public void x(int i16) {
    }

    @Override // c8.z
    public void y(c8.y yVar) {
        String.format("[speed=%.2f, pitch=%.2f]", Float.valueOf(yVar.f20620a), Float.valueOf(yVar.f20621b));
    }

    @Override // c8.z
    public void z() {
    }
}
