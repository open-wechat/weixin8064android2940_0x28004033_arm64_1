package qb2;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public final class ic extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f334492d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f334493e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ic(AppCompatActivity appCompatActivity, di5.a aVar) {
        super(1);
        this.f334492d = appCompatActivity;
        this.f334493e = aVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        oh5.f0 f0Var;
        int size;
        List list = (List) obj;
        if (list != null) {
            AppCompatActivity appCompatActivity = this.f334492d;
            zd2.v0 v0Var = (zd2.v0) nc.f334681a.i(zd2.v0.class);
            if (v0Var != null && v0Var.O4) {
                if (list.isEmpty() ^ true) {
                    tw4.u7.makeText(appCompatActivity, appCompatActivity.getString(R.string.fw6), 1).show();
                }
            }
            n5 n5Var = nc.f334693g;
            n5Var.getClass();
            boolean z16 = list.isEmpty() ^ true;
            if (z16) {
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list) {
                    if (!com.tencent.mm.storage.d3.E4((String) obj2)) {
                        arrayList.add(obj2);
                    }
                }
                size = arrayList.size();
            } else {
                size = 0;
            }
            int size2 = z16 ? list.size() - size : 0;
            List<vb5.n> externalLiveCallbacks = n5Var.f334661a;
            kotlin.jvm.internal.o.f(externalLiveCallbacks, "externalLiveCallbacks");
            synchronized (externalLiveCallbacks) {
                for (vb5.n nVar : externalLiveCallbacks) {
                    com.tencent.mm.sdk.platformtools.m2.j("FinderLiveExternalHelper", "onShareToConversation result:" + z16 + " shareUserCount:" + size + " shareRoomCount:" + size2, null);
                    ((qw2.d1) nVar).e(z16, size, size2);
                }
            }
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            nc ncVar = nc.f334681a;
            di5.a aVar = this.f334493e;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveService", "share2Friend fail", null);
            aVar.invoke();
        }
        return oh5.f0.f319900a;
    }
}
