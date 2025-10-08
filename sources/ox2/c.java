package ox2;

import com.tencent.mm.plugin.handoff.model.HandOff;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.o;
import nx2.k;
import org.xmlpull.v1.XmlPullParser;

/* loaded from: classes6.dex */
public final class c extends a {

    /* renamed from: a, reason: collision with root package name */
    public final k f323048a = new k(0, null, 0, 7, null);

    /* renamed from: b, reason: collision with root package name */
    public final List f323049b = new ArrayList();

    @Override // ox2.a
    public void a(XmlPullParser parser) {
        o.g(parser, "parser");
        int iC = c(parser, "opcode");
        k kVar = this.f323048a;
        kVar.f315098a = iC;
        d(parser, TPReportKeys.Common.COMMON_SEQ);
        kVar.getClass();
        super.a(parser);
        List list = this.f323049b;
        kVar.getClass();
        o.g(list, "<set-?>");
        kVar.f315099b = list;
    }

    @Override // ox2.a
    public void b(String tag, XmlPullParser parser) {
        o.g(tag, "tag");
        o.g(parser, "parser");
        if (o.b(tag, "handoff")) {
            int iC = c(parser, "type");
            g dVar = iC != 1 ? iC != 2 ? iC != 3 ? iC != 4 ? null : new d() : new e() : new h() : new b();
            if (dVar != null) {
                dVar.a(parser);
                HandOff handOffG = dVar.g();
                if (handOffG != null) {
                    ((ArrayList) this.f323049b).add(handOffG);
                }
            }
        }
    }
}
