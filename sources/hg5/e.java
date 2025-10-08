package hg5;

import com.tencent.xwebsdk.BuildConfig;

/* loaded from: classes6.dex */
public class e extends y {
    @Override // hg5.y
    public String B() {
        return "com.tencent.xweb.xfiles.office.OfficeReaderEnvironment";
    }

    @Override // hg5.y
    public int C(int i16) {
        return (i16 != 1 && i16 == 2) ? 500 : 100;
    }

    @Override // hg5.y
    public String D() {
        return "com.tencent.xweb.xfiles.office.OfficeReader";
    }

    @Override // hg5.h
    public String m() {
        return BuildConfig.PLUGIN_NAME_OFFICE;
    }

    @Override // hg5.h
    public boolean p() {
        return true;
    }

    @Override // hg5.y
    public String y(int i16) {
        return i(i16, "officereader.apk");
    }
}
