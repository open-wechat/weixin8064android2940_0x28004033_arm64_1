package com.tencent.mm.repairer.config.serialize;

import android.content.Context;
import android.widget.Toast;
import com.tencent.mm.repairer.group.RepairerGroupSerialize;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ra4.d;
import ur4.a;
import v55.c1;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/serialize/RepairerConfigUseNewSerializeUpdate;", "Lur4/a;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class RepairerConfigUseNewSerializeUpdate extends a {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_UseNewSerializeUpdate";
    }

    @Override // ur4.g
    public String c() {
        return "\u66f4\u65b0\u5e8f\u5217\u5316\u89e3\u6790\u65b9\u6848";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupSerialize.class;
    }

    @Override // ur4.a
    public void g(Context context) {
        o.g(context, "context");
        boolean z16 = c1.f378898a.g(new RepairerConfigUseNewSerialize()) != 1;
        d.f343840c = z16;
        if (z16) {
            Toast.makeText(context, "\u66f4\u65b0\u6210\u529f\uff0c\u5f53\u524d\u4f7f\u7528\u65e7\u65b9\u6848", 0).show();
        } else {
            Toast.makeText(context, "\u66f4\u65b0\u6210\u529f\uff0c\u5f53\u524d\u4f7f\u7528\u65b0\u65b9\u6848", 0).show();
        }
    }
}
