package a63;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.HashSet;
import p53.i1;

/* loaded from: classes.dex */
public class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f1433d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i1 f1434e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e f1435f;

    public g(e eVar, String str, i1 i1Var) {
        this.f1435f = eVar;
        this.f1433d = str;
        this.f1434e = i1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str = this.f1433d;
        m2.j("MicroMsg.SysMsgTemplateImp", "hy: removing Received listener: %s", str);
        e eVar = this.f1435f;
        HashSet hashSet = (HashSet) ((HashMap) eVar.f1420f).get(str);
        if (hashSet == null) {
            return;
        }
        hashSet.remove(this.f1434e);
        if (hashSet.size() == 0) {
            ((HashMap) eVar.f1420f).remove(str);
        } else {
            ((HashMap) eVar.f1420f).put(str, hashSet);
        }
    }
}
