package gj4;

import com.google.android.gms.common.Scopes;
import gl.d4;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class l0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f247416d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f247417e;

    public l0(m mVar, String str) {
        this.f247417e = mVar;
        this.f247416d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        y2 y2Var = new y2();
        HashMap map = new HashMap();
        y2Var.f247333a = map;
        map.put(d4.COL_USERNAME, this.f247416d);
        y2Var.f247559d = new JSONObject();
        y2Var.f247557b = "call";
        y2Var.f247558c = "";
        y2Var.f247564i = Scopes.PROFILE;
        m mVar = this.f247417e;
        mVar.f247427e.add(y2Var);
        mVar.k();
    }
}
