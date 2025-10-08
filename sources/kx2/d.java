package kx2;

import com.tencent.mm.sdk.platformtools.q3;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes11.dex */
public class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f294472d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h f294473e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q3 f294474f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ i f294475g;

    public d(i iVar, List list, h hVar, q3 q3Var) {
        this.f294475g = iVar;
        this.f294472d = list;
        this.f294473e = hVar;
        this.f294474f = q3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        Iterator it = this.f294472d.iterator();
        int iA = 0;
        while (it.hasNext()) {
            try {
                i.a(this.f294475g, (String) it.next());
            } catch (a e16) {
                iA = e16.f294467d.a();
            }
        }
        if (this.f294473e != null) {
            this.f294474f.post(new c(this, new j(iA, "")));
        }
    }
}
