package hg5;

import com.tencent.xwebsdk.BuildConfig;

/* loaded from: classes6.dex */
public class f extends y {
    @Override // hg5.y
    public String B() {
        return "com.tencent.xweb.xfiles.pdf.PDFReaderEnvironment";
    }

    @Override // hg5.y
    public int C(int i16) {
        if (i16 == 1) {
            return 250;
        }
        return i16 == 2 ? 282 : 100;
    }

    @Override // hg5.y
    public String D() {
        return "com.tencent.xweb.xfiles.pdf.PDFReader";
    }

    @Override // hg5.h
    public String m() {
        return BuildConfig.PLUGIN_NAME_PDF;
    }

    @Override // hg5.h
    public boolean p() {
        return true;
    }

    @Override // hg5.y
    public String y(int i16) {
        return i(i16, "pdfreader.apk");
    }
}
