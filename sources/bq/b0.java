package bq;

import com.tencent.tmassistantsdk.downloadservice.DownloadInfo;
import java.io.IOException;
import mv0.d0;
import mv0.e0;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes4.dex */
public final class b0 extends b {

    /* renamed from: b, reason: collision with root package name */
    public final d0 f17318b = new d0();

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // bq.b
    public void b(String tag, XmlPullParser parser) throws XmlPullParserException, IOException {
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(parser, "parser");
        int iHashCode = tag.hashCode();
        d0 d0Var = this.f17318b;
        switch (iHashCode) {
            case -2025406440:
                if (tag.equals("SubTitle")) {
                    d0Var.f307185g = f(parser);
                    return;
                }
                break;
            case -1563547017:
                if (tag.equals("CouponSmallTitle")) {
                    d0Var.f307194s = f(parser);
                    return;
                }
                break;
            case -1282287868:
                if (tag.equals("ButtonTextColor")) {
                    d0Var.f307197v = f(parser);
                    return;
                }
                break;
            case -1061003427:
                if (tag.equals("EntryAnimType")) {
                    e0 e0Var = new e0();
                    e0Var.f307220f = c(parser, "size");
                    e0Var.f307218d = d(parser, DownloadInfo.FILENAME);
                    e0Var.f307219e = e(parser);
                    d0Var.f307199x = e0Var;
                    return;
                }
                break;
            case -834434302:
                if (tag.equals("UseLightStyle")) {
                    d0Var.f307200y = e(parser);
                    return;
                }
                break;
            case -511925738:
                if (tag.equals("DefaultCover")) {
                    d0Var.f307198w = f(parser);
                    return;
                }
                break;
            case -473313749:
                if (tag.equals("SubTitleColor")) {
                    d0Var.f307186h = f(parser);
                    return;
                }
                break;
            case -270362873:
                if (tag.equals("RedEnvelopeCoverSmallTitle")) {
                    d0Var.f307192q = f(parser);
                    return;
                }
                break;
            case 6969246:
                if (tag.equals("CouponBigTitle")) {
                    d0Var.f307193r = f(parser);
                    return;
                }
                break;
            case 63475452:
                if (tag.equals("AppId")) {
                    d0Var.f307182d = f(parser);
                    return;
                }
                break;
            case 231778350:
                if (tag.equals("RedEnvelopeCoverBigTitle")) {
                    d0Var.f307191p = f(parser);
                    return;
                }
                break;
            case 290107061:
                if (tag.equals("BackgroundColor")) {
                    d0Var.f307189n = f(parser);
                    return;
                }
                break;
            case 425268249:
                if (tag.equals("BackgroundLogo")) {
                    d0Var.f307190o = f(parser);
                    return;
                }
                break;
            case 1216348288:
                if (tag.equals("BrandIcon")) {
                    d0Var.f307187i = f(parser);
                    return;
                }
                break;
            case 1216495250:
                if (tag.equals("BrandName")) {
                    d0Var.f307188m = f(parser);
                    return;
                }
                break;
            case 1435418957:
                if (tag.equals("LoadingAnim")) {
                    d0Var.f307195t = f(parser);
                    return;
                }
                break;
            case 1465142563:
                if (tag.equals("ButtonBackgroundColor")) {
                    d0Var.f307196u = f(parser);
                    return;
                }
                break;
            case 1742469119:
                if (tag.equals("MainTitle")) {
                    d0Var.f307183e = f(parser);
                    return;
                }
                break;
            case 2098097828:
                if (tag.equals("MainTitleColor")) {
                    d0Var.f307184f = f(parser);
                    return;
                }
                break;
        }
        g(parser);
    }
}
