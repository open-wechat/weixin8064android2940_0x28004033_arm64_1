package wm4;

import androidx.exifinterface.media.ExifInterface;
import java.io.IOException;
import java.util.LinkedList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes6.dex */
public final class c3 extends bq.b {

    /* renamed from: b, reason: collision with root package name */
    public int f393713b;

    /* renamed from: c, reason: collision with root package name */
    public int f393714c;

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f393715d = new LinkedList();

    @Override // bq.b
    public void a(XmlPullParser parser) {
        kotlin.jvm.internal.o.g(parser, "parser");
        this.f393715d.clear();
        super.a(parser);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // bq.b
    public void b(String tag, XmlPullParser parser) throws XmlPullParserException, IOException {
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(parser, "parser");
        switch (tag.hashCode()) {
            case -6913209:
                if (tag.equals("ModelList")) {
                    return;
                }
                break;
            case 74517257:
                if (tag.equals(ExifInterface.TAG_MODEL)) {
                    b3 b3Var = new b3();
                    b3Var.a(parser);
                    this.f393715d.add(b3Var);
                    return;
                }
                break;
            case 632394518:
                if (tag.equals("ConfigVersion")) {
                    this.f393714c = e(parser);
                    return;
                }
                break;
            case 2099446622:
                if (tag.equals("SDKVersion")) {
                    this.f393713b = e(parser);
                    return;
                }
                break;
        }
        g(parser);
    }
}
