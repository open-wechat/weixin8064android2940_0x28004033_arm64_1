package nw0;

import com.tencent.mm.ipcinvoker.wx_extension.v;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import java.util.WeakHashMap;
import wq4.mo3;

/* loaded from: classes13.dex */
public final class a implements v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ww0.d f314842a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ww0.b f314843b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ww0.e f314844c;

    public a(ww0.d dVar, ww0.b bVar, ww0.e eVar) {
        this.f314842a = dVar;
        this.f314843b = bVar;
        this.f314844c = eVar;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public final void a(int i16, int i17, String str, o oVar) {
        b bVar = b.f314845a;
        Object obj = oVar.f66621b.f66604a;
        if ((obj == null || ((obj instanceof mo3) && ((mo3) obj).getBaseResponse() == null)) ? false : true) {
            try {
                ((ww0.c) this.f314842a).f417743c.parseFrom(oVar.f66621b.f66604a.toByteArray());
            } catch (gl5.b e16) {
                m2.e("MicroMsg.MMCompatNetworkDispatcher", "parseFrom mmrr uri=" + ((ww0.c) this.f314842a).f417745e + ", e=" + e16, null);
                ww0.b bVar2 = this.f314843b;
                if (bVar2 != null) {
                    ((f) bVar2).b(i16, i17, str, this.f314844c);
                    return;
                }
                return;
            } catch (IOException e17) {
                m2.e("MicroMsg.MMCompatNetworkDispatcher", "parseFrom mmrr uri=" + ((ww0.c) this.f314842a).f417745e + ", e=" + e17, null);
                ww0.b bVar3 = this.f314843b;
                if (bVar3 != null) {
                    ((f) bVar3).b(5, i17, str, this.f314844c);
                    return;
                }
                return;
            }
        }
        ww0.b bVar4 = this.f314843b;
        if (bVar4 != null) {
            ((f) bVar4).b(i16, i17, str, this.f314844c);
        }
        WeakHashMap weakHashMap = b.f314846b;
        ww0.e eVar = this.f314844c;
        synchronized (weakHashMap) {
            weakHashMap.remove(eVar);
        }
    }
}
