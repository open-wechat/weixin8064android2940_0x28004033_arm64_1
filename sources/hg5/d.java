package hg5;

import com.tencent.xwebsdk.BuildConfig;
import gg5.n0;
import gg5.o0;
import gg5.t0;
import gg5.w3;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes6.dex */
public class d extends h {
    @Override // hg5.h
    public void b() {
        w3.f(BuildConfig.PLUGIN_NAME_FULL_SCREEN_VIDEO, "checkFiles, skip");
    }

    @Override // hg5.h
    public String g(int i16, boolean z16) {
        String strO = o(i16);
        if (strO == null || strO.isEmpty()) {
            return "";
        }
        if (z16) {
            return strO + File.separator + "patch";
        }
        return strO + File.separator + "xweb_fullscreen_video.js";
    }

    @Override // hg5.h
    public List j(int i16) {
        String strO = o(i16);
        if (strO == null || strO.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(strO + File.separator + "xweb_fullscreen_video.js");
        return arrayList;
    }

    @Override // hg5.h
    public String m() {
        return BuildConfig.PLUGIN_NAME_FULL_SCREEN_VIDEO;
    }

    @Override // hg5.h
    public boolean p() {
        return true;
    }

    @Override // hg5.h
    public boolean q() {
        return true;
    }

    @Override // hg5.h
    public int s(o0 o0Var) {
        w3.f(BuildConfig.PLUGIN_NAME_FULL_SCREEN_VIDEO, "performInstall version " + o0Var.f247046m.f247011e);
        n0 n0Var = o0Var.f247046m;
        if (gg5.y.a(n0Var.f247029w, o0Var.f247039f)) {
            u(n0Var.f247011e, true);
            w3.f(BuildConfig.PLUGIN_NAME_FULL_SCREEN_VIDEO, "performInstall " + this.f261519a + " success");
            return 0;
        }
        w3.c(BuildConfig.PLUGIN_NAME_FULL_SCREEN_VIDEO, "performInstall failed, md5 not match");
        File file = new File(n0Var.f247029w);
        if (file.exists()) {
            file.delete();
        }
        t0.g(BuildConfig.PLUGIN_NAME_FULL_SCREEN_VIDEO, false);
        return -2;
    }
}
