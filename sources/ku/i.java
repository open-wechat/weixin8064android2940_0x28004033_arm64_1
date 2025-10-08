package ku;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import java.util.Map;
import kotlin.jvm.internal.q;

/* loaded from: classes7.dex */
public final class i extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i8 f294043d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(i8 i8Var) {
        super(0);
        this.f294043d = i8Var;
    }

    @Override // di5.a
    public Object invoke() {
        Map mapA = zu.c.f447437a.a(zu.b.f447433d, this.f294043d);
        if (mapA == null || x8.K0((String) mapA.get(".msg.appmsg.mmreader.notify_msg.act"))) {
            return "";
        }
        String str = (String) mapA.get(".msg.appmsg.mmreader.notify_msg.title");
        if (str == null) {
            str = "";
        }
        int i16 = 0;
        String str2 = "";
        while (i16 < 11) {
            StringBuilder sb6 = new StringBuilder(".msg.appmsg.mmreader.notify_msg.msg.item");
            sb6.append(i16 == 0 ? "" : Integer.valueOf(i16));
            sb6.append(".content");
            String str3 = (String) mapA.get(sb6.toString());
            if (x8.K0(str3)) {
                break;
            }
            str2 = str2 + str3;
            i16++;
        }
        return str.concat(":") + str2;
    }
}
