package q11;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import gl.h9;
import ht4.e0;

/* loaded from: classes4.dex */
public class f extends h9 implements gc1.d {

    /* renamed from: x, reason: collision with root package name */
    public static final String[] f332184x;

    /* renamed from: y, reason: collision with root package name */
    public static final e0 f332185y;

    static {
        String[] strArr = {"appId", TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE};
        f332184x = strArr;
        f332185y = h9.initAutoDBInfo(f.class);
        String str = " PRIMARY KEY ( ";
        for (String str2 : strArr) {
            str = str + ", " + str2;
        }
        String str3 = str.replaceFirst(",", "") + " )";
        StringBuilder sb6 = new StringBuilder();
        e0 e0Var = f332185y;
        sb6.append(e0Var.f264829e);
        sb6.append(",");
        sb6.append(str3);
        e0Var.f264829e = sb6.toString();
    }

    @Override // gl.h9, ht4.f0
    public e0 getDBInfo() {
        return f332185y;
    }

    @Override // gc1.d
    public String[] getKeys() {
        return f332184x;
    }
}
