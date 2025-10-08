package bj3;

import com.tencent.mm.vfs.r6;
import di5.l;
import java.util.List;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class f extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r6 f16519d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f16520e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f16521f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(r6 r6Var, String str, List list) {
        super(1);
        this.f16519d = r6Var;
        this.f16520e = str;
        this.f16521f = list;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        JSONObject jsonObject = (JSONObject) obj;
        o.g(jsonObject, "jsonObject");
        String strO = new r6(this.f16519d, jsonObject.optString("icon")).o();
        o.f(strO, "getAbsolutePath(...)");
        String strOptString = jsonObject.optString(this.f16520e);
        o.d(strOptString);
        this.f16521f.add(new e(strO, strOptString));
        return f0.f319900a;
    }
}
