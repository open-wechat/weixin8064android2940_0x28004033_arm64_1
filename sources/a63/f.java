package a63;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.HashSet;
import p53.i1;

/* loaded from: classes.dex */
public class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f1430d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i1 f1431e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e f1432f;

    public f(e eVar, String str, i1 i1Var) {
        this.f1432f = eVar;
        this.f1430d = str;
        this.f1431e = i1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str = this.f1430d;
        m2.j("MicroMsg.SysMsgTemplateImp", "hy: adding Received listener: %s", str);
        e eVar = this.f1432f;
        HashSet hashSet = (HashSet) ((HashMap) eVar.f1420f).get(str);
        if (hashSet == null) {
            hashSet = new HashSet();
        }
        i1 i1Var = this.f1431e;
        if (!hashSet.contains(i1Var)) {
            hashSet.add(i1Var);
        }
        ((HashMap) eVar.f1420f).put(str, hashSet);
    }
}
