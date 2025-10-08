package bq;

import com.tencent.tmassistantsdk.downloadservice.DownloadInfo;
import java.io.IOException;
import mv0.h0;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes10.dex */
public final class m extends b {

    /* renamed from: b, reason: collision with root package name */
    public final mv0.i f17327b = new mv0.i();

    @Override // bq.b
    public void b(String tag, XmlPullParser parser) throws XmlPullParserException, IOException {
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(parser, "parser");
        boolean zB = kotlin.jvm.internal.o.b(tag, "AppId");
        mv0.i iVar = this.f17327b;
        if (zB) {
            iVar.f307241d = f(parser);
            return;
        }
        if (!kotlin.jvm.internal.o.b(tag, "EntryAnimType")) {
            g(parser);
            return;
        }
        h0 h0Var = new h0();
        h0Var.f307238f = 1;
        int iC = c(parser, "size");
        h0Var.f307239g = iC;
        h0Var.f307240h = iC;
        h0Var.f307236d = d(parser, DownloadInfo.FILENAME);
        h0Var.f307237e = e(parser);
        iVar.f307242e = h0Var;
    }
}
