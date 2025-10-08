package v52;

import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes9.dex */
public final class k2 {

    /* renamed from: b */
    public static volatile boolean f378537b;

    /* renamed from: a */
    public static final k2 f378536a = new k2();

    /* renamed from: c */
    public static final List f378538c = Collections.synchronizedList(new ArrayList());

    /* renamed from: d */
    public static final List f378539d = Collections.synchronizedList(new ArrayList());

    /* renamed from: e */
    public static final oh5.g f378540e = oh5.h.a(j2.f378518d);

    public static final String a(k2 k2Var, i8 i8Var) {
        String str;
        k2Var.getClass();
        try {
            str = (String) da.c(i8Var.j(), "msg", null).get(".msg.appmsg.extinfo.notifymsg.tipsinfo.tips_id");
            boolean z16 = x8.f182599a;
        } catch (Exception unused) {
        }
        return str == null ? "" : str;
    }
}
