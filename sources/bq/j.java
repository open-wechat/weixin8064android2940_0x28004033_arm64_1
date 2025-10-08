package bq;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.tmassistantsdk.downloadservice.DownloadInfo;
import java.io.IOException;
import java.util.List;
import mv0.d0;
import mv0.h0;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes10.dex */
public final class j extends b {

    /* renamed from: b, reason: collision with root package name */
    public final boolean f17321b;

    /* renamed from: d, reason: collision with root package name */
    public List f17323d;

    /* renamed from: c, reason: collision with root package name */
    public final mv0.e f17322c = new mv0.e();

    /* renamed from: e, reason: collision with root package name */
    public final h0 f17324e = new h0();

    public j(boolean z16) {
        this.f17321b = z16;
    }

    @Override // bq.b
    public void a(XmlPullParser parser) {
        kotlin.jvm.internal.o.g(parser, "parser");
        String strD = d(parser, TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
        mv0.e eVar = this.f17322c;
        eVar.f307202e = strD;
        eVar.f307204g = c(parser, "reportType");
        eVar.f307207m = d(parser, "langs");
        String strD2 = d(parser, "BeginDate");
        String strD3 = d(parser, "EndDate");
        String strD4 = d(parser, "BeginTimeInterval");
        String strD5 = d(parser, "EndTimeInterval");
        super.a(parser);
        int i16 = 0;
        eVar.f307205h = x8.Z(strD2, 0);
        eVar.f307206i = x8.Z(strD3, 0);
        if (eVar.f307205h == 0 && eVar.f307206i == 0) {
            return;
        }
        int iMax = 86400;
        if (eVar.f307208n >= 3) {
            int iD1 = !x8.K0(strD4) ? x8.D1(strD4, 0) : 0;
            int iD12 = !x8.K0(strD5) ? x8.D1(strD5, 0) : 86400;
            int iMax2 = Math.max(0, Math.min(iD1, 86400));
            iMax = Math.max(0, Math.min(iD12, 86400));
            i16 = iMax2;
        }
        eVar.f307205h += i16;
        eVar.f307206i += iMax;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // bq.b
    public void b(String tag, XmlPullParser parser) throws XmlPullParserException, IOException {
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(parser, "parser");
        int iHashCode = tag.hashCode();
        h0 h0Var = this.f17324e;
        mv0.e eVar = this.f17322c;
        switch (iHashCode) {
            case -2105342875:
                if (tag.equals("MagicEmojiEffectId")) {
                    eVar.f307215u = f(parser);
                    return;
                }
                break;
            case -1565818326:
                if (tag.equals("MiniApp")) {
                    l lVar = new l();
                    lVar.a(parser);
                    eVar.f307216v = lVar.f17326b;
                    return;
                }
                break;
            case -1289878496:
                if (tag.equals("LuckyBag")) {
                    b0 b0Var = new b0();
                    b0Var.a(parser);
                    d0 d0Var = b0Var.f17318b;
                    if (x8.K0(d0Var.f307182d)) {
                        g0.INSTANCE.y(1263, 0);
                    } else {
                        z = true;
                    }
                    if (z) {
                        eVar.f307209o = d0Var;
                        return;
                    }
                    return;
                }
                break;
            case -730941173:
                if (tag.equals("AnimType")) {
                    h0Var.f307238f = c(parser, "viewcount");
                    h0Var.f307239g = c(parser, "minSize");
                    h0Var.f307240h = c(parser, "maxSize");
                    h0Var.f307237e = e(parser);
                    return;
                }
                break;
            case -671077817:
                if (tag.equals("FileName")) {
                    eVar.f307210p.add(h0Var);
                    h0Var.f307236d = f(parser);
                    return;
                }
                break;
            case -585668469:
                if (tag.equals("EffectType")) {
                    eVar.f307214t = e(parser);
                    return;
                }
                break;
            case -177232682:
                if (tag.equals("RedEnvelopeCover")) {
                    m mVar = new m();
                    mVar.a(parser);
                    eVar.f307213s = mVar.f17327b;
                    return;
                }
                break;
            case 2211858:
                if (tag.equals("Game")) {
                    i iVar = new i();
                    iVar.a(parser);
                    eVar.f307212r = iVar.f17320b;
                    return;
                }
                break;
            case 2622298:
                if (tag.equals("Type")) {
                    eVar.f307211q = e(parser);
                    return;
                }
                break;
            case 524213478:
                if (tag.equals("TopAnim")) {
                    mv0.l lVar2 = new mv0.l();
                    lVar2.f307261d = c(parser, "width");
                    lVar2.f307262e = c(parser, "height");
                    String strD = d(parser, "blockDuration");
                    lVar2.f307263f = strD.length() == 0 ? 0.0d : x8.A1(strD);
                    lVar2.f307264g = f(parser);
                    eVar.f307217w = lVar2;
                    return;
                }
                break;
            case 849291753:
                if (tag.equals("KeyWord")) {
                    mv0.f fVar = new mv0.f();
                    fVar.f307222e = d(parser, "lang");
                    String strF = f(parser);
                    fVar.f307221d = strF;
                    if (strF.length() > 0) {
                        eVar.f307201d.add(fVar);
                        return;
                    }
                    return;
                }
                break;
            case 947396446:
                if (tag.equals("ClientEggVersion")) {
                    if (this.f17321b) {
                        eVar.f307208n = e(parser);
                        return;
                    } else {
                        g(parser);
                        return;
                    }
                }
                break;
            case 1552259586:
                if (tag.equals("SupportedCliVers")) {
                    n nVar = new n();
                    nVar.a(parser);
                    this.f17323d = nVar.f17328b;
                    return;
                }
                break;
            case 2129029771:
                if (tag.equals("NewAnimType")) {
                    h0 h0Var2 = new h0();
                    h0Var2.f307238f = c(parser, "viewcount");
                    h0Var2.f307239g = c(parser, "minSize");
                    h0Var2.f307240h = c(parser, "maxSize");
                    h0Var2.f307236d = d(parser, DownloadInfo.FILENAME);
                    h0Var2.f307237e = e(parser);
                    eVar.f307210p.add(h0Var2);
                    return;
                }
                break;
        }
        g(parser);
    }
}
