package hg5;

import com.tencent.mars.cdn.CdnLogic;
import com.tencent.xwebsdk.BuildConfig;

/* loaded from: classes6.dex */
public class c extends y {
    @Override // hg5.y
    public String B() {
        return "com.tencent.xweb.xfiles.excel.ExcelReaderEnvironment";
    }

    @Override // hg5.y
    public int C(int i16) {
        if (i16 == 1) {
            return 238;
        }
        if (i16 == 2) {
            return CdnLogic.kAppTypeNewLife;
        }
        return 100;
    }

    @Override // hg5.y
    public String D() {
        return "com.tencent.xweb.xfiles.excel.ExcelReader";
    }

    @Override // hg5.h
    public String m() {
        return BuildConfig.PLUGIN_NAME_EXCEL;
    }

    @Override // hg5.h
    public boolean p() {
        return true;
    }

    @Override // hg5.y
    public String y(int i16) {
        return i(i16, "excelreader.apk");
    }
}
