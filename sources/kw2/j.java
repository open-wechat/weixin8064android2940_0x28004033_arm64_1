package kw2;

import com.tencent.mm.pluginsdk.ui.r1;
import com.tencent.mm.pluginsdk.ui.t1;

/* loaded from: classes9.dex */
public class j implements r1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f294376a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t1 f294377b;

    public j(k kVar, String str, t1 t1Var) {
        this.f294376a = str;
        this.f294377b = t1Var;
    }

    @Override // com.tencent.mm.pluginsdk.ui.r1
    public boolean U(String str) {
        if (!this.f294376a.equals(str)) {
            return true;
        }
        t1 t1Var = this.f294377b;
        t1.f180879q.d(t1Var.f180889p);
        t1Var.f180888o = null;
        return true;
    }
}
