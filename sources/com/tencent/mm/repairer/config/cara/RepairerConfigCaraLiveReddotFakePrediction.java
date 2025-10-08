package com.tencent.mm.repairer.config.cara;

import com.tencent.mm.repairer.group.RepairerGroupCaraLiveReddot;
import java.util.ArrayList;
import java.util.List;
import ur4.c;

/* loaded from: classes10.dex */
public class RepairerConfigCaraLiveReddotFakePrediction extends c {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_Cara_Live_Reddot_Fake_Prediction_Int";
    }

    @Override // ur4.g
    public String c() {
        return "\u9884\u6d4b\u7ed3\u679c";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupCaraLiveReddot.class;
    }

    @Override // ur4.d
    public Object h() {
        return 1;
    }

    @Override // ur4.d
    public String j() {
        return "clicfg_plugin_cara_live_reddot_fake_prediction";
    }

    @Override // ur4.c
    public List m() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("1");
        arrayList.add("2");
        arrayList.add("3");
        arrayList.add("4");
        arrayList.add("5");
        return arrayList;
    }

    @Override // ur4.c
    public List n() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("\u6b63\u5e38\u8fd0\u884c");
        arrayList.add("\u968f\u673a");
        arrayList.add("\u59cb\u7ec8 positive");
        arrayList.add("\u59cb\u7ec8 negative");
        arrayList.add("\u59cb\u7ec8\u4e0d\u9884\u6d4b");
        return arrayList;
    }
}
