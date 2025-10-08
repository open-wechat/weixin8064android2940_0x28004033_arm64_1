package cm1;

import com.tencent.mm.plugin.card.base.CardBaseUI;
import gm1.z;
import java.util.LinkedList;
import rg0.j1;
import um1.p;

/* loaded from: classes13.dex */
public class d extends p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f25113a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ CardBaseUI f25114b;

    public d(CardBaseUI cardBaseUI, String str) {
        this.f25114b = cardBaseUI;
        this.f25113a = str;
    }

    @Override // um1.p, um1.q
    public void b(String str) {
        int i16 = CardBaseUI.f89260w;
        CardBaseUI cardBaseUI = this.f25114b;
        cardBaseUI.getClass();
        LinkedList linkedList = new LinkedList();
        linkedList.add(this.f25113a);
        cardBaseUI.f89267n = false;
        cardBaseUI.a7(true);
        j1.n().f345592b.g(new z(linkedList));
    }
}
