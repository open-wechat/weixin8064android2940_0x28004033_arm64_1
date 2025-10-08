package ou4;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import di5.l;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import org.json.JSONObject;
import ph5.p0;

/* loaded from: classes10.dex */
public final class h extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public static final h f322565d = new h();

    public h() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String path = (String) obj;
        o.g(path, "path");
        String[] strArrB = new r6(z7.a(path)).B();
        if (strArrB != null) {
            if (!(strArrB.length == 0)) {
                ArrayList arrayList = new ArrayList(strArrB.length);
                for (String str : strArrB) {
                    f fVar = new f();
                    String str2 = path + str + '/';
                    o.g(str2, "<set-?>");
                    fVar.f322562d = str2;
                    String jsonFile = fVar.f322562d + "config.json";
                    o.g(jsonFile, "jsonFile");
                    try {
                        fVar.a(new JSONObject(w6.N(jsonFile)));
                    } catch (Exception e16) {
                        m2.n("MicroMsg.BaseJsonObject", e16, "", new Object[0]);
                    }
                    arrayList.add(fVar);
                }
                return arrayList;
            }
        }
        return p0.f327427d;
    }
}
