package cl3;

import com.tencent.mm.plugin.repairer.ui.RepairerBlockDetectUI;
import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.r7;
import com.tencent.mm.vfs.w6;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class v extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerBlockDetectUI f24981d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(RepairerBlockDetectUI repairerBlockDetectUI) {
        super(0);
        this.f24981d = repairerBlockDetectUI;
    }

    @Override // di5.a
    public Object invoke() {
        r7 r7Var = q7.f199827a;
        r6 r6VarI0 = vj0.b.i0("BlockDetect");
        r6 r6Var = new r6(r6VarI0, "BlockDetect_" + System.currentTimeMillis() + ".txt");
        if (!r6VarI0.m()) {
            r6VarI0.H();
        }
        if (r6Var.m()) {
            r6Var.l();
        }
        StringBuilder sb6 = new StringBuilder();
        Iterator it = pl3.i.f328217j.a().iterator();
        while (true) {
            if (!it.hasNext()) {
                String strO = r6Var.o();
                String string = sb6.toString();
                kotlin.jvm.internal.o.f(string, "toString(...)");
                byte[] bytes = string.getBytes(wk5.c.f393260a);
                kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
                w6.T(strO, bytes, 0, bytes.length);
                ll3.b bVar = ll3.b.f298699a;
                String strO2 = r6Var.o();
                kotlin.jvm.internal.o.f(strO2, "getAbsolutePath(...)");
                bVar.a(this.f24981d, strO2);
                return oh5.f0.f319900a;
            }
            pl3.c cVar = (pl3.c) it.next();
            sb6.append("========================================================\n");
            sb6.append("\u65f6\u95f4\u70b9: " + cVar.f328166a + '(' + qp4.m1.e(cVar.f328166a) + ")\n");
            StringBuilder sb7 = new StringBuilder("Block\u65f6\u95f4: ");
            sb7.append(cVar.f328167b);
            sb7.append("ms\n");
            sb6.append(sb7.toString());
            sb6.append("\u5806\u6808:\n");
            for (StackTraceElement stackTraceElement : cVar.f328168c) {
                sb6.append("    ");
                sb6.append(stackTraceElement.toString());
                sb6.append("\n");
            }
            sb6.append("\n\n");
        }
    }
}
