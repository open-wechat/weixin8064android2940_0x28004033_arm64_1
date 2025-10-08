package t32;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;

/* loaded from: classes7.dex */
public final class p1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f360490d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(String str) {
        super(1);
        this.f360490d = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        z0 it = (z0) obj;
        kotlin.jvm.internal.o.g(it, "it");
        Map map = it.f360546b;
        String str = (String) map.get(".sysmsg.content.task_id");
        if (str == null) {
            str = "";
        }
        boolean z16 = false;
        int iD1 = x8.D1((String) map.get(".sysmsg.content.action_type"), 0);
        if (kotlin.jvm.internal.o.b(str, this.f360490d) && iD1 == 1) {
            z16 = true;
        }
        return Boolean.valueOf(z16);
    }
}
