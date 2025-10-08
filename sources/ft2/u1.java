package ft2;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class u1 implements l1 {

    /* renamed from: d */
    public final /* synthetic */ v1 f233527d;

    public u1(v1 v1Var) {
        this.f233527d = v1Var;
    }

    @Override // ft2.l1
    public void p5(LinkedList linkedList, long j16, boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MediaQueryService", "queryMediaItemsInAlbum callback, size: %d.", Integer.valueOf(linkedList.size()));
        w1.a(this.f233527d.f233535g, linkedList, j16, z16);
    }
}
