package bq;

import com.tencent.tmassistantsdk.downloadservice.DownloadInfo;
import java.io.IOException;
import mv0.h0;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes10.dex */
public final class i extends b {

    /* renamed from: b, reason: collision with root package name */
    public final mv0.d f17320b = new mv0.d();

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // bq.b
    public void b(String tag, XmlPullParser parser) throws XmlPullParserException, IOException {
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(parser, "parser");
        int iHashCode = tag.hashCode();
        mv0.d dVar = this.f17320b;
        switch (iHashCode) {
            case -1578523488:
                if (tag.equals("AndroidURL")) {
                    dVar.f307179f = f(parser);
                    return;
                }
                break;
            case -1213391326:
                if (tag.equals("iOSURL")) {
                    dVar.f307178e = f(parser);
                    return;
                }
                break;
            case -1140436484:
                if (tag.equals("LiteAppUrl")) {
                    dVar.f307181h = f(parser);
                    return;
                }
                break;
            case -1061003427:
                if (tag.equals("EntryAnimType")) {
                    h0 h0Var = new h0();
                    h0Var.f307238f = 1;
                    int iC = c(parser, "size");
                    h0Var.f307239g = iC;
                    h0Var.f307240h = iC;
                    h0Var.f307236d = d(parser, DownloadInfo.FILENAME);
                    h0Var.f307237e = e(parser);
                    dVar.f307180g = h0Var;
                    return;
                }
                break;
            case 63475452:
                if (tag.equals("AppId")) {
                    dVar.f307177d = f(parser);
                    return;
                }
                break;
        }
        g(parser);
    }
}
