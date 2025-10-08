package w45;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public class m implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f388935d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u f388936e;

    public m(u uVar, List list) {
        this.f388936e = uVar;
        this.f388935d = list;
    }

    @Override // java.lang.Runnable
    public void run() {
        u uVar = this.f388936e;
        if (uVar.f388958v == null) {
            uVar.f388958v = new ArrayList();
        }
        uVar.f388958v.clear();
        uVar.f388958v.addAll(this.f388935d);
        uVar.f388958v.add("officialaccounts");
        uVar.f388958v.add("helper_entry");
    }
}
