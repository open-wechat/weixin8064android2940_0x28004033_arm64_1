package uz4;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.Map;
import tw4.g4;
import tw4.o4;

/* loaded from: classes.dex */
public final class a implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f377164d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f f377165e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Map f377166f;

    public a(boolean z16, f fVar, Map map, String str) {
        this.f377164d = z16;
        this.f377165e = fVar;
        this.f377166f = map;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        g4Var.clear();
        boolean z16 = this.f377164d;
        Map map = this.f377166f;
        f fVar = this.f377165e;
        if (z16) {
            fVar.getClass();
            g4Var.add(0, 3, 0, a3.f181960a.getResources().getString(R.string.axa, map.get(".msg.appmsg.extinfo.notifymsg.title.nickname")));
        } else {
            fVar.getClass();
            g4Var.d(2, a3.f181960a.getResources().getColor(R.color.f35373ac), a3.f181960a.getResources().getString(R.string.ax_, map.get(".msg.appmsg.extinfo.notifymsg.title.nickname")));
        }
        fVar.getClass();
        g4Var.add(0, 1, 0, a3.f181960a.getResources().getString(R.string.hcr));
    }
}
