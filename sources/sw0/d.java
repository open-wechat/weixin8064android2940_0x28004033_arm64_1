package sw0;

import com.tencent.mm.msgsubscription.SubscribeMsgTmpItem;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.q;
import oh5.f0;
import ph5.n0;

/* loaded from: classes13.dex */
public final class d extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f359384d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f359385e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f359386f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f359387g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f359388h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f359389i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(List list, boolean z16, String str, boolean z17, boolean z18, boolean z19) {
        super(0);
        this.f359384d = list;
        this.f359385e = z16;
        this.f359386f = str;
        this.f359387g = z17;
        this.f359388h = z18;
        this.f359389i = z19;
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16 = this.f359385e;
        String str = this.f359386f;
        List list = this.f359384d;
        if (list != null) {
            h hVar = h.f359397a;
            c cVar = new c(this.f359388h, this.f359389i, z16);
            Iterator it = ((ArrayList) n0.T(list)).iterator();
            while (it.hasNext()) {
                SubscribeMsgTmpItem subscribeMsgTmpItem = (SubscribeMsgTmpItem) it.next();
                h hVar2 = h.f359397a;
                String str2 = str + subscribeMsgTmpItem.f67683f;
                HashMap map = h.f359398b;
                SubscribeMsgTmpItem subscribeMsgTmpItem2 = (SubscribeMsgTmpItem) map.get(str2);
                if (subscribeMsgTmpItem2 != null) {
                    cVar.invoke(subscribeMsgTmpItem2, subscribeMsgTmpItem);
                } else {
                    map.put(str2, subscribeMsgTmpItem);
                    cVar.invoke(subscribeMsgTmpItem, subscribeMsgTmpItem);
                }
            }
        }
        if (z16) {
            h.f359397a.g(str, this.f359387g);
        }
        return f0.f319900a;
    }
}
