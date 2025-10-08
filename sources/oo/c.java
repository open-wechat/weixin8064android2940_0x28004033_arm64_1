package oo;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.r7;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.x1;
import fs4.m;
import java.util.List;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import org.json.JSONObject;
import ph5.n0;

/* loaded from: classes4.dex */
public final class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final c f321166d = new c();

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb6 = new StringBuilder();
        r7 r7Var = q7.f199827a;
        sb6.append(vj0.b.i0("LivePhoto").o());
        sb6.append('/');
        String string = sb6.toString();
        Iterable iterableT = w6.t(string, false);
        if (iterableT != null) {
            List<x1> listQ0 = n0.Q0(iterableT);
            m2.j("MicroMsg.MMLivePhotoFileManager", "clearVideoTempDir >> dir: " + string + " size: " + listQ0.size(), null);
            for (x1 x1Var : listQ0) {
                String str = string + x1Var.f199918b;
                String name = x1Var.f199918b;
                o.f(name, "name");
                if (wk5.n0.y(name, "sns_mj_template_", false)) {
                    m2.j("MicroMsg.MMLivePhotoFileManager", "is sns template no to delete by clear", null);
                } else {
                    m2.j("MicroMsg.MMLivePhotoFileManager", "clearVideoTempDir delete file path:" + str + " result: " + w6.h(str), null);
                }
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("count", listQ0.size());
            m mVar = m.f233264a;
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            String string2 = jSONObject.toString();
            o.f(string2, "toString(...)");
            mVar.a("clear_file", 0, jCurrentTimeMillis2, string2);
        }
    }
}
